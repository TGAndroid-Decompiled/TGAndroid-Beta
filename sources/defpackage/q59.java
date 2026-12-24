package defpackage;

import android.content.Context;
public final class q59 implements le9 {
    public final byte a = 1;
    public final le9 b;
    public final up4 c;

    public q59(up4 up4Var, le9 le9Var) {
        this.c = up4Var;
        this.b = le9Var;
    }

    @Override
    public final Object mo24get() {
        byte b = this.a;
        up4 up4Var = this.c;
        le9 le9Var = this.b;
        switch (b) {
            case 0:
                return new p59((Context) up4Var.b, (qyc) le9Var.mo24get());
            default:
                return new sr9((tt) le9Var.mo24get(), (k23) up4Var.b);
        }
    }

    public q59(le9 le9Var, up4 up4Var) {
        this.b = le9Var;
        this.c = up4Var;
    }
}
