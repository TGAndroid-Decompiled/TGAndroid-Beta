package defpackage;

import java.util.List;
public final class tn0 implements w94 {
    public final byte a;
    public final spa b;

    public tn0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new spa(35152, 2, "image/png");
                return;
            default:
                this.b = new spa(16973, 2, "image/bmp");
                return;
        }
    }

    @Override
    public final w94 a() {
        byte b = this.a;
        return this;
    }

    @Override
    public final int b(x94 x94Var, d31 d31Var) {
        byte b = this.a;
        spa spaVar = this.b;
        switch (b) {
            case 0:
                return spaVar.b(x94Var, d31Var);
            default:
                return spaVar.b(x94Var, d31Var);
        }
    }

    @Override
    public final boolean c(x94 x94Var) {
        byte b = this.a;
        spa spaVar = this.b;
        switch (b) {
            case 0:
                return spaVar.c(x94Var);
            default:
                return spaVar.c(x94Var);
        }
    }

    @Override
    public final void d(long j, long j2) {
        byte b = this.a;
        spa spaVar = this.b;
        switch (b) {
            case 0:
                spaVar.d(j, j2);
                return;
            default:
                spaVar.d(j, j2);
                return;
        }
    }

    @Override
    public final List e() {
        byte b = this.a;
        mp4 mp4Var = vr5.b;
        return wd9.e;
    }

    @Override
    public final void f(y94 y94Var) {
        byte b = this.a;
        spa spaVar = this.b;
        switch (b) {
            case 0:
                spaVar.f(y94Var);
                return;
            default:
                spaVar.f(y94Var);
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
