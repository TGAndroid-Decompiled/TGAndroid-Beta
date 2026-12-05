package defpackage;

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;
public final class vs9 implements sm9 {
    public final zs9 a;

    public vs9(zs9 zs9Var) {
        this.a = zs9Var;
    }

    @Override
    public final boolean F(tm9 tm9Var) {
        tm9 tm9Var2 = this.a.f;
        tm9Var2.P();
        tm9Var2.setSelection(tm9Var2.length());
        return true;
    }

    @Override
    public final void J(CharSequence charSequence) {
        ws9 ws9Var = this.a.E;
        if (ws9Var != null) {
            no9 no9Var = (no9) ws9Var;
            if (charSequence != null && charSequence.length() > 0) {
                no9Var.a.A4(charSequence.toString());
            }
        }
    }

    @Override
    public final void M(Editable editable) {
        zs9 zs9Var = this.a;
        if (zs9Var.y != null) {
            zs9Var.v();
            ws9 ws9Var = zs9Var.E;
            if (ws9Var != null) {
                dp9 dp9Var = ((no9) ws9Var).a;
                rn9 rn9Var = dp9Var.R3;
                if (rn9Var != null) {
                    rn9Var.g();
                }
                dp9Var.p3.onContentChanged();
            }
            TL_iv.PageBlock pageBlock = zs9Var.y.b;
            if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                zs9Var.invalidate();
            } else if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                zs9Var.invalidate();
                int measuredWidth = zs9Var.getMeasuredWidth();
                if (measuredWidth > 0) {
                    if (zs9Var.e(measuredWidth, zs9Var.getPaddingBottom() + zs9Var.h.getMeasuredHeight() + zs9Var.b.getMeasuredHeight() + zs9Var.getPaddingTop()) == zs9Var.P) {
                        return;
                    }
                }
                zs9Var.requestLayout();
            }
        }
    }

    @Override
    public final void P(tm9 tm9Var) {
        kl0 kl0Var;
        zs9 zs9Var = this.a;
        ws9 ws9Var = zs9Var.E;
        if (ws9Var != null && (kl0Var = zs9Var.y) != null) {
            ((no9) ws9Var).a.Z3(kl0Var);
        }
    }

    @Override
    public final boolean R(boolean z) {
        return false;
    }

    @Override
    public final void e(tm9 tm9Var) {
        ws9 ws9Var = this.a.E;
        if (ws9Var != null) {
            dp9 dp9Var = ((no9) ws9Var).a;
            dp9Var.o4(tm9Var);
            dp9Var.p3.g(tm9Var, true);
        }
    }

    @Override
    public final boolean j() {
        zs9 zs9Var = this.a;
        ws9 ws9Var = zs9Var.E;
        if (ws9Var != null && zs9Var.y != null) {
            return ((no9) ws9Var).a.b5();
        }
        return false;
    }

    @Override
    public final void p(int i, int i2) {
        rn9 rn9Var;
        zs9 zs9Var = this.a;
        ws9 ws9Var = zs9Var.E;
        if (ws9Var != null && zs9Var.y != null && (rn9Var = ((no9) ws9Var).a.R3) != null) {
            rn9Var.f(i, i2);
        }
    }

    @Override
    public final void s(tm9 tm9Var, int i, int i2) {
        ws9 ws9Var;
        mtb textSelectionHelper;
        zs9 zs9Var = this.a;
        if (!zs9Var.n && i != i2 && (ws9Var = zs9Var.E) != null && (textSelectionHelper = ((no9) ws9Var).a.getTextSelectionHelper()) != null) {
            tm9Var.post(new g01(this, tm9Var, i2, textSelectionHelper, i, (byte) 7));
        }
    }

    @Override
    public final boolean w(tm9 tm9Var) {
        return false;
    }

    @Override
    public final void G() {
    }
}
