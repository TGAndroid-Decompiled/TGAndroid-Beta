package defpackage;

import j$.util.Objects;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;
public final class vs2 implements w37, ot3 {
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
    public final void I(int i, s37 s37Var) {
        if (a(i, s37Var)) {
            this.c.e();
        }
    }

    @Override
    public final void N(int i, s37 s37Var, gl2 gl2Var) {
        if (a(i, s37Var)) {
            this.c.a(gl2Var);
        }
    }

    @Override
    public final void O(int i, s37 s37Var, je6 je6Var, gx6 gx6Var, int i2) {
        if (a(i, s37Var)) {
            wp wpVar = this.b;
            wpVar.h(new mn(wpVar, je6Var, b(gx6Var, s37Var), i2, (byte) 5));
        }
    }

    public final boolean a(int i, s37 s37Var) {
        s37 s37Var2;
        Integer num = this.a;
        xs2 xs2Var = this.d;
        if (s37Var != null) {
            s37Var2 = xs2Var.u(num, s37Var);
            if (s37Var2 == null) {
                return false;
            }
        } else {
            s37Var2 = null;
        }
        int w = xs2Var.w(i, num);
        wp wpVar = this.b;
        if (wpVar.b != w || !Objects.equals((s37) wpVar.c, s37Var2)) {
            this.b = new wp((CopyOnWriteArrayList) xs2Var.c.d, w, s37Var2, (byte) 9);
        }
        nt3 nt3Var = this.c;
        if (nt3Var.a != w || !Objects.equals(nt3Var.b, s37Var2)) {
            this.c = new nt3(xs2Var.d.c, w, s37Var2);
            return true;
        }
        return true;
    }

    public final gx6 b(gx6 gx6Var, s37 s37Var) {
        long j = gx6Var.f;
        xs2 xs2Var = this.d;
        Integer num = this.a;
        long v = xs2Var.v(j, num);
        long j2 = gx6Var.g;
        long v2 = xs2Var.v(j2, num);
        if (v == j && v2 == j2) {
            return gx6Var;
        }
        return new gx6(gx6Var.a, gx6Var.b, gx6Var.c, gx6Var.d, gx6Var.e, v, v2);
    }

    @Override
    public final void h(int i, s37 s37Var, Exception exc) {
        if (a(i, s37Var)) {
            this.c.d(exc);
        }
    }

    @Override
    public final void j(int i, s37 s37Var, gx6 gx6Var) {
        if (a(i, s37Var)) {
            wp wpVar = this.b;
            wpVar.h(new qq6(wpVar, b(gx6Var, s37Var), (byte) 7));
        }
    }

    @Override
    public final void k(int i, s37 s37Var, gx6 gx6Var) {
        if (a(i, s37Var)) {
            wp wpVar = this.b;
            gx6 b = b(gx6Var, s37Var);
            s37 s37Var2 = (s37) wpVar.c;
            s37Var2.getClass();
            wpVar.h(new bw2(wpVar, s37Var2, b, (byte) 18));
        }
    }

    @Override
    public final void n(int i, s37 s37Var, int i2) {
        if (a(i, s37Var)) {
            this.c.c(i2);
        }
    }

    @Override
    public final void s(int i, s37 s37Var, je6 je6Var, gx6 gx6Var) {
        if (a(i, s37Var)) {
            wp wpVar = this.b;
            wpVar.h(new u37(wpVar, je6Var, b(gx6Var, s37Var), (byte) 1));
        }
    }

    @Override
    public final void u(int i, s37 s37Var, je6 je6Var, gx6 gx6Var) {
        if (a(i, s37Var)) {
            wp wpVar = this.b;
            wpVar.h(new u37(wpVar, je6Var, b(gx6Var, s37Var), (byte) 0));
        }
    }

    @Override
    public final void w(int i, s37 s37Var, je6 je6Var, gx6 gx6Var, IOException iOException, boolean z) {
        if (a(i, s37Var)) {
            wp wpVar = this.b;
            wpVar.h(new zf(wpVar, je6Var, b(gx6Var, s37Var), iOException, z));
        }
    }

    @Override
    public final void y(int i, s37 s37Var) {
        if (a(i, s37Var)) {
            this.c.b();
        }
    }
}
