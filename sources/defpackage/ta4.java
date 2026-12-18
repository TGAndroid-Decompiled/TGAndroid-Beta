package defpackage;

import android.content.Context;
public final class ta4 implements tc9 {
    public final byte a;
    public final x16 b;

    public ta4(x16 x16Var, byte b) {
        this.a = b;
        this.b = x16Var;
    }

    @Override
    public final Object mo4get() {
        byte b = this.a;
        x16 x16Var = this.b;
        switch (b) {
            case 0:
                return new sa4((vc9) x16Var.a);
            default:
                return new zm6((Context) x16Var.a);
        }
    }
}
