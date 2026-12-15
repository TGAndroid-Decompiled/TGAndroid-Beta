package defpackage;

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;
public final class cv9 implements yo9 {
    public final gv9 a;

    public cv9(gv9 gv9Var) {
        this.a = gv9Var;
    }

    @Override
    public final void F1(zo9 zo9Var) {
        wl0 wl0Var;
        gv9 gv9Var = this.a;
        dv9 dv9Var = gv9Var.E;
        if (dv9Var != null && (wl0Var = gv9Var.y) != null) {
            ((uq9) dv9Var).a.a4(wl0Var);
        }
    }

    @Override
    public final void I(zo9 zo9Var, int i, int i2) {
        dv9 dv9Var;
        hwb textSelectionHelper;
        gv9 gv9Var = this.a;
        if (!gv9Var.n && i != i2 && (dv9Var = gv9Var.E) != null && (textSelectionHelper = ((uq9) dv9Var).a.getTextSelectionHelper()) != null) {
            zo9Var.post(new q01(this, zo9Var, i2, textSelectionHelper, i, (byte) 7));
        }
    }

    @Override
    public final boolean O1(boolean z) {
        return false;
    }

    @Override
    public final boolean U(zo9 zo9Var) {
        return false;
    }

    @Override
    public final void U0(CharSequence charSequence) {
        dv9 dv9Var = this.a.E;
        if (dv9Var != null) {
            uq9 uq9Var = (uq9) dv9Var;
            if (charSequence != null && charSequence.length() > 0) {
                uq9Var.a.B4(charSequence.toString());
            }
        }
    }

    @Override
    public final void d(zo9 zo9Var) {
        dv9 dv9Var = this.a.E;
        if (dv9Var != null) {
            kr9 kr9Var = ((uq9) dv9Var).a;
            kr9Var.p4(zo9Var);
            kr9Var.q3.r(zo9Var, true);
        }
    }

    @Override
    public final boolean l() {
        gv9 gv9Var = this.a;
        dv9 dv9Var = gv9Var.E;
        if (dv9Var != null && gv9Var.y != null) {
            return ((uq9) dv9Var).a.c5();
        }
        return false;
    }

    @Override
    public final void l1(Editable editable) {
        gv9 gv9Var = this.a;
        if (gv9Var.y != null) {
            gv9Var.v();
            dv9 dv9Var = gv9Var.E;
            if (dv9Var != null) {
                kr9 kr9Var = ((uq9) dv9Var).a;
                yp9 yp9Var = kr9Var.S3;
                if (yp9Var != null) {
                    yp9Var.g();
                }
                kr9Var.q3.onContentChanged();
            }
            TL_iv.PageBlock pageBlock = gv9Var.y.b;
            if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                gv9Var.invalidate();
            } else if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                gv9Var.invalidate();
                int measuredWidth = gv9Var.getMeasuredWidth();
                if (measuredWidth > 0) {
                    if (gv9Var.e(measuredWidth, gv9Var.getPaddingBottom() + gv9Var.h.getMeasuredHeight() + gv9Var.b.getMeasuredHeight() + gv9Var.getPaddingTop()) == gv9Var.P) {
                        return;
                    }
                }
                gv9Var.requestLayout();
            }
        }
    }

    @Override
    public final boolean s0(zo9 zo9Var) {
        zo9 zo9Var2 = this.a.f;
        zo9Var2.P();
        zo9Var2.setSelection(zo9Var2.length());
        return true;
    }

    @Override
    public final void z(int i, int i2) {
        yp9 yp9Var;
        gv9 gv9Var = this.a;
        dv9 dv9Var = gv9Var.E;
        if (dv9Var != null && gv9Var.y != null && (yp9Var = ((uq9) dv9Var).a.S3) != null) {
            yp9Var.f(i, i2);
        }
    }

    @Override
    public final void v0() {
    }
}
