package defpackage;

import android.view.View;
public final class kk1 extends v51 {
    public final byte k;
    public final Object l;

    public kk1(vu8 vu8Var) {
        super((View) null);
        this.k = (byte) 2;
        this.l = vu8Var;
    }

    @Override
    public final void b() {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                ((bd2) obj).r2();
                return;
            case 1:
                ((bd2) obj).r2();
                return;
            default:
                ((vu8) obj).invalidateSelf();
                return;
        }
    }

    public kk1(bd2 bd2Var, bd2 bd2Var2, byte b) {
        super(bd2Var);
        this.k = b;
        this.l = bd2Var2;
    }
}
