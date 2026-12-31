package defpackage;

import android.view.View;
public final class hk1 extends a61 {
    public final byte k;
    public final Object l;

    public hk1(hx8 hx8Var) {
        super((View) null);
        this.k = (byte) 2;
        this.l = hx8Var;
    }

    @Override
    public final void b() {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                ((hc2) obj).B2();
                return;
            case 1:
                ((hc2) obj).B2();
                return;
            default:
                ((hx8) obj).invalidateSelf();
                return;
        }
    }

    public hk1(hc2 hc2Var, hc2 hc2Var2, byte b) {
        super(hc2Var);
        this.k = b;
        this.l = hc2Var2;
    }
}
