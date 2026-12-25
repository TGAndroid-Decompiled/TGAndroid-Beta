package defpackage;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.SystemClock;
import android.view.Choreographer;
import android.view.Surface;
public final class tzc {
    public final n07 a;
    public final yzc b;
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
    public yzb k = yzb.a;

    public tzc(Context context, n07 n07Var, long j) {
        this.a = n07Var;
        this.c = (int) j;
        this.b = new yzc(context);
    }

    public final int a(long r29, long r31, long r33, long r35, boolean r37, boolean r38, long r39, long r41, defpackage.n11 r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tzc.a(long, long, long, long, boolean, boolean, long, long, n11):int");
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
        vzc vzcVar;
        this.d = true;
        this.k.getClass();
        this.g = swc.X(SystemClock.elapsedRealtime());
        yzc yzcVar = this.b;
        yzcVar.d = true;
        yzcVar.b();
        if (!yzcVar.b) {
            DisplayManager displayManager = (DisplayManager) yzcVar.a.getSystemService("display");
            vzc vzcVar2 = null;
            if (displayManager != null) {
                try {
                    Choreographer choreographer = Choreographer.getInstance();
                    if (Build.VERSION.SDK_INT >= 33) {
                        vzcVar = new xzc(choreographer, displayManager);
                    } else {
                        vzcVar = new vzc(choreographer, displayManager);
                    }
                    vzcVar2 = vzcVar;
                } catch (RuntimeException e) {
                    b2e.h("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e);
                }
            }
            yzcVar.c = vzcVar2;
            yzcVar.b = true;
        }
        vzc vzcVar3 = yzcVar.c;
        if (vzcVar3 != null) {
            vzcVar3.a();
        }
        yzcVar.c(false);
    }

    public final void e(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    this.e = Math.min(this.e, 2);
                } else {
                    qac.e();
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
        yzc yzcVar = this.b;
        if (yzcVar.e != surface) {
            yzcVar.a();
            yzcVar.e = surface;
            yzcVar.c(true);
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
        tjf.f(z);
        if (f == this.j) {
            return;
        }
        this.j = f;
        yzc yzcVar = this.b;
        yzcVar.h = f;
        yzcVar.c(false);
    }
}
