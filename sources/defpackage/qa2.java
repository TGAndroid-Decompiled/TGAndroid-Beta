package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
public final class qa2 implements TextWatcher {
    public final pa2 a;
    public final int b;
    public final ta2 c;

    public qa2(ta2 ta2Var, pa2 pa2Var, int i) {
        this.c = ta2Var;
        this.a = pa2Var;
        this.b = i;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        int i;
        va2 va2Var = (va2) this.c.e;
        pa2 pa2Var = this.a;
        if (pa2Var.getTag() != null) {
            return;
        }
        int i2 = this.b;
        if (i2 == 11) {
            i = va2Var.C0;
        } else {
            i = va2Var.B0;
        }
        vp9 N = va2Var.O.N(i);
        if (N != null && va2Var.R != null) {
            for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                editable.removeSpan(imageSpan);
            }
            u24.l(editable, pa2Var.getEditField().getPaint().getFontMetricsInt(), false);
            va2Var.R.setDirection(1);
            va2Var.R.setDelegate(pa2Var);
            va2Var.R.setTranslationY(N.a.getY());
            va2Var.R.e();
        }
        if (i2 == 11) {
            va2Var.g0 = editable;
        } else {
            va2Var.f0 = editable;
        }
        if (N != null) {
            va2Var.x0(i, N.a);
        }
        va2Var.h0();
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
