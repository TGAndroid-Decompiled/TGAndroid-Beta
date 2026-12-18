package defpackage;

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;
public final class c2a implements xv9 {
    public final g2a a;

    public c2a(g2a g2aVar) {
        this.a = g2aVar;
    }

    @Override
    public final void F(yv9 yv9Var, int i, int i2) {
        d2a d2aVar;
        k4c textSelectionHelper;
        g2a g2aVar = this.a;
        if (!g2aVar.n && i != i2 && (d2aVar = g2aVar.H) != null && (textSelectionHelper = ((tx9) d2aVar).a.getTextSelectionHelper()) != null) {
            yv9Var.post(new g11(this, yv9Var, i2, textSelectionHelper, i, (byte) 7));
        }
    }

    @Override
    public final void F1(yv9 yv9Var) {
        mm0 mm0Var;
        g2a g2aVar = this.a;
        d2a d2aVar = g2aVar.H;
        if (d2aVar != null && (mm0Var = g2aVar.y) != null) {
            ((tx9) d2aVar).a.a4(mm0Var);
        }
    }

    @Override
    public final boolean N(yv9 yv9Var) {
        return false;
    }

    @Override
    public final boolean N1(boolean z) {
        return false;
    }

    @Override
    public final void Z0(CharSequence charSequence) {
        d2a d2aVar = this.a.H;
        if (d2aVar != null) {
            tx9 tx9Var = (tx9) d2aVar;
            if (charSequence != null && charSequence.length() > 0) {
                tx9Var.a.B4(charSequence.toString());
            }
        }
    }

    @Override
    public final void a(yv9 yv9Var) {
        d2a d2aVar = this.a.H;
        if (d2aVar != null) {
            ky9 ky9Var = ((tx9) d2aVar).a;
            ky9Var.p4(yv9Var);
            ky9Var.t3.x(yv9Var, true);
        }
    }

    @Override
    public final boolean l() {
        g2a g2aVar = this.a;
        d2a d2aVar = g2aVar.H;
        if (d2aVar != null && g2aVar.y != null) {
            return ((tx9) d2aVar).a.c5();
        }
        return false;
    }

    @Override
    public final void u(int i, int i2) {
        xw9 xw9Var;
        g2a g2aVar = this.a;
        d2a d2aVar = g2aVar.H;
        if (d2aVar != null && g2aVar.y != null && (xw9Var = ((tx9) d2aVar).a.V3) != null) {
            xw9Var.f(i, i2);
        }
    }

    @Override
    public final boolean w0(yv9 yv9Var) {
        yv9 yv9Var2 = this.a.f;
        yv9Var2.P();
        yv9Var2.setSelection(yv9Var2.length());
        return true;
    }

    @Override
    public final void w1(Editable editable) {
        g2a g2aVar = this.a;
        if (g2aVar.y != null) {
            g2aVar.v();
            d2a d2aVar = g2aVar.H;
            if (d2aVar != null) {
                ky9 ky9Var = ((tx9) d2aVar).a;
                xw9 xw9Var = ky9Var.V3;
                if (xw9Var != null) {
                    xw9Var.g();
                }
                ky9Var.t3.onContentChanged();
            }
            TL_iv.PageBlock pageBlock = g2aVar.y.b;
            if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                g2aVar.invalidate();
            } else if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                g2aVar.invalidate();
                int measuredWidth = g2aVar.getMeasuredWidth();
                if (measuredWidth > 0) {
                    if (g2aVar.e(measuredWidth, g2aVar.getPaddingBottom() + g2aVar.h.getMeasuredHeight() + g2aVar.b.getMeasuredHeight() + g2aVar.getPaddingTop()) == g2aVar.S) {
                        return;
                    }
                }
                g2aVar.requestLayout();
            }
        }
    }

    @Override
    public final void x0() {
    }
}
