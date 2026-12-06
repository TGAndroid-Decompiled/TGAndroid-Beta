package defpackage;

import java.util.List;
public final class cn0 implements ia4 {
    public final byte a;
    public final aua b;

    public cn0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new aua(35152, 2, "image/png");
                return;
            default:
                this.b = new aua(16973, 2, "image/bmp");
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
        aua auaVar = this.b;
        switch (b) {
            case 0:
                return auaVar.b(ja4Var, z21Var);
            default:
                return auaVar.b(ja4Var, z21Var);
        }
    }

    @Override
    public final boolean c(ja4 ja4Var) {
        byte b = this.a;
        aua auaVar = this.b;
        switch (b) {
            case 0:
                return auaVar.c(ja4Var);
            default:
                return auaVar.c(ja4Var);
        }
    }

    @Override
    public final void d(long j, long j2) {
        byte b = this.a;
        aua auaVar = this.b;
        switch (b) {
            case 0:
                auaVar.d(j, j2);
                return;
            default:
                auaVar.d(j, j2);
                return;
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
        switch (b) {
            case 0:
                auaVar.f(ka4Var);
                return;
            default:
                auaVar.f(ka4Var);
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
