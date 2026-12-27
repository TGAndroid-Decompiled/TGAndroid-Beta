package defpackage;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.SystemClock;
import android.view.Choreographer;
import android.view.Surface;
public final class kke {
    public final u07 a;
    public final pke b;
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
    public y0c k = y0c.a;

    public kke(Context context, u07 u07Var, long j) {
        this.a = u07Var;
        this.c = (int) j;
        this.b = new pke(context);
    }

    public final int a(long r29, long r31, long r33, long r35, boolean r37, boolean r38, long r39, long r41, defpackage.i11 r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kke.a(long, long, long, long, boolean, boolean, long, long, i11):int");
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
        mke mkeVar;
        this.d = true;
        this.k.getClass();
        this.g = ghe.X(SystemClock.elapsedRealtime());
        pke pkeVar = this.b;
        pkeVar.d = true;
        pkeVar.b();
        if (!pkeVar.b) {
            DisplayManager displayManager = (DisplayManager) pkeVar.a.getSystemService("display");
            mke mkeVar2 = null;
            if (displayManager != null) {
                try {
                    Choreographer choreographer = Choreographer.getInstance();
                    if (Build.VERSION.SDK_INT >= 33) {
                        mkeVar = new oke(choreographer, displayManager);
                    } else {
                        mkeVar = new mke(choreographer, displayManager);
                    }
                    mkeVar2 = mkeVar;
                } catch (RuntimeException e) {
                    rmf.h("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e);
                }
            }
            pkeVar.c = mkeVar2;
            pkeVar.b = true;
        }
        mke mkeVar3 = pkeVar.c;
        if (mkeVar3 != null) {
            mkeVar3.a();
        }
        pkeVar.c(false);
    }

    public final void e(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    this.e = Math.min(this.e, 2);
                } else {
                    dld.a();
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
        pke pkeVar = this.b;
        if (pkeVar.e != surface) {
            pkeVar.a();
            pkeVar.e = surface;
            pkeVar.c(true);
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
        i4h.f(z);
        if (f == this.j) {
            return;
        }
        this.j = f;
        pke pkeVar = this.b;
        pkeVar.h = f;
        pkeVar.c(false);
    }
}
