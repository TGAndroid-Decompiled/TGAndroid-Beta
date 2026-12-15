package defpackage;

import j$.util.Objects;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;
public final class qt2 implements e67, nu3 {
    public final Integer a;
    public kq b;
    public mu3 c;
    public final st2 d;

    public qt2(st2 st2Var, Integer num) {
        this.d = st2Var;
        this.b = st2Var.b(null);
        this.c = new mu3(st2Var.d.c, 0, null);
        this.a = num;
    }

    @Override
    public final void I(int i, a67 a67Var) {
        if (b(i, a67Var)) {
            this.c.e();
        }
    }

    @Override
    public final void N(int i, a67 a67Var, bm2 bm2Var) {
        if (b(i, a67Var)) {
            this.c.a(bm2Var);
        }
    }

    @Override
    public final void O(int i, a67 a67Var, ch6 ch6Var, pz6 pz6Var, int i2) {
        if (b(i, a67Var)) {
            kq kqVar = this.b;
            kqVar.h(new ao(kqVar, ch6Var, c(pz6Var, a67Var), i2, (byte) 5));
        }
    }

    @Override
    public final void a(int i, a67 a67Var, Exception exc) {
        if (b(i, a67Var)) {
            this.c.d(exc);
        }
    }

    public final boolean b(int i, a67 a67Var) {
        a67 a67Var2;
        Integer num = this.a;
        st2 st2Var = this.d;
        if (a67Var != null) {
            a67Var2 = st2Var.u(num, a67Var);
            if (a67Var2 == null) {
                return false;
            }
        } else {
            a67Var2 = null;
        }
        int w = st2Var.w(i, num);
        kq kqVar = this.b;
        if (kqVar.b != w || !Objects.equals((a67) kqVar.c, a67Var2)) {
            this.b = new kq((CopyOnWriteArrayList) st2Var.c.d, w, a67Var2, (byte) 9);
        }
        mu3 mu3Var = this.c;
        if (mu3Var.a != w || !Objects.equals(mu3Var.b, a67Var2)) {
            this.c = new mu3(st2Var.d.c, w, a67Var2);
            return true;
        }
        return true;
    }

    public final pz6 c(pz6 pz6Var, a67 a67Var) {
        long j = pz6Var.f;
        st2 st2Var = this.d;
        Integer num = this.a;
        long v = st2Var.v(j, num);
        long j2 = pz6Var.g;
        long v2 = st2Var.v(j2, num);
        if (v == j && v2 == j2) {
            return pz6Var;
        }
        return new pz6(pz6Var.a, pz6Var.b, pz6Var.c, pz6Var.d, pz6Var.e, v, v2);
    }

    @Override
    public final void i(int i, a67 a67Var, pz6 pz6Var) {
        if (b(i, a67Var)) {
            kq kqVar = this.b;
            kqVar.h(new ht6(kqVar, c(pz6Var, a67Var), (byte) 8));
        }
    }

    @Override
    public final void k(int i, a67 a67Var, pz6 pz6Var) {
        if (b(i, a67Var)) {
            kq kqVar = this.b;
            pz6 c = c(pz6Var, a67Var);
            a67 a67Var2 = (a67) kqVar.c;
            a67Var2.getClass();
            kqVar.h(new ww2(kqVar, a67Var2, c, (byte) 18));
        }
    }

    @Override
    public final void n(int i, a67 a67Var, int i2) {
        if (b(i, a67Var)) {
            this.c.c(i2);
        }
    }

    @Override
    public final void s(int i, a67 a67Var, ch6 ch6Var, pz6 pz6Var) {
        if (b(i, a67Var)) {
            kq kqVar = this.b;
            kqVar.h(new c67(kqVar, ch6Var, c(pz6Var, a67Var), (byte) 1));
        }
    }

    @Override
    public final void u(int i, a67 a67Var, ch6 ch6Var, pz6 pz6Var) {
        if (b(i, a67Var)) {
            kq kqVar = this.b;
            kqVar.h(new c67(kqVar, ch6Var, c(pz6Var, a67Var), (byte) 0));
        }
    }

    @Override
    public final void w(int i, a67 a67Var, ch6 ch6Var, pz6 pz6Var, IOException iOException, boolean z) {
        if (b(i, a67Var)) {
            kq kqVar = this.b;
            kqVar.h(new mg(kqVar, ch6Var, c(pz6Var, a67Var), iOException, z));
        }
    }

    @Override
    public final void y(int i, a67 a67Var) {
        if (b(i, a67Var)) {
            this.c.b();
        }
    }
}
