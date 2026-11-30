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
public final class dj8 implements ekc {
    public sq5 a;
    public np4 b;
    public long c;
    public int d;
    public Executor e;
    public final hj8 f;

    public dj8(hj8 hj8Var, Context context) {
        this.f = hj8Var;
        egc.O(context);
        qq5 qq5Var = sq5.b;
        this.a = yc9.e;
        this.e = hj8.q;
    }

    @Override
    public final boolean a() {
        return false;
    }

    @Override
    public final Surface b() {
        u0f.p(false);
        throw null;
    }

    @Override
    public final void c(Surface surface, kqa kqaVar) {
        hj8 hj8Var = this.f;
        Pair pair = hj8Var.l;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((kqa) hj8Var.l.second).equals(kqaVar)) {
            return;
        }
        hj8Var.l = Pair.create(surface, kqaVar);
        int i = kqaVar.a;
    }

    @Override
    public final void d(float f) {
        hj8 hj8Var = this.f;
        hj8Var.i.c(f);
        hj8Var.e.d(f);
    }

    @Override
    public final void e() {
        hj8 hj8Var = this.f;
        if (hj8Var.d) {
            hj8Var.e.e();
        }
    }

    @Override
    public final void f() {
        hj8 hj8Var = this.f;
        if (hj8Var.d) {
            hj8Var.e.f();
        }
    }

    @Override
    public final void g(zh4 zh4Var) {
        this.e = zo3.a;
    }

    @Override
    public final void h(np4 np4Var, long j, int i, List list) {
        u0f.p(false);
        this.a = sq5.q(list);
        this.b = np4Var;
        mp4 a = np4Var.a();
        lm2 lm2Var = np4Var.L;
        if (lm2Var == null || !lm2Var.d()) {
            lm2Var = lm2.h;
        }
        a.K = lm2Var;
        new np4(a);
        throw null;
    }

    @Override
    public final void i(long j) {
        this.c = j;
    }

    @Override
    public final void j() {
        hj8 hj8Var = this.f;
        if (hj8Var.o >= -9223372036854775807L) {
            hj8Var.e.j();
        }
    }

    @Override
    public final void k(int i) {
        this.f.e.k(i);
    }

    @Override
    public final void l() {
        int i = kqa.c.a;
        this.f.l = null;
    }

    @Override
    public final boolean m(long j, gp6 gp6Var) {
        long j2;
        long j3;
        int i;
        u0f.p(false);
        long j4 = j + this.c;
        hj8 hj8Var = this.f;
        uic uicVar = hj8Var.i;
        if (uicVar.a == -9223372036854775807L) {
            j3 = -9223372036854775807L;
        } else {
            j3 = (long) (((j4 - j2) * uicVar.c) + uicVar.b);
        }
        if (j3 != -9223372036854775807L) {
            long j5 = hj8Var.h;
            if (j5 != -9223372036854775807L && j3 < j5 && (i = this.d) < 2) {
                this.d = i + 1;
                jp6 jp6Var = gp6Var.c;
                qo6 qo6Var = gp6Var.a;
                int i2 = gp6Var.b;
                Trace.beginSection("dropVideoBuffer");
                qo6Var.c(i2);
                Trace.endSection();
                jp6Var.Y0(0, 1);
                return true;
            }
        }
        int i3 = hj8Var.p;
        if (i3 == -1 || i3 != 0) {
            return false;
        }
        throw null;
    }

    @Override
    public final boolean n(np4 np4Var) {
        boolean z;
        boolean z2;
        hj8 hj8Var = this.f;
        boolean z3 = true;
        if (hj8Var.n == 0) {
            z = true;
        } else {
            z = false;
        }
        u0f.p(z);
        lm2 lm2Var = np4Var.L;
        if (lm2Var == null || !lm2Var.d()) {
            lm2Var = lm2.h;
        }
        int i = lm2Var.c;
        if (i == 7) {
            try {
                int i2 = Build.VERSION.SDK_INT;
                if (i2 < 34) {
                    if (i2 >= 33 && hse.b("EGL_EXT_gl_colorspace_bt2020_pq")) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        skb skbVar = hj8Var.f;
                        Looper myLooper = Looper.myLooper();
                        myLooper.getClass();
                        hj8Var.k = skbVar.a(myLooper, null);
                        hj8Var.b.a();
                        throw null;
                    }
                }
            } catch (yz4 e) {
                throw new dkc(e, np4Var);
            }
        }
        if (i == 6) {
            if (Build.VERSION.SDK_INT < 33 || !hse.b("EGL_EXT_gl_colorspace_bt2020_pq")) {
                z3 = false;
            }
        } else if (i == 7) {
            z3 = hse.b("EGL_EXT_gl_colorspace_bt2020_hlg");
        }
        if (!z3 && Build.VERSION.SDK_INT >= 29) {
            Locale locale = Locale.US;
            xjd.f("PlaybackVidGraphWrapper", "Color transfer " + i + " is not supported. Falling back to OpenGl tone mapping.");
            lm2 lm2Var2 = lm2.h;
        } else if (i == 2 || i == 10) {
            lm2 lm2Var3 = lm2.h;
        }
        skb skbVar2 = hj8Var.f;
        Looper myLooper2 = Looper.myLooper();
        myLooper2.getClass();
        hj8Var.k = skbVar2.a(myLooper2, null);
        hj8Var.b.a();
        throw null;
    }

    @Override
    public final void o(boolean z) {
        iq iqVar;
        hj8 hj8Var = this.f;
        be3 be3Var = hj8Var.e;
        if (hj8Var.n == 1) {
            hj8Var.m++;
            be3Var.o(z);
            while (true) {
                int p = hj8Var.j.p();
                iqVar = hj8Var.j;
                if (p <= 1) {
                    break;
                }
                iqVar.i();
            }
            if (iqVar.p() != 1) {
                hj8Var.o = -9223372036854775807L;
                ukb ukbVar = hj8Var.k;
                ukbVar.getClass();
                ukbVar.e(new a68(hj8Var, (byte) 28));
                return;
            }
            ((gj8) hj8Var.j.i()).getClass();
            throw null;
        }
    }

    @Override
    public final void p(List list) {
        if (!this.a.equals(list)) {
            this.a = sq5.q(list);
            np4 np4Var = this.b;
            if (np4Var == null) {
                return;
            }
            mp4 a = np4Var.a();
            lm2 lm2Var = np4Var.L;
            if (lm2Var == null || !lm2Var.d()) {
                lm2Var = lm2.h;
            }
            a.K = lm2Var;
            new np4(a);
            throw null;
        }
    }

    @Override
    public final void q(long j, long j2) {
        this.f.e.q(j + this.c, j2);
    }

    @Override
    public final void r(boolean z) {
        hj8 hj8Var = this.f;
        if (hj8Var.d) {
            hj8Var.e.r(z);
        }
    }

    @Override
    public final void release() {
        hj8 hj8Var = this.f;
        if (hj8Var.n == 2) {
            return;
        }
        ukb ukbVar = hj8Var.k;
        if (ukbVar != null) {
            ukbVar.f();
        }
        hj8Var.l = null;
        hj8Var.n = (byte) 2;
    }

    @Override
    public final boolean s(boolean z) {
        return this.f.e.a.b(false);
    }

    @Override
    public final void t(ric ricVar) {
        this.f.e.k = ricVar;
    }

    @Override
    public final boolean v() {
        return false;
    }

    @Override
    public final void w() {
        hj8 hj8Var = this.f;
        if (hj8Var.j.p() == 0) {
            hj8Var.e.w();
            return;
        }
        iq iqVar = new iq();
        if (hj8Var.j.p() <= 0) {
            hj8Var.j = iqVar;
        } else {
            ((gj8) hj8Var.j.i()).getClass();
            throw null;
        }
    }

    @Override
    public final void u() {
    }
}
