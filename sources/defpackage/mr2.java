package defpackage;

import j$.util.Objects;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;
public final class mr2 implements o37, nt3 {
    public final Integer a;
    public yq b;
    public mt3 c;
    public final or2 d;

    public mr2(or2 or2Var, Integer num) {
        this.d = or2Var;
        this.b = or2Var.b(null);
        this.c = new mt3(or2Var.d.c, 0, null);
        this.a = num;
    }

    @Override
    public final void H(int i, k37 k37Var, ojh ojhVar) {
        if (d(i, k37Var)) {
            this.c.a(ojhVar);
        }
    }

    @Override
    public final void J(int i, k37 k37Var) {
        if (d(i, k37Var)) {
            this.c.e();
        }
    }

    @Override
    public final void O(int i, k37 k37Var, ud6 ud6Var, ax6 ax6Var, int i2) {
        if (d(i, k37Var)) {
            yq yqVar = this.b;
            yqVar.i(new po(yqVar, ud6Var, e(ax6Var, k37Var), i2, (byte) 5));
        }
    }

    @Override
    public final void a(int i, k37 k37Var, Exception exc) {
        if (d(i, k37Var)) {
            this.c.d(exc);
        }
    }

    @Override
    public final void b(int i, k37 k37Var, ax6 ax6Var) {
        if (d(i, k37Var)) {
            yq yqVar = this.b;
            yqVar.i(new jk6(yqVar, e(ax6Var, k37Var), (byte) 11));
        }
    }

    @Override
    public final void c(int i, k37 k37Var, ax6 ax6Var) {
        if (d(i, k37Var)) {
            yq yqVar = this.b;
            ax6 e = e(ax6Var, k37Var);
            k37 k37Var2 = (k37) yqVar.c;
            k37Var2.getClass();
            yqVar.i(new qu2(yqVar, k37Var2, e, (byte) 18));
        }
    }

    public final boolean d(int i, k37 k37Var) {
        k37 k37Var2;
        Integer num = this.a;
        or2 or2Var = this.d;
        if (k37Var != null) {
            k37Var2 = or2Var.u(num, k37Var);
            if (k37Var2 == null) {
                return false;
            }
        } else {
            k37Var2 = null;
        }
        int w = or2Var.w(i, num);
        yq yqVar = this.b;
        if (yqVar.b != w || !Objects.equals((k37) yqVar.c, k37Var2)) {
            this.b = new yq((CopyOnWriteArrayList) or2Var.c.d, w, k37Var2, (byte) 10);
        }
        mt3 mt3Var = this.c;
        if (mt3Var.a != w || !Objects.equals(mt3Var.b, k37Var2)) {
            this.c = new mt3(or2Var.d.c, w, k37Var2);
            return true;
        }
        return true;
    }

    public final ax6 e(ax6 ax6Var, k37 k37Var) {
        long j = ax6Var.f;
        or2 or2Var = this.d;
        Integer num = this.a;
        long v = or2Var.v(j, num);
        long j2 = ax6Var.g;
        long v2 = or2Var.v(j2, num);
        if (v == j && v2 == j2) {
            return ax6Var;
        }
        return new ax6(ax6Var.a, ax6Var.b, ax6Var.c, ax6Var.d, ax6Var.e, v, v2);
    }

    @Override
    public final void n(int i, k37 k37Var, int i2) {
        if (d(i, k37Var)) {
            this.c.c(i2);
        }
    }

    @Override
    public final void s(int i, k37 k37Var, ud6 ud6Var, ax6 ax6Var) {
        if (d(i, k37Var)) {
            yq yqVar = this.b;
            yqVar.i(new m37(yqVar, ud6Var, e(ax6Var, k37Var), (byte) 1));
        }
    }

    @Override
    public final void u(int i, k37 k37Var, ud6 ud6Var, ax6 ax6Var) {
        if (d(i, k37Var)) {
            yq yqVar = this.b;
            yqVar.i(new m37(yqVar, ud6Var, e(ax6Var, k37Var), (byte) 0));
        }
    }

    @Override
    public final void w(int i, k37 k37Var, ud6 ud6Var, ax6 ax6Var, IOException iOException, boolean z) {
        if (d(i, k37Var)) {
            yq yqVar = this.b;
            yqVar.i(new lh(yqVar, ud6Var, e(ax6Var, k37Var), iOException, z));
        }
    }

    @Override
    public final void y(int i, k37 k37Var) {
        if (d(i, k37Var)) {
            this.c.b();
        }
    }
}
