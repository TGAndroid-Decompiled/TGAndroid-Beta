package defpackage;

import j$.util.Objects;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;
public final class vs2 implements v37, ot3 {
    public final Integer a;
    public wp b;
    public nt3 c;
    public final xs2 d;

    public vs2(xs2 xs2Var, Integer num) {
        this.d = xs2Var;
        this.b = xs2Var.b(null);
        this.c = new nt3(xs2Var.d.c, 0, null);
        this.a = num;
    }

    @Override
    public final void I(int i, r37 r37Var) {
        if (a(i, r37Var)) {
            this.c.e();
        }
    }

    @Override
    public final void N(int i, r37 r37Var, gl2 gl2Var) {
        if (a(i, r37Var)) {
            this.c.a(gl2Var);
        }
    }

    @Override
    public final void O(int i, r37 r37Var, ie6 ie6Var, fx6 fx6Var, int i2) {
        if (a(i, r37Var)) {
            wp wpVar = this.b;
            wpVar.h(new mn(wpVar, ie6Var, b(fx6Var, r37Var), i2, (byte) 5));
        }
    }

    public final boolean a(int i, r37 r37Var) {
        r37 r37Var2;
        Integer num = this.a;
        xs2 xs2Var = this.d;
        if (r37Var != null) {
            r37Var2 = xs2Var.u(num, r37Var);
            if (r37Var2 == null) {
                return false;
            }
        } else {
            r37Var2 = null;
        }
        int w = xs2Var.w(i, num);
        wp wpVar = this.b;
        if (wpVar.b != w || !Objects.equals((r37) wpVar.c, r37Var2)) {
            this.b = new wp((CopyOnWriteArrayList) xs2Var.c.d, w, r37Var2, (byte) 9);
        }
        nt3 nt3Var = this.c;
        if (nt3Var.a != w || !Objects.equals(nt3Var.b, r37Var2)) {
            this.c = new nt3(xs2Var.d.c, w, r37Var2);
            return true;
        }
        return true;
    }

    public final fx6 b(fx6 fx6Var, r37 r37Var) {
        long j = fx6Var.f;
        xs2 xs2Var = this.d;
        Integer num = this.a;
        long v = xs2Var.v(j, num);
        long j2 = fx6Var.g;
        long v2 = xs2Var.v(j2, num);
        if (v == j && v2 == j2) {
            return fx6Var;
        }
        return new fx6(fx6Var.a, fx6Var.b, fx6Var.c, fx6Var.d, fx6Var.e, v, v2);
    }

    @Override
    public final void h(int i, r37 r37Var, Exception exc) {
        if (a(i, r37Var)) {
            this.c.d(exc);
        }
    }

    @Override
    public final void j(int i, r37 r37Var, fx6 fx6Var) {
        if (a(i, r37Var)) {
            wp wpVar = this.b;
            wpVar.h(new pq6(wpVar, b(fx6Var, r37Var), (byte) 7));
        }
    }

    @Override
    public final void k(int i, r37 r37Var, fx6 fx6Var) {
        if (a(i, r37Var)) {
            wp wpVar = this.b;
            fx6 b = b(fx6Var, r37Var);
            r37 r37Var2 = (r37) wpVar.c;
            r37Var2.getClass();
            wpVar.h(new bw2(wpVar, r37Var2, b, (byte) 18));
        }
    }

    @Override
    public final void n(int i, r37 r37Var, int i2) {
        if (a(i, r37Var)) {
            this.c.c(i2);
        }
    }

    @Override
    public final void s(int i, r37 r37Var, ie6 ie6Var, fx6 fx6Var) {
        if (a(i, r37Var)) {
            wp wpVar = this.b;
            wpVar.h(new t37(wpVar, ie6Var, b(fx6Var, r37Var), (byte) 1));
        }
    }

    @Override
    public final void u(int i, r37 r37Var, ie6 ie6Var, fx6 fx6Var) {
        if (a(i, r37Var)) {
            wp wpVar = this.b;
            wpVar.h(new t37(wpVar, ie6Var, b(fx6Var, r37Var), (byte) 0));
        }
    }

    @Override
    public final void w(int i, r37 r37Var, ie6 ie6Var, fx6 fx6Var, IOException iOException, boolean z) {
        if (a(i, r37Var)) {
            wp wpVar = this.b;
            wpVar.h(new zf(wpVar, ie6Var, b(fx6Var, r37Var), iOException, z));
        }
    }

    @Override
    public final void y(int i, r37 r37Var) {
        if (a(i, r37Var)) {
            this.c.b();
        }
    }
}
