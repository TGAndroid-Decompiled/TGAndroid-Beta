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
public final class oo8 implements rqc {
    public zu5 a;
    public is4 b;
    public long c;
    public int d;
    public Executor e;
    public final so8 f;

    public oo8(so8 so8Var, Context context) {
        this.f = so8Var;
        pmc.O(context);
        xu5 xu5Var = zu5.b;
        this.a = ji9.e;
        this.e = so8.q;
    }

    @Override
    public final boolean a() {
        return false;
    }

    @Override
    public final Surface b() {
        m7f.p(false);
        throw null;
    }

    @Override
    public final void c(float f) {
        so8 so8Var = this.f;
        so8Var.i.c(f);
        so8Var.e.c(f);
    }

    @Override
    public final void d(Surface surface, jwa jwaVar) {
        so8 so8Var = this.f;
        Pair pair = so8Var.l;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((jwa) so8Var.l.second).equals(jwaVar)) {
            return;
        }
        so8Var.l = Pair.create(surface, jwaVar);
        int i = jwaVar.a;
    }

    @Override
    public final void e() {
        so8 so8Var = this.f;
        if (so8Var.d) {
            so8Var.e.e();
        }
    }

    @Override
    public final void f() {
        so8 so8Var = this.f;
        if (so8Var.d) {
            so8Var.e.f();
        }
    }

    @Override
    public final void g(is4 is4Var, long j, int i, List list) {
        m7f.p(false);
        this.a = zu5.q(list);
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
        so8 so8Var = this.f;
        if (so8Var.o >= -9223372036854775807L) {
            so8Var.e.i();
        }
    }

    @Override
    public final void j(int i) {
        this.f.e.j(i);
    }

    @Override
    public final void k() {
        int i = jwa.c.a;
        this.f.l = null;
    }

    @Override
    public final boolean l(long j, rt6 rt6Var) {
        long j2;
        long j3;
        int i;
        m7f.p(false);
        long j4 = j + this.c;
        so8 so8Var = this.f;
        gpc gpcVar = so8Var.i;
        if (gpcVar.a == -9223372036854775807L) {
            j3 = -9223372036854775807L;
        } else {
            j3 = (long) (((j4 - j2) * gpcVar.c) + gpcVar.b);
        }
        if (j3 != -9223372036854775807L) {
            long j5 = so8Var.h;
            if (j5 != -9223372036854775807L && j3 < j5 && (i = this.d) < 2) {
                this.d = i + 1;
                ut6 ut6Var = rt6Var.c;
                ct6 ct6Var = rt6Var.a;
                int i2 = rt6Var.b;
                Trace.beginSection("dropVideoBuffer");
                ct6Var.k(i2);
                Trace.endSection();
                ut6Var.Y0(0, 1);
                return true;
            }
        }
        int i3 = so8Var.p;
        if (i3 == -1 || i3 != 0) {
            return false;
        }
        throw null;
    }

    @Override
    public final boolean m(is4 is4Var) {
        boolean z;
        boolean z2;
        so8 so8Var = this.f;
        boolean z3 = true;
        if (so8Var.n == 0) {
            z = true;
        } else {
            z = false;
        }
        m7f.p(z);
        no2 no2Var = is4Var.L;
        if (no2Var == null || !no2Var.d()) {
            no2Var = no2.h;
        }
        int i = no2Var.c;
        if (i == 7) {
            try {
                int i2 = Build.VERSION.SDK_INT;
                if (i2 < 34) {
                    if (i2 >= 33 && cze.b("EGL_EXT_gl_colorspace_bt2020_pq")) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        arb arbVar = so8Var.f;
                        Looper myLooper = Looper.myLooper();
                        myLooper.getClass();
                        so8Var.k = arbVar.a(myLooper, null);
                        so8Var.b.a();
                        throw null;
                    }
                }
            } catch (y35 e) {
                throw new qqc(e, is4Var);
            }
        }
        if (i == 6) {
            if (Build.VERSION.SDK_INT < 33 || !cze.b("EGL_EXT_gl_colorspace_bt2020_pq")) {
                z3 = false;
            }
        } else if (i == 7) {
            z3 = cze.b("EGL_EXT_gl_colorspace_bt2020_hlg");
        }
        if (!z3 && Build.VERSION.SDK_INT >= 29) {
            Locale locale = Locale.US;
            lqd.f("PlaybackVidGraphWrapper", "Color transfer " + i + " is not supported. Falling back to OpenGl tone mapping.");
            no2 no2Var2 = no2.h;
        } else if (i == 2 || i == 10) {
            no2 no2Var3 = no2.h;
        }
        arb arbVar2 = so8Var.f;
        Looper myLooper2 = Looper.myLooper();
        myLooper2.getClass();
        so8Var.k = arbVar2.a(myLooper2, null);
        so8Var.b.a();
        throw null;
    }

    @Override
    public final void n(boolean z) {
        ir irVar;
        so8 so8Var = this.f;
        lg3 lg3Var = so8Var.e;
        if (so8Var.n == 1) {
            so8Var.m++;
            lg3Var.n(z);
            while (true) {
                int s = so8Var.j.s();
                irVar = so8Var.j;
                if (s <= 1) {
                    break;
                }
                irVar.l();
            }
            if (irVar.s() != 1) {
                so8Var.o = -9223372036854775807L;
                crb crbVar = so8Var.k;
                crbVar.getClass();
                crbVar.e(new hl8(so8Var, (byte) 10));
                return;
            }
            ((ro8) so8Var.j.l()).getClass();
            throw null;
        }
    }

    @Override
    public final void o(List list) {
        if (!this.a.equals(list)) {
            this.a = zu5.q(list);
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
        so8 so8Var = this.f;
        if (so8Var.d) {
            so8Var.e.q(z);
        }
    }

    @Override
    public final boolean r(boolean z) {
        return this.f.e.a.b(false);
    }

    @Override
    public final void release() {
        so8 so8Var = this.f;
        if (so8Var.n == 2) {
            return;
        }
        crb crbVar = so8Var.k;
        if (crbVar != null) {
            crbVar.f();
        }
        so8Var.l = null;
        so8Var.n = (byte) 2;
    }

    @Override
    public final void s(dpc dpcVar) {
        this.f.e.k = dpcVar;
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
        so8 so8Var = this.f;
        if (so8Var.j.s() == 0) {
            so8Var.e.w();
            return;
        }
        ir irVar = new ir();
        if (so8Var.j.s() <= 0) {
            so8Var.j = irVar;
        } else {
            ((ro8) so8Var.j.l()).getClass();
            throw null;
        }
    }

    @Override
    public final void t() {
    }
}
