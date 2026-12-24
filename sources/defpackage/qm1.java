package defpackage;

import android.view.View;
public final class qm1 extends v71 {
    public final byte k;
    public final Object l;

    public qm1(r99 r99Var) {
        super((View) null);
        this.k = (byte) 2;
        this.l = r99Var;
    }

    @Override
    public final void b() {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                ((eg2) obj).y2();
                return;
            case 1:
                ((eg2) obj).y2();
                return;
            default:
                ((r99) obj).invalidateSelf();
                return;
        }
    }

    public qm1(eg2 eg2Var, eg2 eg2Var2, byte b) {
        super(eg2Var);
        this.k = b;
        this.l = eg2Var2;
    }
}
