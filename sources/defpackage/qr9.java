package defpackage;

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;
public final class qr9 implements ml9 {
    public final ur9 a;

    public qr9(ur9 ur9Var) {
        this.a = ur9Var;
    }

    @Override
    public final boolean F(nl9 nl9Var) {
        nl9 nl9Var2 = this.a.f;
        nl9Var2.P();
        nl9Var2.setSelection(nl9Var2.length());
        return true;
    }

    @Override
    public final void M(CharSequence charSequence) {
        rr9 rr9Var = this.a.E;
        if (rr9Var != null) {
            in9 in9Var = (in9) rr9Var;
            if (charSequence != null && charSequence.length() > 0) {
                in9Var.a.B4(charSequence.toString());
            }
        }
    }

    @Override
    public final void O(Editable editable) {
        ur9 ur9Var = this.a;
        if (ur9Var.y != null) {
            ur9Var.v();
            rr9 rr9Var = ur9Var.E;
            if (rr9Var != null) {
                yn9 yn9Var = ((in9) rr9Var).a;
                lm9 lm9Var = yn9Var.R3;
                if (lm9Var != null) {
                    lm9Var.g();
                }
                yn9Var.p3.onContentChanged();
            }
            TL_iv.PageBlock pageBlock = ur9Var.y.b;
            if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                ur9Var.invalidate();
            } else if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                ur9Var.invalidate();
                int measuredWidth = ur9Var.getMeasuredWidth();
                if (measuredWidth > 0) {
                    if (ur9Var.e(measuredWidth, ur9Var.getPaddingBottom() + ur9Var.h.getMeasuredHeight() + ur9Var.b.getMeasuredHeight() + ur9Var.getPaddingTop()) == ur9Var.P) {
                        return;
                    }
                }
                ur9Var.requestLayout();
            }
        }
    }

    @Override
    public final void P(nl9 nl9Var) {
        jl0 jl0Var;
        ur9 ur9Var = this.a;
        rr9 rr9Var = ur9Var.E;
        if (rr9Var != null && (jl0Var = ur9Var.y) != null) {
            ((in9) rr9Var).a.a4(jl0Var);
        }
    }

    @Override
    public final boolean S(boolean z) {
        return false;
    }

    @Override
    public final void e(nl9 nl9Var) {
        rr9 rr9Var = this.a.E;
        if (rr9Var != null) {
            yn9 yn9Var = ((in9) rr9Var).a;
            yn9Var.p4(nl9Var);
            yn9Var.p3.g(nl9Var, true);
        }
    }

    @Override
    public final boolean h() {
        ur9 ur9Var = this.a;
        rr9 rr9Var = ur9Var.E;
        if (rr9Var != null && ur9Var.y != null) {
            return ((in9) rr9Var).a.c5();
        }
        return false;
    }

    @Override
    public final void p(int i, int i2) {
        lm9 lm9Var;
        ur9 ur9Var = this.a;
        rr9 rr9Var = ur9Var.E;
        if (rr9Var != null && ur9Var.y != null && (lm9Var = ((in9) rr9Var).a.R3) != null) {
            lm9Var.f(i, i2);
        }
    }

    @Override
    public final void s(nl9 nl9Var, int i, int i2) {
        rr9 rr9Var;
        zrb textSelectionHelper;
        ur9 ur9Var = this.a;
        if (!ur9Var.n && i != i2 && (rr9Var = ur9Var.E) != null && (textSelectionHelper = ((in9) rr9Var).a.getTextSelectionHelper()) != null) {
            nl9Var.post(new f01(this, nl9Var, i2, textSelectionHelper, i, (byte) 7));
        }
    }

    @Override
    public final boolean z(nl9 nl9Var) {
        return false;
    }

    @Override
    public final void G() {
    }
}
