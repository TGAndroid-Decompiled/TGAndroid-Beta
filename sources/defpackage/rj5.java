package defpackage;

import android.util.Pair;
import java.util.List;
public final class rj5 implements fa4 {
    public final byte a;
    public final bsa b;
    public ha4 c;
    public fa4 d;
    public Pair e;
    public final fa4 f;

    public rj5(int i, byte b) {
        l06 l06Var;
        qj5 qj5Var;
        this.a = b;
        switch (b) {
            case 1:
                this.b = new bsa(65496, 2, "image/jpeg");
                if ((i & 1) == 0) {
                    l06Var = new l06();
                } else {
                    l06Var = null;
                }
                this.f = l06Var;
                return;
            default:
                this.b = new bsa(-1, -1, "image/heif");
                if ((i & 1) != 0) {
                    qj5Var = null;
                } else {
                    qj5Var = new qj5();
                }
                this.f = qj5Var;
                return;
        }
    }

    @Override
    public final fa4 a() {
        byte b = this.a;
        return this;
    }

    @Override
    public final int b(ga4 ga4Var, t21 t21Var) {
        byte b = this.a;
        fa4 fa4Var = this.b;
        boolean z = true;
        fa4 fa4Var2 = this.f;
        switch (b) {
            case 0:
                fa4 fa4Var3 = this.d;
                if (fa4Var3 == null) {
                    fa4 fa4Var4 = (qj5) fa4Var2;
                    if (fa4Var3 != null) {
                        z = false;
                    }
                    w2f.p(z);
                    fa4Var4.getClass();
                    if (fa4Var4.c(ga4Var)) {
                        fa4Var = fa4Var4;
                    }
                    this.d = fa4Var;
                    ((bd3) ga4Var).f = 0;
                    Pair pair = this.e;
                    if (pair != null) {
                        fa4Var.d(((Long) pair.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    fa4 fa4Var5 = this.d;
                    ha4 ha4Var = this.c;
                    ha4Var.getClass();
                    fa4Var5.f(ha4Var);
                }
                return this.d.b(ga4Var, t21Var);
            default:
                fa4 fa4Var6 = this.d;
                if (fa4Var6 == null) {
                    fa4 fa4Var7 = (l06) fa4Var2;
                    if (fa4Var6 != null) {
                        z = false;
                    }
                    w2f.p(z);
                    fa4Var7.getClass();
                    if (fa4Var7.c(ga4Var)) {
                        fa4Var = fa4Var7;
                    }
                    this.d = fa4Var;
                    ((bd3) ga4Var).f = 0;
                    Pair pair2 = this.e;
                    if (pair2 != null) {
                        fa4Var.d(((Long) pair2.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    fa4 fa4Var8 = this.d;
                    ha4 ha4Var2 = this.c;
                    ha4Var2.getClass();
                    fa4Var8.f(ha4Var2);
                }
                return this.d.b(ga4Var, t21Var);
        }
    }

    @Override
    public final boolean c(ga4 ga4Var) {
        byte b = this.a;
        fa4 fa4Var = this.f;
        switch (b) {
            case 0:
                if (((qj5) fa4Var) != null && ave.a((bd3) ga4Var, true)) {
                    return true;
                }
                bd3 bd3Var = (bd3) ga4Var;
                bd3Var.f = 0;
                return ave.a(bd3Var, false);
            default:
                l06 l06Var = (l06) fa4Var;
                if (l06Var != null && l06Var.c(ga4Var)) {
                    return true;
                }
                ((bd3) ga4Var).f = 0;
                return this.b.c(ga4Var);
        }
    }

    @Override
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                fa4 fa4Var = this.d;
                if (fa4Var != null) {
                    fa4Var.d(j, j2);
                    return;
                } else {
                    this.e = Pair.create(Long.valueOf(j), Long.valueOf(j2));
                    return;
                }
            default:
                fa4 fa4Var2 = this.d;
                if (fa4Var2 != null) {
                    fa4Var2.d(j, j2);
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
        hs5 hs5Var = js5.b;
        return te9.e;
    }

    @Override
    public final void f(ha4 ha4Var) {
        byte b = this.a;
        bsa bsaVar = this.b;
        fa4 fa4Var = this.f;
        switch (b) {
            case 0:
                this.c = ha4Var;
                if (((qj5) fa4Var) == null) {
                    this.d = bsaVar;
                    bsaVar.f(ha4Var);
                    return;
                }
                return;
            default:
                this.c = ha4Var;
                if (((l06) fa4Var) == null) {
                    this.d = bsaVar;
                    bsaVar.f(ha4Var);
                    return;
                }
                return;
        }
    }

    @Override
    public final void release() {
        byte b = this.a;
        fa4 fa4Var = this.f;
        switch (b) {
            case 0:
                qj5 qj5Var = (qj5) fa4Var;
                if (qj5Var != null) {
                    qj5Var.release();
                    return;
                }
                return;
            default:
                l06 l06Var = (l06) fa4Var;
                if (l06Var != null) {
                    l06Var.release();
                    return;
                }
                return;
        }
    }
}
