package defpackage;

import android.content.Context;
public final class at8 implements i19 {
    public final byte a = 0;
    public final i19 b;
    public final eo3 c;

    public at8(eo3 eo3Var, i19 i19Var) {
        this.c = eo3Var;
        this.b = i19Var;
    }

    @Override
    public final Object mo14get() {
        byte b = this.a;
        eo3 eo3Var = this.c;
        i19 i19Var = this.b;
        switch (b) {
            case 0:
                return new zs8((Context) eo3Var.b, (vhc) i19Var.mo14get());
            default:
                return new se9((rr) i19Var.mo14get(), (qy2) eo3Var.b);
        }
    }

    public at8(i19 i19Var, eo3 eo3Var) {
        this.b = i19Var;
        this.c = eo3Var;
    }
}
