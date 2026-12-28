package defpackage;

import android.text.style.CharacterStyle;
import android.view.View;
public final class bu1 extends d21 {
    public final byte d = 0;
    public final View e;
    public final Object f;

    public bu1(eu1 eu1Var, om1 om1Var) {
        this.f = eu1Var;
        this.e = om1Var;
    }

    @Override
    public final void c(boolean z) {
        byte b = this.d;
        View view = this.e;
        switch (b) {
            case 0:
                if (!z) {
                    nm.i3(new nj1(this, (om1) view, (byte) 22), 250L);
                    return;
                }
                return;
            default:
                if (!z) {
                    nm.i3(new av6((kd6) view, (byte) 29), 240L);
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
                ku1 ku1Var = ((eu1) obj).a;
                om1 om1Var = (om1) view;
                ku1Var.U.Gc = om1Var.getMessageObject().j1();
                yv1 yv1Var = ku1Var.U;
                yv1Var.Hc = 4;
                yv1Var.Ic = null;
                om1Var.getMessageObject().r = true;
                om1Var.invalidate();
                return;
            default:
                ((kd6) view).setLoading((CharacterStyle) obj);
                return;
        }
    }

    public bu1(kd6 kd6Var, CharacterStyle characterStyle) {
        this.e = kd6Var;
        this.f = characterStyle;
    }
}
