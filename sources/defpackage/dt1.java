package defpackage;

import android.text.style.CharacterStyle;
import android.view.View;
public final class dt1 extends m01 {
    public final byte d = 0;
    public final View e;
    public final Object f;

    public dt1(gt1 gt1Var, fl1 fl1Var) {
        this.f = gt1Var;
        this.e = fl1Var;
    }

    @Override
    public final void c(boolean z) {
        byte b = this.d;
        View view = this.e;
        switch (b) {
            case 0:
                if (!z) {
                    hl.e3(new lj1(this, (fl1) view, (byte) 21), 250L);
                    return;
                }
                return;
            default:
                if (!z) {
                    hl.e3(new qg7((v86) view, (byte) 10), 240L);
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
                lt1 lt1Var = ((gt1) obj).a;
                fl1 fl1Var = (fl1) view;
                lt1Var.R.pc = fl1Var.getMessageObject().e1();
                cv1 cv1Var = lt1Var.R;
                cv1Var.qc = 4;
                cv1Var.rc = null;
                fl1Var.getMessageObject().r = true;
                fl1Var.invalidate();
                return;
            default:
                ((v86) view).setLoading((CharacterStyle) obj);
                return;
        }
    }

    public dt1(v86 v86Var, CharacterStyle characterStyle) {
        this.e = v86Var;
        this.f = characterStyle;
    }
}
