package defpackage;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.SystemClock;
import android.view.Choreographer;
import android.view.Surface;
public final class dpc {
    public final tt6 a;
    public final ipc b;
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
    public wqb k = wqb.a;

    public dpc(Context context, tt6 tt6Var, long j) {
        this.a = tt6Var;
        this.c = (int) j;
        this.b = new ipc(context);
    }

    public final int a(long r29, long r31, long r33, long r35, boolean r37, boolean r38, long r39, long r41, defpackage.a01 r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dpc.a(long, long, long, long, boolean, boolean, long, long, a01):int");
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
        fpc fpcVar;
        this.d = true;
        this.k.getClass();
        this.g = nmc.T(SystemClock.elapsedRealtime());
        ipc ipcVar = this.b;
        ipcVar.d = true;
        ipcVar.b();
        if (!ipcVar.b) {
            DisplayManager displayManager = (DisplayManager) ipcVar.a.getSystemService("display");
            fpc fpcVar2 = null;
            if (displayManager != null) {
                try {
                    Choreographer choreographer = Choreographer.getInstance();
                    if (Build.VERSION.SDK_INT >= 33) {
                        fpcVar = new hpc(choreographer, displayManager);
                    } else {
                        fpcVar = new fpc(choreographer, displayManager);
                    }
                    fpcVar2 = fpcVar;
                } catch (RuntimeException e) {
                    jqd.g("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e);
                }
            }
            ipcVar.c = fpcVar2;
            ipcVar.b = true;
        }
        fpc fpcVar3 = ipcVar.c;
        if (fpcVar3 != null) {
            fpcVar3.a();
        }
        ipcVar.c(false);
    }

    public final void e(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    this.e = Math.min(this.e, 2);
                } else {
                    prb.a();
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
        ipc ipcVar = this.b;
        if (ipcVar.e != surface) {
            ipcVar.a();
            ipcVar.e = surface;
            ipcVar.c(true);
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
        k7f.f(z);
        if (f == this.j) {
            return;
        }
        this.j = f;
        ipc ipcVar = this.b;
        ipcVar.h = f;
        ipcVar.c(false);
    }
}
