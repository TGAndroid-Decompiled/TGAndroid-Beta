package defpackage;

import android.view.View;
public final class al1 extends m61 {
    public final byte k;
    public final Object l;

    public al1(k29 k29Var) {
        super((View) null);
        this.k = (byte) 2;
        this.l = k29Var;
    }

    @Override
    public final void b() {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                ((pd2) obj).B2();
                return;
            case 1:
                ((pd2) obj).B2();
                return;
            default:
                ((k29) obj).invalidateSelf();
                return;
        }
    }

    public al1(pd2 pd2Var, pd2 pd2Var2, byte b) {
        super(pd2Var);
        this.k = b;
        this.l = pd2Var2;
    }
}
