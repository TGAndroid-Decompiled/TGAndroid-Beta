package defpackage;

import android.view.View;
public final class rk1 extends z51 {
    public final byte k;
    public final Object l;

    public rk1(hz8 hz8Var) {
        super((View) null);
        this.k = (byte) 2;
        this.l = hz8Var;
    }

    @Override
    public final void b() {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                ((qd2) obj).q2();
                return;
            case 1:
                ((qd2) obj).q2();
                return;
            default:
                ((hz8) obj).invalidateSelf();
                return;
        }
    }

    public rk1(qd2 qd2Var, qd2 qd2Var2, byte b) {
        super(qd2Var);
        this.k = b;
        this.l = qd2Var2;
    }
}
