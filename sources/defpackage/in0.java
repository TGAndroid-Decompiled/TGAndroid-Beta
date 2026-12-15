package defpackage;

import java.util.List;
public final class in0 implements za4 {
    public final byte a;
    public final zva b;

    public in0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new zva(35152, 2, "image/png");
                return;
            default:
                this.b = new zva(16973, 2, "image/bmp");
                return;
        }
    }

    @Override
    public final za4 a() {
        byte b = this.a;
        return this;
    }

    @Override
    public final int b(ab4 ab4Var, e31 e31Var) {
        byte b = this.a;
        zva zvaVar = this.b;
        switch (b) {
            case 0:
                return zvaVar.b(ab4Var, e31Var);
            default:
                return zvaVar.b(ab4Var, e31Var);
        }
    }

    @Override
    public final boolean c(ab4 ab4Var) {
        byte b = this.a;
        zva zvaVar = this.b;
        switch (b) {
            case 0:
                return zvaVar.c(ab4Var);
            default:
                return zvaVar.c(ab4Var);
        }
    }

    @Override
    public final void d(long j, long j2) {
        byte b = this.a;
        zva zvaVar = this.b;
        switch (b) {
            case 0:
                zvaVar.d(j, j2);
                return;
            default:
                zvaVar.d(j, j2);
                return;
        }
    }

    @Override
    public final List e() {
        byte b = this.a;
        uu5 uu5Var = wu5.b;
        return fi9.e;
    }

    @Override
    public final void f(bb4 bb4Var) {
        byte b = this.a;
        zva zvaVar = this.b;
        switch (b) {
            case 0:
                zvaVar.f(bb4Var);
                return;
            default:
                zvaVar.f(bb4Var);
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
