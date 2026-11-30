package defpackage;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.SystemClock;
import android.view.Choreographer;
import android.view.Surface;
public final class tic {
    public final jp6 a;
    public final yic b;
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
    public skb k = skb.a;

    public tic(Context context, jp6 jp6Var, long j) {
        this.a = jp6Var;
        this.c = (int) j;
        this.b = new yic(context);
    }

    public final int a(long r29, long r31, long r33, long r35, boolean r37, boolean r38, long r39, long r41, defpackage.sy0 r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tic.a(long, long, long, long, boolean, boolean, long, long, sy0):int");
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
        vic vicVar;
        this.d = true;
        this.k.getClass();
        this.g = egc.T(SystemClock.elapsedRealtime());
        yic yicVar = this.b;
        yicVar.d = true;
        yicVar.b();
        if (!yicVar.b) {
            DisplayManager displayManager = (DisplayManager) yicVar.a.getSystemService("display");
            vic vicVar2 = null;
            if (displayManager != null) {
                try {
                    Choreographer choreographer = Choreographer.getInstance();
                    if (Build.VERSION.SDK_INT >= 33) {
                        vicVar = new xic(choreographer, displayManager);
                    } else {
                        vicVar = new vic(choreographer, displayManager);
                    }
                    vicVar2 = vicVar;
                } catch (RuntimeException e) {
                    xjd.g("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e);
                }
            }
            yicVar.c = vicVar2;
            yicVar.b = true;
        }
        vic vicVar3 = yicVar.c;
        if (vicVar3 != null) {
            vicVar3.a();
        }
        yicVar.c(false);
    }

    public final void e(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    this.e = Math.min(this.e, 2);
                } else {
                    llb.c();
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
        yic yicVar = this.b;
        if (yicVar.e != surface) {
            yicVar.a();
            yicVar.e = surface;
            yicVar.c(true);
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
        u0f.f(z);
        if (f == this.j) {
            return;
        }
        this.j = f;
        yic yicVar = this.b;
        yicVar.h = f;
        yicVar.c(false);
    }
}
