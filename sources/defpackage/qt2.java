package defpackage;

import j$.util.Objects;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;
public final class qt2 implements a67, ku3 {
    public final Integer a;
    public kq b;
    public ju3 c;
    public final st2 d;

    public qt2(st2 st2Var, Integer num) {
        this.d = st2Var;
        this.b = st2Var.b(null);
        this.c = new ju3(st2Var.d.c, 0, null);
        this.a = num;
    }

    @Override
    public final void I(int i, w57 w57Var) {
        if (b(i, w57Var)) {
            this.c.e();
        }
    }

    @Override
    public final void N(int i, w57 w57Var, bm2 bm2Var) {
        if (b(i, w57Var)) {
            this.c.a(bm2Var);
        }
    }

    @Override
    public final void O(int i, w57 w57Var, zg6 zg6Var, lz6 lz6Var, int i2) {
        if (b(i, w57Var)) {
            kq kqVar = this.b;
            kqVar.h(new ao(kqVar, zg6Var, c(lz6Var, w57Var), i2, (byte) 5));
        }
    }

    @Override
    public final void a(int i, w57 w57Var, Exception exc) {
        if (b(i, w57Var)) {
            this.c.d(exc);
        }
    }

    public final boolean b(int i, w57 w57Var) {
        w57 w57Var2;
        Integer num = this.a;
        st2 st2Var = this.d;
        if (w57Var != null) {
            w57Var2 = st2Var.u(num, w57Var);
            if (w57Var2 == null) {
                return false;
            }
        } else {
            w57Var2 = null;
        }
        int w = st2Var.w(i, num);
        kq kqVar = this.b;
        if (kqVar.b != w || !Objects.equals((w57) kqVar.c, w57Var2)) {
            this.b = new kq((CopyOnWriteArrayList) st2Var.c.d, w, w57Var2, (byte) 9);
        }
        ju3 ju3Var = this.c;
        if (ju3Var.a != w || !Objects.equals(ju3Var.b, w57Var2)) {
            this.c = new ju3(st2Var.d.c, w, w57Var2);
            return true;
        }
        return true;
    }

    public final lz6 c(lz6 lz6Var, w57 w57Var) {
        long j = lz6Var.f;
        st2 st2Var = this.d;
        Integer num = this.a;
        long v = st2Var.v(j, num);
        long j2 = lz6Var.g;
        long v2 = st2Var.v(j2, num);
        if (v == j && v2 == j2) {
            return lz6Var;
        }
        return new lz6(lz6Var.a, lz6Var.b, lz6Var.c, lz6Var.d, lz6Var.e, v, v2);
    }

    @Override
    public final void i(int i, w57 w57Var, lz6 lz6Var) {
        if (b(i, w57Var)) {
            kq kqVar = this.b;
            kqVar.h(new et6(kqVar, c(lz6Var, w57Var), (byte) 8));
        }
    }

    @Override
    public final void k(int i, w57 w57Var, lz6 lz6Var) {
        if (b(i, w57Var)) {
            kq kqVar = this.b;
            lz6 c = c(lz6Var, w57Var);
            w57 w57Var2 = (w57) kqVar.c;
            w57Var2.getClass();
            kqVar.h(new ww2(kqVar, w57Var2, c, (byte) 18));
        }
    }

    @Override
    public final void n(int i, w57 w57Var, int i2) {
        if (b(i, w57Var)) {
            this.c.c(i2);
        }
    }

    @Override
    public final void s(int i, w57 w57Var, zg6 zg6Var, lz6 lz6Var) {
        if (b(i, w57Var)) {
            kq kqVar = this.b;
            kqVar.h(new y57(kqVar, zg6Var, c(lz6Var, w57Var), (byte) 1));
        }
    }

    @Override
    public final void u(int i, w57 w57Var, zg6 zg6Var, lz6 lz6Var) {
        if (b(i, w57Var)) {
            kq kqVar = this.b;
            kqVar.h(new y57(kqVar, zg6Var, c(lz6Var, w57Var), (byte) 0));
        }
    }

    @Override
    public final void w(int i, w57 w57Var, zg6 zg6Var, lz6 lz6Var, IOException iOException, boolean z) {
        if (b(i, w57Var)) {
            kq kqVar = this.b;
            kqVar.h(new mg(kqVar, zg6Var, c(lz6Var, w57Var), iOException, z));
        }
    }

    @Override
    public final void y(int i, w57 w57Var) {
        if (b(i, w57Var)) {
            this.c.b();
        }
    }
}
