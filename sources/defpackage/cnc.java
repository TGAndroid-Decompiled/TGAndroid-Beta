package defpackage;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.SystemClock;
import android.view.Choreographer;
import android.view.Surface;
public final class cnc {
    public final ws6 a;
    public final hnc b;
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
    public epb k = epb.a;

    public cnc(Context context, ws6 ws6Var, long j) {
        this.a = ws6Var;
        this.c = (int) j;
        this.b = new hnc(context);
    }

    public final int a(long r29, long r31, long r33, long r35, boolean r37, boolean r38, long r39, long r41, defpackage.a01 r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cnc.a(long, long, long, long, boolean, boolean, long, long, a01):int");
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
        enc encVar;
        this.d = true;
        this.k.getClass();
        this.g = nkc.T(SystemClock.elapsedRealtime());
        hnc hncVar = this.b;
        hncVar.d = true;
        hncVar.b();
        if (!hncVar.b) {
            DisplayManager displayManager = (DisplayManager) hncVar.a.getSystemService("display");
            enc encVar2 = null;
            if (displayManager != null) {
                try {
                    Choreographer choreographer = Choreographer.getInstance();
                    if (Build.VERSION.SDK_INT >= 33) {
                        encVar = new gnc(choreographer, displayManager);
                    } else {
                        encVar = new enc(choreographer, displayManager);
                    }
                    encVar2 = encVar;
                } catch (RuntimeException e) {
                    hod.g("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e);
                }
            }
            hncVar.c = encVar2;
            hncVar.b = true;
        }
        enc encVar3 = hncVar.c;
        if (encVar3 != null) {
            encVar3.a();
        }
        hncVar.c(false);
    }

    public final void e(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    this.e = Math.min(this.e, 2);
                } else {
                    xpb.b();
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
        hnc hncVar = this.b;
        if (hncVar.e != surface) {
            hncVar.a();
            hncVar.e = surface;
            hncVar.c(true);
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
        g5f.f(z);
        if (f == this.j) {
            return;
        }
        this.j = f;
        hnc hncVar = this.b;
        hncVar.h = f;
        hncVar.c(false);
    }
}
