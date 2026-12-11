package defpackage;

import android.util.Pair;
import java.util.List;
public final class jl5 implements la4 {
    public final byte a;
    public final rua b;
    public na4 c;
    public la4 d;
    public Pair e;
    public final la4 f;

    public jl5(int i, byte b) {
        d26 d26Var;
        il5 il5Var;
        this.a = b;
        switch (b) {
            case 1:
                this.b = new rua(65496, 2, "image/jpeg");
                if ((i & 1) == 0) {
                    d26Var = new d26();
                } else {
                    d26Var = null;
                }
                this.f = d26Var;
                return;
            default:
                this.b = new rua(-1, -1, "image/heif");
                if ((i & 1) != 0) {
                    il5Var = null;
                } else {
                    il5Var = new il5();
                }
                this.f = il5Var;
                return;
        }
    }

    @Override
    public final la4 a() {
        byte b = this.a;
        return this;
    }

    @Override
    public final int b(ma4 ma4Var, e31 e31Var) {
        byte b = this.a;
        la4 la4Var = this.b;
        boolean z = true;
        la4 la4Var2 = this.f;
        switch (b) {
            case 0:
                la4 la4Var3 = this.d;
                if (la4Var3 == null) {
                    la4 la4Var4 = (il5) la4Var2;
                    if (la4Var3 != null) {
                        z = false;
                    }
                    g5f.p(z);
                    la4Var4.getClass();
                    if (la4Var4.c(ma4Var)) {
                        la4Var = la4Var4;
                    }
                    this.d = la4Var;
                    ((kd3) ma4Var).f = 0;
                    Pair pair = this.e;
                    if (pair != null) {
                        la4Var.d(((Long) pair.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    la4 la4Var5 = this.d;
                    na4 na4Var = this.c;
                    na4Var.getClass();
                    la4Var5.f(na4Var);
                }
                return this.d.b(ma4Var, e31Var);
            default:
                la4 la4Var6 = this.d;
                if (la4Var6 == null) {
                    la4 la4Var7 = (d26) la4Var2;
                    if (la4Var6 != null) {
                        z = false;
                    }
                    g5f.p(z);
                    la4Var7.getClass();
                    if (la4Var7.c(ma4Var)) {
                        la4Var = la4Var7;
                    }
                    this.d = la4Var;
                    ((kd3) ma4Var).f = 0;
                    Pair pair2 = this.e;
                    if (pair2 != null) {
                        la4Var.d(((Long) pair2.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    la4 la4Var8 = this.d;
                    na4 na4Var2 = this.c;
                    na4Var2.getClass();
                    la4Var8.f(na4Var2);
                }
                return this.d.b(ma4Var, e31Var);
        }
    }

    @Override
    public final boolean c(ma4 ma4Var) {
        byte b = this.a;
        la4 la4Var = this.f;
        switch (b) {
            case 0:
                if (((il5) la4Var) != null && jxe.a((kd3) ma4Var, true)) {
                    return true;
                }
                kd3 kd3Var = (kd3) ma4Var;
                kd3Var.f = 0;
                return jxe.a(kd3Var, false);
            default:
                d26 d26Var = (d26) la4Var;
                if (d26Var != null && d26Var.c(ma4Var)) {
                    return true;
                }
                ((kd3) ma4Var).f = 0;
                return this.b.c(ma4Var);
        }
    }

    @Override
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                la4 la4Var = this.d;
                if (la4Var != null) {
                    la4Var.d(j, j2);
                    return;
                } else {
                    this.e = Pair.create(Long.valueOf(j), Long.valueOf(j2));
                    return;
                }
            default:
                la4 la4Var2 = this.d;
                if (la4Var2 != null) {
                    la4Var2.d(j, j2);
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
        zt5 zt5Var = bu5.b;
        return dh9.e;
    }

    @Override
    public final void f(na4 na4Var) {
        byte b = this.a;
        rua ruaVar = this.b;
        la4 la4Var = this.f;
        switch (b) {
            case 0:
                this.c = na4Var;
                if (((il5) la4Var) == null) {
                    this.d = ruaVar;
                    ruaVar.f(na4Var);
                    return;
                }
                return;
            default:
                this.c = na4Var;
                if (((d26) la4Var) == null) {
                    this.d = ruaVar;
                    ruaVar.f(na4Var);
                    return;
                }
                return;
        }
    }

    @Override
    public final void release() {
        byte b = this.a;
        la4 la4Var = this.f;
        switch (b) {
            case 0:
                il5 il5Var = (il5) la4Var;
                if (il5Var != null) {
                    il5Var.release();
                    return;
                }
                return;
            default:
                d26 d26Var = (d26) la4Var;
                if (d26Var != null) {
                    d26Var.release();
                    return;
                }
                return;
        }
    }
}
