package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
public final class ja2 implements TextWatcher {
    public final ia2 a;
    public final int b;
    public final ma2 c;

    public ja2(ma2 ma2Var, ia2 ia2Var, int i) {
        this.c = ma2Var;
        this.a = ia2Var;
        this.b = i;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        int i;
        oa2 oa2Var = (oa2) this.c.e;
        ia2 ia2Var = this.a;
        if (ia2Var.getTag() != null) {
            return;
        }
        int i2 = this.b;
        if (i2 == 11) {
            i = oa2Var.C0;
        } else {
            i = oa2Var.B0;
        }
        pp9 N = oa2Var.O.N(i);
        if (N != null && oa2Var.R != null) {
            for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                editable.removeSpan(imageSpan);
            }
            p24.l(editable, ia2Var.getEditField().getPaint().getFontMetricsInt(), false);
            oa2Var.R.setDirection(1);
            oa2Var.R.setDelegate(ia2Var);
            oa2Var.R.setTranslationY(N.a.getY());
            oa2Var.R.e();
        }
        if (i2 == 11) {
            oa2Var.g0 = editable;
        } else {
            oa2Var.f0 = editable;
        }
        if (N != null) {
            oa2Var.x0(i, N.a);
        }
        oa2Var.i0();
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
