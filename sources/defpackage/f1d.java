package defpackage;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.SystemClock;
import android.view.Choreographer;
import android.view.Surface;
public final class f1d {
    public final c17 a;
    public final k1d b;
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
    public f1c k = f1c.a;

    public f1d(Context context, c17 c17Var, long j) {
        this.a = c17Var;
        this.c = (int) j;
        this.b = new k1d(context);
    }

    public final int a(long r29, long r31, long r33, long r35, boolean r37, boolean r38, long r39, long r41, defpackage.o11 r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f1d.a(long, long, long, long, boolean, boolean, long, long, o11):int");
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
        h1d h1dVar;
        this.d = true;
        this.k.getClass();
        this.g = ayc.X(SystemClock.elapsedRealtime());
        k1d k1dVar = this.b;
        k1dVar.d = true;
        k1dVar.b();
        if (!k1dVar.b) {
            DisplayManager displayManager = (DisplayManager) k1dVar.a.getSystemService("display");
            h1d h1dVar2 = null;
            if (displayManager != null) {
                try {
                    Choreographer choreographer = Choreographer.getInstance();
                    if (Build.VERSION.SDK_INT >= 33) {
                        h1dVar = new j1d(choreographer, displayManager);
                    } else {
                        h1dVar = new h1d(choreographer, displayManager);
                    }
                    h1dVar2 = h1dVar;
                } catch (RuntimeException e) {
                    j3e.h("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e);
                }
            }
            k1dVar.c = h1dVar2;
            k1dVar.b = true;
        }
        h1d h1dVar3 = k1dVar.c;
        if (h1dVar3 != null) {
            h1dVar3.a();
        }
        k1dVar.c(false);
    }

    public final void e(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    this.e = Math.min(this.e, 2);
                } else {
                    w5c.e();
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
        k1d k1dVar = this.b;
        if (k1dVar.e != surface) {
            k1dVar.a();
            k1dVar.e = surface;
            k1dVar.c(true);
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
        alf.f(z);
        if (f == this.j) {
            return;
        }
        this.j = f;
        k1d k1dVar = this.b;
        k1dVar.h = f;
        k1dVar.c(false);
    }
}
