package defpackage;

import java.util.List;
public final class in0 implements bb4 {
    public final byte a;
    public final cwa b;

    public in0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new cwa(35152, 2, "image/png");
                return;
            default:
                this.b = new cwa(16973, 2, "image/bmp");
                return;
        }
    }

    @Override
    public final bb4 a() {
        byte b = this.a;
        return this;
    }

    @Override
    public final int b(cb4 cb4Var, e31 e31Var) {
        byte b = this.a;
        cwa cwaVar = this.b;
        switch (b) {
            case 0:
                return cwaVar.b(cb4Var, e31Var);
            default:
                return cwaVar.b(cb4Var, e31Var);
        }
    }

    @Override
    public final boolean c(cb4 cb4Var) {
        byte b = this.a;
        cwa cwaVar = this.b;
        switch (b) {
            case 0:
                return cwaVar.c(cb4Var);
            default:
                return cwaVar.c(cb4Var);
        }
    }

    @Override
    public final void d(long j, long j2) {
        byte b = this.a;
        cwa cwaVar = this.b;
        switch (b) {
            case 0:
                cwaVar.d(j, j2);
                return;
            default:
                cwaVar.d(j, j2);
                return;
        }
    }

    @Override
    public final List e() {
        byte b = this.a;
        wu5 wu5Var = yu5.b;
        return ii9.e;
    }

    @Override
    public final void f(db4 db4Var) {
        byte b = this.a;
        cwa cwaVar = this.b;
        switch (b) {
            case 0:
                cwaVar.f(db4Var);
                return;
            default:
                cwaVar.f(db4Var);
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
