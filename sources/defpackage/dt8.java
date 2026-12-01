package defpackage;

import android.content.Context;
public final class dt8 implements l19 {
    public final byte a = 0;
    public final l19 b;
    public final fo3 c;

    public dt8(fo3 fo3Var, l19 l19Var) {
        this.c = fo3Var;
        this.b = l19Var;
    }

    @Override
    public final Object mo15get() {
        byte b = this.a;
        fo3 fo3Var = this.c;
        l19 l19Var = this.b;
        switch (b) {
            case 0:
                return new ct8((Context) fo3Var.b, (yhc) l19Var.mo15get());
            default:
                return new ve9((rr) l19Var.mo15get(), (qy2) fo3Var.b);
        }
    }

    public dt8(l19 l19Var, fo3 fo3Var) {
        this.b = l19Var;
        this.c = fo3Var;
    }
}
