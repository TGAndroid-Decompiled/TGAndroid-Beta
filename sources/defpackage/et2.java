package defpackage;

import j$.util.Objects;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;
public final class et2 implements f57, wt3 {
    public final Integer a;
    public jq b;
    public vt3 c;
    public final gt2 d;

    public et2(gt2 gt2Var, Integer num) {
        this.d = gt2Var;
        this.b = gt2Var.b(null);
        this.c = new vt3(gt2Var.d.c, 0, null);
        this.a = num;
    }

    @Override
    public final void I(int i, b57 b57Var) {
        if (b(i, b57Var)) {
            this.c.e();
        }
    }

    @Override
    public final void N(int i, b57 b57Var, pl2 pl2Var) {
        if (b(i, b57Var)) {
            this.c.a(pl2Var);
        }
    }

    @Override
    public final void O(int i, b57 b57Var, dg6 dg6Var, qy6 qy6Var, int i2) {
        if (b(i, b57Var)) {
            jq jqVar = this.b;
            jqVar.h(new zn(jqVar, dg6Var, c(qy6Var, b57Var), i2, (byte) 5));
        }
    }

    @Override
    public final void a(int i, b57 b57Var, Exception exc) {
        if (b(i, b57Var)) {
            this.c.d(exc);
        }
    }

    public final boolean b(int i, b57 b57Var) {
        b57 b57Var2;
        Integer num = this.a;
        gt2 gt2Var = this.d;
        if (b57Var != null) {
            b57Var2 = gt2Var.u(num, b57Var);
            if (b57Var2 == null) {
                return false;
            }
        } else {
            b57Var2 = null;
        }
        int w = gt2Var.w(i, num);
        jq jqVar = this.b;
        if (jqVar.b != w || !Objects.equals((b57) jqVar.c, b57Var2)) {
            this.b = new jq((CopyOnWriteArrayList) gt2Var.c.d, w, b57Var2, (byte) 9);
        }
        vt3 vt3Var = this.c;
        if (vt3Var.a != w || !Objects.equals(vt3Var.b, b57Var2)) {
            this.c = new vt3(gt2Var.d.c, w, b57Var2);
            return true;
        }
        return true;
    }

    public final qy6 c(qy6 qy6Var, b57 b57Var) {
        long j = qy6Var.f;
        gt2 gt2Var = this.d;
        Integer num = this.a;
        long v = gt2Var.v(j, num);
        long j2 = qy6Var.g;
        long v2 = gt2Var.v(j2, num);
        if (v == j && v2 == j2) {
            return qy6Var;
        }
        return new qy6(qy6Var.a, qy6Var.b, qy6Var.c, qy6Var.d, qy6Var.e, v, v2);
    }

    @Override
    public final void j(int i, b57 b57Var, qy6 qy6Var) {
        if (b(i, b57Var)) {
            jq jqVar = this.b;
            jqVar.h(new ms6(jqVar, c(qy6Var, b57Var), (byte) 7));
        }
    }

    @Override
    public final void k(int i, b57 b57Var, qy6 qy6Var) {
        if (b(i, b57Var)) {
            jq jqVar = this.b;
            qy6 c = c(qy6Var, b57Var);
            b57 b57Var2 = (b57) jqVar.c;
            b57Var2.getClass();
            jqVar.h(new jw2(jqVar, b57Var2, c, (byte) 18));
        }
    }

    @Override
    public final void n(int i, b57 b57Var, int i2) {
        if (b(i, b57Var)) {
            this.c.c(i2);
        }
    }

    @Override
    public final void s(int i, b57 b57Var, dg6 dg6Var, qy6 qy6Var) {
        if (b(i, b57Var)) {
            jq jqVar = this.b;
            jqVar.h(new d57(jqVar, dg6Var, c(qy6Var, b57Var), (byte) 1));
        }
    }

    @Override
    public final void u(int i, b57 b57Var, dg6 dg6Var, qy6 qy6Var) {
        if (b(i, b57Var)) {
            jq jqVar = this.b;
            jqVar.h(new d57(jqVar, dg6Var, c(qy6Var, b57Var), (byte) 0));
        }
    }

    @Override
    public final void w(int i, b57 b57Var, dg6 dg6Var, qy6 qy6Var, IOException iOException, boolean z) {
        if (b(i, b57Var)) {
            jq jqVar = this.b;
            jqVar.h(new lg(jqVar, dg6Var, c(qy6Var, b57Var), iOException, z));
        }
    }

    @Override
    public final void y(int i, b57 b57Var) {
        if (b(i, b57Var)) {
            this.c.b();
        }
    }
}
