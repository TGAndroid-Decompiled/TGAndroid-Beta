package defpackage;

import android.content.Context;
public final class tt8 implements d29 {
    public final byte a = 1;
    public final d29 b;
    public final ju5 c;

    public tt8(ju5 ju5Var, d29 d29Var) {
        this.c = ju5Var;
        this.b = d29Var;
    }

    @Override
    public final Object mo11get() {
        byte b = this.a;
        ju5 ju5Var = this.c;
        d29 d29Var = this.b;
        switch (b) {
            case 0:
                return new st8((Context) ju5Var.a, (wic) d29Var.mo11get());
            default:
                return new mf9((es) d29Var.mo11get(), (jz2) ju5Var.a);
        }
    }

    public tt8(d29 d29Var, ju5 ju5Var) {
        this.b = d29Var;
        this.c = ju5Var;
    }
}
