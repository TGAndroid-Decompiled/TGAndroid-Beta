package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
public final class l82 implements TextWatcher {
    public final k82 a;
    public final int b;
    public final q30 c;

    public l82(q30 q30Var, k82 k82Var, int i) {
        this.c = q30Var;
        this.a = k82Var;
        this.b = i;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        int i;
        p82 p82Var = (p82) this.c.e;
        k82 k82Var = this.a;
        if (k82Var.getTag() != null) {
            return;
        }
        int i2 = this.b;
        if (i2 == 11) {
            i = p82Var.z0;
        } else {
            i = p82Var.y0;
        }
        pd9 L = p82Var.L.L(i);
        if (L != null && p82Var.O != null) {
            for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                editable.removeSpan(imageSpan);
            }
            tx3.l(editable, k82Var.getEditField().getPaint().getFontMetricsInt(), false);
            p82Var.O.setDirection(1);
            p82Var.O.setDelegate(k82Var);
            p82Var.O.setTranslationY(L.a.getY());
            p82Var.O.e();
        }
        if (i2 == 11) {
            p82Var.d0 = editable;
        } else {
            p82Var.c0 = editable;
        }
        if (L != null) {
            p82Var.w0(i, L.a);
        }
        p82Var.h0();
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
