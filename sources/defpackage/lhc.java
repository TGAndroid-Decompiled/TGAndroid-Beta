package defpackage;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.SystemClock;
import android.view.Choreographer;
import android.view.Surface;
public final class lhc {
    public final go6 a;
    public final qhc b;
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
    public ljb k = ljb.a;

    public lhc(Context context, go6 go6Var, long j) {
        this.a = go6Var;
        this.c = (int) j;
        this.b = new qhc(context);
    }

    public final int a(long r29, long r31, long r33, long r35, boolean r37, boolean r38, long r39, long r41, defpackage.sy0 r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lhc.a(long, long, long, long, boolean, boolean, long, long, sy0):int");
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
        nhc nhcVar;
        this.d = true;
        this.k.getClass();
        this.g = xec.T(SystemClock.elapsedRealtime());
        qhc qhcVar = this.b;
        qhcVar.d = true;
        qhcVar.b();
        if (!qhcVar.b) {
            DisplayManager displayManager = (DisplayManager) qhcVar.a.getSystemService("display");
            nhc nhcVar2 = null;
            if (displayManager != null) {
                try {
                    Choreographer choreographer = Choreographer.getInstance();
                    if (Build.VERSION.SDK_INT >= 33) {
                        nhcVar = new phc(choreographer, displayManager);
                    } else {
                        nhcVar = new nhc(choreographer, displayManager);
                    }
                    nhcVar2 = nhcVar;
                } catch (RuntimeException e) {
                    bid.g("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e);
                }
            }
            qhcVar.c = nhcVar2;
            qhcVar.b = true;
        }
        nhc nhcVar3 = qhcVar.c;
        if (nhcVar3 != null) {
            nhcVar3.a();
        }
        qhcVar.c(false);
    }

    public final void e(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    this.e = Math.min(this.e, 2);
                } else {
                    wtb.g();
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
        qhc qhcVar = this.b;
        if (qhcVar.e != surface) {
            qhcVar.a();
            qhcVar.e = surface;
            qhcVar.c(true);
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
        yye.f(z);
        if (f == this.j) {
            return;
        }
        this.j = f;
        qhc qhcVar = this.b;
        qhcVar.h = f;
        qhcVar.c(false);
    }
}
