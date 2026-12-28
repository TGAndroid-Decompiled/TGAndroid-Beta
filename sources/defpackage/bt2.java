package defpackage;

import j$.util.Objects;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;
public final class bt2 implements e67, cv3 {
    public final Integer a;
    public wq b;
    public bv3 c;
    public final dt2 d;

    public bt2(dt2 dt2Var, Integer num) {
        this.d = dt2Var;
        this.b = dt2Var.b(null);
        this.c = new bv3(dt2Var.d.c, 0, null);
        this.a = num;
    }

    @Override
    public final void J(int i, a67 a67Var) {
        if (c(i, a67Var)) {
            this.c.e();
        }
    }

    @Override
    public final void O(int i, a67 a67Var, eh6 eh6Var, rz6 rz6Var, int i2) {
        if (c(i, a67Var)) {
            wq wqVar = this.b;
            wqVar.g(new no(wqVar, eh6Var, e(rz6Var, a67Var), i2, (byte) 5));
        }
    }

    @Override
    public final void a(int i, a67 a67Var, Exception exc) {
        if (c(i, a67Var)) {
            this.c.d(exc);
        }
    }

    @Override
    public final void b(int i, a67 a67Var, rz6 rz6Var) {
        if (c(i, a67Var)) {
            wq wqVar = this.b;
            wqVar.g(new ln6(wqVar, e(rz6Var, a67Var), (byte) 11));
        }
    }

    public final boolean c(int i, a67 a67Var) {
        a67 a67Var2;
        Integer num = this.a;
        dt2 dt2Var = this.d;
        if (a67Var != null) {
            a67Var2 = dt2Var.u(num, a67Var);
            if (a67Var2 == null) {
                return false;
            }
        } else {
            a67Var2 = null;
        }
        int w = dt2Var.w(i, num);
        wq wqVar = this.b;
        if (wqVar.b != w || !Objects.equals((a67) wqVar.c, a67Var2)) {
            this.b = new wq((CopyOnWriteArrayList) dt2Var.c.d, w, a67Var2, (byte) 10);
        }
        bv3 bv3Var = this.c;
        if (bv3Var.a != w || !Objects.equals(bv3Var.b, a67Var2)) {
            this.c = new bv3(dt2Var.d.c, w, a67Var2);
            return true;
        }
        return true;
    }

    @Override
    public final void d(int i, a67 a67Var, rz6 rz6Var) {
        if (c(i, a67Var)) {
            wq wqVar = this.b;
            rz6 e = e(rz6Var, a67Var);
            a67 a67Var2 = (a67) wqVar.c;
            a67Var2.getClass();
            wqVar.g(new ew2(wqVar, a67Var2, e, (byte) 18));
        }
    }

    public final rz6 e(rz6 rz6Var, a67 a67Var) {
        long j = rz6Var.f;
        dt2 dt2Var = this.d;
        Integer num = this.a;
        long v = dt2Var.v(j, num);
        long j2 = rz6Var.g;
        long v2 = dt2Var.v(j2, num);
        if (v == j && v2 == j2) {
            return rz6Var;
        }
        return new rz6(rz6Var.a, rz6Var.b, rz6Var.c, rz6Var.d, rz6Var.e, v, v2);
    }

    @Override
    public final void n(int i, a67 a67Var, int i2) {
        if (c(i, a67Var)) {
            this.c.c(i2);
        }
    }

    @Override
    public final void s(int i, a67 a67Var, eh6 eh6Var, rz6 rz6Var) {
        if (c(i, a67Var)) {
            wq wqVar = this.b;
            wqVar.g(new c67(wqVar, eh6Var, e(rz6Var, a67Var), (byte) 1));
        }
    }

    @Override
    public final void u(int i, a67 a67Var, eh6 eh6Var, rz6 rz6Var) {
        if (c(i, a67Var)) {
            wq wqVar = this.b;
            wqVar.g(new c67(wqVar, eh6Var, e(rz6Var, a67Var), (byte) 0));
        }
    }

    @Override
    public final void w(int i, a67 a67Var, eh6 eh6Var, rz6 rz6Var, IOException iOException, boolean z) {
        if (c(i, a67Var)) {
            wq wqVar = this.b;
            wqVar.g(new kh(wqVar, eh6Var, e(rz6Var, a67Var), iOException, z));
        }
    }

    @Override
    public final void x(int i, a67 a67Var, gn7 gn7Var) {
        if (c(i, a67Var)) {
            this.c.a(gn7Var);
        }
    }

    @Override
    public final void z(int i, a67 a67Var) {
        if (c(i, a67Var)) {
            this.c.b();
        }
    }
}
