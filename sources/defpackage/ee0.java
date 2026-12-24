package defpackage;

import java.util.List;
public final class ee0 implements za4 {
    public final byte a;
    public final m88 b;
    public final eya c;

    public ee0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new m88(4);
                this.c = new eya(-1, -1, "image/webp");
                return;
            default:
                this.b = new m88(4);
                this.c = new eya(-1, -1, "image/avif");
                return;
        }
    }

    @Override
    public final za4 a() {
        byte b = this.a;
        return this;
    }

    @Override
    public final int b(ab4 ab4Var, b31 b31Var) {
        byte b = this.a;
        eya eyaVar = this.c;
        switch (b) {
            case 0:
                return eyaVar.b(ab4Var, b31Var);
            default:
                return eyaVar.b(ab4Var, b31Var);
        }
    }

    @Override
    public final boolean c(ab4 ab4Var) {
        byte b = this.a;
        m88 m88Var = this.b;
        switch (b) {
            case 0:
                sd3 sd3Var = (sd3) ab4Var;
                sd3Var.a(4, false);
                m88Var.K(4);
                sd3Var.d(m88Var.a, 0, 4, false);
                if (m88Var.C() == 1718909296) {
                    m88Var.K(4);
                    sd3Var.d(m88Var.a, 0, 4, false);
                    if (m88Var.C() == 1635150182) {
                        return true;
                    }
                }
                return false;
            default:
                m88Var.K(4);
                sd3 sd3Var2 = (sd3) ab4Var;
                sd3Var2.d(m88Var.a, 0, 4, false);
                if (m88Var.C() == 1380533830) {
                    sd3Var2.a(4, false);
                    m88Var.K(4);
                    sd3Var2.d(m88Var.a, 0, 4, false);
                    if (m88Var.C() == 1464156752) {
                        return true;
                    }
                }
                return false;
        }
    }

    @Override
    public final void d(long j, long j2) {
        byte b = this.a;
        eya eyaVar = this.c;
        switch (b) {
            case 0:
                eyaVar.d(j, j2);
                return;
            default:
                eyaVar.d(j, j2);
                return;
        }
    }

    @Override
    public final List e() {
        byte b = this.a;
        jv5 jv5Var = lv5.b;
        return gk9.e;
    }

    @Override
    public final void f(bb4 bb4Var) {
        byte b = this.a;
        eya eyaVar = this.c;
        switch (b) {
            case 0:
                eyaVar.f(bb4Var);
                return;
            default:
                eyaVar.f(bb4Var);
                return;
        }
    }

    @Override
    public final void release() {
        byte b = this.a;
    }

    private final void g() {
    }

    private final void h() {
    }
}
