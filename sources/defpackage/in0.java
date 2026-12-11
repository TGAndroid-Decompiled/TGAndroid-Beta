package defpackage;

import java.util.List;
public final class in0 implements la4 {
    public final byte a;
    public final rua b;

    public in0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new rua(35152, 2, "image/png");
                return;
            default:
                this.b = new rua(16973, 2, "image/bmp");
                return;
        }
    }

    @Override
    public final la4 a() {
        byte b = this.a;
        return this;
    }

    @Override
    public final int b(ma4 ma4Var, e31 e31Var) {
        byte b = this.a;
        rua ruaVar = this.b;
        switch (b) {
            case 0:
                return ruaVar.b(ma4Var, e31Var);
            default:
                return ruaVar.b(ma4Var, e31Var);
        }
    }

    @Override
    public final boolean c(ma4 ma4Var) {
        byte b = this.a;
        rua ruaVar = this.b;
        switch (b) {
            case 0:
                return ruaVar.c(ma4Var);
            default:
                return ruaVar.c(ma4Var);
        }
    }

    @Override
    public final void d(long j, long j2) {
        byte b = this.a;
        rua ruaVar = this.b;
        switch (b) {
            case 0:
                ruaVar.d(j, j2);
                return;
            default:
                ruaVar.d(j, j2);
                return;
        }
    }

    @Override
    public final List e() {
        byte b = this.a;
        zt5 zt5Var = bu5.b;
        return dh9.e;
    }

    @Override
    public final void f(na4 na4Var) {
        byte b = this.a;
        rua ruaVar = this.b;
        switch (b) {
            case 0:
                ruaVar.f(na4Var);
                return;
            default:
                ruaVar.f(na4Var);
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
