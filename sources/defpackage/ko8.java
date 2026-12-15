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
public final class ko8 implements hqc {
    public wu5 a;
    public fs4 b;
    public long c;
    public int d;
    public Executor e;
    public final oo8 f;

    public ko8(oo8 oo8Var, Context context) {
        this.f = oo8Var;
        gmc.O(context);
        uu5 uu5Var = wu5.b;
        this.a = fi9.e;
        this.e = oo8.q;
    }

    @Override
    public final boolean a() {
        return false;
    }

    @Override
    public final Surface b() {
        a7f.p(false);
        throw null;
    }

    @Override
    public final void c(float f) {
        oo8 oo8Var = this.f;
        oo8Var.i.c(f);
        oo8Var.e.c(f);
    }

    @Override
    public final void d(Surface surface, fwa fwaVar) {
        oo8 oo8Var = this.f;
        Pair pair = oo8Var.l;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((fwa) oo8Var.l.second).equals(fwaVar)) {
            return;
        }
        oo8Var.l = Pair.create(surface, fwaVar);
        int i = fwaVar.a;
    }

    @Override
    public final void e() {
        oo8 oo8Var = this.f;
        if (oo8Var.d) {
            oo8Var.e.e();
        }
    }

    @Override
    public final void f() {
        oo8 oo8Var = this.f;
        if (oo8Var.d) {
            oo8Var.e.f();
        }
    }

    @Override
    public final void g(fs4 fs4Var, long j, int i, List list) {
        a7f.p(false);
        this.a = wu5.q(list);
        this.b = fs4Var;
        es4 a = fs4Var.a();
        no2 no2Var = fs4Var.L;
        if (no2Var == null || !no2Var.d()) {
            no2Var = no2.h;
        }
        a.K = no2Var;
        new fs4(a);
        throw null;
    }

    @Override
    public final void h(long j) {
        this.c = j;
    }

    @Override
    public final void i() {
        oo8 oo8Var = this.f;
        if (oo8Var.o >= -9223372036854775807L) {
            oo8Var.e.i();
        }
    }

    @Override
    public final void j(int i) {
        this.f.e.j(i);
    }

    @Override
    public final void k() {
        int i = fwa.c.a;
        this.f.l = null;
    }

    @Override
    public final boolean l(long j, ot6 ot6Var) {
        long j2;
        long j3;
        int i;
        a7f.p(false);
        long j4 = j + this.c;
        oo8 oo8Var = this.f;
        xoc xocVar = oo8Var.i;
        if (xocVar.a == -9223372036854775807L) {
            j3 = -9223372036854775807L;
        } else {
            j3 = (long) (((j4 - j2) * xocVar.c) + xocVar.b);
        }
        if (j3 != -9223372036854775807L) {
            long j5 = oo8Var.h;
            if (j5 != -9223372036854775807L && j3 < j5 && (i = this.d) < 2) {
                this.d = i + 1;
                rt6 rt6Var = ot6Var.c;
                zs6 zs6Var = ot6Var.a;
                int i2 = ot6Var.b;
                Trace.beginSection("dropVideoBuffer");
                zs6Var.k(i2);
                Trace.endSection();
                rt6Var.Y0(0, 1);
                return true;
            }
        }
        int i3 = oo8Var.p;
        if (i3 == -1 || i3 != 0) {
            return false;
        }
        throw null;
    }

    @Override
    public final boolean m(fs4 fs4Var) {
        boolean z;
        boolean z2;
        oo8 oo8Var = this.f;
        boolean z3 = true;
        if (oo8Var.n == 0) {
            z = true;
        } else {
            z = false;
        }
        a7f.p(z);
        no2 no2Var = fs4Var.L;
        if (no2Var == null || !no2Var.d()) {
            no2Var = no2.h;
        }
        int i = no2Var.c;
        if (i == 7) {
            try {
                int i2 = Build.VERSION.SDK_INT;
                if (i2 < 34) {
                    if (i2 >= 33 && qye.b("EGL_EXT_gl_colorspace_bt2020_pq")) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        pqb pqbVar = oo8Var.f;
                        Looper myLooper = Looper.myLooper();
                        myLooper.getClass();
                        oo8Var.k = pqbVar.a(myLooper, null);
                        oo8Var.b.a();
                        throw null;
                    }
                }
            } catch (v35 e) {
                throw new gqc(e, fs4Var);
            }
        }
        if (i == 6) {
            if (Build.VERSION.SDK_INT < 33 || !qye.b("EGL_EXT_gl_colorspace_bt2020_pq")) {
                z3 = false;
            }
        } else if (i == 7) {
            z3 = qye.b("EGL_EXT_gl_colorspace_bt2020_hlg");
        }
        if (!z3 && Build.VERSION.SDK_INT >= 29) {
            Locale locale = Locale.US;
            zpd.f("PlaybackVidGraphWrapper", "Color transfer " + i + " is not supported. Falling back to OpenGl tone mapping.");
            no2 no2Var2 = no2.h;
        } else if (i == 2 || i == 10) {
            no2 no2Var3 = no2.h;
        }
        pqb pqbVar2 = oo8Var.f;
        Looper myLooper2 = Looper.myLooper();
        myLooper2.getClass();
        oo8Var.k = pqbVar2.a(myLooper2, null);
        oo8Var.b.a();
        throw null;
    }

    @Override
    public final void n(boolean z) {
        ir irVar;
        oo8 oo8Var = this.f;
        lg3 lg3Var = oo8Var.e;
        if (oo8Var.n == 1) {
            oo8Var.m++;
            lg3Var.n(z);
            while (true) {
                int s = oo8Var.j.s();
                irVar = oo8Var.j;
                if (s <= 1) {
                    break;
                }
                irVar.l();
            }
            if (irVar.s() != 1) {
                oo8Var.o = -9223372036854775807L;
                rqb rqbVar = oo8Var.k;
                rqbVar.getClass();
                rqbVar.e(new dl8(oo8Var, (byte) 10));
                return;
            }
            ((no8) oo8Var.j.l()).getClass();
            throw null;
        }
    }

    @Override
    public final void o(List list) {
        if (!this.a.equals(list)) {
            this.a = wu5.q(list);
            fs4 fs4Var = this.b;
            if (fs4Var == null) {
                return;
            }
            es4 a = fs4Var.a();
            no2 no2Var = fs4Var.L;
            if (no2Var == null || !no2Var.d()) {
                no2Var = no2.h;
            }
            a.K = no2Var;
            new fs4(a);
            throw null;
        }
    }

    @Override
    public final void p(long j, long j2) {
        this.f.e.p(j + this.c, j2);
    }

    @Override
    public final void q(boolean z) {
        oo8 oo8Var = this.f;
        if (oo8Var.d) {
            oo8Var.e.q(z);
        }
    }

    @Override
    public final boolean r(boolean z) {
        return this.f.e.a.b(false);
    }

    @Override
    public final void release() {
        oo8 oo8Var = this.f;
        if (oo8Var.n == 2) {
            return;
        }
        rqb rqbVar = oo8Var.k;
        if (rqbVar != null) {
            rqbVar.f();
        }
        oo8Var.l = null;
        oo8Var.n = (byte) 2;
    }

    @Override
    public final void s(uoc uocVar) {
        this.f.e.k = uocVar;
    }

    @Override
    public final void u(pd3 pd3Var) {
        this.e = jr3.a;
    }

    @Override
    public final boolean v() {
        return false;
    }

    @Override
    public final void w() {
        oo8 oo8Var = this.f;
        if (oo8Var.j.s() == 0) {
            oo8Var.e.w();
            return;
        }
        ir irVar = new ir();
        if (oo8Var.j.s() <= 0) {
            oo8Var.j = irVar;
        } else {
            ((no8) oo8Var.j.l()).getClass();
            throw null;
        }
    }

    @Override
    public final void t() {
    }
}
