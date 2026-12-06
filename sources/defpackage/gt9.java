package defpackage;

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;
public final class gt9 implements dn9 {
    public final kt9 a;

    public gt9(kt9 kt9Var) {
        this.a = kt9Var;
    }

    @Override
    public final boolean E(en9 en9Var) {
        en9 en9Var2 = this.a.f;
        en9Var2.P();
        en9Var2.setSelection(en9Var2.length());
        return true;
    }

    @Override
    public final void J(CharSequence charSequence) {
        ht9 ht9Var = this.a.E;
        if (ht9Var != null) {
            yo9 yo9Var = (yo9) ht9Var;
            if (charSequence != null && charSequence.length() > 0) {
                yo9Var.a.B4(charSequence.toString());
            }
        }
    }

    @Override
    public final void M(Editable editable) {
        kt9 kt9Var = this.a;
        if (kt9Var.y != null) {
            kt9Var.v();
            ht9 ht9Var = kt9Var.E;
            if (ht9Var != null) {
                op9 op9Var = ((yo9) ht9Var).a;
                co9 co9Var = op9Var.S3;
                if (co9Var != null) {
                    co9Var.g();
                }
                op9Var.q3.onContentChanged();
            }
            TL_iv.PageBlock pageBlock = kt9Var.y.b;
            if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                kt9Var.invalidate();
            } else if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                kt9Var.invalidate();
                int measuredWidth = kt9Var.getMeasuredWidth();
                if (measuredWidth > 0) {
                    if (kt9Var.e(measuredWidth, kt9Var.getPaddingBottom() + kt9Var.h.getMeasuredHeight() + kt9Var.b.getMeasuredHeight() + kt9Var.getPaddingTop()) == kt9Var.P) {
                        return;
                    }
                }
                kt9Var.requestLayout();
            }
        }
    }

    @Override
    public final void P(en9 en9Var) {
        ql0 ql0Var;
        kt9 kt9Var = this.a;
        ht9 ht9Var = kt9Var.E;
        if (ht9Var != null && (ql0Var = kt9Var.y) != null) {
            ((yo9) ht9Var).a.a4(ql0Var);
        }
    }

    @Override
    public final boolean R(boolean z) {
        return false;
    }

    @Override
    public final void d(en9 en9Var) {
        ht9 ht9Var = this.a.E;
        if (ht9Var != null) {
            op9 op9Var = ((yo9) ht9Var).a;
            op9Var.p4(en9Var);
            op9Var.q3.k(en9Var, true);
        }
    }

    @Override
    public final boolean i() {
        kt9 kt9Var = this.a;
        ht9 ht9Var = kt9Var.E;
        if (ht9Var != null && kt9Var.y != null) {
            return ((yo9) ht9Var).a.c5();
        }
        return false;
    }

    @Override
    public final void m(int i, int i2) {
        co9 co9Var;
        kt9 kt9Var = this.a;
        ht9 ht9Var = kt9Var.E;
        if (ht9Var != null && kt9Var.y != null && (co9Var = ((yo9) ht9Var).a.S3) != null) {
            co9Var.f(i, i2);
        }
    }

    @Override
    public final void q(en9 en9Var, int i, int i2) {
        ht9 ht9Var;
        ttb textSelectionHelper;
        kt9 kt9Var = this.a;
        if (!kt9Var.n && i != i2 && (ht9Var = kt9Var.E) != null && (textSelectionHelper = ((yo9) ht9Var).a.getTextSelectionHelper()) != null) {
            en9Var.post(new l01(this, en9Var, i2, textSelectionHelper, i, (byte) 7));
        }
    }

    @Override
    public final boolean w(en9 en9Var) {
        return false;
    }

    @Override
    public final void F() {
    }
}
