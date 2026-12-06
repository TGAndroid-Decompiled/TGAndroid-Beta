package defpackage;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.SystemClock;
import android.view.Choreographer;
import android.view.Surface;
public final class rmc {
    public final sr6 a;
    public final wmc b;
    public final short c;
    public boolean d;
    public long g;
    public boolean i;
    public boolean l;
    public boolean m;
    public int e = 0;
    public long f = -9223372036854775807L;
    public long h = -9223372036854775807L;
    public float j = 1.0f;
    public mob k = mob.a;

    public rmc(Context context, sr6 sr6Var, long j) {
        this.a = sr6Var;
        this.c = (int) j;
        this.b = new wmc(context);
    }

    public final int a(long r29, long r31, long r33, long r35, boolean r37, boolean r38, long r39, long r41, defpackage.vz0 r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rmc.a(long, long, long, long, boolean, boolean, long, long, vz0):int");
    }

    public final boolean b(boolean z) {
        if (z && (this.e == 3 || (this.m && !this.l))) {
            this.h = -9223372036854775807L;
            return true;
        } else if (this.h == -9223372036854775807L) {
            return false;
        } else {
            this.k.getClass();
            if (SystemClock.elapsedRealtime() < this.h) {
                return true;
            }
            this.h = -9223372036854775807L;
            return false;
        }
    }

    public final void c(boolean z) {
        long j;
        this.i = z;
        long j2 = this.c;
        if (j2 > 0) {
            this.k.getClass();
            j = SystemClock.elapsedRealtime() + j2;
        } else {
            j = -9223372036854775807L;
        }
        this.h = j;
    }

    public final void d() {
        tmc tmcVar;
        this.d = true;
        this.k.getClass();
        this.g = dkc.T(SystemClock.elapsedRealtime());
        wmc wmcVar = this.b;
        wmcVar.d = true;
        wmcVar.b();
        if (!wmcVar.b) {
            DisplayManager displayManager = (DisplayManager) wmcVar.a.getSystemService("display");
            tmc tmcVar2 = null;
            if (displayManager != null) {
                try {
                    Choreographer choreographer = Choreographer.getInstance();
                    if (Build.VERSION.SDK_INT >= 33) {
                        tmcVar = new vmc(choreographer, displayManager);
                    } else {
                        tmcVar = new tmc(choreographer, displayManager);
                    }
                    tmcVar2 = tmcVar;
                } catch (RuntimeException e) {
                    vnd.g("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e);
                }
            }
            wmcVar.c = tmcVar2;
            wmcVar.b = true;
        }
        tmc tmcVar3 = wmcVar.c;
        if (tmcVar3 != null) {
            tmcVar3.a();
        }
        wmcVar.c(false);
    }

    public final void e(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    this.e = Math.min(this.e, 2);
                } else {
                    fpb.b();
                    return;
                }
            } else {
                this.e = 0;
            }
        } else {
            this.e = 1;
        }
        this.b.b();
    }

    public final void f(Surface surface) {
        boolean z;
        if (surface != null) {
            z = true;
        } else {
            z = false;
        }
        this.l = z;
        this.m = false;
        wmc wmcVar = this.b;
        if (wmcVar.e != surface) {
            wmcVar.a();
            wmcVar.e = surface;
            wmcVar.c(true);
        }
        this.e = Math.min(this.e, 1);
    }

    public final void g(float f) {
        boolean z;
        if (f > 0.0f) {
            z = true;
        } else {
            z = false;
        }
        u4f.f(z);
        if (f == this.j) {
            return;
        }
        this.j = f;
        wmc wmcVar = this.b;
        wmcVar.h = f;
        wmcVar.c(false);
    }
}
