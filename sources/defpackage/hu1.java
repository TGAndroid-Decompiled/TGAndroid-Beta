package defpackage;

import android.text.style.CharacterStyle;
import android.view.View;
public final class hu1 extends p11 {
    public final byte d = 1;
    public final View e;
    public final Object f;

    public hu1(ku1 ku1Var, km1 km1Var) {
        this.f = ku1Var;
        this.e = km1Var;
    }

    @Override
    public final void c(boolean z) {
        byte b = this.d;
        View view = this.e;
        switch (b) {
            case 0:
                if (!z) {
                    ul.f3(new qk1(this, (km1) view, (byte) 21), 250L);
                    return;
                }
                return;
            default:
                if (!z) {
                    ul.f3(new ub7((db6) view, (byte) 16), 240L);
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
                km1 km1Var = (km1) view;
                pu1Var.R.uc = km1Var.getMessageObject().f1();
                gw1 gw1Var = pu1Var.R;
                gw1Var.vc = 4;
                gw1Var.wc = null;
                km1Var.getMessageObject().r = true;
                km1Var.invalidate();
                return;
            default:
                ((db6) view).setLoading((CharacterStyle) obj);
                return;
        }
    }

    public hu1(db6 db6Var, CharacterStyle characterStyle) {
        this.e = db6Var;
        this.f = characterStyle;
    }
}
