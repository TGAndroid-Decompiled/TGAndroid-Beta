package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
public final class e72 implements TextWatcher {
    public final d72 a;
    public final int b;
    public final st c;

    public e72(st stVar, d72 d72Var, int i) {
        this.c = stVar;
        this.a = d72Var;
        this.b = i;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        int i;
        i72 i72Var = (i72) this.c.e;
        d72 d72Var = this.a;
        if (d72Var.getTag() != null) {
            return;
        }
        int i2 = this.b;
        if (i2 == 11) {
            i = i72Var.C0;
        } else {
            i = i72Var.B0;
        }
        rc9 N = i72Var.O.N(i);
        if (N != null && i72Var.R != null) {
            for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                editable.removeSpan(imageSpan);
            }
            wx3.l(editable, d72Var.getEditField().getPaint().getFontMetricsInt(), false);
            i72Var.R.setDirection(1);
            i72Var.R.setDelegate(d72Var);
            i72Var.R.setTranslationY(N.a.getY());
            i72Var.R.e();
        }
        if (i2 == 11) {
            i72Var.g0 = editable;
        } else {
            i72Var.f0 = editable;
        }
        if (N != null) {
            i72Var.w0(i, N.a);
        }
        i72Var.h0();
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
