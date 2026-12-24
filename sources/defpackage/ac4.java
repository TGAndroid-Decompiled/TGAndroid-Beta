package defpackage;

import android.content.Context;
public final class ac4 implements le9 {
    public final byte a;
    public final up4 b;

    public ac4(up4 up4Var, byte b) {
        this.a = b;
        this.b = up4Var;
    }

    @Override
    public final Object mo24get() {
        byte b = this.a;
        up4 up4Var = this.b;
        switch (b) {
            case 0:
                return new zb4((ne9) up4Var.b);
            default:
                return new io6((Context) up4Var.b);
        }
    }
}
