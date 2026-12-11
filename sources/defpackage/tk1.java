package defpackage;

import android.view.View;
public final class tk1 extends e61 {
    public final byte k;
    public final Object l;

    public tk1(f09 f09Var) {
        super((View) null);
        this.k = (byte) 2;
        this.l = f09Var;
    }

    @Override
    public final void b() {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                ((td2) obj).t2();
                return;
            case 1:
                ((td2) obj).t2();
                return;
            default:
                ((f09) obj).invalidateSelf();
                return;
        }
    }

    public tk1(td2 td2Var, td2 td2Var2, byte b) {
        super(td2Var);
        this.k = b;
        this.l = td2Var2;
    }
}
