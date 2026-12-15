package defpackage;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.SystemClock;
import android.view.Choreographer;
import android.view.Surface;
public final class hpc {
    public final wt6 a;
    public final mpc b;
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
    public crb k = crb.a;

    public hpc(Context context, wt6 wt6Var, long j) {
        this.a = wt6Var;
        this.c = (int) j;
        this.b = new mpc(context);
    }

    public final int a(long r29, long r31, long r33, long r35, boolean r37, boolean r38, long r39, long r41, defpackage.a01 r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hpc.a(long, long, long, long, boolean, boolean, long, long, a01):int");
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
        jpc jpcVar;
        this.d = true;
        this.k.getClass();
        this.g = smc.T(SystemClock.elapsedRealtime());
        mpc mpcVar = this.b;
        mpcVar.d = true;
        mpcVar.b();
        if (!mpcVar.b) {
            DisplayManager displayManager = (DisplayManager) mpcVar.a.getSystemService("display");
            jpc jpcVar2 = null;
            if (displayManager != null) {
                try {
                    Choreographer choreographer = Choreographer.getInstance();
                    if (Build.VERSION.SDK_INT >= 33) {
                        jpcVar = new lpc(choreographer, displayManager);
                    } else {
                        jpcVar = new jpc(choreographer, displayManager);
                    }
                    jpcVar2 = jpcVar;
                } catch (RuntimeException e) {
                    nqd.g("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e);
                }
            }
            mpcVar.c = jpcVar2;
            mpcVar.b = true;
        }
        jpc jpcVar3 = mpcVar.c;
        if (jpcVar3 != null) {
            jpcVar3.a();
        }
        mpcVar.c(false);
    }

    public final void e(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    this.e = Math.min(this.e, 2);
                } else {
                    vrb.a();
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
        mpc mpcVar = this.b;
        if (mpcVar.e != surface) {
            mpcVar.a();
            mpcVar.e = surface;
            mpcVar.c(true);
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
        o7f.f(z);
        if (f == this.j) {
            return;
        }
        this.j = f;
        mpc mpcVar = this.b;
        mpcVar.h = f;
        mpcVar.c(false);
    }
}
