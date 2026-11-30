package defpackage;

import j$.util.Objects;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;
public final class kr2 implements e27, as3 {
    public final Integer a;
    public kp b;
    public zr3 c;
    public final mr2 d;

    public kr2(mr2 mr2Var, Integer num) {
        this.d = mr2Var;
        this.b = mr2Var.b(null);
        this.c = new zr3(mr2Var.d.c, 0, null);
        this.a = num;
    }

    @Override
    public final void I(int i, a27 a27Var) {
        if (a(i, a27Var)) {
            this.c.e();
        }
    }

    @Override
    public final void N(int i, a27 a27Var, ak2 ak2Var) {
        if (a(i, a27Var)) {
            this.c.a(ak2Var);
        }
    }

    @Override
    public final void O(int i, a27 a27Var, rc6 rc6Var, pv6 pv6Var, int i2) {
        if (a(i, a27Var)) {
            kp kpVar = this.b;
            kpVar.h(new an(kpVar, rc6Var, b(pv6Var, a27Var), i2, (byte) 5));
        }
    }

    public final boolean a(int i, a27 a27Var) {
        a27 a27Var2;
        Integer num = this.a;
        mr2 mr2Var = this.d;
        if (a27Var != null) {
            a27Var2 = mr2Var.u(num, a27Var);
            if (a27Var2 == null) {
                return false;
            }
        } else {
            a27Var2 = null;
        }
        int w = mr2Var.w(i, num);
        kp kpVar = this.b;
        if (kpVar.b != w || !Objects.equals((a27) kpVar.c, a27Var2)) {
            this.b = new kp((CopyOnWriteArrayList) mr2Var.c.d, w, a27Var2, (byte) 9);
        }
        zr3 zr3Var = this.c;
        if (zr3Var.a != w || !Objects.equals(zr3Var.b, a27Var2)) {
            this.c = new zr3(mr2Var.d.c, w, a27Var2);
            return true;
        }
        return true;
    }

    public final pv6 b(pv6 pv6Var, a27 a27Var) {
        long j = pv6Var.f;
        mr2 mr2Var = this.d;
        Integer num = this.a;
        long v = mr2Var.v(j, num);
        long j2 = pv6Var.g;
        long v2 = mr2Var.v(j2, num);
        if (v == j && v2 == j2) {
            return pv6Var;
        }
        return new pv6(pv6Var.a, pv6Var.b, pv6Var.c, pv6Var.d, pv6Var.e, v, v2);
    }

    @Override
    public final void i(int i, a27 a27Var, Exception exc) {
        if (a(i, a27Var)) {
            this.c.d(exc);
        }
    }

    @Override
    public final void j(int i, a27 a27Var, pv6 pv6Var) {
        if (a(i, a27Var)) {
            kp kpVar = this.b;
            kpVar.h(new yo6(kpVar, b(pv6Var, a27Var), (byte) 7));
        }
    }

    @Override
    public final void k(int i, a27 a27Var, pv6 pv6Var) {
        if (a(i, a27Var)) {
            kp kpVar = this.b;
            pv6 b = b(pv6Var, a27Var);
            a27 a27Var2 = (a27) kpVar.c;
            a27Var2.getClass();
            kpVar.h(new pu2(kpVar, a27Var2, b, (byte) 18));
        }
    }

    @Override
    public final void n(int i, a27 a27Var, int i2) {
        if (a(i, a27Var)) {
            this.c.c(i2);
        }
    }

    @Override
    public final void s(int i, a27 a27Var, rc6 rc6Var, pv6 pv6Var) {
        if (a(i, a27Var)) {
            kp kpVar = this.b;
            kpVar.h(new c27(kpVar, rc6Var, b(pv6Var, a27Var), (byte) 1));
        }
    }

    @Override
    public final void u(int i, a27 a27Var, rc6 rc6Var, pv6 pv6Var) {
        if (a(i, a27Var)) {
            kp kpVar = this.b;
            kpVar.h(new c27(kpVar, rc6Var, b(pv6Var, a27Var), (byte) 0));
        }
    }

    @Override
    public final void w(int i, a27 a27Var, rc6 rc6Var, pv6 pv6Var, IOException iOException, boolean z) {
        if (a(i, a27Var)) {
            kp kpVar = this.b;
            kpVar.h(new sf(kpVar, rc6Var, b(pv6Var, a27Var), iOException, z));
        }
    }

    @Override
    public final void y(int i, a27 a27Var) {
        if (a(i, a27Var)) {
            this.c.b();
        }
    }
}
