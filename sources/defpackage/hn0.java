package defpackage;

import java.util.List;
public final class hn0 implements ma4 {
    public final byte a;
    public final xua b;

    public hn0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new xua(35152, 2, "image/png");
                return;
            default:
                this.b = new xua(16973, 2, "image/bmp");
                return;
        }
    }

    @Override
    public final ma4 a() {
        byte b = this.a;
        return this;
    }

    @Override
    public final int b(na4 na4Var, e31 e31Var) {
        byte b = this.a;
        xua xuaVar = this.b;
        switch (b) {
            case 0:
                return xuaVar.b(na4Var, e31Var);
            default:
                return xuaVar.b(na4Var, e31Var);
        }
    }

    @Override
    public final boolean c(na4 na4Var) {
        byte b = this.a;
        xua xuaVar = this.b;
        switch (b) {
            case 0:
                return xuaVar.c(na4Var);
            default:
                return xuaVar.c(na4Var);
        }
    }

    @Override
    public final void d(long j, long j2) {
        byte b = this.a;
        xua xuaVar = this.b;
        switch (b) {
            case 0:
                xuaVar.d(j, j2);
                return;
            default:
                xuaVar.d(j, j2);
                return;
        }
    }

    @Override
    public final List e() {
        byte b = this.a;
        au5 au5Var = cu5.b;
        return mh9.e;
    }

    @Override
    public final void f(oa4 oa4Var) {
        byte b = this.a;
        xua xuaVar = this.b;
        switch (b) {
            case 0:
                xuaVar.f(oa4Var);
                return;
            default:
                xuaVar.f(oa4Var);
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
