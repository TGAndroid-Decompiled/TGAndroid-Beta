package defpackage;

import android.text.style.CharacterStyle;
import android.view.View;
public final class cu1 extends j11 {
    public final byte d = 0;
    public final View e;
    public final Object f;

    public cu1(fu1 fu1Var, em1 em1Var) {
        this.f = fu1Var;
        this.e = em1Var;
    }

    @Override
    public final void c(boolean z) {
        byte b = this.d;
        View view = this.e;
        switch (b) {
            case 0:
                if (!z) {
                    ol.e3(new kk1(this, (em1) view, (byte) 21), 250L);
                    return;
                }
                return;
            default:
                if (!z) {
                    ol.e3(new of7((na6) view, (byte) 13), 240L);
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
                ku1 ku1Var = ((fu1) obj).a;
                em1 em1Var = (em1) view;
                ku1Var.R.pc = em1Var.getMessageObject().e1();
                bw1 bw1Var = ku1Var.R;
                bw1Var.qc = 4;
                bw1Var.rc = null;
                em1Var.getMessageObject().r = true;
                em1Var.invalidate();
                return;
            default:
                ((na6) view).setLoading((CharacterStyle) obj);
                return;
        }
    }

    public cu1(na6 na6Var, CharacterStyle characterStyle) {
        this.e = na6Var;
        this.f = characterStyle;
    }
}
