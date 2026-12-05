package defpackage;

import android.util.Pair;
import java.util.List;
public final class ak5 implements ea4 {
    public final byte a;
    public final nta b;
    public ga4 c;
    public ea4 d;
    public Pair e;
    public final ea4 f;

    public ak5(int i, byte b) {
        v06 v06Var;
        zj5 zj5Var;
        this.a = b;
        switch (b) {
            case 1:
                this.b = new nta(65496, 2, "image/jpeg");
                if ((i & 1) == 0) {
                    v06Var = new v06();
                } else {
                    v06Var = null;
                }
                this.f = v06Var;
                return;
            default:
                this.b = new nta(-1, -1, "image/heif");
                if ((i & 1) != 0) {
                    zj5Var = null;
                } else {
                    zj5Var = new zj5();
                }
                this.f = zj5Var;
                return;
        }
    }

    @Override
    public final ea4 a() {
        byte b = this.a;
        return this;
    }

    @Override
    public final int b(fa4 fa4Var, u21 u21Var) {
        byte b = this.a;
        ea4 ea4Var = this.b;
        boolean z = true;
        ea4 ea4Var2 = this.f;
        switch (b) {
            case 0:
                ea4 ea4Var3 = this.d;
                if (ea4Var3 == null) {
                    ea4 ea4Var4 = (zj5) ea4Var2;
                    if (ea4Var3 != null) {
                        z = false;
                    }
                    q4f.p(z);
                    ea4Var4.getClass();
                    if (ea4Var4.c(fa4Var)) {
                        ea4Var = ea4Var4;
                    }
                    this.d = ea4Var;
                    ((bd3) fa4Var).f = 0;
                    Pair pair = this.e;
                    if (pair != null) {
                        ea4Var.d(((Long) pair.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    ea4 ea4Var5 = this.d;
                    ga4 ga4Var = this.c;
                    ga4Var.getClass();
                    ea4Var5.f(ga4Var);
                }
                return this.d.b(fa4Var, u21Var);
            default:
                ea4 ea4Var6 = this.d;
                if (ea4Var6 == null) {
                    ea4 ea4Var7 = (v06) ea4Var2;
                    if (ea4Var6 != null) {
                        z = false;
                    }
                    q4f.p(z);
                    ea4Var7.getClass();
                    if (ea4Var7.c(fa4Var)) {
                        ea4Var = ea4Var7;
                    }
                    this.d = ea4Var;
                    ((bd3) fa4Var).f = 0;
                    Pair pair2 = this.e;
                    if (pair2 != null) {
                        ea4Var.d(((Long) pair2.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    ea4 ea4Var8 = this.d;
                    ga4 ga4Var2 = this.c;
                    ga4Var2.getClass();
                    ea4Var8.f(ga4Var2);
                }
                return this.d.b(fa4Var, u21Var);
        }
    }

    @Override
    public final boolean c(fa4 fa4Var) {
        byte b = this.a;
        ea4 ea4Var = this.f;
        switch (b) {
            case 0:
                if (((zj5) ea4Var) != null && qwe.a((bd3) fa4Var, true)) {
                    return true;
                }
                bd3 bd3Var = (bd3) fa4Var;
                bd3Var.f = 0;
                return qwe.a(bd3Var, false);
            default:
                v06 v06Var = (v06) ea4Var;
                if (v06Var != null && v06Var.c(fa4Var)) {
                    return true;
                }
                ((bd3) fa4Var).f = 0;
                return this.b.c(fa4Var);
        }
    }

    @Override
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                ea4 ea4Var = this.d;
                if (ea4Var != null) {
                    ea4Var.d(j, j2);
                    return;
                } else {
                    this.e = Pair.create(Long.valueOf(j), Long.valueOf(j2));
                    return;
                }
            default:
                ea4 ea4Var2 = this.d;
                if (ea4Var2 != null) {
                    ea4Var2.d(j, j2);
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
        ps5 ps5Var = rs5.b;
        return yf9.e;
    }

    @Override
    public final void f(ga4 ga4Var) {
        byte b = this.a;
        nta ntaVar = this.b;
        ea4 ea4Var = this.f;
        switch (b) {
            case 0:
                this.c = ga4Var;
                if (((zj5) ea4Var) == null) {
                    this.d = ntaVar;
                    ntaVar.f(ga4Var);
                    return;
                }
                return;
            default:
                this.c = ga4Var;
                if (((v06) ea4Var) == null) {
                    this.d = ntaVar;
                    ntaVar.f(ga4Var);
                    return;
                }
                return;
        }
    }

    @Override
    public final void release() {
        byte b = this.a;
        ea4 ea4Var = this.f;
        switch (b) {
            case 0:
                zj5 zj5Var = (zj5) ea4Var;
                if (zj5Var != null) {
                    zj5Var.release();
                    return;
                }
                return;
            default:
                v06 v06Var = (v06) ea4Var;
                if (v06Var != null) {
                    v06Var.release();
                    return;
                }
                return;
        }
    }
}
