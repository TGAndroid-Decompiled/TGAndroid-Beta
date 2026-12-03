package defpackage;

import android.text.style.CharacterStyle;
import android.view.View;
public final class du1 extends k11 {
    public final byte d = 0;
    public final View e;
    public final Object f;

    public du1(gu1 gu1Var, fm1 fm1Var) {
        this.f = gu1Var;
        this.e = fm1Var;
    }

    @Override
    public final void c(boolean z) {
        byte b = this.d;
        View view = this.e;
        switch (b) {
            case 0:
                if (!z) {
                    pl.f3(new lk1(this, (fm1) view, (byte) 21), 250L);
                    return;
                }
                return;
            default:
                if (!z) {
                    pl.f3(new pf7((oa6) view, (byte) 13), 240L);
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
                lu1 lu1Var = ((gu1) obj).a;
                fm1 fm1Var = (fm1) view;
                lu1Var.R.pc = fm1Var.getMessageObject().f1();
                cw1 cw1Var = lu1Var.R;
                cw1Var.qc = 4;
                cw1Var.rc = null;
                fm1Var.getMessageObject().r = true;
                fm1Var.invalidate();
                return;
            default:
                ((oa6) view).setLoading((CharacterStyle) obj);
                return;
        }
    }

    public du1(oa6 oa6Var, CharacterStyle characterStyle) {
        this.e = oa6Var;
        this.f = characterStyle;
    }
}
