package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
public final class k82 implements TextWatcher {
    public final j82 a;
    public final int b;
    public final n82 c;

    public k82(n82 n82Var, j82 j82Var, int i) {
        this.c = n82Var;
        this.a = j82Var;
        this.b = i;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        int i;
        p82 p82Var = (p82) this.c.e;
        j82 j82Var = this.a;
        if (j82Var.getTag() != null) {
            return;
        }
        int i2 = this.b;
        if (i2 == 11) {
            i = p82Var.C0;
        } else {
            i = p82Var.B0;
        }
        ci9 N = p82Var.O.N(i);
        if (N != null && p82Var.R != null) {
            for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                editable.removeSpan(imageSpan);
            }
            oz3.l(editable, j82Var.getEditField().getPaint().getFontMetricsInt(), false);
            p82Var.R.setDirection(1);
            p82Var.R.setDelegate(j82Var);
            p82Var.R.setTranslationY(N.a.getY());
            p82Var.R.e();
        }
        if (i2 == 11) {
            p82Var.g0 = editable;
        } else {
            p82Var.f0 = editable;
        }
        if (N != null) {
            p82Var.x0(i, N.a);
        }
        p82Var.i0();
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
