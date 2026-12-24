package defpackage;

import j$.util.Objects;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;
public final class ot2 implements j77, ou3 {
    public final Integer a;
    public kq b;
    public nu3 c;
    public final qt2 d;

    public ot2(qt2 qt2Var, Integer num) {
        this.d = qt2Var;
        this.b = qt2Var.b(null);
        this.c = new nu3(qt2Var.d.c, 0, null);
        this.a = num;
    }

    @Override
    public final void I(int i, f77 f77Var) {
        if (b(i, f77Var)) {
            this.c.e();
        }
    }

    @Override
    public final void N(int i, f77 f77Var, bm2 bm2Var) {
        if (b(i, f77Var)) {
            this.c.a(bm2Var);
        }
    }

    @Override
    public final void O(int i, f77 f77Var, qh6 qh6Var, t07 t07Var, int i2) {
        if (b(i, f77Var)) {
            kq kqVar = this.b;
            kqVar.g(new ao(kqVar, qh6Var, c(t07Var, f77Var), i2, (byte) 5));
        }
    }

    @Override
    public final void a(int i, f77 f77Var, Exception exc) {
        if (b(i, f77Var)) {
            this.c.d(exc);
        }
    }

    public final boolean b(int i, f77 f77Var) {
        f77 f77Var2;
        Integer num = this.a;
        qt2 qt2Var = this.d;
        if (f77Var != null) {
            f77Var2 = qt2Var.u(num, f77Var);
            if (f77Var2 == null) {
                return false;
            }
        } else {
            f77Var2 = null;
        }
        int w = qt2Var.w(i, num);
        kq kqVar = this.b;
        if (kqVar.b != w || !Objects.equals((f77) kqVar.c, f77Var2)) {
            this.b = new kq((CopyOnWriteArrayList) qt2Var.c.d, w, f77Var2, (byte) 10);
        }
        nu3 nu3Var = this.c;
        if (nu3Var.a != w || !Objects.equals(nu3Var.b, f77Var2)) {
            this.c = new nu3(qt2Var.d.c, w, f77Var2);
            return true;
        }
        return true;
    }

    public final t07 c(t07 t07Var, f77 f77Var) {
        long j = t07Var.f;
        qt2 qt2Var = this.d;
        Integer num = this.a;
        long v = qt2Var.v(j, num);
        long j2 = t07Var.g;
        long v2 = qt2Var.v(j2, num);
        if (v == j && v2 == j2) {
            return t07Var;
        }
        return new t07(t07Var.a, t07Var.b, t07Var.c, t07Var.d, t07Var.e, v, v2);
    }

    @Override
    public final void j(int i, f77 f77Var, t07 t07Var) {
        if (b(i, f77Var)) {
            kq kqVar = this.b;
            kqVar.g(new yo6(kqVar, c(t07Var, f77Var), (byte) 9));
        }
    }

    @Override
    public final void k(int i, f77 f77Var, t07 t07Var) {
        if (b(i, f77Var)) {
            kq kqVar = this.b;
            t07 c = c(t07Var, f77Var);
            f77 f77Var2 = (f77) kqVar.c;
            f77Var2.getClass();
            kqVar.g(new tw2(kqVar, f77Var2, c, (byte) 18));
        }
    }

    @Override
    public final void n(int i, f77 f77Var, int i2) {
        if (b(i, f77Var)) {
            this.c.c(i2);
        }
    }

    @Override
    public final void s(int i, f77 f77Var, qh6 qh6Var, t07 t07Var) {
        if (b(i, f77Var)) {
            kq kqVar = this.b;
            kqVar.g(new h77(kqVar, qh6Var, c(t07Var, f77Var), (byte) 1));
        }
    }

    @Override
    public final void u(int i, f77 f77Var, qh6 qh6Var, t07 t07Var) {
        if (b(i, f77Var)) {
            kq kqVar = this.b;
            kqVar.g(new h77(kqVar, qh6Var, c(t07Var, f77Var), (byte) 0));
        }
    }

    @Override
    public final void w(int i, f77 f77Var, qh6 qh6Var, t07 t07Var, IOException iOException, boolean z) {
        if (b(i, f77Var)) {
            kq kqVar = this.b;
            kqVar.g(new mg(kqVar, qh6Var, c(t07Var, f77Var), iOException, z));
        }
    }

    @Override
    public final void y(int i, f77 f77Var) {
        if (b(i, f77Var)) {
            this.c.b();
        }
    }
}
