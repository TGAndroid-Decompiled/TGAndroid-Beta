package defpackage;

import j$.util.Objects;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;
public final class qt2 implements d67, mu3 {
    public final Integer a;
    public kq b;
    public lu3 c;
    public final st2 d;

    public qt2(st2 st2Var, Integer num) {
        this.d = st2Var;
        this.b = st2Var.b(null);
        this.c = new lu3(st2Var.d.c, 0, null);
        this.a = num;
    }

    @Override
    public final void I(int i, z57 z57Var) {
        if (b(i, z57Var)) {
            this.c.e();
        }
    }

    @Override
    public final void N(int i, z57 z57Var, bm2 bm2Var) {
        if (b(i, z57Var)) {
            this.c.a(bm2Var);
        }
    }

    @Override
    public final void O(int i, z57 z57Var, bh6 bh6Var, oz6 oz6Var, int i2) {
        if (b(i, z57Var)) {
            kq kqVar = this.b;
            kqVar.h(new ao(kqVar, bh6Var, c(oz6Var, z57Var), i2, (byte) 5));
        }
    }

    @Override
    public final void a(int i, z57 z57Var, Exception exc) {
        if (b(i, z57Var)) {
            this.c.d(exc);
        }
    }

    public final boolean b(int i, z57 z57Var) {
        z57 z57Var2;
        Integer num = this.a;
        st2 st2Var = this.d;
        if (z57Var != null) {
            z57Var2 = st2Var.u(num, z57Var);
            if (z57Var2 == null) {
                return false;
            }
        } else {
            z57Var2 = null;
        }
        int w = st2Var.w(i, num);
        kq kqVar = this.b;
        if (kqVar.b != w || !Objects.equals((z57) kqVar.c, z57Var2)) {
            this.b = new kq((CopyOnWriteArrayList) st2Var.c.d, w, z57Var2, (byte) 9);
        }
        lu3 lu3Var = this.c;
        if (lu3Var.a != w || !Objects.equals(lu3Var.b, z57Var2)) {
            this.c = new lu3(st2Var.d.c, w, z57Var2);
            return true;
        }
        return true;
    }

    public final oz6 c(oz6 oz6Var, z57 z57Var) {
        long j = oz6Var.f;
        st2 st2Var = this.d;
        Integer num = this.a;
        long v = st2Var.v(j, num);
        long j2 = oz6Var.g;
        long v2 = st2Var.v(j2, num);
        if (v == j && v2 == j2) {
            return oz6Var;
        }
        return new oz6(oz6Var.a, oz6Var.b, oz6Var.c, oz6Var.d, oz6Var.e, v, v2);
    }

    @Override
    public final void i(int i, z57 z57Var, oz6 oz6Var) {
        if (b(i, z57Var)) {
            kq kqVar = this.b;
            kqVar.h(new gt6(kqVar, c(oz6Var, z57Var), (byte) 8));
        }
    }

    @Override
    public final void k(int i, z57 z57Var, oz6 oz6Var) {
        if (b(i, z57Var)) {
            kq kqVar = this.b;
            oz6 c = c(oz6Var, z57Var);
            z57 z57Var2 = (z57) kqVar.c;
            z57Var2.getClass();
            kqVar.h(new ww2(kqVar, z57Var2, c, (byte) 18));
        }
    }

    @Override
    public final void n(int i, z57 z57Var, int i2) {
        if (b(i, z57Var)) {
            this.c.c(i2);
        }
    }

    @Override
    public final void s(int i, z57 z57Var, bh6 bh6Var, oz6 oz6Var) {
        if (b(i, z57Var)) {
            kq kqVar = this.b;
            kqVar.h(new b67(kqVar, bh6Var, c(oz6Var, z57Var), (byte) 1));
        }
    }

    @Override
    public final void u(int i, z57 z57Var, bh6 bh6Var, oz6 oz6Var) {
        if (b(i, z57Var)) {
            kq kqVar = this.b;
            kqVar.h(new b67(kqVar, bh6Var, c(oz6Var, z57Var), (byte) 0));
        }
    }

    @Override
    public final void w(int i, z57 z57Var, bh6 bh6Var, oz6 oz6Var, IOException iOException, boolean z) {
        if (b(i, z57Var)) {
            kq kqVar = this.b;
            kqVar.h(new mg(kqVar, bh6Var, c(oz6Var, z57Var), iOException, z));
        }
    }

    @Override
    public final void y(int i, z57 z57Var) {
        if (b(i, z57Var)) {
            this.c.b();
        }
    }
}
