package defpackage;

import android.util.Pair;
import java.util.List;
public final class is5 implements tf4 {
    public final byte a;
    public final x5b b;
    public vf4 c;
    public tf4 d;
    public Pair e;
    public final tf4 f;

    public is5(int i, byte b) {
        q96 q96Var;
        hs5 hs5Var;
        this.a = b;
        switch (b) {
            case 1:
                this.b = new x5b(65496, 2, "image/jpeg");
                if ((i & 1) == 0) {
                    q96Var = new q96();
                } else {
                    q96Var = null;
                }
                this.f = q96Var;
                return;
            default:
                this.b = new x5b(-1, -1, "image/heif");
                if ((i & 1) != 0) {
                    hs5Var = null;
                } else {
                    hs5Var = new hs5();
                }
                this.f = hs5Var;
                return;
        }
    }

    @Override
    public final tf4 a() {
        byte b = this.a;
        return this;
    }

    @Override
    public final int b(uf4 uf4Var, w41 w41Var) {
        byte b = this.a;
        tf4 tf4Var = this.b;
        boolean z = true;
        tf4 tf4Var2 = this.f;
        switch (b) {
            case 0:
                tf4 tf4Var3 = this.d;
                if (tf4Var3 == null) {
                    tf4 tf4Var4 = (hs5) tf4Var2;
                    if (tf4Var3 != null) {
                        z = false;
                    }
                    alf.q(z);
                    tf4Var4.getClass();
                    if (tf4Var4.c(uf4Var)) {
                        tf4Var = tf4Var4;
                    }
                    this.d = tf4Var;
                    ((xg3) uf4Var).f = 0;
                    Pair pair = this.e;
                    if (pair != null) {
                        tf4Var.d(((Long) pair.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    tf4 tf4Var5 = this.d;
                    vf4 vf4Var = this.c;
                    vf4Var.getClass();
                    tf4Var5.f(vf4Var);
                }
                return this.d.b(uf4Var, w41Var);
            default:
                tf4 tf4Var6 = this.d;
                if (tf4Var6 == null) {
                    tf4 tf4Var7 = (q96) tf4Var2;
                    if (tf4Var6 != null) {
                        z = false;
                    }
                    alf.q(z);
                    tf4Var7.getClass();
                    if (tf4Var7.c(uf4Var)) {
                        tf4Var = tf4Var7;
                    }
                    this.d = tf4Var;
                    ((xg3) uf4Var).f = 0;
                    Pair pair2 = this.e;
                    if (pair2 != null) {
                        tf4Var.d(((Long) pair2.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    tf4 tf4Var8 = this.d;
                    vf4 vf4Var2 = this.c;
                    vf4Var2.getClass();
                    tf4Var8.f(vf4Var2);
                }
                return this.d.b(uf4Var, w41Var);
        }
    }

    @Override
    public final boolean c(uf4 uf4Var) {
        byte b = this.a;
        tf4 tf4Var = this.f;
        switch (b) {
            case 0:
                if (((hs5) tf4Var) != null && ucf.a((xg3) uf4Var, true)) {
                    return true;
                }
                xg3 xg3Var = (xg3) uf4Var;
                xg3Var.f = 0;
                return ucf.a(xg3Var, false);
            default:
                q96 q96Var = (q96) tf4Var;
                if (q96Var != null && q96Var.c(uf4Var)) {
                    return true;
                }
                ((xg3) uf4Var).f = 0;
                return this.b.c(uf4Var);
        }
    }

    @Override
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                tf4 tf4Var = this.d;
                if (tf4Var != null) {
                    tf4Var.d(j, j2);
                    return;
                } else {
                    this.e = Pair.create(Long.valueOf(j), Long.valueOf(j2));
                    return;
                }
            default:
                tf4 tf4Var2 = this.d;
                if (tf4Var2 != null) {
                    tf4Var2.d(j, j2);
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
        bw4 bw4Var = b16.b;
        return zq9.e;
    }

    @Override
    public final void f(vf4 vf4Var) {
        byte b = this.a;
        x5b x5bVar = this.b;
        tf4 tf4Var = this.f;
        switch (b) {
            case 0:
                this.c = vf4Var;
                if (((hs5) tf4Var) == null) {
                    this.d = x5bVar;
                    x5bVar.f(vf4Var);
                    return;
                }
                return;
            default:
                this.c = vf4Var;
                if (((q96) tf4Var) == null) {
                    this.d = x5bVar;
                    x5bVar.f(vf4Var);
                    return;
                }
                return;
        }
    }

    @Override
    public final void release() {
        byte b = this.a;
        tf4 tf4Var = this.f;
        switch (b) {
            case 0:
                hs5 hs5Var = (hs5) tf4Var;
                if (hs5Var != null) {
                    hs5Var.release();
                    return;
                }
                return;
            default:
                q96 q96Var = (q96) tf4Var;
                if (q96Var != null) {
                    q96Var.release();
                    return;
                }
                return;
        }
    }
}
