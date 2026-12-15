package defpackage;

import java.util.List;
public final class in0 implements cb4 {
    public final byte a;
    public final dwa b;

    public in0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new dwa(35152, 2, "image/png");
                return;
            default:
                this.b = new dwa(16973, 2, "image/bmp");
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
        dwa dwaVar = this.b;
        switch (b) {
            case 0:
                return dwaVar.b(db4Var, e31Var);
            default:
                return dwaVar.b(db4Var, e31Var);
        }
    }

    @Override
    public final boolean c(db4 db4Var) {
        byte b = this.a;
        dwa dwaVar = this.b;
        switch (b) {
            case 0:
                return dwaVar.c(db4Var);
            default:
                return dwaVar.c(db4Var);
        }
    }

    @Override
    public final void d(long j, long j2) {
        byte b = this.a;
        dwa dwaVar = this.b;
        switch (b) {
            case 0:
                dwaVar.d(j, j2);
                return;
            default:
                dwaVar.d(j, j2);
                return;
        }
    }

    @Override
    public final List e() {
        byte b = this.a;
        xu5 xu5Var = zu5.b;
        return ji9.e;
    }

    @Override
    public final void f(eb4 eb4Var) {
        byte b = this.a;
        dwa dwaVar = this.b;
        switch (b) {
            case 0:
                dwaVar.f(eb4Var);
                return;
            default:
                dwaVar.f(eb4Var);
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
