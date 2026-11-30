package defpackage;

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;
public final class oo9 implements li9 {
    public final so9 a;

    public oo9(so9 so9Var) {
        this.a = so9Var;
    }

    @Override
    public final boolean F(mi9 mi9Var) {
        mi9 mi9Var2 = this.a.f;
        mi9Var2.O();
        mi9Var2.setSelection(mi9Var2.length());
        return true;
    }

    @Override
    public final void M(CharSequence charSequence) {
        po9 po9Var = this.a.E;
        if (po9Var != null) {
            hk9 hk9Var = (hk9) po9Var;
            if (charSequence != null && charSequence.length() > 0) {
                hk9Var.a.x4(charSequence.toString());
            }
        }
    }

    @Override
    public final void Q(Editable editable) {
        so9 so9Var = this.a;
        if (so9Var.y != null) {
            so9Var.v();
            po9 po9Var = so9Var.E;
            if (po9Var != null) {
                xk9 xk9Var = ((hk9) po9Var).a;
                kj9 kj9Var = xk9Var.R3;
                if (kj9Var != null) {
                    kj9Var.g();
                }
                xk9Var.p3.onContentChanged();
            }
            TL_iv.PageBlock pageBlock = so9Var.y.b;
            if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                so9Var.invalidate();
            } else if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                so9Var.invalidate();
                int measuredWidth = so9Var.getMeasuredWidth();
                if (measuredWidth > 0) {
                    if (so9Var.e(measuredWidth, so9Var.getPaddingBottom() + so9Var.h.getMeasuredHeight() + so9Var.b.getMeasuredHeight() + so9Var.getPaddingTop()) == so9Var.P) {
                        return;
                    }
                }
                so9Var.requestLayout();
            }
        }
    }

    @Override
    public final void U(mi9 mi9Var) {
        mk0 mk0Var;
        so9 so9Var = this.a;
        po9 po9Var = so9Var.E;
        if (po9Var != null && (mk0Var = so9Var.y) != null) {
            ((hk9) po9Var).a.W3(mk0Var);
        }
    }

    @Override
    public final boolean W(boolean z) {
        return false;
    }

    @Override
    public final void e(mi9 mi9Var) {
        po9 po9Var = this.a.E;
        if (po9Var != null) {
            xk9 xk9Var = ((hk9) po9Var).a;
            xk9Var.l4(mi9Var);
            xk9Var.p3.j(mi9Var, true);
        }
    }

    @Override
    public final boolean i() {
        so9 so9Var = this.a;
        po9 po9Var = so9Var.E;
        if (po9Var != null && so9Var.y != null) {
            return ((hk9) po9Var).a.Y4();
        }
        return false;
    }

    @Override
    public final void l(int i, int i2) {
        kj9 kj9Var;
        so9 so9Var = this.a;
        po9 po9Var = so9Var.E;
        if (po9Var != null && so9Var.y != null && (kj9Var = ((hk9) po9Var).a.R3) != null) {
            kj9Var.f(i, i2);
        }
    }

    @Override
    public final void s(mi9 mi9Var, int i, int i2) {
        po9 po9Var;
        qob textSelectionHelper;
        so9 so9Var = this.a;
        if (!so9Var.n && i != i2 && (po9Var = so9Var.E) != null && (textSelectionHelper = ((hk9) po9Var).a.getTextSelectionHelper()) != null) {
            mi9Var.post(new iz0(this, mi9Var, i2, textSelectionHelper, i, (byte) 7));
        }
    }

    @Override
    public final boolean w(mi9 mi9Var) {
        return false;
    }

    @Override
    public final void G() {
    }
}
