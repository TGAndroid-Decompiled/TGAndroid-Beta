package defpackage;

import j$.util.Objects;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;
public final class vu2 implements wb7, bx3 {
    public final Integer a;
    public lq b;
    public ax3 c;
    public final xu2 d;

    public vu2(xu2 xu2Var, Integer num) {
        this.d = xu2Var;
        this.b = xu2Var.b(null);
        this.c = new ax3(xu2Var.d.c, 0, null);
        this.a = num;
    }

    @Override
    public final void J(int i, sb7 sb7Var) {
        if (b(i, sb7Var)) {
            this.c.e();
        }
    }

    @Override
    public final void O(int i, sb7 sb7Var, im6 im6Var, k57 k57Var, int i2) {
        if (b(i, sb7Var)) {
            lq lqVar = this.b;
            lqVar.i(new bo(lqVar, im6Var, c(k57Var, sb7Var), i2, (byte) 5));
        }
    }

    @Override
    public final void a(int i, sb7 sb7Var, Exception exc) {
        if (b(i, sb7Var)) {
            this.c.d(exc);
        }
    }

    public final boolean b(int i, sb7 sb7Var) {
        sb7 sb7Var2;
        Integer num = this.a;
        xu2 xu2Var = this.d;
        if (sb7Var != null) {
            sb7Var2 = xu2Var.u(num, sb7Var);
            if (sb7Var2 == null) {
                return false;
            }
        } else {
            sb7Var2 = null;
        }
        int w = xu2Var.w(i, num);
        lq lqVar = this.b;
        if (lqVar.b != w || !Objects.equals((sb7) lqVar.c, sb7Var2)) {
            this.b = new lq((CopyOnWriteArrayList) xu2Var.c.d, w, sb7Var2, (byte) 10);
        }
        ax3 ax3Var = this.c;
        if (ax3Var.a != w || !Objects.equals(ax3Var.b, sb7Var2)) {
            this.c = new ax3(xu2Var.d.c, w, sb7Var2);
            return true;
        }
        return true;
    }

    public final k57 c(k57 k57Var, sb7 sb7Var) {
        long j = k57Var.f;
        xu2 xu2Var = this.d;
        Integer num = this.a;
        long v = xu2Var.v(j, num);
        long j2 = k57Var.g;
        long v2 = xu2Var.v(j2, num);
        if (v == j && v2 == j2) {
            return k57Var;
        }
        return new k57(k57Var.a, k57Var.b, k57Var.c, k57Var.d, k57Var.e, v, v2);
    }

    @Override
    public final void i(int i, sb7 sb7Var, k57 k57Var) {
        if (b(i, sb7Var)) {
            lq lqVar = this.b;
            lqVar.i(new mt6(lqVar, c(k57Var, sb7Var), (byte) 9));
        }
    }

    @Override
    public final void k(int i, sb7 sb7Var, k57 k57Var) {
        if (b(i, sb7Var)) {
            lq lqVar = this.b;
            k57 c = c(k57Var, sb7Var);
            sb7 sb7Var2 = (sb7) lqVar.c;
            sb7Var2.getClass();
            lqVar.i(new by2(lqVar, sb7Var2, c, (byte) 18));
        }
    }

    @Override
    public final void m(int i, sb7 sb7Var, c5g c5gVar) {
        if (b(i, sb7Var)) {
            this.c.a(c5gVar);
        }
    }

    @Override
    public final void o(int i, sb7 sb7Var, int i2) {
        if (b(i, sb7Var)) {
            this.c.c(i2);
        }
    }

    @Override
    public final void t(int i, sb7 sb7Var, im6 im6Var, k57 k57Var) {
        if (b(i, sb7Var)) {
            lq lqVar = this.b;
            lqVar.i(new ub7(lqVar, im6Var, c(k57Var, sb7Var), (byte) 1));
        }
    }

    @Override
    public final void v(int i, sb7 sb7Var, im6 im6Var, k57 k57Var) {
        if (b(i, sb7Var)) {
            lq lqVar = this.b;
            lqVar.i(new ub7(lqVar, im6Var, c(k57Var, sb7Var), (byte) 0));
        }
    }

    @Override
    public final void x(int i, sb7 sb7Var, im6 im6Var, k57 k57Var, IOException iOException, boolean z) {
        if (b(i, sb7Var)) {
            lq lqVar = this.b;
            lqVar.i(new ng(lqVar, im6Var, c(k57Var, sb7Var), iOException, z));
        }
    }

    @Override
    public final void z(int i, sb7 sb7Var) {
        if (b(i, sb7Var)) {
            this.c.b();
        }
    }
}
