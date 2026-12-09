package defpackage;

import j$.util.Objects;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;
public final class ft2 implements r57, yt3 {
    public final Integer a;
    public jq b;
    public xt3 c;
    public final ht2 d;

    public ft2(ht2 ht2Var, Integer num) {
        this.d = ht2Var;
        this.b = ht2Var.b(null);
        this.c = new xt3(ht2Var.d.c, 0, null);
        this.a = num;
    }

    @Override
    public final void I(int i, n57 n57Var) {
        if (b(i, n57Var)) {
            this.c.e();
        }
    }

    @Override
    public final void N(int i, n57 n57Var, pl2 pl2Var) {
        if (b(i, n57Var)) {
            this.c.a(pl2Var);
        }
    }

    @Override
    public final void O(int i, n57 n57Var, eg6 eg6Var, cz6 cz6Var, int i2) {
        if (b(i, n57Var)) {
            jq jqVar = this.b;
            jqVar.h(new zn(jqVar, eg6Var, c(cz6Var, n57Var), i2, (byte) 5));
        }
    }

    @Override
    public final void a(int i, n57 n57Var, Exception exc) {
        if (b(i, n57Var)) {
            this.c.d(exc);
        }
    }

    public final boolean b(int i, n57 n57Var) {
        n57 n57Var2;
        Integer num = this.a;
        ht2 ht2Var = this.d;
        if (n57Var != null) {
            n57Var2 = ht2Var.u(num, n57Var);
            if (n57Var2 == null) {
                return false;
            }
        } else {
            n57Var2 = null;
        }
        int w = ht2Var.w(i, num);
        jq jqVar = this.b;
        if (jqVar.b != w || !Objects.equals((n57) jqVar.c, n57Var2)) {
            this.b = new jq((CopyOnWriteArrayList) ht2Var.c.d, w, n57Var2, (byte) 9);
        }
        xt3 xt3Var = this.c;
        if (xt3Var.a != w || !Objects.equals(xt3Var.b, n57Var2)) {
            this.c = new xt3(ht2Var.d.c, w, n57Var2);
            return true;
        }
        return true;
    }

    public final cz6 c(cz6 cz6Var, n57 n57Var) {
        long j = cz6Var.f;
        ht2 ht2Var = this.d;
        Integer num = this.a;
        long v = ht2Var.v(j, num);
        long j2 = cz6Var.g;
        long v2 = ht2Var.v(j2, num);
        if (v == j && v2 == j2) {
            return cz6Var;
        }
        return new cz6(cz6Var.a, cz6Var.b, cz6Var.c, cz6Var.d, cz6Var.e, v, v2);
    }

    @Override
    public final void j(int i, n57 n57Var, cz6 cz6Var) {
        if (b(i, n57Var)) {
            jq jqVar = this.b;
            jqVar.h(new ns6(jqVar, c(cz6Var, n57Var), (byte) 7));
        }
    }

    @Override
    public final void k(int i, n57 n57Var, cz6 cz6Var) {
        if (b(i, n57Var)) {
            jq jqVar = this.b;
            cz6 c = c(cz6Var, n57Var);
            n57 n57Var2 = (n57) jqVar.c;
            n57Var2.getClass();
            jqVar.h(new lw2(jqVar, n57Var2, c, (byte) 18));
        }
    }

    @Override
    public final void n(int i, n57 n57Var, int i2) {
        if (b(i, n57Var)) {
            this.c.c(i2);
        }
    }

    @Override
    public final void s(int i, n57 n57Var, eg6 eg6Var, cz6 cz6Var) {
        if (b(i, n57Var)) {
            jq jqVar = this.b;
            jqVar.h(new p57(jqVar, eg6Var, c(cz6Var, n57Var), (byte) 1));
        }
    }

    @Override
    public final void u(int i, n57 n57Var, eg6 eg6Var, cz6 cz6Var) {
        if (b(i, n57Var)) {
            jq jqVar = this.b;
            jqVar.h(new p57(jqVar, eg6Var, c(cz6Var, n57Var), (byte) 0));
        }
    }

    @Override
    public final void w(int i, n57 n57Var, eg6 eg6Var, cz6 cz6Var, IOException iOException, boolean z) {
        if (b(i, n57Var)) {
            jq jqVar = this.b;
            jqVar.h(new mg(jqVar, eg6Var, c(cz6Var, n57Var), iOException, z));
        }
    }

    @Override
    public final void y(int i, n57 n57Var) {
        if (b(i, n57Var)) {
            this.c.b();
        }
    }
}
