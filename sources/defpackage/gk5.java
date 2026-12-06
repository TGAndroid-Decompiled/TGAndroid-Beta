package defpackage;

import android.util.Pair;
import java.util.List;
public final class gk5 implements ia4 {
    public final byte a;
    public final aua b;
    public ka4 c;
    public ia4 d;
    public Pair e;
    public final ia4 f;

    public gk5(int i, byte b) {
        a16 a16Var;
        fk5 fk5Var;
        this.a = b;
        switch (b) {
            case 1:
                this.b = new aua(65496, 2, "image/jpeg");
                if ((i & 1) == 0) {
                    a16Var = new a16();
                } else {
                    a16Var = null;
                }
                this.f = a16Var;
                return;
            default:
                this.b = new aua(-1, -1, "image/heif");
                if ((i & 1) != 0) {
                    fk5Var = null;
                } else {
                    fk5Var = new fk5();
                }
                this.f = fk5Var;
                return;
        }
    }

    @Override
    public final ia4 a() {
        byte b = this.a;
        return this;
    }

    @Override
    public final int b(ja4 ja4Var, z21 z21Var) {
        byte b = this.a;
        ia4 ia4Var = this.b;
        boolean z = true;
        ia4 ia4Var2 = this.f;
        switch (b) {
            case 0:
                ia4 ia4Var3 = this.d;
                if (ia4Var3 == null) {
                    ia4 ia4Var4 = (fk5) ia4Var2;
                    if (ia4Var3 != null) {
                        z = false;
                    }
                    u4f.p(z);
                    ia4Var4.getClass();
                    if (ia4Var4.c(ja4Var)) {
                        ia4Var = ia4Var4;
                    }
                    this.d = ia4Var;
                    ((hd3) ja4Var).f = 0;
                    Pair pair = this.e;
                    if (pair != null) {
                        ia4Var.d(((Long) pair.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    ia4 ia4Var5 = this.d;
                    ka4 ka4Var = this.c;
                    ka4Var.getClass();
                    ia4Var5.f(ka4Var);
                }
                return this.d.b(ja4Var, z21Var);
            default:
                ia4 ia4Var6 = this.d;
                if (ia4Var6 == null) {
                    ia4 ia4Var7 = (a16) ia4Var2;
                    if (ia4Var6 != null) {
                        z = false;
                    }
                    u4f.p(z);
                    ia4Var7.getClass();
                    if (ia4Var7.c(ja4Var)) {
                        ia4Var = ia4Var7;
                    }
                    this.d = ia4Var;
                    ((hd3) ja4Var).f = 0;
                    Pair pair2 = this.e;
                    if (pair2 != null) {
                        ia4Var.d(((Long) pair2.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    ia4 ia4Var8 = this.d;
                    ka4 ka4Var2 = this.c;
                    ka4Var2.getClass();
                    ia4Var8.f(ka4Var2);
                }
                return this.d.b(ja4Var, z21Var);
        }
    }

    @Override
    public final boolean c(ja4 ja4Var) {
        byte b = this.a;
        ia4 ia4Var = this.f;
        switch (b) {
            case 0:
                if (((fk5) ia4Var) != null && uwe.a((hd3) ja4Var, true)) {
                    return true;
                }
                hd3 hd3Var = (hd3) ja4Var;
                hd3Var.f = 0;
                return uwe.a(hd3Var, false);
            default:
                a16 a16Var = (a16) ia4Var;
                if (a16Var != null && a16Var.c(ja4Var)) {
                    return true;
                }
                ((hd3) ja4Var).f = 0;
                return this.b.c(ja4Var);
        }
    }

    @Override
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                ia4 ia4Var = this.d;
                if (ia4Var != null) {
                    ia4Var.d(j, j2);
                    return;
                } else {
                    this.e = Pair.create(Long.valueOf(j), Long.valueOf(j2));
                    return;
                }
            default:
                ia4 ia4Var2 = this.d;
                if (ia4Var2 != null) {
                    ia4Var2.d(j, j2);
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
        ws5 ws5Var = ys5.b;
        return ig9.e;
    }

    @Override
    public final void f(ka4 ka4Var) {
        byte b = this.a;
        aua auaVar = this.b;
        ia4 ia4Var = this.f;
        switch (b) {
            case 0:
                this.c = ka4Var;
                if (((fk5) ia4Var) == null) {
                    this.d = auaVar;
                    auaVar.f(ka4Var);
                    return;
                }
                return;
            default:
                this.c = ka4Var;
                if (((a16) ia4Var) == null) {
                    this.d = auaVar;
                    auaVar.f(ka4Var);
                    return;
                }
                return;
        }
    }

    @Override
    public final void release() {
        byte b = this.a;
        ia4 ia4Var = this.f;
        switch (b) {
            case 0:
                fk5 fk5Var = (fk5) ia4Var;
                if (fk5Var != null) {
                    fk5Var.release();
                    return;
                }
                return;
            default:
                a16 a16Var = (a16) ia4Var;
                if (a16Var != null) {
                    a16Var.release();
                    return;
                }
                return;
        }
    }
}
