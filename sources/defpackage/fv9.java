package defpackage;

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;
public final class fv9 implements ap9 {
    public final jv9 a;

    public fv9(jv9 jv9Var) {
        this.a = jv9Var;
    }

    @Override
    public final void F1(bp9 bp9Var) {
        wl0 wl0Var;
        jv9 jv9Var = this.a;
        gv9 gv9Var = jv9Var.E;
        if (gv9Var != null && (wl0Var = jv9Var.y) != null) {
            ((wq9) gv9Var).a.a4(wl0Var);
        }
    }

    @Override
    public final void I(bp9 bp9Var, int i, int i2) {
        gv9 gv9Var;
        jwb textSelectionHelper;
        jv9 jv9Var = this.a;
        if (!jv9Var.n && i != i2 && (gv9Var = jv9Var.E) != null && (textSelectionHelper = ((wq9) gv9Var).a.getTextSelectionHelper()) != null) {
            bp9Var.post(new q01(this, bp9Var, i2, textSelectionHelper, i, (byte) 7));
        }
    }

    @Override
    public final boolean O1(boolean z) {
        return false;
    }

    @Override
    public final boolean U(bp9 bp9Var) {
        return false;
    }

    @Override
    public final void U0(CharSequence charSequence) {
        gv9 gv9Var = this.a.E;
        if (gv9Var != null) {
            wq9 wq9Var = (wq9) gv9Var;
            if (charSequence != null && charSequence.length() > 0) {
                wq9Var.a.B4(charSequence.toString());
            }
        }
    }

    @Override
    public final void d(bp9 bp9Var) {
        gv9 gv9Var = this.a.E;
        if (gv9Var != null) {
            mr9 mr9Var = ((wq9) gv9Var).a;
            mr9Var.p4(bp9Var);
            mr9Var.q3.r(bp9Var, true);
        }
    }

    @Override
    public final boolean l() {
        jv9 jv9Var = this.a;
        gv9 gv9Var = jv9Var.E;
        if (gv9Var != null && jv9Var.y != null) {
            return ((wq9) gv9Var).a.c5();
        }
        return false;
    }

    @Override
    public final void l1(Editable editable) {
        jv9 jv9Var = this.a;
        if (jv9Var.y != null) {
            jv9Var.v();
            gv9 gv9Var = jv9Var.E;
            if (gv9Var != null) {
                mr9 mr9Var = ((wq9) gv9Var).a;
                aq9 aq9Var = mr9Var.S3;
                if (aq9Var != null) {
                    aq9Var.g();
                }
                mr9Var.q3.onContentChanged();
            }
            TL_iv.PageBlock pageBlock = jv9Var.y.b;
            if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                jv9Var.invalidate();
            } else if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                jv9Var.invalidate();
                int measuredWidth = jv9Var.getMeasuredWidth();
                if (measuredWidth > 0) {
                    if (jv9Var.e(measuredWidth, jv9Var.getPaddingBottom() + jv9Var.h.getMeasuredHeight() + jv9Var.b.getMeasuredHeight() + jv9Var.getPaddingTop()) == jv9Var.P) {
                        return;
                    }
                }
                jv9Var.requestLayout();
            }
        }
    }

    @Override
    public final boolean s0(bp9 bp9Var) {
        bp9 bp9Var2 = this.a.f;
        bp9Var2.P();
        bp9Var2.setSelection(bp9Var2.length());
        return true;
    }

    @Override
    public final void z(int i, int i2) {
        aq9 aq9Var;
        jv9 jv9Var = this.a;
        gv9 gv9Var = jv9Var.E;
        if (gv9Var != null && jv9Var.y != null && (aq9Var = ((wq9) gv9Var).a.S3) != null) {
            aq9Var.f(i, i2);
        }
    }

    @Override
    public final void v0() {
    }
}
