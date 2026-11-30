package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
public final class d72 implements TextWatcher {
    public final c72 a;
    public final int b;
    public final s20 c;

    public d72(s20 s20Var, c72 c72Var, int i) {
        this.c = s20Var;
        this.a = c72Var;
        this.b = i;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        int i;
        h72 h72Var = (h72) this.c.e;
        c72 c72Var = this.a;
        if (c72Var.getTag() != null) {
            return;
        }
        int i2 = this.b;
        if (i2 == 11) {
            i = h72Var.o0;
        } else {
            i = h72Var.n0;
        }
        ub9 L = h72Var.s.L(i);
        if (L != null && h72Var.y != null) {
            for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                editable.removeSpan(imageSpan);
            }
            bw3.l(editable, c72Var.getEditField().getPaint().getFontMetricsInt(), false);
            h72Var.y.setDirection(1);
            h72Var.y.setDelegate(c72Var);
            h72Var.y.setTranslationY(L.a.getY());
            h72Var.y.e();
        }
        if (i2 == 11) {
            h72Var.P = editable;
        } else {
            h72Var.O = editable;
        }
        if (L != null) {
            h72Var.i0(i, L.a);
        }
        h72Var.S();
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
