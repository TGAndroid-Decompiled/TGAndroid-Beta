package defpackage;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.SystemClock;
import android.view.Choreographer;
import android.view.Surface;
public final class uyc {
    public final rz6 a;
    public final zyc b;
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
    public dzb k = dzb.a;

    public uyc(Context context, rz6 rz6Var, long j) {
        this.a = rz6Var;
        this.c = (int) j;
        this.b = new zyc(context);
    }

    public final int a(long r29, long r31, long r33, long r35, boolean r37, boolean r38, long r39, long r41, defpackage.o01 r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uyc.a(long, long, long, long, boolean, boolean, long, long, o01):int");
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
        wyc wycVar;
        this.d = true;
        this.k.getClass();
        this.g = ovc.X(SystemClock.elapsedRealtime());
        zyc zycVar = this.b;
        zycVar.d = true;
        zycVar.b();
        if (!zycVar.b) {
            DisplayManager displayManager = (DisplayManager) zycVar.a.getSystemService("display");
            wyc wycVar2 = null;
            if (displayManager != null) {
                try {
                    Choreographer choreographer = Choreographer.getInstance();
                    if (Build.VERSION.SDK_INT >= 33) {
                        wycVar = new yyc(choreographer, displayManager);
                    } else {
                        wycVar = new wyc(choreographer, displayManager);
                    }
                    wycVar2 = wycVar;
                } catch (RuntimeException e) {
                    v0e.h("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e);
                }
            }
            zycVar.c = wycVar2;
            zycVar.b = true;
        }
        wyc wycVar3 = zycVar.c;
        if (wycVar3 != null) {
            wycVar3.a();
        }
        zycVar.c(false);
    }

    public final void e(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    this.e = Math.min(this.e, 2);
                } else {
                    wzb.a();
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
        zyc zycVar = this.b;
        if (zycVar.e != surface) {
            zycVar.a();
            zycVar.e = surface;
            zycVar.c(true);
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
        nif.f(z);
        if (f == this.j) {
            return;
        }
        this.j = f;
        zyc zycVar = this.b;
        zycVar.h = f;
        zycVar.c(false);
    }
}
