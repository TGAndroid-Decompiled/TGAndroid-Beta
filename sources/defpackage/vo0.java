package defpackage;

import java.util.List;
public final class vo0 implements mf4 {
    public final byte a;
    public final q5b b;

    public vo0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new q5b(35152, 2, "image/png");
                return;
            default:
                this.b = new q5b(16973, 2, "image/bmp");
                return;
        }
    }

    @Override
    public final mf4 a() {
        byte b = this.a;
        return this;
    }

    @Override
    public final int b(nf4 nf4Var, q41 q41Var) {
        byte b = this.a;
        q5b q5bVar = this.b;
        switch (b) {
            case 0:
                return q5bVar.b(nf4Var, q41Var);
            default:
                return q5bVar.b(nf4Var, q41Var);
        }
    }

    @Override
    public final boolean c(nf4 nf4Var) {
        byte b = this.a;
        q5b q5bVar = this.b;
        switch (b) {
            case 0:
                return q5bVar.c(nf4Var);
            default:
                return q5bVar.c(nf4Var);
        }
    }

    @Override
    public final void d(long j, long j2) {
        byte b = this.a;
        q5b q5bVar = this.b;
        switch (b) {
            case 0:
                q5bVar.d(j, j2);
                return;
            default:
                q5bVar.d(j, j2);
                return;
        }
    }

    @Override
    public final List e() {
        byte b = this.a;
        vv4 vv4Var = t06.b;
        return tq9.e;
    }

    @Override
    public final void f(of4 of4Var) {
        byte b = this.a;
        q5b q5bVar = this.b;
        switch (b) {
            case 0:
                q5bVar.f(of4Var);
                return;
            default:
                q5bVar.f(of4Var);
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
