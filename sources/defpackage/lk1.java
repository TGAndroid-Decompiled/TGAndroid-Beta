package defpackage;

import android.view.View;
public final class lk1 extends t51 {
    public final byte k;
    public final Object l;

    public lk1(qx8 qx8Var) {
        super((View) null);
        this.k = (byte) 2;
        this.l = qx8Var;
    }

    @Override
    public final void b() {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                ((ld2) obj).r2();
                return;
            case 1:
                ((ld2) obj).r2();
                return;
            default:
                ((qx8) obj).invalidateSelf();
                return;
        }
    }

    public lk1(ld2 ld2Var, ld2 ld2Var2, byte b) {
        super(ld2Var);
        this.k = b;
        this.l = ld2Var2;
    }
}
