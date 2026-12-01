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
public final class fk8 implements glc {
    public or5 a;
    public jq4 b;
    public long c;
    public int d;
    public Executor e;
    public final jk8 f;

    public fk8(jk8 jk8Var, Context context) {
        this.f = jk8Var;
        ghc.O(context);
        mr5 mr5Var = or5.b;
        this.a = zd9.e;
        this.e = jk8.q;
    }

    @Override
    public final boolean a() {
        return false;
    }

    @Override
    public final void b(sq3 sq3Var) {
        this.e = sp3.a;
    }

    @Override
    public final Surface c() {
        u1f.p(false);
        throw null;
    }

    @Override
    public final void d(Surface surface, nra nraVar) {
        jk8 jk8Var = this.f;
        Pair pair = jk8Var.l;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((nra) jk8Var.l.second).equals(nraVar)) {
            return;
        }
        jk8Var.l = Pair.create(surface, nraVar);
        int i = nraVar.a;
    }

    @Override
    public final void e(float f) {
        jk8 jk8Var = this.f;
        jk8Var.i.c(f);
        jk8Var.e.e(f);
    }

    @Override
    public final void f() {
        jk8 jk8Var = this.f;
        if (jk8Var.d) {
            jk8Var.e.f();
        }
    }

    @Override
    public final void g() {
        jk8 jk8Var = this.f;
        if (jk8Var.d) {
            jk8Var.e.g();
        }
    }

    @Override
    public final void h(jq4 jq4Var, long j, int i, List list) {
        u1f.p(false);
        this.a = or5.q(list);
        this.b = jq4Var;
        iq4 a = jq4Var.a();
        en2 en2Var = jq4Var.L;
        if (en2Var == null || !en2Var.d()) {
            en2Var = en2.h;
        }
        a.K = en2Var;
        new jq4(a);
        throw null;
    }

    @Override
    public final void i(long j) {
        this.c = j;
    }

    @Override
    public final void j() {
        jk8 jk8Var = this.f;
        if (jk8Var.o >= -9223372036854775807L) {
            jk8Var.e.j();
        }
    }

    @Override
    public final void k(int i) {
        this.f.e.k(i);
    }

    @Override
    public final void l() {
        int i = nra.c.a;
        this.f.l = null;
    }

    @Override
    public final boolean m(long j, dq6 dq6Var) {
        long j2;
        long j3;
        int i;
        u1f.p(false);
        long j4 = j + this.c;
        jk8 jk8Var = this.f;
        wjc wjcVar = jk8Var.i;
        if (wjcVar.a == -9223372036854775807L) {
            j3 = -9223372036854775807L;
        } else {
            j3 = (long) (((j4 - j2) * wjcVar.c) + wjcVar.b);
        }
        if (j3 != -9223372036854775807L) {
            long j5 = jk8Var.h;
            if (j5 != -9223372036854775807L && j3 < j5 && (i = this.d) < 2) {
                this.d = i + 1;
                gq6 gq6Var = dq6Var.c;
                op6 op6Var = dq6Var.a;
                int i2 = dq6Var.b;
                Trace.beginSection("dropVideoBuffer");
                op6Var.c(i2);
                Trace.endSection();
                gq6Var.Y0(0, 1);
                return true;
            }
        }
        int i3 = jk8Var.p;
        if (i3 == -1 || i3 != 0) {
            return false;
        }
        throw null;
    }

    @Override
    public final boolean n(jq4 jq4Var) {
        boolean z;
        boolean z2;
        jk8 jk8Var = this.f;
        boolean z3 = true;
        if (jk8Var.n == 0) {
            z = true;
        } else {
            z = false;
        }
        u1f.p(z);
        en2 en2Var = jq4Var.L;
        if (en2Var == null || !en2Var.d()) {
            en2Var = en2.h;
        }
        int i = en2Var.c;
        if (i == 7) {
            try {
                int i2 = Build.VERSION.SDK_INT;
                if (i2 < 34) {
                    if (i2 >= 33 && hte.b("EGL_EXT_gl_colorspace_bt2020_pq")) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        ulb ulbVar = jk8Var.f;
                        Looper myLooper = Looper.myLooper();
                        myLooper.getClass();
                        jk8Var.k = ulbVar.a(myLooper, null);
                        jk8Var.b.a();
                        throw null;
                    }
                }
            } catch (u05 e) {
                throw new flc(e, jq4Var);
            }
        }
        if (i == 6) {
            if (Build.VERSION.SDK_INT < 33 || !hte.b("EGL_EXT_gl_colorspace_bt2020_pq")) {
                z3 = false;
            }
        } else if (i == 7) {
            z3 = hte.b("EGL_EXT_gl_colorspace_bt2020_hlg");
        }
        if (!z3 && Build.VERSION.SDK_INT >= 29) {
            Locale locale = Locale.US;
            xkd.f("PlaybackVidGraphWrapper", "Color transfer " + i + " is not supported. Falling back to OpenGl tone mapping.");
            en2 en2Var2 = en2.h;
        } else if (i == 2 || i == 10) {
            en2 en2Var3 = en2.h;
        }
        ulb ulbVar2 = jk8Var.f;
        Looper myLooper2 = Looper.myLooper();
        myLooper2.getClass();
        jk8Var.k = ulbVar2.a(myLooper2, null);
        jk8Var.b.a();
        throw null;
    }

    @Override
    public final void o(boolean z) {
        hq hqVar;
        jk8 jk8Var = this.f;
        we3 we3Var = jk8Var.e;
        if (jk8Var.n == 1) {
            jk8Var.m++;
            we3Var.o(z);
            while (true) {
                int s = jk8Var.j.s();
                hqVar = jk8Var.j;
                if (s <= 1) {
                    break;
                }
                hqVar.l();
            }
            if (hqVar.s() != 1) {
                jk8Var.o = -9223372036854775807L;
                wlb wlbVar = jk8Var.k;
                wlbVar.getClass();
                wlbVar.e(new xi8(jk8Var, (byte) 1));
                return;
            }
            ((ik8) jk8Var.j.l()).getClass();
            throw null;
        }
    }

    @Override
    public final void p(List list) {
        if (!this.a.equals(list)) {
            this.a = or5.q(list);
            jq4 jq4Var = this.b;
            if (jq4Var == null) {
                return;
            }
            iq4 a = jq4Var.a();
            en2 en2Var = jq4Var.L;
            if (en2Var == null || !en2Var.d()) {
                en2Var = en2.h;
            }
            a.K = en2Var;
            new jq4(a);
            throw null;
        }
    }

    @Override
    public final void q(long j, long j2) {
        this.f.e.q(j + this.c, j2);
    }

    @Override
    public final void r(boolean z) {
        jk8 jk8Var = this.f;
        if (jk8Var.d) {
            jk8Var.e.r(z);
        }
    }

    @Override
    public final void release() {
        jk8 jk8Var = this.f;
        if (jk8Var.n == 2) {
            return;
        }
        wlb wlbVar = jk8Var.k;
        if (wlbVar != null) {
            wlbVar.f();
        }
        jk8Var.l = null;
        jk8Var.n = (byte) 2;
    }

    @Override
    public final boolean s(boolean z) {
        return this.f.e.a.b(false);
    }

    @Override
    public final void t(tjc tjcVar) {
        this.f.e.k = tjcVar;
    }

    @Override
    public final boolean v() {
        return false;
    }

    @Override
    public final void w() {
        jk8 jk8Var = this.f;
        if (jk8Var.j.s() == 0) {
            jk8Var.e.w();
            return;
        }
        hq hqVar = new hq();
        if (jk8Var.j.s() <= 0) {
            jk8Var.j = hqVar;
        } else {
            ((ik8) jk8Var.j.l()).getClass();
            throw null;
        }
    }

    @Override
    public final void u() {
    }
}
