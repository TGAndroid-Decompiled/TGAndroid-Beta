package defpackage;

import android.util.Pair;
import java.util.List;
public final class mm5 implements xb4 {
    public final byte a;
    public final jwa b;
    public zb4 c;
    public xb4 d;
    public Pair e;
    public final xb4 f;

    public mm5(int i, byte b) {
        m36 m36Var;
        lm5 lm5Var;
        this.a = b;
        switch (b) {
            case 1:
                this.b = new jwa(65496, 2, "image/jpeg");
                if ((i & 1) == 0) {
                    m36Var = new m36();
                } else {
                    m36Var = null;
                }
                this.f = m36Var;
                return;
            default:
                this.b = new jwa(-1, -1, "image/heif");
                if ((i & 1) != 0) {
                    lm5Var = null;
                } else {
                    lm5Var = new lm5();
                }
                this.f = lm5Var;
                return;
        }
    }

    @Override
    public final xb4 a() {
        byte b = this.a;
        return this;
    }

    @Override
    public final int b(yb4 yb4Var, p31 p31Var) {
        byte b = this.a;
        xb4 xb4Var = this.b;
        boolean z = true;
        xb4 xb4Var2 = this.f;
        switch (b) {
            case 0:
                xb4 xb4Var3 = this.d;
                if (xb4Var3 == null) {
                    xb4 xb4Var4 = (lm5) xb4Var2;
                    if (xb4Var3 != null) {
                        z = false;
                    }
                    wyh.q(z);
                    xb4Var4.getClass();
                    if (xb4Var4.c(yb4Var)) {
                        xb4Var = xb4Var4;
                    }
                    this.d = xb4Var;
                    ((td3) yb4Var).f = 0;
                    Pair pair = this.e;
                    if (pair != null) {
                        xb4Var.d(((Long) pair.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    xb4 xb4Var5 = this.d;
                    zb4 zb4Var = this.c;
                    zb4Var.getClass();
                    xb4Var5.f(zb4Var);
                }
                return this.d.b(yb4Var, p31Var);
            default:
                xb4 xb4Var6 = this.d;
                if (xb4Var6 == null) {
                    xb4 xb4Var7 = (m36) xb4Var2;
                    if (xb4Var6 != null) {
                        z = false;
                    }
                    wyh.q(z);
                    xb4Var7.getClass();
                    if (xb4Var7.c(yb4Var)) {
                        xb4Var = xb4Var7;
                    }
                    this.d = xb4Var;
                    ((td3) yb4Var).f = 0;
                    Pair pair2 = this.e;
                    if (pair2 != null) {
                        xb4Var.d(((Long) pair2.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    xb4 xb4Var8 = this.d;
                    zb4 zb4Var2 = this.c;
                    zb4Var2.getClass();
                    xb4Var8.f(zb4Var2);
                }
                return this.d.b(yb4Var, p31Var);
        }
    }

    @Override
    public final boolean c(yb4 yb4Var) {
        byte b = this.a;
        xb4 xb4Var = this.f;
        switch (b) {
            case 0:
                if (((lm5) xb4Var) != null && wqh.a((td3) yb4Var, true)) {
                    return true;
                }
                td3 td3Var = (td3) yb4Var;
                td3Var.f = 0;
                return wqh.a(td3Var, false);
            default:
                m36 m36Var = (m36) xb4Var;
                if (m36Var != null && m36Var.c(yb4Var)) {
                    return true;
                }
                ((td3) yb4Var).f = 0;
                return this.b.c(yb4Var);
        }
    }

    @Override
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                xb4 xb4Var = this.d;
                if (xb4Var != null) {
                    xb4Var.d(j, j2);
                    return;
                } else {
                    this.e = Pair.create(Long.valueOf(j), Long.valueOf(j2));
                    return;
                }
            default:
                xb4 xb4Var2 = this.d;
                if (xb4Var2 != null) {
                    xb4Var2.d(j, j2);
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
        yr4 yr4Var = fv5.b;
        return gj9.e;
    }

    @Override
    public final void f(zb4 zb4Var) {
        byte b = this.a;
        jwa jwaVar = this.b;
        xb4 xb4Var = this.f;
        switch (b) {
            case 0:
                this.c = zb4Var;
                if (((lm5) xb4Var) == null) {
                    this.d = jwaVar;
                    jwaVar.f(zb4Var);
                    return;
                }
                return;
            default:
                this.c = zb4Var;
                if (((m36) xb4Var) == null) {
                    this.d = jwaVar;
                    jwaVar.f(zb4Var);
                    return;
                }
                return;
        }
    }

    @Override
    public final void release() {
        byte b = this.a;
        xb4 xb4Var = this.f;
        switch (b) {
            case 0:
                lm5 lm5Var = (lm5) xb4Var;
                if (lm5Var != null) {
                    lm5Var.release();
                    return;
                }
                return;
            default:
                m36 m36Var = (m36) xb4Var;
                if (m36Var != null) {
                    m36Var.release();
                    return;
                }
                return;
        }
    }
}
