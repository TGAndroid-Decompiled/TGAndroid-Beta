package defpackage;

import android.view.View;
public final class sl1 extends v61 {
    public final byte k;
    public final Object l;

    public sl1(f89 f89Var) {
        super((View) null);
        this.k = (byte) 2;
        this.l = f89Var;
    }

    @Override
    public final void b() {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                ((bf2) obj).t2();
                return;
            case 1:
                ((bf2) obj).t2();
                return;
            default:
                ((f89) obj).invalidateSelf();
                return;
        }
    }

    public sl1(bf2 bf2Var, bf2 bf2Var2, byte b) {
        super(bf2Var);
        this.k = b;
        this.l = bf2Var2;
    }
}
