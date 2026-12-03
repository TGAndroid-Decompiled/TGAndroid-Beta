package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
public final class k82 implements TextWatcher {
    public final j82 a;
    public final int b;
    public final p30 c;

    public k82(p30 p30Var, j82 j82Var, int i) {
        this.c = p30Var;
        this.a = j82Var;
        this.b = i;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        int i;
        o82 o82Var = (o82) this.c.e;
        j82 j82Var = this.a;
        if (j82Var.getTag() != null) {
            return;
        }
        int i2 = this.b;
        if (i2 == 11) {
            i = o82Var.z0;
        } else {
            i = o82Var.y0;
        }
        od9 L = o82Var.L.L(i);
        if (L != null && o82Var.O != null) {
            for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                editable.removeSpan(imageSpan);
            }
            sx3.l(editable, j82Var.getEditField().getPaint().getFontMetricsInt(), false);
            o82Var.O.setDirection(1);
            o82Var.O.setDelegate(j82Var);
            o82Var.O.setTranslationY(L.a.getY());
            o82Var.O.e();
        }
        if (i2 == 11) {
            o82Var.d0 = editable;
        } else {
            o82Var.c0 = editable;
        }
        if (L != null) {
            o82Var.w0(i, L.a);
        }
        o82Var.h0();
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
