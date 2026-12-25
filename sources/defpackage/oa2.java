package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
public final class oa2 implements TextWatcher {
    public final na2 a;
    public final int b;
    public final ra2 c;

    public oa2(ra2 ra2Var, na2 na2Var, int i) {
        this.c = ra2Var;
        this.a = na2Var;
        this.b = i;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        int i;
        ta2 ta2Var = (ta2) this.c.e;
        na2 na2Var = this.a;
        if (na2Var.getTag() != null) {
            return;
        }
        int i2 = this.b;
        if (i2 == 11) {
            i = ta2Var.C0;
        } else {
            i = ta2Var.B0;
        }
        vo9 N = ta2Var.O.N(i);
        if (N != null && ta2Var.R != null) {
            for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                editable.removeSpan(imageSpan);
            }
            s24.l(editable, na2Var.getEditField().getPaint().getFontMetricsInt(), false);
            ta2Var.R.setDirection(1);
            ta2Var.R.setDelegate(na2Var);
            ta2Var.R.setTranslationY(N.a.getY());
            ta2Var.R.e();
        }
        if (i2 == 11) {
            ta2Var.g0 = editable;
        } else {
            ta2Var.f0 = editable;
        }
        if (N != null) {
            ta2Var.x0(i, N.a);
        }
        ta2Var.h0();
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
