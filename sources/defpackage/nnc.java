package defpackage;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.SystemClock;
import android.view.Choreographer;
import android.view.Surface;
public final class nnc {
    public final xs6 a;
    public final snc b;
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
    public ipb k = ipb.a;

    public nnc(Context context, xs6 xs6Var, long j) {
        this.a = xs6Var;
        this.c = (int) j;
        this.b = new snc(context);
    }

    public final int a(long r29, long r31, long r33, long r35, boolean r37, boolean r38, long r39, long r41, defpackage.a01 r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nnc.a(long, long, long, long, boolean, boolean, long, long, a01):int");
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
        pnc pncVar;
        this.d = true;
        this.k.getClass();
        this.g = wkc.T(SystemClock.elapsedRealtime());
        snc sncVar = this.b;
        sncVar.d = true;
        sncVar.b();
        if (!sncVar.b) {
            DisplayManager displayManager = (DisplayManager) sncVar.a.getSystemService("display");
            pnc pncVar2 = null;
            if (displayManager != null) {
                try {
                    Choreographer choreographer = Choreographer.getInstance();
                    if (Build.VERSION.SDK_INT >= 33) {
                        pncVar = new rnc(choreographer, displayManager);
                    } else {
                        pncVar = new pnc(choreographer, displayManager);
                    }
                    pncVar2 = pncVar;
                } catch (RuntimeException e) {
                    ood.g("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e);
                }
            }
            sncVar.c = pncVar2;
            sncVar.b = true;
        }
        pnc pncVar3 = sncVar.c;
        if (pncVar3 != null) {
            pncVar3.a();
        }
        sncVar.c(false);
    }

    public final void e(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    this.e = Math.min(this.e, 2);
                } else {
                    bqb.b();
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
        snc sncVar = this.b;
        if (sncVar.e != surface) {
            sncVar.a();
            sncVar.e = surface;
            sncVar.c(true);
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
        p5f.f(z);
        if (f == this.j) {
            return;
        }
        this.j = f;
        snc sncVar = this.b;
        sncVar.h = f;
        sncVar.c(false);
    }
}
