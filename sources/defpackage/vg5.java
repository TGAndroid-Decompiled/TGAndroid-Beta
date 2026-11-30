package defpackage;

import android.util.Pair;
import java.util.List;
public final class vg5 implements n84 {
    public final byte a;
    public final xoa b;
    public p84 c;
    public n84 d;
    public Pair e;
    public final n84 f;

    public vg5(int i, byte b) {
        qx5 qx5Var;
        ug5 ug5Var;
        this.a = b;
        switch (b) {
            case 1:
                this.b = new xoa(65496, 2, "image/jpeg");
                if ((i & 1) == 0) {
                    qx5Var = new qx5();
                } else {
                    qx5Var = null;
                }
                this.f = qx5Var;
                return;
            default:
                this.b = new xoa(-1, -1, "image/heif");
                if ((i & 1) != 0) {
                    ug5Var = null;
                } else {
                    ug5Var = new ug5();
                }
                this.f = ug5Var;
                return;
        }
    }

    @Override
    public final n84 a() {
        byte b = this.a;
        return this;
    }

    @Override
    public final int b(o84 o84Var, w11 w11Var) {
        byte b = this.a;
        n84 n84Var = this.b;
        boolean z = true;
        n84 n84Var2 = this.f;
        switch (b) {
            case 0:
                n84 n84Var3 = this.d;
                if (n84Var3 == null) {
                    n84 n84Var4 = (ug5) n84Var2;
                    if (n84Var3 != null) {
                        z = false;
                    }
                    yye.p(z);
                    n84Var4.getClass();
                    if (n84Var4.c(o84Var)) {
                        n84Var = n84Var4;
                    }
                    this.d = n84Var;
                    ((lb3) o84Var).f = 0;
                    Pair pair = this.e;
                    if (pair != null) {
                        n84Var.d(((Long) pair.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    n84 n84Var5 = this.d;
                    p84 p84Var = this.c;
                    p84Var.getClass();
                    n84Var5.f(p84Var);
                }
                return this.d.b(o84Var, w11Var);
            default:
                n84 n84Var6 = this.d;
                if (n84Var6 == null) {
                    n84 n84Var7 = (qx5) n84Var2;
                    if (n84Var6 != null) {
                        z = false;
                    }
                    yye.p(z);
                    n84Var7.getClass();
                    if (n84Var7.c(o84Var)) {
                        n84Var = n84Var7;
                    }
                    this.d = n84Var;
                    ((lb3) o84Var).f = 0;
                    Pair pair2 = this.e;
                    if (pair2 != null) {
                        n84Var.d(((Long) pair2.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    n84 n84Var8 = this.d;
                    p84 p84Var2 = this.c;
                    p84Var2.getClass();
                    n84Var8.f(p84Var2);
                }
                return this.d.b(o84Var, w11Var);
        }
    }

    @Override
    public final boolean c(o84 o84Var) {
        byte b = this.a;
        n84 n84Var = this.f;
        switch (b) {
            case 0:
                if (((ug5) n84Var) != null && yqe.a((lb3) o84Var, true)) {
                    return true;
                }
                lb3 lb3Var = (lb3) o84Var;
                lb3Var.f = 0;
                return yqe.a(lb3Var, false);
            default:
                qx5 qx5Var = (qx5) n84Var;
                if (qx5Var != null && qx5Var.c(o84Var)) {
                    return true;
                }
                ((lb3) o84Var).f = 0;
                return this.b.c(o84Var);
        }
    }

    @Override
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                n84 n84Var = this.d;
                if (n84Var != null) {
                    n84Var.d(j, j2);
                    return;
                } else {
                    this.e = Pair.create(Long.valueOf(j), Long.valueOf(j2));
                    return;
                }
            default:
                n84 n84Var2 = this.d;
                if (n84Var2 != null) {
                    n84Var2.d(j, j2);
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
        mp5 mp5Var = op5.b;
        return rb9.e;
    }

    @Override
    public final void f(p84 p84Var) {
        byte b = this.a;
        xoa xoaVar = this.b;
        n84 n84Var = this.f;
        switch (b) {
            case 0:
                this.c = p84Var;
                if (((ug5) n84Var) == null) {
                    this.d = xoaVar;
                    xoaVar.f(p84Var);
                    return;
                }
                return;
            default:
                this.c = p84Var;
                if (((qx5) n84Var) == null) {
                    this.d = xoaVar;
                    xoaVar.f(p84Var);
                    return;
                }
                return;
        }
    }

    @Override
    public final void release() {
        byte b = this.a;
        n84 n84Var = this.f;
        switch (b) {
            case 0:
                ug5 ug5Var = (ug5) n84Var;
                if (ug5Var != null) {
                    ug5Var.release();
                    return;
                }
                return;
            default:
                qx5 qx5Var = (qx5) n84Var;
                if (qx5Var != null) {
                    qx5Var.release();
                    return;
                }
                return;
        }
    }
}
