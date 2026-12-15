package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.os.Trace;
import android.util.Pair;
import android.view.Surface;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;
public final class qo8 implements tqc {
    public bv5 a;
    public is4 b;
    public long c;
    public int d;
    public Executor e;
    public final uo8 f;

    public qo8(uo8 uo8Var, Context context) {
        this.f = uo8Var;
        smc.O(context);
        zu5 zu5Var = bv5.b;
        this.a = li9.e;
        this.e = uo8.q;
    }

    @Override
    public final boolean a() {
        return false;
    }

    @Override
    public final Surface b() {
        o7f.p(false);
        throw null;
    }

    @Override
    public final void c(float f) {
        uo8 uo8Var = this.f;
        uo8Var.i.c(f);
        uo8Var.e.c(f);
    }

    @Override
    public final void d(Surface surface, lwa lwaVar) {
        uo8 uo8Var = this.f;
        Pair pair = uo8Var.l;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((lwa) uo8Var.l.second).equals(lwaVar)) {
            return;
        }
        uo8Var.l = Pair.create(surface, lwaVar);
        int i = lwaVar.a;
    }

    @Override
    public final void e() {
        uo8 uo8Var = this.f;
        if (uo8Var.d) {
            uo8Var.e.e();
        }
    }

    @Override
    public final void f() {
        uo8 uo8Var = this.f;
        if (uo8Var.d) {
            uo8Var.e.f();
        }
    }

    @Override
    public final void g(is4 is4Var, long j, int i, List list) {
        o7f.p(false);
        this.a = bv5.q(list);
        this.b = is4Var;
        hs4 a = is4Var.a();
        no2 no2Var = is4Var.L;
        if (no2Var == null || !no2Var.d()) {
            no2Var = no2.h;
        }
        a.K = no2Var;
        new is4(a);
        throw null;
    }

    @Override
    public final void h(long j) {
        this.c = j;
    }

    @Override
    public final void i() {
        uo8 uo8Var = this.f;
        if (uo8Var.o >= -9223372036854775807L) {
            uo8Var.e.i();
        }
    }

    @Override
    public final void j(int i) {
        this.f.e.j(i);
    }

    @Override
    public final void k() {
        int i = lwa.c.a;
        this.f.l = null;
    }

    @Override
    public final boolean l(long j, tt6 tt6Var) {
        long j2;
        long j3;
        int i;
        o7f.p(false);
        long j4 = j + this.c;
        uo8 uo8Var = this.f;
        ipc ipcVar = uo8Var.i;
        if (ipcVar.a == -9223372036854775807L) {
            j3 = -9223372036854775807L;
        } else {
            j3 = (long) (((j4 - j2) * ipcVar.c) + ipcVar.b);
        }
        if (j3 != -9223372036854775807L) {
            long j5 = uo8Var.h;
            if (j5 != -9223372036854775807L && j3 < j5 && (i = this.d) < 2) {
                this.d = i + 1;
                wt6 wt6Var = tt6Var.c;
                et6 et6Var = tt6Var.a;
                int i2 = tt6Var.b;
                Trace.beginSection("dropVideoBuffer");
                et6Var.k(i2);
                Trace.endSection();
                wt6Var.Y0(0, 1);
                return true;
            }
        }
        int i3 = uo8Var.p;
        if (i3 == -1 || i3 != 0) {
            return false;
        }
        throw null;
    }

    @Override
    public final boolean m(is4 is4Var) {
        boolean z;
        boolean z2;
        uo8 uo8Var = this.f;
        boolean z3 = true;
        if (uo8Var.n == 0) {
            z = true;
        } else {
            z = false;
        }
        o7f.p(z);
        no2 no2Var = is4Var.L;
        if (no2Var == null || !no2Var.d()) {
            no2Var = no2.h;
        }
        int i = no2Var.c;
        if (i == 7) {
            try {
                int i2 = Build.VERSION.SDK_INT;
                if (i2 < 34) {
                    if (i2 >= 33 && eze.b("EGL_EXT_gl_colorspace_bt2020_pq")) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        crb crbVar = uo8Var.f;
                        Looper myLooper = Looper.myLooper();
                        myLooper.getClass();
                        uo8Var.k = crbVar.a(myLooper, null);
                        uo8Var.b.a();
                        throw null;
                    }
                }
            } catch (a45 e) {
                throw new sqc(e, is4Var);
            }
        }
        if (i == 6) {
            if (Build.VERSION.SDK_INT < 33 || !eze.b("EGL_EXT_gl_colorspace_bt2020_pq")) {
                z3 = false;
            }
        } else if (i == 7) {
            z3 = eze.b("EGL_EXT_gl_colorspace_bt2020_hlg");
        }
        if (!z3 && Build.VERSION.SDK_INT >= 29) {
            Locale locale = Locale.US;
            nqd.f("PlaybackVidGraphWrapper", "Color transfer " + i + " is not supported. Falling back to OpenGl tone mapping.");
            no2 no2Var2 = no2.h;
        } else if (i == 2 || i == 10) {
            no2 no2Var3 = no2.h;
        }
        crb crbVar2 = uo8Var.f;
        Looper myLooper2 = Looper.myLooper();
        myLooper2.getClass();
        uo8Var.k = crbVar2.a(myLooper2, null);
        uo8Var.b.a();
        throw null;
    }

    @Override
    public final void n(boolean z) {
        ir irVar;
        uo8 uo8Var = this.f;
        lg3 lg3Var = uo8Var.e;
        if (uo8Var.n == 1) {
            uo8Var.m++;
            lg3Var.n(z);
            while (true) {
                int s = uo8Var.j.s();
                irVar = uo8Var.j;
                if (s <= 1) {
                    break;
                }
                irVar.l();
            }
            if (irVar.s() != 1) {
                uo8Var.o = -9223372036854775807L;
                erb erbVar = uo8Var.k;
                erbVar.getClass();
                erbVar.e(new il8(uo8Var, (byte) 11));
                return;
            }
            ((to8) uo8Var.j.l()).getClass();
            throw null;
        }
    }

    @Override
    public final void o(List list) {
        if (!this.a.equals(list)) {
            this.a = bv5.q(list);
            is4 is4Var = this.b;
            if (is4Var == null) {
                return;
            }
            hs4 a = is4Var.a();
            no2 no2Var = is4Var.L;
            if (no2Var == null || !no2Var.d()) {
                no2Var = no2.h;
            }
            a.K = no2Var;
            new is4(a);
            throw null;
        }
    }

    @Override
    public final void p(long j, long j2) {
        this.f.e.p(j + this.c, j2);
    }

    @Override
    public final void q(boolean z) {
        uo8 uo8Var = this.f;
        if (uo8Var.d) {
            uo8Var.e.q(z);
        }
    }

    @Override
    public final boolean r(boolean z) {
        return this.f.e.a.b(false);
    }

    @Override
    public final void release() {
        uo8 uo8Var = this.f;
        if (uo8Var.n == 2) {
            return;
        }
        erb erbVar = uo8Var.k;
        if (erbVar != null) {
            erbVar.f();
        }
        uo8Var.l = null;
        uo8Var.n = (byte) 2;
    }

    @Override
    public final void s(fpc fpcVar) {
        this.f.e.k = fpcVar;
    }

    @Override
    public final void u(pd3 pd3Var) {
        this.e = mr3.a;
    }

    @Override
    public final boolean v() {
        return false;
    }

    @Override
    public final void w() {
        uo8 uo8Var = this.f;
        if (uo8Var.j.s() == 0) {
            uo8Var.e.w();
            return;
        }
        ir irVar = new ir();
        if (uo8Var.j.s() <= 0) {
            uo8Var.j = irVar;
        } else {
            ((to8) uo8Var.j.l()).getClass();
            throw null;
        }
    }

    @Override
    public final void t() {
    }
}
