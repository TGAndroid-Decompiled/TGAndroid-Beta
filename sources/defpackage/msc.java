package defpackage;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.SystemClock;
import android.view.Choreographer;
import android.view.Surface;
public final class msc {
    public final xu6 a;
    public final rsc b;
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
    public itb k = itb.a;

    public msc(Context context, xu6 xu6Var, long j) {
        this.a = xu6Var;
        this.c = (int) j;
        this.b = new rsc(context);
    }

    public final int a(long r29, long r31, long r33, long r35, boolean r37, boolean r38, long r39, long r41, defpackage.wz0 r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.msc.a(long, long, long, long, boolean, boolean, long, long, wz0):int");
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
        osc oscVar;
        this.d = true;
        this.k.getClass();
        this.g = spc.T(SystemClock.elapsedRealtime());
        rsc rscVar = this.b;
        rscVar.d = true;
        rscVar.b();
        if (!rscVar.b) {
            DisplayManager displayManager = (DisplayManager) rscVar.a.getSystemService("display");
            osc oscVar2 = null;
            if (displayManager != null) {
                try {
                    Choreographer choreographer = Choreographer.getInstance();
                    if (Build.VERSION.SDK_INT >= 33) {
                        oscVar = new qsc(choreographer, displayManager);
                    } else {
                        oscVar = new osc(choreographer, displayManager);
                    }
                    oscVar2 = oscVar;
                } catch (RuntimeException e) {
                    rtd.g("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e);
                }
            }
            rscVar.c = oscVar2;
            rscVar.b = true;
        }
        osc oscVar3 = rscVar.c;
        if (oscVar3 != null) {
            oscVar3.a();
        }
        rscVar.c(false);
    }

    public final void e(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    this.e = Math.min(this.e, 2);
                } else {
                    cub.a();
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
        rsc rscVar = this.b;
        if (rscVar.e != surface) {
            rscVar.a();
            rscVar.e = surface;
            rscVar.c(true);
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
        vaf.f(z);
        if (f == this.j) {
            return;
        }
        this.j = f;
        rsc rscVar = this.b;
        rscVar.h = f;
        rscVar.c(false);
    }
}
