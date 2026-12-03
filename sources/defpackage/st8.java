package defpackage;

import android.content.Context;
public final class st8 implements c29 {
    public final byte a = 1;
    public final c29 b;
    public final iu5 c;

    public st8(iu5 iu5Var, c29 c29Var) {
        this.c = iu5Var;
        this.b = c29Var;
    }

    @Override
    public final Object mo11get() {
        byte b = this.a;
        iu5 iu5Var = this.c;
        c29 c29Var = this.b;
        switch (b) {
            case 0:
                return new rt8((Context) iu5Var.a, (vic) c29Var.mo11get());
            default:
                return new lf9((es) c29Var.mo11get(), (jz2) iu5Var.a);
        }
    }

    public st8(c29 c29Var, iu5 iu5Var) {
        this.b = c29Var;
        this.c = iu5Var;
    }
}
