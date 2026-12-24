package defpackage;

import android.view.View;
public final class tk1 extends b61 {
    public final byte k;
    public final Object l;

    public tk1(z29 z29Var) {
        super((View) null);
        this.k = (byte) 2;
        this.l = z29Var;
    }

    @Override
    public final void b() {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                ((yd2) obj).y2();
                return;
            case 1:
                ((yd2) obj).y2();
                return;
            default:
                ((z29) obj).invalidateSelf();
                return;
        }
    }

    public tk1(yd2 yd2Var, yd2 yd2Var2, byte b) {
        super(yd2Var);
        this.k = b;
        this.l = yd2Var2;
    }
}
