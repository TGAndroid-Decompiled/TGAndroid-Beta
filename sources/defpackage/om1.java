package defpackage;

import android.view.View;
public final class om1 extends t71 {
    public final byte k;
    public final Object l;

    public om1(s89 s89Var) {
        super((View) null);
        this.k = (byte) 2;
        this.l = s89Var;
    }

    @Override
    public final void b() {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                ((dg2) obj).y2();
                return;
            case 1:
                ((dg2) obj).y2();
                return;
            default:
                ((s89) obj).invalidateSelf();
                return;
        }
    }

    public om1(dg2 dg2Var, dg2 dg2Var2, byte b) {
        super(dg2Var);
        this.k = b;
        this.l = dg2Var2;
    }
}
