package defpackage;

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;
public final class tt9 implements on9 {
    public final xt9 a;

    public tt9(xt9 xt9Var) {
        this.a = xt9Var;
    }

    @Override
    public final void G(CharSequence charSequence) {
        ut9 ut9Var = this.a.E;
        if (ut9Var != null) {
            lp9 lp9Var = (lp9) ut9Var;
            if (charSequence != null && charSequence.length() > 0) {
                lp9Var.a.B4(charSequence.toString());
            }
        }
    }

    @Override
    public final void I(Editable editable) {
        xt9 xt9Var = this.a;
        if (xt9Var.y != null) {
            xt9Var.v();
            ut9 ut9Var = xt9Var.E;
            if (ut9Var != null) {
                cq9 cq9Var = ((lp9) ut9Var).a;
                oo9 oo9Var = cq9Var.S3;
                if (oo9Var != null) {
                    oo9Var.g();
                }
                cq9Var.q3.onContentChanged();
            }
            TL_iv.PageBlock pageBlock = xt9Var.y.b;
            if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                xt9Var.invalidate();
            } else if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                xt9Var.invalidate();
                int measuredWidth = xt9Var.getMeasuredWidth();
                if (measuredWidth > 0) {
                    if (xt9Var.e(measuredWidth, xt9Var.getPaddingBottom() + xt9Var.h.getMeasuredHeight() + xt9Var.b.getMeasuredHeight() + xt9Var.getPaddingTop()) == xt9Var.P) {
                        return;
                    }
                }
                xt9Var.requestLayout();
            }
        }
    }

    @Override
    public final void M(pn9 pn9Var) {
        wl0 wl0Var;
        xt9 xt9Var = this.a;
        ut9 ut9Var = xt9Var.E;
        if (ut9Var != null && (wl0Var = xt9Var.y) != null) {
            ((lp9) ut9Var).a.a4(wl0Var);
        }
    }

    @Override
    public final boolean O(boolean z) {
        return false;
    }

    @Override
    public final void d(pn9 pn9Var) {
        ut9 ut9Var = this.a.E;
        if (ut9Var != null) {
            cq9 cq9Var = ((lp9) ut9Var).a;
            cq9Var.p4(pn9Var);
            cq9Var.q3.j(pn9Var, true);
        }
    }

    @Override
    public final boolean h() {
        xt9 xt9Var = this.a;
        ut9 ut9Var = xt9Var.E;
        if (ut9Var != null && xt9Var.y != null) {
            return ((lp9) ut9Var).a.c5();
        }
        return false;
    }

    @Override
    public final void k(int i, int i2) {
        oo9 oo9Var;
        xt9 xt9Var = this.a;
        ut9 ut9Var = xt9Var.E;
        if (ut9Var != null && xt9Var.y != null && (oo9Var = ((lp9) ut9Var).a.S3) != null) {
            oo9Var.f(i, i2);
        }
    }

    @Override
    public final void n(pn9 pn9Var, int i, int i2) {
        ut9 ut9Var;
        lub textSelectionHelper;
        xt9 xt9Var = this.a;
        if (!xt9Var.n && i != i2 && (ut9Var = xt9Var.E) != null && (textSelectionHelper = ((lp9) ut9Var).a.getTextSelectionHelper()) != null) {
            pn9Var.post(new q01(this, pn9Var, i2, textSelectionHelper, i, (byte) 7));
        }
    }

    @Override
    public final boolean x(pn9 pn9Var) {
        return false;
    }

    @Override
    public final boolean z(pn9 pn9Var) {
        pn9 pn9Var2 = this.a.f;
        pn9Var2.P();
        pn9Var2.setSelection(pn9Var2.length());
        return true;
    }

    @Override
    public final void A() {
    }
}
