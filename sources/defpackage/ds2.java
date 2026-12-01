package defpackage;

import j$.util.Objects;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;
public final class ds2 implements d37, vs3 {
    public final Integer a;
    public jp b;
    public us3 c;
    public final fs2 d;

    public ds2(fs2 fs2Var, Integer num) {
        this.d = fs2Var;
        this.b = fs2Var.b(null);
        this.c = new us3(fs2Var.d.c, 0, null);
        this.a = num;
    }

    @Override
    public final void I(int i, z27 z27Var) {
        if (a(i, z27Var)) {
            this.c.e();
        }
    }

    @Override
    public final void N(int i, z27 z27Var, tk2 tk2Var) {
        if (a(i, z27Var)) {
            this.c.a(tk2Var);
        }
    }

    @Override
    public final void O(int i, z27 z27Var, pd6 pd6Var, nw6 nw6Var, int i2) {
        if (a(i, z27Var)) {
            jp jpVar = this.b;
            jpVar.h(new zm(jpVar, pd6Var, b(nw6Var, z27Var), i2, (byte) 5));
        }
    }

    public final boolean a(int i, z27 z27Var) {
        z27 z27Var2;
        Integer num = this.a;
        fs2 fs2Var = this.d;
        if (z27Var != null) {
            z27Var2 = fs2Var.u(num, z27Var);
            if (z27Var2 == null) {
                return false;
            }
        } else {
            z27Var2 = null;
        }
        int w = fs2Var.w(i, num);
        jp jpVar = this.b;
        if (jpVar.b != w || !Objects.equals((z27) jpVar.c, z27Var2)) {
            this.b = new jp((CopyOnWriteArrayList) fs2Var.c.d, w, z27Var2, (byte) 9);
        }
        us3 us3Var = this.c;
        if (us3Var.a != w || !Objects.equals(us3Var.b, z27Var2)) {
            this.c = new us3(fs2Var.d.c, w, z27Var2);
            return true;
        }
        return true;
    }

    public final nw6 b(nw6 nw6Var, z27 z27Var) {
        long j = nw6Var.f;
        fs2 fs2Var = this.d;
        Integer num = this.a;
        long v = fs2Var.v(j, num);
        long j2 = nw6Var.g;
        long v2 = fs2Var.v(j2, num);
        if (v == j && v2 == j2) {
            return nw6Var;
        }
        return new nw6(nw6Var.a, nw6Var.b, nw6Var.c, nw6Var.d, nw6Var.e, v, v2);
    }

    @Override
    public final void h(int i, z27 z27Var, Exception exc) {
        if (a(i, z27Var)) {
            this.c.d(exc);
        }
    }

    @Override
    public final void j(int i, z27 z27Var, nw6 nw6Var) {
        if (a(i, z27Var)) {
            jp jpVar = this.b;
            jpVar.h(new xp6(jpVar, b(nw6Var, z27Var), (byte) 7));
        }
    }

    @Override
    public final void k(int i, z27 z27Var, nw6 nw6Var) {
        if (a(i, z27Var)) {
            jp jpVar = this.b;
            nw6 b = b(nw6Var, z27Var);
            z27 z27Var2 = (z27) jpVar.c;
            z27Var2.getClass();
            jpVar.h(new iv2(jpVar, z27Var2, b, (byte) 18));
        }
    }

    @Override
    public final void n(int i, z27 z27Var, int i2) {
        if (a(i, z27Var)) {
            this.c.c(i2);
        }
    }

    @Override
    public final void s(int i, z27 z27Var, pd6 pd6Var, nw6 nw6Var) {
        if (a(i, z27Var)) {
            jp jpVar = this.b;
            jpVar.h(new b37(jpVar, pd6Var, b(nw6Var, z27Var), (byte) 1));
        }
    }

    @Override
    public final void u(int i, z27 z27Var, pd6 pd6Var, nw6 nw6Var) {
        if (a(i, z27Var)) {
            jp jpVar = this.b;
            jpVar.h(new b37(jpVar, pd6Var, b(nw6Var, z27Var), (byte) 0));
        }
    }

    @Override
    public final void w(int i, z27 z27Var, pd6 pd6Var, nw6 nw6Var, IOException iOException, boolean z) {
        if (a(i, z27Var)) {
            jp jpVar = this.b;
            jpVar.h(new rf(jpVar, pd6Var, b(nw6Var, z27Var), iOException, z));
        }
    }

    @Override
    public final void y(int i, z27 z27Var) {
        if (a(i, z27Var)) {
            this.c.b();
        }
    }
}
