package defpackage;

import android.text.style.CharacterStyle;
import android.view.View;
public final class lu1 extends u11 {
    public final byte d = 1;
    public final View e;
    public final Object f;

    public lu1(ou1 ou1Var, pm1 pm1Var) {
        this.f = ou1Var;
        this.e = pm1Var;
    }

    @Override
    public final void c(boolean z) {
        byte b = this.d;
        View view = this.e;
        switch (b) {
            case 0:
                if (!z) {
                    bm.g3(new hk1(this, (pm1) view, (byte) 22), 250L);
                    return;
                }
                return;
            default:
                if (!z) {
                    bm.g3(new o97((ic6) view, (byte) 20), 240L);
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
                tu1 tu1Var = ((ou1) obj).a;
                pm1 pm1Var = (pm1) view;
                tu1Var.R.uc = pm1Var.getMessageObject().f1();
                kw1 kw1Var = tu1Var.R;
                kw1Var.vc = 4;
                kw1Var.wc = null;
                pm1Var.getMessageObject().r = true;
                pm1Var.invalidate();
                return;
            default:
                ((ic6) view).setLoading((CharacterStyle) obj);
                return;
        }
    }

    public lu1(ic6 ic6Var, CharacterStyle characterStyle) {
        this.e = ic6Var;
        this.f = characterStyle;
    }
}
