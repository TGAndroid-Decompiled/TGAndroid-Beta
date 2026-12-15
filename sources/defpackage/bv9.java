package defpackage;

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;
public final class bv9 implements xo9 {
    public final fv9 a;

    public bv9(fv9 fv9Var) {
        this.a = fv9Var;
    }

    @Override
    public final void F1(yo9 yo9Var) {
        wl0 wl0Var;
        fv9 fv9Var = this.a;
        cv9 cv9Var = fv9Var.E;
        if (cv9Var != null && (wl0Var = fv9Var.y) != null) {
            ((tq9) cv9Var).a.a4(wl0Var);
        }
    }

    @Override
    public final void I(yo9 yo9Var, int i, int i2) {
        cv9 cv9Var;
        fwb textSelectionHelper;
        fv9 fv9Var = this.a;
        if (!fv9Var.n && i != i2 && (cv9Var = fv9Var.E) != null && (textSelectionHelper = ((tq9) cv9Var).a.getTextSelectionHelper()) != null) {
            yo9Var.post(new q01(this, yo9Var, i2, textSelectionHelper, i, (byte) 7));
        }
    }

    @Override
    public final boolean O1(boolean z) {
        return false;
    }

    @Override
    public final boolean U(yo9 yo9Var) {
        return false;
    }

    @Override
    public final void U0(CharSequence charSequence) {
        cv9 cv9Var = this.a.E;
        if (cv9Var != null) {
            tq9 tq9Var = (tq9) cv9Var;
            if (charSequence != null && charSequence.length() > 0) {
                tq9Var.a.B4(charSequence.toString());
            }
        }
    }

    @Override
    public final void d(yo9 yo9Var) {
        cv9 cv9Var = this.a.E;
        if (cv9Var != null) {
            jr9 jr9Var = ((tq9) cv9Var).a;
            jr9Var.p4(yo9Var);
            jr9Var.q3.r(yo9Var, true);
        }
    }

    @Override
    public final boolean l() {
        fv9 fv9Var = this.a;
        cv9 cv9Var = fv9Var.E;
        if (cv9Var != null && fv9Var.y != null) {
            return ((tq9) cv9Var).a.c5();
        }
        return false;
    }

    @Override
    public final void l1(Editable editable) {
        fv9 fv9Var = this.a;
        if (fv9Var.y != null) {
            fv9Var.v();
            cv9 cv9Var = fv9Var.E;
            if (cv9Var != null) {
                jr9 jr9Var = ((tq9) cv9Var).a;
                xp9 xp9Var = jr9Var.S3;
                if (xp9Var != null) {
                    xp9Var.g();
                }
                jr9Var.q3.onContentChanged();
            }
            TL_iv.PageBlock pageBlock = fv9Var.y.b;
            if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                fv9Var.invalidate();
            } else if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                fv9Var.invalidate();
                int measuredWidth = fv9Var.getMeasuredWidth();
                if (measuredWidth > 0) {
                    if (fv9Var.e(measuredWidth, fv9Var.getPaddingBottom() + fv9Var.h.getMeasuredHeight() + fv9Var.b.getMeasuredHeight() + fv9Var.getPaddingTop()) == fv9Var.P) {
                        return;
                    }
                }
                fv9Var.requestLayout();
            }
        }
    }

    @Override
    public final boolean s0(yo9 yo9Var) {
        yo9 yo9Var2 = this.a.f;
        yo9Var2.P();
        yo9Var2.setSelection(yo9Var2.length());
        return true;
    }

    @Override
    public final void z(int i, int i2) {
        xp9 xp9Var;
        fv9 fv9Var = this.a;
        cv9 cv9Var = fv9Var.E;
        if (cv9Var != null && fv9Var.y != null && (xp9Var = ((tq9) cv9Var).a.S3) != null) {
            xp9Var.f(i, i2);
        }
    }

    @Override
    public final void v0() {
    }
}
