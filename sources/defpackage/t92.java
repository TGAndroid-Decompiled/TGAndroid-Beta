package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
public final class t92 implements TextWatcher {
    public final s92 a;
    public final int b;
    public final w92 c;

    public t92(w92 w92Var, s92 s92Var, int i) {
        this.c = w92Var;
        this.a = s92Var;
        this.b = i;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        int i;
        y92 y92Var = (y92) this.c.e;
        s92 s92Var = this.a;
        if (s92Var.getTag() != null) {
            return;
        }
        int i2 = this.b;
        if (i2 == 11) {
            i = y92Var.C0;
        } else {
            i = y92Var.B0;
        }
        co9 N = y92Var.O.N(i);
        if (N != null && y92Var.R != null) {
            for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                editable.removeSpan(imageSpan);
            }
            m14.l(editable, s92Var.getEditField().getPaint().getFontMetricsInt(), false);
            y92Var.R.setDirection(1);
            y92Var.R.setDelegate(s92Var);
            y92Var.R.setTranslationY(N.a.getY());
            y92Var.R.e();
        }
        if (i2 == 11) {
            y92Var.g0 = editable;
        } else {
            y92Var.f0 = editable;
        }
        if (N != null) {
            y92Var.w0(i, N.a);
        }
        y92Var.h0();
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
