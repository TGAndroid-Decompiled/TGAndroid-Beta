package defpackage;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.SystemClock;
import android.view.Choreographer;
import android.view.Surface;
public final class ref {
    public final dv6 a;
    public final wef b;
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
    public irb k = irb.a;

    public ref(Context context, dv6 dv6Var, long j) {
        this.a = dv6Var;
        this.c = (int) j;
        this.b = new wef(context);
    }

    public final int a(long r29, long r31, long r33, long r35, boolean r37, boolean r38, long r39, long r41, defpackage.h01 r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ref.a(long, long, long, long, boolean, boolean, long, long, h01):int");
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
        tef tefVar;
        this.d = true;
        this.k.getClass();
        this.g = lbf.X(SystemClock.elapsedRealtime());
        wef wefVar = this.b;
        wefVar.d = true;
        wefVar.b();
        if (!wefVar.b) {
            DisplayManager displayManager = (DisplayManager) wefVar.a.getSystemService("display");
            tef tefVar2 = null;
            if (displayManager != null) {
                try {
                    Choreographer choreographer = Choreographer.getInstance();
                    if (Build.VERSION.SDK_INT >= 33) {
                        tefVar = new vef(choreographer, displayManager);
                    } else {
                        tefVar = new tef(choreographer, displayManager);
                    }
                    tefVar2 = tefVar;
                } catch (RuntimeException e) {
                    tgg.h("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e);
                }
            }
            wefVar.c = tefVar2;
            wefVar.b = true;
        }
        tef tefVar3 = wefVar.c;
        if (tefVar3 != null) {
            tefVar3.a();
        }
        wefVar.c(false);
    }

    public final void e(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    this.e = Math.min(this.e, 2);
                } else {
                    rfe.a();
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
        wef wefVar = this.b;
        if (wefVar.e != surface) {
            wefVar.a();
            wefVar.e = surface;
            wefVar.c(true);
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
        wyh.f(z);
        if (f == this.j) {
            return;
        }
        this.j = f;
        wef wefVar = this.b;
        wefVar.h = f;
        wefVar.c(false);
    }
}
