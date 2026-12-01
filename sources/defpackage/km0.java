package defpackage;

import java.util.List;
public final class km0 implements l94 {
    public final byte a;
    public final kra b;

    public km0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new kra(35152, 2, "image/png");
                return;
            default:
                this.b = new kra(16973, 2, "image/bmp");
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
        kra kraVar = this.b;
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
        kra kraVar = this.b;
        switch (b) {
            case 0:
                return kraVar.c(m94Var);
            default:
                return kraVar.c(m94Var);
        }
    }

    @Override
    public final void d(long j, long j2) {
        byte b = this.a;
        kra kraVar = this.b;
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
        kra kraVar = this.b;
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
