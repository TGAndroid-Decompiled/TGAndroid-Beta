package defpackage;

import j$.util.Objects;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;
public final class at2 implements n47, ut3 {
    public final Integer a;
    public cq b;
    public tt3 c;
    public final ct2 d;

    public at2(ct2 ct2Var, Integer num) {
        this.d = ct2Var;
        this.b = ct2Var.b(null);
        this.c = new tt3(ct2Var.d.c, 0, null);
        this.a = num;
    }

    @Override
    public final void I(int i, j47 j47Var) {
        if (b(i, j47Var)) {
            this.c.e();
        }
    }

    @Override
    public final void N(int i, j47 j47Var, ll2 ll2Var) {
        if (b(i, j47Var)) {
            this.c.a(ll2Var);
        }
    }

    @Override
    public final void O(int i, j47 j47Var, ze6 ze6Var, xx6 xx6Var, int i2) {
        if (b(i, j47Var)) {
            cq cqVar = this.b;
            cqVar.h(new sn(cqVar, ze6Var, c(xx6Var, j47Var), i2, (byte) 5));
        }
    }

    @Override
    public final void a(int i, j47 j47Var, Exception exc) {
        if (b(i, j47Var)) {
            this.c.d(exc);
        }
    }

    public final boolean b(int i, j47 j47Var) {
        j47 j47Var2;
        Integer num = this.a;
        ct2 ct2Var = this.d;
        if (j47Var != null) {
            j47Var2 = ct2Var.u(num, j47Var);
            if (j47Var2 == null) {
                return false;
            }
        } else {
            j47Var2 = null;
        }
        int w = ct2Var.w(i, num);
        cq cqVar = this.b;
        if (cqVar.b != w || !Objects.equals((j47) cqVar.c, j47Var2)) {
            this.b = new cq((CopyOnWriteArrayList) ct2Var.c.d, w, j47Var2, (byte) 9);
        }
        tt3 tt3Var = this.c;
        if (tt3Var.a != w || !Objects.equals(tt3Var.b, j47Var2)) {
            this.c = new tt3(ct2Var.d.c, w, j47Var2);
            return true;
        }
        return true;
    }

    public final xx6 c(xx6 xx6Var, j47 j47Var) {
        long j = xx6Var.f;
        ct2 ct2Var = this.d;
        Integer num = this.a;
        long v = ct2Var.v(j, num);
        long j2 = xx6Var.g;
        long v2 = ct2Var.v(j2, num);
        if (v == j && v2 == j2) {
            return xx6Var;
        }
        return new xx6(xx6Var.a, xx6Var.b, xx6Var.c, xx6Var.d, xx6Var.e, v, v2);
    }

    @Override
    public final void j(int i, j47 j47Var, xx6 xx6Var) {
        if (b(i, j47Var)) {
            cq cqVar = this.b;
            cqVar.h(new ir6(cqVar, c(xx6Var, j47Var), (byte) 7));
        }
    }

    @Override
    public final void k(int i, j47 j47Var, xx6 xx6Var) {
        if (b(i, j47Var)) {
            cq cqVar = this.b;
            xx6 c = c(xx6Var, j47Var);
            j47 j47Var2 = (j47) cqVar.c;
            j47Var2.getClass();
            cqVar.h(new gw2(cqVar, j47Var2, c, (byte) 18));
        }
    }

    @Override
    public final void n(int i, j47 j47Var, int i2) {
        if (b(i, j47Var)) {
            this.c.c(i2);
        }
    }

    @Override
    public final void s(int i, j47 j47Var, ze6 ze6Var, xx6 xx6Var) {
        if (b(i, j47Var)) {
            cq cqVar = this.b;
            cqVar.h(new l47(cqVar, ze6Var, c(xx6Var, j47Var), (byte) 1));
        }
    }

    @Override
    public final void u(int i, j47 j47Var, ze6 ze6Var, xx6 xx6Var) {
        if (b(i, j47Var)) {
            cq cqVar = this.b;
            cqVar.h(new l47(cqVar, ze6Var, c(xx6Var, j47Var), (byte) 0));
        }
    }

    @Override
    public final void w(int i, j47 j47Var, ze6 ze6Var, xx6 xx6Var, IOException iOException, boolean z) {
        if (b(i, j47Var)) {
            cq cqVar = this.b;
            cqVar.h(new gg(cqVar, ze6Var, c(xx6Var, j47Var), iOException, z));
        }
    }

    @Override
    public final void y(int i, j47 j47Var) {
        if (b(i, j47Var)) {
            this.c.b();
        }
    }
}
