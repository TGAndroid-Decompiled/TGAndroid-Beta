package defpackage;

import j$.util.Objects;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;
public final class ds2 implements c37, us3 {
    public final Integer a;
    public jp b;
    public ts3 c;
    public final fs2 d;

    public ds2(fs2 fs2Var, Integer num) {
        this.d = fs2Var;
        this.b = fs2Var.b(null);
        this.c = new ts3(fs2Var.d.c, 0, null);
        this.a = num;
    }

    @Override
    public final void I(int i, y27 y27Var) {
        if (a(i, y27Var)) {
            this.c.e();
        }
    }

    @Override
    public final void N(int i, y27 y27Var, tk2 tk2Var) {
        if (a(i, y27Var)) {
            this.c.a(tk2Var);
        }
    }

    @Override
    public final void O(int i, y27 y27Var, od6 od6Var, mw6 mw6Var, int i2) {
        if (a(i, y27Var)) {
            jp jpVar = this.b;
            jpVar.h(new zm(jpVar, od6Var, b(mw6Var, y27Var), i2, (byte) 5));
        }
    }

    public final boolean a(int i, y27 y27Var) {
        y27 y27Var2;
        Integer num = this.a;
        fs2 fs2Var = this.d;
        if (y27Var != null) {
            y27Var2 = fs2Var.u(num, y27Var);
            if (y27Var2 == null) {
                return false;
            }
        } else {
            y27Var2 = null;
        }
        int w = fs2Var.w(i, num);
        jp jpVar = this.b;
        if (jpVar.b != w || !Objects.equals((y27) jpVar.c, y27Var2)) {
            this.b = new jp((CopyOnWriteArrayList) fs2Var.c.d, w, y27Var2, (byte) 9);
        }
        ts3 ts3Var = this.c;
        if (ts3Var.a != w || !Objects.equals(ts3Var.b, y27Var2)) {
            this.c = new ts3(fs2Var.d.c, w, y27Var2);
            return true;
        }
        return true;
    }

    public final mw6 b(mw6 mw6Var, y27 y27Var) {
        long j = mw6Var.f;
        fs2 fs2Var = this.d;
        Integer num = this.a;
        long v = fs2Var.v(j, num);
        long j2 = mw6Var.g;
        long v2 = fs2Var.v(j2, num);
        if (v == j && v2 == j2) {
            return mw6Var;
        }
        return new mw6(mw6Var.a, mw6Var.b, mw6Var.c, mw6Var.d, mw6Var.e, v, v2);
    }

    @Override
    public final void h(int i, y27 y27Var, Exception exc) {
        if (a(i, y27Var)) {
            this.c.d(exc);
        }
    }

    @Override
    public final void j(int i, y27 y27Var, mw6 mw6Var) {
        if (a(i, y27Var)) {
            jp jpVar = this.b;
            jpVar.h(new wp6(jpVar, b(mw6Var, y27Var), (byte) 7));
        }
    }

    @Override
    public final void k(int i, y27 y27Var, mw6 mw6Var) {
        if (a(i, y27Var)) {
            jp jpVar = this.b;
            mw6 b = b(mw6Var, y27Var);
            y27 y27Var2 = (y27) jpVar.c;
            y27Var2.getClass();
            jpVar.h(new iv2(jpVar, y27Var2, b, (byte) 18));
        }
    }

    @Override
    public final void n(int i, y27 y27Var, int i2) {
        if (a(i, y27Var)) {
            this.c.c(i2);
        }
    }

    @Override
    public final void s(int i, y27 y27Var, od6 od6Var, mw6 mw6Var) {
        if (a(i, y27Var)) {
            jp jpVar = this.b;
            jpVar.h(new a37(jpVar, od6Var, b(mw6Var, y27Var), (byte) 1));
        }
    }

    @Override
    public final void u(int i, y27 y27Var, od6 od6Var, mw6 mw6Var) {
        if (a(i, y27Var)) {
            jp jpVar = this.b;
            jpVar.h(new a37(jpVar, od6Var, b(mw6Var, y27Var), (byte) 0));
        }
    }

    @Override
    public final void w(int i, y27 y27Var, od6 od6Var, mw6 mw6Var, IOException iOException, boolean z) {
        if (a(i, y27Var)) {
            jp jpVar = this.b;
            jpVar.h(new rf(jpVar, od6Var, b(mw6Var, y27Var), iOException, z));
        }
    }

    @Override
    public final void y(int i, y27 y27Var) {
        if (a(i, y27Var)) {
            this.c.b();
        }
    }
}
