package defpackage;

import android.util.Pair;
import java.util.List;
public final class ij5 implements w94 {
    public final byte a;
    public final spa b;
    public y94 c;
    public w94 d;
    public Pair e;
    public final w94 f;

    public ij5(int i, byte b) {
        b06 b06Var;
        hj5 hj5Var;
        this.a = b;
        switch (b) {
            case 1:
                this.b = new spa(65496, 2, "image/jpeg");
                if ((i & 1) == 0) {
                    b06Var = new b06();
                } else {
                    b06Var = null;
                }
                this.f = b06Var;
                return;
            default:
                this.b = new spa(-1, -1, "image/heif");
                if ((i & 1) != 0) {
                    hj5Var = null;
                } else {
                    hj5Var = new hj5();
                }
                this.f = hj5Var;
                return;
        }
    }

    @Override
    public final w94 a() {
        byte b = this.a;
        return this;
    }

    @Override
    public final int b(x94 x94Var, d31 d31Var) {
        byte b = this.a;
        w94 w94Var = this.b;
        boolean z = true;
        w94 w94Var2 = this.f;
        switch (b) {
            case 0:
                w94 w94Var3 = this.d;
                if (w94Var3 == null) {
                    w94 w94Var4 = (hj5) w94Var2;
                    if (w94Var3 != null) {
                        z = false;
                    }
                    a7i.q(z);
                    w94Var4.getClass();
                    if (w94Var4.c(x94Var)) {
                        w94Var = w94Var4;
                    }
                    this.d = w94Var;
                    ((ec3) x94Var).f = 0;
                    Pair pair = this.e;
                    if (pair != null) {
                        w94Var.d(((Long) pair.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    w94 w94Var5 = this.d;
                    y94 y94Var = this.c;
                    y94Var.getClass();
                    w94Var5.f(y94Var);
                }
                return this.d.b(x94Var, d31Var);
            default:
                w94 w94Var6 = this.d;
                if (w94Var6 == null) {
                    w94 w94Var7 = (b06) w94Var2;
                    if (w94Var6 != null) {
                        z = false;
                    }
                    a7i.q(z);
                    w94Var7.getClass();
                    if (w94Var7.c(x94Var)) {
                        w94Var = w94Var7;
                    }
                    this.d = w94Var;
                    ((ec3) x94Var).f = 0;
                    Pair pair2 = this.e;
                    if (pair2 != null) {
                        w94Var.d(((Long) pair2.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    w94 w94Var8 = this.d;
                    y94 y94Var2 = this.c;
                    y94Var2.getClass();
                    w94Var8.f(y94Var2);
                }
                return this.d.b(x94Var, d31Var);
        }
    }

    @Override
    public final boolean c(x94 x94Var) {
        byte b = this.a;
        w94 w94Var = this.f;
        switch (b) {
            case 0:
                if (((hj5) w94Var) != null && wyh.a((ec3) x94Var, true)) {
                    return true;
                }
                ec3 ec3Var = (ec3) x94Var;
                ec3Var.f = 0;
                return wyh.a(ec3Var, false);
            default:
                b06 b06Var = (b06) w94Var;
                if (b06Var != null && b06Var.c(x94Var)) {
                    return true;
                }
                ((ec3) x94Var).f = 0;
                return this.b.c(x94Var);
        }
    }

    @Override
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                w94 w94Var = this.d;
                if (w94Var != null) {
                    w94Var.d(j, j2);
                    return;
                } else {
                    this.e = Pair.create(Long.valueOf(j), Long.valueOf(j2));
                    return;
                }
            default:
                w94 w94Var2 = this.d;
                if (w94Var2 != null) {
                    w94Var2.d(j, j2);
                    return;
                } else {
                    this.e = Pair.create(Long.valueOf(j), Long.valueOf(j2));
                    return;
                }
        }
    }

    @Override
    public final List e() {
        byte b = this.a;
        mp4 mp4Var = vr5.b;
        return wd9.e;
    }

    @Override
    public final void f(y94 y94Var) {
        byte b = this.a;
        spa spaVar = this.b;
        w94 w94Var = this.f;
        switch (b) {
            case 0:
                this.c = y94Var;
                if (((hj5) w94Var) == null) {
                    this.d = spaVar;
                    spaVar.f(y94Var);
                    return;
                }
                return;
            default:
                this.c = y94Var;
                if (((b06) w94Var) == null) {
                    this.d = spaVar;
                    spaVar.f(y94Var);
                    return;
                }
                return;
        }
    }

    @Override
    public final void release() {
        byte b = this.a;
        w94 w94Var = this.f;
        switch (b) {
            case 0:
                hj5 hj5Var = (hj5) w94Var;
                if (hj5Var != null) {
                    hj5Var.release();
                    return;
                }
                return;
            default:
                b06 b06Var = (b06) w94Var;
                if (b06Var != null) {
                    b06Var.release();
                    return;
                }
                return;
        }
    }
}
