package defpackage;

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;
public final class ar9 implements wk9 {
    public final er9 a;

    public ar9(er9 er9Var) {
        this.a = er9Var;
    }

    @Override
    public final boolean H(xk9 xk9Var) {
        xk9 xk9Var2 = this.a.f;
        xk9Var2.O();
        xk9Var2.setSelection(xk9Var2.length());
        return true;
    }

    @Override
    public final void P(CharSequence charSequence) {
        br9 br9Var = this.a.E;
        if (br9Var != null) {
            sm9 sm9Var = (sm9) br9Var;
            if (charSequence != null && charSequence.length() > 0) {
                sm9Var.a.A4(charSequence.toString());
            }
        }
    }

    @Override
    public final void T(Editable editable) {
        er9 er9Var = this.a;
        if (er9Var.y != null) {
            er9Var.v();
            br9 br9Var = er9Var.E;
            if (br9Var != null) {
                in9 in9Var = ((sm9) br9Var).a;
                vl9 vl9Var = in9Var.R3;
                if (vl9Var != null) {
                    vl9Var.g();
                }
                in9Var.p3.onContentChanged();
            }
            TL_iv.PageBlock pageBlock = er9Var.y.b;
            if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                er9Var.invalidate();
            } else if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                er9Var.invalidate();
                int measuredWidth = er9Var.getMeasuredWidth();
                if (measuredWidth > 0) {
                    if (er9Var.e(measuredWidth, er9Var.getPaddingBottom() + er9Var.h.getMeasuredHeight() + er9Var.b.getMeasuredHeight() + er9Var.getPaddingTop()) == er9Var.P) {
                        return;
                    }
                }
                er9Var.requestLayout();
            }
        }
    }

    @Override
    public final void W(xk9 xk9Var) {
        xk0 xk0Var;
        er9 er9Var = this.a;
        br9 br9Var = er9Var.E;
        if (br9Var != null && (xk0Var = er9Var.y) != null) {
            ((sm9) br9Var).a.Z3(xk0Var);
        }
    }

    @Override
    public final boolean Y(boolean z) {
        return false;
    }

    @Override
    public final void e(xk9 xk9Var) {
        br9 br9Var = this.a.E;
        if (br9Var != null) {
            in9 in9Var = ((sm9) br9Var).a;
            in9Var.o4(xk9Var);
            in9Var.p3.g(xk9Var, true);
        }
    }

    @Override
    public final boolean h() {
        er9 er9Var = this.a;
        br9 br9Var = er9Var.E;
        if (br9Var != null && er9Var.y != null) {
            return ((sm9) br9Var).a.b5();
        }
        return false;
    }

    @Override
    public final void m(int i, int i2) {
        vl9 vl9Var;
        er9 er9Var = this.a;
        br9 br9Var = er9Var.E;
        if (br9Var != null && er9Var.y != null && (vl9Var = ((sm9) br9Var).a.R3) != null) {
            vl9Var.f(i, i2);
        }
    }

    @Override
    public final void u(xk9 xk9Var, int i, int i2) {
        br9 br9Var;
        grb textSelectionHelper;
        er9 er9Var = this.a;
        if (!er9Var.n && i != i2 && (br9Var = er9Var.E) != null && (textSelectionHelper = ((sm9) br9Var).a.getTextSelectionHelper()) != null) {
            xk9Var.post(new tz0(this, xk9Var, i2, textSelectionHelper, i, (byte) 7));
        }
    }

    @Override
    public final boolean z(xk9 xk9Var) {
        return false;
    }

    @Override
    public final void I() {
    }
}
