package defpackage;

import android.util.Pair;
import java.util.List;
public final class em5 implements za4 {
    public final byte a;
    public final zva b;
    public bb4 c;
    public za4 d;
    public Pair e;
    public final za4 f;

    public em5(int i, byte b) {
        z26 z26Var;
        dm5 dm5Var;
        this.a = b;
        switch (b) {
            case 1:
                this.b = new zva(65496, 2, "image/jpeg");
                if ((i & 1) == 0) {
                    z26Var = new z26();
                } else {
                    z26Var = null;
                }
                this.f = z26Var;
                return;
            default:
                this.b = new zva(-1, -1, "image/heif");
                if ((i & 1) != 0) {
                    dm5Var = null;
                } else {
                    dm5Var = new dm5();
                }
                this.f = dm5Var;
                return;
        }
    }

    @Override
    public final za4 a() {
        byte b = this.a;
        return this;
    }

    @Override
    public final int b(ab4 ab4Var, e31 e31Var) {
        byte b = this.a;
        za4 za4Var = this.b;
        boolean z = true;
        za4 za4Var2 = this.f;
        switch (b) {
            case 0:
                za4 za4Var3 = this.d;
                if (za4Var3 == null) {
                    za4 za4Var4 = (dm5) za4Var2;
                    if (za4Var3 != null) {
                        z = false;
                    }
                    a7f.p(z);
                    za4Var4.getClass();
                    if (za4Var4.c(ab4Var)) {
                        za4Var = za4Var4;
                    }
                    this.d = za4Var;
                    ((yd3) ab4Var).f = 0;
                    Pair pair = this.e;
                    if (pair != null) {
                        za4Var.d(((Long) pair.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    za4 za4Var5 = this.d;
                    bb4 bb4Var = this.c;
                    bb4Var.getClass();
                    za4Var5.f(bb4Var);
                }
                return this.d.b(ab4Var, e31Var);
            default:
                za4 za4Var6 = this.d;
                if (za4Var6 == null) {
                    za4 za4Var7 = (z26) za4Var2;
                    if (za4Var6 != null) {
                        z = false;
                    }
                    a7f.p(z);
                    za4Var7.getClass();
                    if (za4Var7.c(ab4Var)) {
                        za4Var = za4Var7;
                    }
                    this.d = za4Var;
                    ((yd3) ab4Var).f = 0;
                    Pair pair2 = this.e;
                    if (pair2 != null) {
                        za4Var.d(((Long) pair2.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    za4 za4Var8 = this.d;
                    bb4 bb4Var2 = this.c;
                    bb4Var2.getClass();
                    za4Var8.f(bb4Var2);
                }
                return this.d.b(ab4Var, e31Var);
        }
    }

    @Override
    public final boolean c(ab4 ab4Var) {
        byte b = this.a;
        za4 za4Var = this.f;
        switch (b) {
            case 0:
                if (((dm5) za4Var) != null && fze.a((yd3) ab4Var, true)) {
                    return true;
                }
                yd3 yd3Var = (yd3) ab4Var;
                yd3Var.f = 0;
                return fze.a(yd3Var, false);
            default:
                z26 z26Var = (z26) za4Var;
                if (z26Var != null && z26Var.c(ab4Var)) {
                    return true;
                }
                ((yd3) ab4Var).f = 0;
                return this.b.c(ab4Var);
        }
    }

    @Override
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                za4 za4Var = this.d;
                if (za4Var != null) {
                    za4Var.d(j, j2);
                    return;
                } else {
                    this.e = Pair.create(Long.valueOf(j), Long.valueOf(j2));
                    return;
                }
            default:
                za4 za4Var2 = this.d;
                if (za4Var2 != null) {
                    za4Var2.d(j, j2);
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
        uu5 uu5Var = wu5.b;
        return fi9.e;
    }

    @Override
    public final void f(bb4 bb4Var) {
        byte b = this.a;
        zva zvaVar = this.b;
        za4 za4Var = this.f;
        switch (b) {
            case 0:
                this.c = bb4Var;
                if (((dm5) za4Var) == null) {
                    this.d = zvaVar;
                    zvaVar.f(bb4Var);
                    return;
                }
                return;
            default:
                this.c = bb4Var;
                if (((z26) za4Var) == null) {
                    this.d = zvaVar;
                    zvaVar.f(bb4Var);
                    return;
                }
                return;
        }
    }

    @Override
    public final void release() {
        byte b = this.a;
        za4 za4Var = this.f;
        switch (b) {
            case 0:
                dm5 dm5Var = (dm5) za4Var;
                if (dm5Var != null) {
                    dm5Var.release();
                    return;
                }
                return;
            default:
                z26 z26Var = (z26) za4Var;
                if (z26Var != null) {
                    z26Var.release();
                    return;
                }
                return;
        }
    }
}
