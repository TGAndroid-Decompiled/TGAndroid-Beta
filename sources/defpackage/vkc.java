package defpackage;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.SystemClock;
import android.view.Choreographer;
import android.view.Surface;
public final class vkc {
    public final zq6 a;
    public final alc b;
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
    public qmb k = qmb.a;

    public vkc(Context context, zq6 zq6Var, long j) {
        this.a = zq6Var;
        this.c = (int) j;
        this.b = new alc(context);
    }

    public final int a(long r29, long r31, long r33, long r35, boolean r37, boolean r38, long r39, long r41, defpackage.pz0 r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vkc.a(long, long, long, long, boolean, boolean, long, long, pz0):int");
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
        xkc xkcVar;
        this.d = true;
        this.k.getClass();
        this.g = gic.T(SystemClock.elapsedRealtime());
        alc alcVar = this.b;
        alcVar.d = true;
        alcVar.b();
        if (!alcVar.b) {
            DisplayManager displayManager = (DisplayManager) alcVar.a.getSystemService("display");
            xkc xkcVar2 = null;
            if (displayManager != null) {
                try {
                    Choreographer choreographer = Choreographer.getInstance();
                    if (Build.VERSION.SDK_INT >= 33) {
                        xkcVar = new zkc(choreographer, displayManager);
                    } else {
                        xkcVar = new xkc(choreographer, displayManager);
                    }
                    xkcVar2 = xkcVar;
                } catch (RuntimeException e) {
                    amd.g("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e);
                }
            }
            alcVar.c = xkcVar2;
            alcVar.b = true;
        }
        xkc xkcVar3 = alcVar.c;
        if (xkcVar3 != null) {
            xkcVar3.a();
        }
        alcVar.c(false);
    }

    public final void e(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    this.e = Math.min(this.e, 2);
                } else {
                    jnb.c();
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
        alc alcVar = this.b;
        if (alcVar.e != surface) {
            alcVar.a();
            alcVar.e = surface;
            alcVar.c(true);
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
        v2f.f(z);
        if (f == this.j) {
            return;
        }
        this.j = f;
        alc alcVar = this.b;
        alcVar.h = f;
        alcVar.c(false);
    }
}
