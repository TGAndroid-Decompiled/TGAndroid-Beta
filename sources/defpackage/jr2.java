package defpackage;

import j$.util.Objects;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;
public final class jr2 implements d17, xr3 {
    public final Integer a;
    public kp b;
    public wr3 c;
    public final lr2 d;

    public jr2(lr2 lr2Var, Integer num) {
        this.d = lr2Var;
        this.b = lr2Var.b(null);
        this.c = new wr3(lr2Var.d.c, 0, null);
        this.a = num;
    }

    @Override
    public final void I(int i, z07 z07Var) {
        if (a(i, z07Var)) {
            this.c.e();
        }
    }

    @Override
    public final void N(int i, z07 z07Var, zj2 zj2Var) {
        if (a(i, z07Var)) {
            this.c.a(zj2Var);
        }
    }

    @Override
    public final void O(int i, z07 z07Var, nb6 nb6Var, nu6 nu6Var, int i2) {
        if (a(i, z07Var)) {
            kp kpVar = this.b;
            kpVar.h(new zm(kpVar, nb6Var, b(nu6Var, z07Var), i2, (byte) 5));
        }
    }

    public final boolean a(int i, z07 z07Var) {
        z07 z07Var2;
        Integer num = this.a;
        lr2 lr2Var = this.d;
        if (z07Var != null) {
            z07Var2 = lr2Var.u(num, z07Var);
            if (z07Var2 == null) {
                return false;
            }
        } else {
            z07Var2 = null;
        }
        int w = lr2Var.w(i, num);
        kp kpVar = this.b;
        if (kpVar.b != w || !Objects.equals((z07) kpVar.c, z07Var2)) {
            this.b = new kp((CopyOnWriteArrayList) lr2Var.c.d, w, z07Var2, (byte) 9);
        }
        wr3 wr3Var = this.c;
        if (wr3Var.a != w || !Objects.equals(wr3Var.b, z07Var2)) {
            this.c = new wr3(lr2Var.d.c, w, z07Var2);
            return true;
        }
        return true;
    }

    public final nu6 b(nu6 nu6Var, z07 z07Var) {
        long j = nu6Var.f;
        lr2 lr2Var = this.d;
        Integer num = this.a;
        long v = lr2Var.v(j, num);
        long j2 = nu6Var.g;
        long v2 = lr2Var.v(j2, num);
        if (v == j && v2 == j2) {
            return nu6Var;
        }
        return new nu6(nu6Var.a, nu6Var.b, nu6Var.c, nu6Var.d, nu6Var.e, v, v2);
    }

    @Override
    public final void i(int i, z07 z07Var, Exception exc) {
        if (a(i, z07Var)) {
            this.c.d(exc);
        }
    }

    @Override
    public final void j(int i, z07 z07Var, nu6 nu6Var) {
        if (a(i, z07Var)) {
            kp kpVar = this.b;
            kpVar.h(new wn6(kpVar, b(nu6Var, z07Var), (byte) 7));
        }
    }

    @Override
    public final void k(int i, z07 z07Var, nu6 nu6Var) {
        if (a(i, z07Var)) {
            kp kpVar = this.b;
            nu6 b = b(nu6Var, z07Var);
            z07 z07Var2 = (z07) kpVar.c;
            z07Var2.getClass();
            kpVar.h(new ou2(kpVar, z07Var2, b, (byte) 18));
        }
    }

    @Override
    public final void n(int i, z07 z07Var, int i2) {
        if (a(i, z07Var)) {
            this.c.c(i2);
        }
    }

    @Override
    public final void s(int i, z07 z07Var, nb6 nb6Var, nu6 nu6Var) {
        if (a(i, z07Var)) {
            kp kpVar = this.b;
            kpVar.h(new b17(kpVar, nb6Var, b(nu6Var, z07Var), (byte) 1));
        }
    }

    @Override
    public final void u(int i, z07 z07Var, nb6 nb6Var, nu6 nu6Var) {
        if (a(i, z07Var)) {
            kp kpVar = this.b;
            kpVar.h(new b17(kpVar, nb6Var, b(nu6Var, z07Var), (byte) 0));
        }
    }

    @Override
    public final void w(int i, z07 z07Var, nb6 nb6Var, nu6 nu6Var, IOException iOException, boolean z) {
        if (a(i, z07Var)) {
            kp kpVar = this.b;
            kpVar.h(new rf(kpVar, nb6Var, b(nu6Var, z07Var), iOException, z));
        }
    }

    @Override
    public final void y(int i, z07 z07Var) {
        if (a(i, z07Var)) {
            this.c.b();
        }
    }
}
