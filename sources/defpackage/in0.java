package defpackage;

import java.util.List;
public final class in0 implements cb4 {
    public final byte a;
    public final fwa b;

    public in0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new fwa(35152, 2, "image/png");
                return;
            default:
                this.b = new fwa(16973, 2, "image/bmp");
                return;
        }
    }

    @Override
    public final cb4 a() {
        byte b = this.a;
        return this;
    }

    @Override
    public final int b(db4 db4Var, e31 e31Var) {
        byte b = this.a;
        fwa fwaVar = this.b;
        switch (b) {
            case 0:
                return fwaVar.b(db4Var, e31Var);
            default:
                return fwaVar.b(db4Var, e31Var);
        }
    }

    @Override
    public final boolean c(db4 db4Var) {
        byte b = this.a;
        fwa fwaVar = this.b;
        switch (b) {
            case 0:
                return fwaVar.c(db4Var);
            default:
                return fwaVar.c(db4Var);
        }
    }

    @Override
    public final void d(long j, long j2) {
        byte b = this.a;
        fwa fwaVar = this.b;
        switch (b) {
            case 0:
                fwaVar.d(j, j2);
                return;
            default:
                fwaVar.d(j, j2);
                return;
        }
    }

    @Override
    public final List e() {
        byte b = this.a;
        zu5 zu5Var = bv5.b;
        return li9.e;
    }

    @Override
    public final void f(eb4 eb4Var) {
        byte b = this.a;
        fwa fwaVar = this.b;
        switch (b) {
            case 0:
                fwaVar.f(eb4Var);
                return;
            default:
                fwaVar.f(eb4Var);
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
