package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
public final class p82 implements TextWatcher {
    public final o82 a;
    public final int b;
    public final v30 c;

    public p82(v30 v30Var, o82 o82Var, int i) {
        this.c = v30Var;
        this.a = o82Var;
        this.b = i;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        int i;
        t82 t82Var = (t82) this.c.e;
        o82 o82Var = this.a;
        if (o82Var.getTag() != null) {
            return;
        }
        int i2 = this.b;
        if (i2 == 11) {
            i = t82Var.z0;
        } else {
            i = t82Var.y0;
        }
        ef9 L = t82Var.L.L(i);
        if (L != null && t82Var.O != null) {
            for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                editable.removeSpan(imageSpan);
            }
            yx3.l(editable, o82Var.getEditField().getPaint().getFontMetricsInt(), false);
            t82Var.O.setDirection(1);
            t82Var.O.setDelegate(o82Var);
            t82Var.O.setTranslationY(L.a.getY());
            t82Var.O.e();
        }
        if (i2 == 11) {
            t82Var.d0 = editable;
        } else {
            t82Var.c0 = editable;
        }
        if (L != null) {
            t82Var.w0(i, L.a);
        }
        t82Var.h0();
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
