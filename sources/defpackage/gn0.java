package defpackage;

import java.util.List;
public final class gn0 implements za4 {
    public final byte a;
    public final eya b;

    public gn0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new eya(35152, 2, "image/png");
                return;
            default:
                this.b = new eya(16973, 2, "image/bmp");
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
        eya eyaVar = this.b;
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
        eya eyaVar = this.b;
        switch (b) {
            case 0:
                return eyaVar.c(ab4Var);
            default:
                return eyaVar.c(ab4Var);
        }
    }

    @Override
    public final void d(long j, long j2) {
        byte b = this.a;
        eya eyaVar = this.b;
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
        eya eyaVar = this.b;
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
