package defpackage;

import android.text.style.CharacterStyle;
import android.view.View;
public final class hu1 extends u11 {
    public final byte d = 1;
    public final View e;
    public final Object f;

    public hu1(ku1 ku1Var, lm1 lm1Var) {
        this.f = ku1Var;
        this.e = lm1Var;
    }

    @Override
    public final void c(boolean z) {
        byte b = this.d;
        View view = this.e;
        switch (b) {
            case 0:
                if (!z) {
                    bm.g3(new hk1(this, (lm1) view, (byte) 20), 250L);
                    return;
                }
                return;
            default:
                if (!z) {
                    bm.g3(new da7((gd6) view, (byte) 19), 240L);
                    return;
                }
                return;
        }
    }

    @Override
    public final void d() {
        byte b = this.d;
        Object obj = this.f;
        View view = this.e;
        switch (b) {
            case 0:
                pu1 pu1Var = ((ku1) obj).a;
                lm1 lm1Var = (lm1) view;
                pu1Var.R.xc = lm1Var.getMessageObject().f1();
                gw1 gw1Var = pu1Var.R;
                gw1Var.yc = 4;
                gw1Var.zc = null;
                lm1Var.getMessageObject().r = true;
                lm1Var.invalidate();
                return;
            default:
                ((gd6) view).setLoading((CharacterStyle) obj);
                return;
        }
    }

    public hu1(gd6 gd6Var, CharacterStyle characterStyle) {
        this.e = gd6Var;
        this.f = characterStyle;
    }
}
