package defpackage;

import android.util.Pair;
import java.util.List;
public final class br5 implements pe4 {
    public final byte a;
    public final b4b b;
    public re4 c;
    public pe4 d;
    public Pair e;
    public final pe4 f;

    public br5(int i, byte b) {
        i86 i86Var;
        ar5 ar5Var;
        this.a = b;
        switch (b) {
            case 1:
                this.b = new b4b(65496, 2, "image/jpeg");
                if ((i & 1) == 0) {
                    i86Var = new i86();
                } else {
                    i86Var = null;
                }
                this.f = i86Var;
                return;
            default:
                this.b = new b4b(-1, -1, "image/heif");
                if ((i & 1) != 0) {
                    ar5Var = null;
                } else {
                    ar5Var = new ar5();
                }
                this.f = ar5Var;
                return;
        }
    }

    @Override
    public final pe4 a() {
        byte b = this.a;
        return this;
    }

    @Override
    public final int b(qe4 qe4Var, w31 w31Var) {
        byte b = this.a;
        pe4 pe4Var = this.b;
        boolean z = true;
        pe4 pe4Var2 = this.f;
        switch (b) {
            case 0:
                pe4 pe4Var3 = this.d;
                if (pe4Var3 == null) {
                    pe4 pe4Var4 = (ar5) pe4Var2;
                    if (pe4Var3 != null) {
                        z = false;
                    }
                    nif.q(z);
                    pe4Var4.getClass();
                    if (pe4Var4.c(qe4Var)) {
                        pe4Var = pe4Var4;
                    }
                    this.d = pe4Var;
                    ((tf3) qe4Var).f = 0;
                    Pair pair = this.e;
                    if (pair != null) {
                        pe4Var.d(((Long) pair.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    pe4 pe4Var5 = this.d;
                    re4 re4Var = this.c;
                    re4Var.getClass();
                    pe4Var5.f(re4Var);
                }
                return this.d.b(qe4Var, w31Var);
            default:
                pe4 pe4Var6 = this.d;
                if (pe4Var6 == null) {
                    pe4 pe4Var7 = (i86) pe4Var2;
                    if (pe4Var6 != null) {
                        z = false;
                    }
                    nif.q(z);
                    pe4Var7.getClass();
                    if (pe4Var7.c(qe4Var)) {
                        pe4Var = pe4Var7;
                    }
                    this.d = pe4Var;
                    ((tf3) qe4Var).f = 0;
                    Pair pair2 = this.e;
                    if (pair2 != null) {
                        pe4Var.d(((Long) pair2.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    pe4 pe4Var8 = this.d;
                    re4 re4Var2 = this.c;
                    re4Var2.getClass();
                    pe4Var8.f(re4Var2);
                }
                return this.d.b(qe4Var, w31Var);
        }
    }

    @Override
    public final boolean c(qe4 qe4Var) {
        byte b = this.a;
        pe4 pe4Var = this.f;
        switch (b) {
            case 0:
                if (((ar5) pe4Var) != null && haf.a((tf3) qe4Var, true)) {
                    return true;
                }
                tf3 tf3Var = (tf3) qe4Var;
                tf3Var.f = 0;
                return haf.a(tf3Var, false);
            default:
                i86 i86Var = (i86) pe4Var;
                if (i86Var != null && i86Var.c(qe4Var)) {
                    return true;
                }
                ((tf3) qe4Var).f = 0;
                return this.b.c(qe4Var);
        }
    }

    @Override
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                pe4 pe4Var = this.d;
                if (pe4Var != null) {
                    pe4Var.d(j, j2);
                    return;
                } else {
                    this.e = Pair.create(Long.valueOf(j), Long.valueOf(j2));
                    return;
                }
            default:
                pe4 pe4Var2 = this.d;
                if (pe4Var2 != null) {
                    pe4Var2.d(j, j2);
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
        xu4 xu4Var = uz5.b;
        return hp9.e;
    }

    @Override
    public final void f(re4 re4Var) {
        byte b = this.a;
        b4b b4bVar = this.b;
        pe4 pe4Var = this.f;
        switch (b) {
            case 0:
                this.c = re4Var;
                if (((ar5) pe4Var) == null) {
                    this.d = b4bVar;
                    b4bVar.f(re4Var);
                    return;
                }
                return;
            default:
                this.c = re4Var;
                if (((i86) pe4Var) == null) {
                    this.d = b4bVar;
                    b4bVar.f(re4Var);
                    return;
                }
                return;
        }
    }

    @Override
    public final void release() {
        byte b = this.a;
        pe4 pe4Var = this.f;
        switch (b) {
            case 0:
                ar5 ar5Var = (ar5) pe4Var;
                if (ar5Var != null) {
                    ar5Var.release();
                    return;
                }
                return;
            default:
                i86 i86Var = (i86) pe4Var;
                if (i86Var != null) {
                    i86Var.release();
                    return;
                }
                return;
        }
    }
}
