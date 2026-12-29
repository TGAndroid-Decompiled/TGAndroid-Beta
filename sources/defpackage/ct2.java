package defpackage;

import j$.util.Objects;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;
public final class ct2 implements l77, dv3 {
    public final Integer a;
    public wq b;
    public cv3 c;
    public final et2 d;

    public ct2(et2 et2Var, Integer num) {
        this.d = et2Var;
        this.b = et2Var.b(null);
        this.c = new cv3(et2Var.d.c, 0, null);
        this.a = num;
    }

    @Override
    public final void J(int i, h77 h77Var) {
        if (c(i, h77Var)) {
            this.c.e();
        }
    }

    @Override
    public final void O(int i, h77 h77Var, ih6 ih6Var, y07 y07Var, int i2) {
        if (c(i, h77Var)) {
            wq wqVar = this.b;
            wqVar.g(new no(wqVar, ih6Var, e(y07Var, h77Var), i2, (byte) 5));
        }
    }

    @Override
    public final void a(int i, h77 h77Var, Exception exc) {
        if (c(i, h77Var)) {
            this.c.d(exc);
        }
    }

    @Override
    public final void b(int i, h77 h77Var, y07 y07Var) {
        if (c(i, h77Var)) {
            wq wqVar = this.b;
            wqVar.g(new ao6(wqVar, e(y07Var, h77Var), (byte) 12));
        }
    }

    public final boolean c(int i, h77 h77Var) {
        h77 h77Var2;
        Integer num = this.a;
        et2 et2Var = this.d;
        if (h77Var != null) {
            h77Var2 = et2Var.u(num, h77Var);
            if (h77Var2 == null) {
                return false;
            }
        } else {
            h77Var2 = null;
        }
        int w = et2Var.w(i, num);
        wq wqVar = this.b;
        if (wqVar.b != w || !Objects.equals((h77) wqVar.c, h77Var2)) {
            this.b = new wq((CopyOnWriteArrayList) et2Var.c.d, w, h77Var2, (byte) 10);
        }
        cv3 cv3Var = this.c;
        if (cv3Var.a != w || !Objects.equals(cv3Var.b, h77Var2)) {
            this.c = new cv3(et2Var.d.c, w, h77Var2);
            return true;
        }
        return true;
    }

    @Override
    public final void d(int i, h77 h77Var, y07 y07Var) {
        if (c(i, h77Var)) {
            wq wqVar = this.b;
            y07 e = e(y07Var, h77Var);
            h77 h77Var2 = (h77) wqVar.c;
            h77Var2.getClass();
            wqVar.g(new fw2(wqVar, h77Var2, e, (byte) 18));
        }
    }

    public final y07 e(y07 y07Var, h77 h77Var) {
        long j = y07Var.f;
        et2 et2Var = this.d;
        Integer num = this.a;
        long v = et2Var.v(j, num);
        long j2 = y07Var.g;
        long v2 = et2Var.v(j2, num);
        if (v == j && v2 == j2) {
            return y07Var;
        }
        return new y07(y07Var.a, y07Var.b, y07Var.c, y07Var.d, y07Var.e, v, v2);
    }

    @Override
    public final void n(int i, h77 h77Var, int i2) {
        if (c(i, h77Var)) {
            this.c.c(i2);
        }
    }

    @Override
    public final void s(int i, h77 h77Var, ih6 ih6Var, y07 y07Var) {
        if (c(i, h77Var)) {
            wq wqVar = this.b;
            wqVar.g(new j77(wqVar, ih6Var, e(y07Var, h77Var), (byte) 1));
        }
    }

    @Override
    public final void u(int i, h77 h77Var, ih6 ih6Var, y07 y07Var) {
        if (c(i, h77Var)) {
            wq wqVar = this.b;
            wqVar.g(new j77(wqVar, ih6Var, e(y07Var, h77Var), (byte) 0));
        }
    }

    @Override
    public final void w(int i, h77 h77Var, ih6 ih6Var, y07 y07Var, IOException iOException, boolean z) {
        if (c(i, h77Var)) {
            wq wqVar = this.b;
            wqVar.g(new kh(wqVar, ih6Var, e(y07Var, h77Var), iOException, z));
        }
    }

    @Override
    public final void x(int i, h77 h77Var, lo7 lo7Var) {
        if (c(i, h77Var)) {
            this.c.a(lo7Var);
        }
    }

    @Override
    public final void z(int i, h77 h77Var) {
        if (c(i, h77Var)) {
            this.c.b();
        }
    }
}
