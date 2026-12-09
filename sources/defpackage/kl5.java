package defpackage;

import android.util.Pair;
import java.util.List;
public final class kl5 implements ma4 {
    public final byte a;
    public final xua b;
    public oa4 c;
    public ma4 d;
    public Pair e;
    public final ma4 f;

    public kl5(int i, byte b) {
        f26 f26Var;
        jl5 jl5Var;
        this.a = b;
        switch (b) {
            case 1:
                this.b = new xua(65496, 2, "image/jpeg");
                if ((i & 1) == 0) {
                    f26Var = new f26();
                } else {
                    f26Var = null;
                }
                this.f = f26Var;
                return;
            default:
                this.b = new xua(-1, -1, "image/heif");
                if ((i & 1) != 0) {
                    jl5Var = null;
                } else {
                    jl5Var = new jl5();
                }
                this.f = jl5Var;
                return;
        }
    }

    @Override
    public final ma4 a() {
        byte b = this.a;
        return this;
    }

    @Override
    public final int b(na4 na4Var, e31 e31Var) {
        byte b = this.a;
        ma4 ma4Var = this.b;
        boolean z = true;
        ma4 ma4Var2 = this.f;
        switch (b) {
            case 0:
                ma4 ma4Var3 = this.d;
                if (ma4Var3 == null) {
                    ma4 ma4Var4 = (jl5) ma4Var2;
                    if (ma4Var3 != null) {
                        z = false;
                    }
                    p5f.p(z);
                    ma4Var4.getClass();
                    if (ma4Var4.c(na4Var)) {
                        ma4Var = ma4Var4;
                    }
                    this.d = ma4Var;
                    ((md3) na4Var).f = 0;
                    Pair pair = this.e;
                    if (pair != null) {
                        ma4Var.d(((Long) pair.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    ma4 ma4Var5 = this.d;
                    oa4 oa4Var = this.c;
                    oa4Var.getClass();
                    ma4Var5.f(oa4Var);
                }
                return this.d.b(na4Var, e31Var);
            default:
                ma4 ma4Var6 = this.d;
                if (ma4Var6 == null) {
                    ma4 ma4Var7 = (f26) ma4Var2;
                    if (ma4Var6 != null) {
                        z = false;
                    }
                    p5f.p(z);
                    ma4Var7.getClass();
                    if (ma4Var7.c(na4Var)) {
                        ma4Var = ma4Var7;
                    }
                    this.d = ma4Var;
                    ((md3) na4Var).f = 0;
                    Pair pair2 = this.e;
                    if (pair2 != null) {
                        ma4Var.d(((Long) pair2.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    ma4 ma4Var8 = this.d;
                    oa4 oa4Var2 = this.c;
                    oa4Var2.getClass();
                    ma4Var8.f(oa4Var2);
                }
                return this.d.b(na4Var, e31Var);
        }
    }

    @Override
    public final boolean c(na4 na4Var) {
        byte b = this.a;
        ma4 ma4Var = this.f;
        switch (b) {
            case 0:
                if (((jl5) ma4Var) != null && rxe.a((md3) na4Var, true)) {
                    return true;
                }
                md3 md3Var = (md3) na4Var;
                md3Var.f = 0;
                return rxe.a(md3Var, false);
            default:
                f26 f26Var = (f26) ma4Var;
                if (f26Var != null && f26Var.c(na4Var)) {
                    return true;
                }
                ((md3) na4Var).f = 0;
                return this.b.c(na4Var);
        }
    }

    @Override
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                ma4 ma4Var = this.d;
                if (ma4Var != null) {
                    ma4Var.d(j, j2);
                    return;
                } else {
                    this.e = Pair.create(Long.valueOf(j), Long.valueOf(j2));
                    return;
                }
            default:
                ma4 ma4Var2 = this.d;
                if (ma4Var2 != null) {
                    ma4Var2.d(j, j2);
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
        au5 au5Var = cu5.b;
        return mh9.e;
    }

    @Override
    public final void f(oa4 oa4Var) {
        byte b = this.a;
        xua xuaVar = this.b;
        ma4 ma4Var = this.f;
        switch (b) {
            case 0:
                this.c = oa4Var;
                if (((jl5) ma4Var) == null) {
                    this.d = xuaVar;
                    xuaVar.f(oa4Var);
                    return;
                }
                return;
            default:
                this.c = oa4Var;
                if (((f26) ma4Var) == null) {
                    this.d = xuaVar;
                    xuaVar.f(oa4Var);
                    return;
                }
                return;
        }
    }

    @Override
    public final void release() {
        byte b = this.a;
        ma4 ma4Var = this.f;
        switch (b) {
            case 0:
                jl5 jl5Var = (jl5) ma4Var;
                if (jl5Var != null) {
                    jl5Var.release();
                    return;
                }
                return;
            default:
                f26 f26Var = (f26) ma4Var;
                if (f26Var != null) {
                    f26Var.release();
                    return;
                }
                return;
        }
    }
}
