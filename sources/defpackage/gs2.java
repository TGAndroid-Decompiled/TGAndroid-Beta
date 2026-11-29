package defpackage;

import j$.util.Objects;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;
public final class gs2 implements w17, vs3 {
    public final Integer a;
    public kq b;
    public us3 c;
    public final is2 d;

    public gs2(is2 is2Var, Integer num) {
        this.d = is2Var;
        this.b = is2Var.b(null);
        this.c = new us3(is2Var.d.c, 0, null);
        this.a = num;
    }

    @Override
    public final void I(int i, s17 s17Var) {
        if (a(i, s17Var)) {
            this.c.e();
        }
    }

    @Override
    public final void N(int i, s17 s17Var, yk2 yk2Var) {
        if (a(i, s17Var)) {
            this.c.a(yk2Var);
        }
    }

    @Override
    public final void O(int i, s17 s17Var, ic6 ic6Var, hv6 hv6Var, int i2) {
        if (a(i, s17Var)) {
            kq kqVar = this.b;
            kqVar.h(new ao(kqVar, ic6Var, b(hv6Var, s17Var), i2, (byte) 5));
        }
    }

    public final boolean a(int i, s17 s17Var) {
        s17 s17Var2;
        Integer num = this.a;
        is2 is2Var = this.d;
        if (s17Var != null) {
            s17Var2 = is2Var.u(num, s17Var);
            if (s17Var2 == null) {
                return false;
            }
        } else {
            s17Var2 = null;
        }
        int w = is2Var.w(i, num);
        kq kqVar = this.b;
        if (kqVar.b != w || !Objects.equals((s17) kqVar.c, s17Var2)) {
            this.b = new kq((CopyOnWriteArrayList) is2Var.c.d, w, s17Var2, (byte) 9);
        }
        us3 us3Var = this.c;
        if (us3Var.a != w || !Objects.equals(us3Var.b, s17Var2)) {
            this.c = new us3(is2Var.d.c, w, s17Var2);
            return true;
        }
        return true;
    }

    public final hv6 b(hv6 hv6Var, s17 s17Var) {
        long j = hv6Var.f;
        is2 is2Var = this.d;
        Integer num = this.a;
        long v = is2Var.v(j, num);
        long j2 = hv6Var.g;
        long v2 = is2Var.v(j2, num);
        if (v == j && v2 == j2) {
            return hv6Var;
        }
        return new hv6(hv6Var.a, hv6Var.b, hv6Var.c, hv6Var.d, hv6Var.e, v, v2);
    }

    @Override
    public final void i(int i, s17 s17Var, Exception exc) {
        if (a(i, s17Var)) {
            this.c.d(exc);
        }
    }

    @Override
    public final void j(int i, s17 s17Var, hv6 hv6Var) {
        if (a(i, s17Var)) {
            kq kqVar = this.b;
            kqVar.h(new qo6(kqVar, b(hv6Var, s17Var), (byte) 7));
        }
    }

    @Override
    public final void k(int i, s17 s17Var, hv6 hv6Var) {
        if (a(i, s17Var)) {
            kq kqVar = this.b;
            hv6 b = b(hv6Var, s17Var);
            s17 s17Var2 = (s17) kqVar.c;
            s17Var2.getClass();
            kqVar.h(new kv2(kqVar, s17Var2, b, (byte) 18));
        }
    }

    @Override
    public final void n(int i, s17 s17Var, int i2) {
        if (a(i, s17Var)) {
            this.c.c(i2);
        }
    }

    @Override
    public final void s(int i, s17 s17Var, ic6 ic6Var, hv6 hv6Var) {
        if (a(i, s17Var)) {
            kq kqVar = this.b;
            kqVar.h(new u17(kqVar, ic6Var, b(hv6Var, s17Var), (byte) 1));
        }
    }

    @Override
    public final void u(int i, s17 s17Var, ic6 ic6Var, hv6 hv6Var) {
        if (a(i, s17Var)) {
            kq kqVar = this.b;
            kqVar.h(new u17(kqVar, ic6Var, b(hv6Var, s17Var), (byte) 0));
        }
    }

    @Override
    public final void w(int i, s17 s17Var, ic6 ic6Var, hv6 hv6Var, IOException iOException, boolean z) {
        if (a(i, s17Var)) {
            kq kqVar = this.b;
            kqVar.h(new sg(kqVar, ic6Var, b(hv6Var, s17Var), iOException, z));
        }
    }

    @Override
    public final void y(int i, s17 s17Var) {
        if (a(i, s17Var)) {
            this.c.b();
        }
    }
}
