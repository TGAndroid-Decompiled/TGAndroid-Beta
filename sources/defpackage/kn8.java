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
public final class kn8 implements ooc {
    public bu5 a;
    public sr4 b;
    public long c;
    public int d;
    public Executor e;
    public final on8 f;

    public kn8(on8 on8Var, Context context) {
        this.f = on8Var;
        nkc.O(context);
        zt5 zt5Var = bu5.b;
        this.a = dh9.e;
        this.e = on8.q;
    }

    @Override
    public final boolean a() {
        return false;
    }

    @Override
    public final Surface b() {
        g5f.p(false);
        throw null;
    }

    @Override
    public final void c(Surface surface, xua xuaVar) {
        on8 on8Var = this.f;
        Pair pair = on8Var.l;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((xua) on8Var.l.second).equals(xuaVar)) {
            return;
        }
        on8Var.l = Pair.create(surface, xuaVar);
        int i = xuaVar.a;
    }

    @Override
    public final void d(float f) {
        on8 on8Var = this.f;
        on8Var.i.c(f);
        on8Var.e.d(f);
    }

    @Override
    public final void e() {
        on8 on8Var = this.f;
        if (on8Var.d) {
            on8Var.e.e();
        }
    }

    @Override
    public final void f() {
        on8 on8Var = this.f;
        if (on8Var.d) {
            on8Var.e.f();
        }
    }

    @Override
    public final void g(sr4 sr4Var, long j, int i, List list) {
        g5f.p(false);
        this.a = bu5.q(list);
        this.b = sr4Var;
        rr4 a = sr4Var.a();
        bo2 bo2Var = sr4Var.L;
        if (bo2Var == null || !bo2Var.d()) {
            bo2Var = bo2.h;
        }
        a.K = bo2Var;
        new sr4(a);
        throw null;
    }

    @Override
    public final void h(long j) {
        this.c = j;
    }

    @Override
    public final void i() {
        on8 on8Var = this.f;
        if (on8Var.o >= -9223372036854775807L) {
            on8Var.e.i();
        }
    }

    @Override
    public final void j(int i) {
        this.f.e.j(i);
    }

    @Override
    public final void k() {
        int i = xua.c.a;
        this.f.l = null;
    }

    @Override
    public final boolean l(long j, ts6 ts6Var) {
        long j2;
        long j3;
        int i;
        g5f.p(false);
        long j4 = j + this.c;
        on8 on8Var = this.f;
        dnc dncVar = on8Var.i;
        if (dncVar.a == -9223372036854775807L) {
            j3 = -9223372036854775807L;
        } else {
            j3 = (long) (((j4 - j2) * dncVar.c) + dncVar.b);
        }
        if (j3 != -9223372036854775807L) {
            long j5 = on8Var.h;
            if (j5 != -9223372036854775807L && j3 < j5 && (i = this.d) < 2) {
                this.d = i + 1;
                ws6 ws6Var = ts6Var.c;
                es6 es6Var = ts6Var.a;
                int i2 = ts6Var.b;
                Trace.beginSection("dropVideoBuffer");
                es6Var.d(i2);
                Trace.endSection();
                ws6Var.Y0(0, 1);
                return true;
            }
        }
        int i3 = on8Var.p;
        if (i3 == -1 || i3 != 0) {
            return false;
        }
        throw null;
    }

    @Override
    public final boolean m(sr4 sr4Var) {
        boolean z;
        boolean z2;
        on8 on8Var = this.f;
        boolean z3 = true;
        if (on8Var.n == 0) {
            z = true;
        } else {
            z = false;
        }
        g5f.p(z);
        bo2 bo2Var = sr4Var.L;
        if (bo2Var == null || !bo2Var.d()) {
            bo2Var = bo2.h;
        }
        int i = bo2Var.c;
        if (i == 7) {
            try {
                int i2 = Build.VERSION.SDK_INT;
                if (i2 < 34) {
                    if (i2 >= 33 && uwe.b("EGL_EXT_gl_colorspace_bt2020_pq")) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        epb epbVar = on8Var.f;
                        Looper myLooper = Looper.myLooper();
                        myLooper.getClass();
                        on8Var.k = epbVar.a(myLooper, null);
                        on8Var.b.a();
                        throw null;
                    }
                }
            } catch (j35 e) {
                throw new noc(e, sr4Var);
            }
        }
        if (i == 6) {
            if (Build.VERSION.SDK_INT < 33 || !uwe.b("EGL_EXT_gl_colorspace_bt2020_pq")) {
                z3 = false;
            }
        } else if (i == 7) {
            z3 = uwe.b("EGL_EXT_gl_colorspace_bt2020_hlg");
        }
        if (!z3 && Build.VERSION.SDK_INT >= 29) {
            Locale locale = Locale.US;
            hod.f("PlaybackVidGraphWrapper", "Color transfer " + i + " is not supported. Falling back to OpenGl tone mapping.");
            bo2 bo2Var2 = bo2.h;
        } else if (i == 2 || i == 10) {
            bo2 bo2Var3 = bo2.h;
        }
        epb epbVar2 = on8Var.f;
        Looper myLooper2 = Looper.myLooper();
        myLooper2.getClass();
        on8Var.k = epbVar2.a(myLooper2, null);
        on8Var.b.a();
        throw null;
    }

    @Override
    public final void n(boolean z) {
        hr hrVar;
        on8 on8Var = this.f;
        yf3 yf3Var = on8Var.e;
        if (on8Var.n == 1) {
            on8Var.m++;
            yf3Var.n(z);
            while (true) {
                int s = on8Var.j.s();
                hrVar = on8Var.j;
                if (s <= 1) {
                    break;
                }
                hrVar.l();
            }
            if (hrVar.s() != 1) {
                on8Var.o = -9223372036854775807L;
                gpb gpbVar = on8Var.k;
                gpbVar.getClass();
                gpbVar.e(new ok8(on8Var, (byte) 8));
                return;
            }
            ((nn8) on8Var.j.l()).getClass();
            throw null;
        }
    }

    @Override
    public final void o(List list) {
        if (!this.a.equals(list)) {
            this.a = bu5.q(list);
            sr4 sr4Var = this.b;
            if (sr4Var == null) {
                return;
            }
            rr4 a = sr4Var.a();
            bo2 bo2Var = sr4Var.L;
            if (bo2Var == null || !bo2Var.d()) {
                bo2Var = bo2.h;
            }
            a.K = bo2Var;
            new sr4(a);
            throw null;
        }
    }

    @Override
    public final void p(long j, long j2) {
        this.f.e.p(j + this.c, j2);
    }

    @Override
    public final void q(w64 w64Var) {
        this.e = vq3.a;
    }

    @Override
    public final void r(boolean z) {
        on8 on8Var = this.f;
        if (on8Var.d) {
            on8Var.e.r(z);
        }
    }

    @Override
    public final void release() {
        on8 on8Var = this.f;
        if (on8Var.n == 2) {
            return;
        }
        gpb gpbVar = on8Var.k;
        if (gpbVar != null) {
            gpbVar.f();
        }
        on8Var.l = null;
        on8Var.n = (byte) 2;
    }

    @Override
    public final boolean s(boolean z) {
        return this.f.e.a.b(false);
    }

    @Override
    public final void t(anc ancVar) {
        this.f.e.k = ancVar;
    }

    @Override
    public final boolean v() {
        return false;
    }

    @Override
    public final void w() {
        on8 on8Var = this.f;
        if (on8Var.j.s() == 0) {
            on8Var.e.w();
            return;
        }
        hr hrVar = new hr();
        if (on8Var.j.s() <= 0) {
            on8Var.j = hrVar;
        } else {
            ((nn8) on8Var.j.l()).getClass();
            throw null;
        }
    }

    @Override
    public final void u() {
    }
}
