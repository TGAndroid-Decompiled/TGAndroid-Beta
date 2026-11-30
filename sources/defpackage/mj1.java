package defpackage;

import android.view.View;
public final class mj1 extends w41 {
    public final byte k;
    public final Object l;

    public mj1(vv8 vv8Var) {
        super((View) null);
        this.k = (byte) 2;
        this.l = vv8Var;
    }

    @Override
    public final void b() {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                ((fc2) obj).r2();
                return;
            case 1:
                ((fc2) obj).r2();
                return;
            default:
                ((vv8) obj).invalidateSelf();
                return;
        }
    }

    public mj1(fc2 fc2Var, fc2 fc2Var2, byte b) {
        super(fc2Var);
        this.k = b;
        this.l = fc2Var2;
    }
}
