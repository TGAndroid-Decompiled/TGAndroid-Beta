package defpackage;

import android.content.Context;
public final class cv8 implements k39 {
    public final byte a = 1;
    public final k39 b;
    public final ru5 c;

    public cv8(ru5 ru5Var, k39 k39Var) {
        this.c = ru5Var;
        this.b = k39Var;
    }

    @Override
    public final Object mo4get() {
        byte b = this.a;
        ru5 ru5Var = this.c;
        k39 k39Var = this.b;
        switch (b) {
            case 0:
                return new bv8((Context) ru5Var.a, (lkc) k39Var.mo4get());
            default:
                return new rg9((fs) k39Var.mo4get(), (jz2) ru5Var.a);
        }
    }

    public cv8(k39 k39Var, ru5 ru5Var) {
        this.b = k39Var;
        this.c = ru5Var;
    }
}
