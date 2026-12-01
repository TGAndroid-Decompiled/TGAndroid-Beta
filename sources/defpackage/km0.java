package defpackage;

import java.util.List;
public final class km0 implements k94 {
    public final byte a;
    public final lra b;

    public km0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new lra(35152, 2, "image/png");
                return;
            default:
                this.b = new lra(16973, 2, "image/bmp");
                return;
        }
    }

    @Override
    public final k94 a() {
        byte b = this.a;
        return this;
    }

    @Override
    public final int b(l94 l94Var, h21 h21Var) {
        byte b = this.a;
        lra lraVar = this.b;
        switch (b) {
            case 0:
                return lraVar.b(l94Var, h21Var);
            default:
                return lraVar.b(l94Var, h21Var);
        }
    }

    @Override
    public final boolean c(l94 l94Var) {
        byte b = this.a;
        lra lraVar = this.b;
        switch (b) {
            case 0:
                return lraVar.c(l94Var);
            default:
                return lraVar.c(l94Var);
        }
    }

    @Override
    public final void d(long j, long j2) {
        byte b = this.a;
        lra lraVar = this.b;
        switch (b) {
            case 0:
                lraVar.d(j, j2);
                return;
            default:
                lraVar.d(j, j2);
                return;
        }
    }

    @Override
    public final List e() {
        byte b = this.a;
        mr5 mr5Var = or5.b;
        return de9.e;
    }

    @Override
    public final void f(m94 m94Var) {
        byte b = this.a;
        lra lraVar = this.b;
        switch (b) {
            case 0:
                lraVar.f(m94Var);
                return;
            default:
                lraVar.f(m94Var);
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
