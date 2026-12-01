package defpackage;

import java.util.List;
public final class fd0 implements l94 {
    public final byte a;
    public final m28 b;
    public final kra c;

    public fd0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new m28(4);
                this.c = new kra(-1, -1, "image/webp");
                return;
            default:
                this.b = new m28(4);
                this.c = new kra(-1, -1, "image/avif");
                return;
        }
    }

    @Override
    public final l94 a() {
        byte b = this.a;
        return this;
    }

    @Override
    public final int b(m94 m94Var, h21 h21Var) {
        byte b = this.a;
        kra kraVar = this.c;
        switch (b) {
            case 0:
                return kraVar.b(m94Var, h21Var);
            default:
                return kraVar.b(m94Var, h21Var);
        }
    }

    @Override
    public final boolean c(m94 m94Var) {
        byte b = this.a;
        m28 m28Var = this.b;
        switch (b) {
            case 0:
                ic3 ic3Var = (ic3) m94Var;
                ic3Var.a(4, false);
                m28Var.K(4);
                ic3Var.d(m28Var.a, 0, 4, false);
                if (m28Var.C() == 1718909296) {
                    m28Var.K(4);
                    ic3Var.d(m28Var.a, 0, 4, false);
                    if (m28Var.C() == 1635150182) {
                        return true;
                    }
                }
                return false;
            default:
                m28Var.K(4);
                ic3 ic3Var2 = (ic3) m94Var;
                ic3Var2.d(m28Var.a, 0, 4, false);
                if (m28Var.C() == 1380533830) {
                    ic3Var2.a(4, false);
                    m28Var.K(4);
                    ic3Var2.d(m28Var.a, 0, 4, false);
                    if (m28Var.C() == 1464156752) {
                        return true;
                    }
                }
                return false;
        }
    }

    @Override
    public final void d(long j, long j2) {
        byte b = this.a;
        kra kraVar = this.c;
        switch (b) {
            case 0:
                kraVar.d(j, j2);
                return;
            default:
                kraVar.d(j, j2);
                return;
        }
    }

    @Override
    public final List e() {
        byte b = this.a;
        nr5 nr5Var = pr5.b;
        return ce9.e;
    }

    @Override
    public final void f(n94 n94Var) {
        byte b = this.a;
        kra kraVar = this.c;
        switch (b) {
            case 0:
                kraVar.f(n94Var);
                return;
            default:
                kraVar.f(n94Var);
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
