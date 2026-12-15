package defpackage;

import j$.util.Objects;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;
public final class qt2 implements g67, nu3 {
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
    public final void I(int i, c67 c67Var) {
        if (b(i, c67Var)) {
            this.c.e();
        }
    }

    @Override
    public final void N(int i, c67 c67Var, bm2 bm2Var) {
        if (b(i, c67Var)) {
            this.c.a(bm2Var);
        }
    }

    @Override
    public final void O(int i, c67 c67Var, eh6 eh6Var, rz6 rz6Var, int i2) {
        if (b(i, c67Var)) {
            kq kqVar = this.b;
            kqVar.h(new ao(kqVar, eh6Var, c(rz6Var, c67Var), i2, (byte) 5));
        }
    }

    @Override
    public final void a(int i, c67 c67Var, Exception exc) {
        if (b(i, c67Var)) {
            this.c.d(exc);
        }
    }

    public final boolean b(int i, c67 c67Var) {
        c67 c67Var2;
        Integer num = this.a;
        st2 st2Var = this.d;
        if (c67Var != null) {
            c67Var2 = st2Var.u(num, c67Var);
            if (c67Var2 == null) {
                return false;
            }
        } else {
            c67Var2 = null;
        }
        int w = st2Var.w(i, num);
        kq kqVar = this.b;
        if (kqVar.b != w || !Objects.equals((c67) kqVar.c, c67Var2)) {
            this.b = new kq((CopyOnWriteArrayList) st2Var.c.d, w, c67Var2, (byte) 9);
        }
        mu3 mu3Var = this.c;
        if (mu3Var.a != w || !Objects.equals(mu3Var.b, c67Var2)) {
            this.c = new mu3(st2Var.d.c, w, c67Var2);
            return true;
        }
        return true;
    }

    public final rz6 c(rz6 rz6Var, c67 c67Var) {
        long j = rz6Var.f;
        st2 st2Var = this.d;
        Integer num = this.a;
        long v = st2Var.v(j, num);
        long j2 = rz6Var.g;
        long v2 = st2Var.v(j2, num);
        if (v == j && v2 == j2) {
            return rz6Var;
        }
        return new rz6(rz6Var.a, rz6Var.b, rz6Var.c, rz6Var.d, rz6Var.e, v, v2);
    }

    @Override
    public final void i(int i, c67 c67Var, rz6 rz6Var) {
        if (b(i, c67Var)) {
            kq kqVar = this.b;
            kqVar.h(new jt6(kqVar, c(rz6Var, c67Var), (byte) 8));
        }
    }

    @Override
    public final void k(int i, c67 c67Var, rz6 rz6Var) {
        if (b(i, c67Var)) {
            kq kqVar = this.b;
            rz6 c = c(rz6Var, c67Var);
            c67 c67Var2 = (c67) kqVar.c;
            c67Var2.getClass();
            kqVar.h(new ww2(kqVar, c67Var2, c, (byte) 18));
        }
    }

    @Override
    public final void n(int i, c67 c67Var, int i2) {
        if (b(i, c67Var)) {
            this.c.c(i2);
        }
    }

    @Override
    public final void s(int i, c67 c67Var, eh6 eh6Var, rz6 rz6Var) {
        if (b(i, c67Var)) {
            kq kqVar = this.b;
            kqVar.h(new e67(kqVar, eh6Var, c(rz6Var, c67Var), (byte) 1));
        }
    }

    @Override
    public final void u(int i, c67 c67Var, eh6 eh6Var, rz6 rz6Var) {
        if (b(i, c67Var)) {
            kq kqVar = this.b;
            kqVar.h(new e67(kqVar, eh6Var, c(rz6Var, c67Var), (byte) 0));
        }
    }

    @Override
    public final void w(int i, c67 c67Var, eh6 eh6Var, rz6 rz6Var, IOException iOException, boolean z) {
        if (b(i, c67Var)) {
            kq kqVar = this.b;
            kqVar.h(new mg(kqVar, eh6Var, c(rz6Var, c67Var), iOException, z));
        }
    }

    @Override
    public final void y(int i, c67 c67Var) {
        if (b(i, c67Var)) {
            this.c.b();
        }
    }
}
