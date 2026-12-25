package defpackage;

import android.content.Context;
public final class r49 implements md9 {
    public final byte a = 1;
    public final md9 b;
    public final sp4 c;

    public r49(sp4 sp4Var, md9 md9Var) {
        this.c = sp4Var;
        this.b = md9Var;
    }

    @Override
    public final Object mo24get() {
        byte b = this.a;
        sp4 sp4Var = this.c;
        md9 md9Var = this.b;
        switch (b) {
            case 0:
                return new q49((Context) sp4Var.b, (ixc) md9Var.mo24get());
            default:
                return new sq9((tt) md9Var.mo24get(), (i23) sp4Var.b);
        }
    }

    public r49(md9 md9Var, sp4 sp4Var) {
        this.b = md9Var;
        this.c = sp4Var;
    }
}
