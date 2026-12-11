package defpackage;

import android.text.style.CharacterStyle;
import android.view.View;
public final class iu1 extends u11 {
    public final byte d = 1;
    public final View e;
    public final Object f;

    public iu1(lu1 lu1Var, mm1 mm1Var) {
        this.f = lu1Var;
        this.e = mm1Var;
    }

    @Override
    public final void c(boolean z) {
        byte b = this.d;
        View view = this.e;
        switch (b) {
            case 0:
                if (!z) {
                    am.g3(new ek1(this, (mm1) view, (byte) 22), 250L);
                    return;
                }
                return;
            default:
                if (!z) {
                    am.g3(new qa7((hc6) view, (byte) 18), 240L);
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
                qu1 qu1Var = ((lu1) obj).a;
                mm1 mm1Var = (mm1) view;
                qu1Var.R.yc = mm1Var.getMessageObject().f1();
                hw1 hw1Var = qu1Var.R;
                hw1Var.zc = 4;
                hw1Var.Ac = null;
                mm1Var.getMessageObject().r = true;
                mm1Var.invalidate();
                return;
            default:
                ((hc6) view).setLoading((CharacterStyle) obj);
                return;
        }
    }

    public iu1(hc6 hc6Var, CharacterStyle characterStyle) {
        this.e = hc6Var;
        this.f = characterStyle;
    }
}
