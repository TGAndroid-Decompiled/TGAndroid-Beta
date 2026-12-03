package defpackage;

import android.content.Context;
public final class tt8 implements d29 {
    public final byte a = 1;
    public final d29 b;
    public final ku5 c;

    public tt8(ku5 ku5Var, d29 d29Var) {
        this.c = ku5Var;
        this.b = d29Var;
    }

    @Override
    public final Object mo11get() {
        byte b = this.a;
        ku5 ku5Var = this.c;
        d29 d29Var = this.b;
        switch (b) {
            case 0:
                return new st8((Context) ku5Var.a, (wic) d29Var.mo11get());
            default:
                return new mf9((fs) d29Var.mo11get(), (kz2) ku5Var.a);
        }
    }

    public tt8(d29 d29Var, ku5 ku5Var) {
        this.b = d29Var;
        this.c = ku5Var;
    }
}
