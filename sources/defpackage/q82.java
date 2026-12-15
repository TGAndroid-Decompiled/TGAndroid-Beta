package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
public final class q82 implements TextWatcher {
    public final p82 a;
    public final int b;
    public final t82 c;

    public q82(t82 t82Var, p82 p82Var, int i) {
        this.c = t82Var;
        this.a = p82Var;
        this.b = i;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        int i;
        v82 v82Var = (v82) this.c.e;
        p82 p82Var = this.a;
        if (p82Var.getTag() != null) {
            return;
        }
        int i2 = this.b;
        if (i2 == 11) {
            i = v82Var.z0;
        } else {
            i = v82Var.y0;
        }
        fh9 M = v82Var.L.M(i);
        if (M != null && v82Var.O != null) {
            for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                editable.removeSpan(imageSpan);
            }
            ry3.l(editable, p82Var.getEditField().getPaint().getFontMetricsInt(), false);
            v82Var.O.setDirection(1);
            v82Var.O.setDelegate(p82Var);
            v82Var.O.setTranslationY(M.a.getY());
            v82Var.O.e();
        }
        if (i2 == 11) {
            v82Var.d0 = editable;
        } else {
            v82Var.c0 = editable;
        }
        if (M != null) {
            v82Var.x0(i, M.a);
        }
        v82Var.i0();
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
