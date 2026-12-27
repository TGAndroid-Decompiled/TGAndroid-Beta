package defpackage;

import android.view.View;
public final class km1 extends p71 {
    public final byte k;
    public final Object l;

    public km1(n99 n99Var) {
        super((View) null);
        this.k = (byte) 2;
        this.l = n99Var;
    }

    @Override
    public final void b() {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                ((wf2) obj).z2();
                return;
            case 1:
                ((wf2) obj).z2();
                return;
            default:
                ((n99) obj).invalidateSelf();
                return;
        }
    }

    public km1(wf2 wf2Var, wf2 wf2Var2, byte b) {
        super(wf2Var);
        this.k = b;
        this.l = wf2Var2;
    }
}
