package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
public final class c72 implements TextWatcher {
    public final b72 a;
    public final int b;
    public final s20 c;

    public c72(s20 s20Var, b72 b72Var, int i) {
        this.c = s20Var;
        this.a = b72Var;
        this.b = i;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        int i;
        g72 g72Var = (g72) this.c.e;
        b72 b72Var = this.a;
        if (b72Var.getTag() != null) {
            return;
        }
        int i2 = this.b;
        if (i2 == 11) {
            i = g72Var.o0;
        } else {
            i = g72Var.n0;
        }
        na9 L = g72Var.s.L(i);
        if (L != null && g72Var.y != null) {
            for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                editable.removeSpan(imageSpan);
            }
            yv3.l(editable, b72Var.getEditField().getPaint().getFontMetricsInt(), false);
            g72Var.y.setDirection(1);
            g72Var.y.setDelegate(b72Var);
            g72Var.y.setTranslationY(L.a.getY());
            g72Var.y.e();
        }
        if (i2 == 11) {
            g72Var.P = editable;
        } else {
            g72Var.O = editable;
        }
        if (L != null) {
            g72Var.h0(i, L.a);
        }
        g72Var.S();
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
