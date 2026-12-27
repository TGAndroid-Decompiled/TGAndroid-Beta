package defpackage;

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;
public final class l3a implements hx9 {
    public final p3a a;

    public l3a(p3a p3aVar) {
        this.a = p3aVar;
    }

    @Override
    public final void G(ix9 ix9Var, int i, int i2) {
        m3a m3aVar;
        qpd textSelectionHelper;
        p3a p3aVar = this.a;
        if (!p3aVar.n && i != i2 && (m3aVar = p3aVar.H) != null && (textSelectionHelper = ((ez9) m3aVar).a.getTextSelectionHelper()) != null) {
            ix9Var.post(new a21(this, ix9Var, i2, textSelectionHelper, i, (byte) 7));
        }
    }

    @Override
    public final void I1(ix9 ix9Var) {
        jn0 jn0Var;
        p3a p3aVar = this.a;
        m3a m3aVar = p3aVar.H;
        if (m3aVar != null && (jn0Var = p3aVar.y) != null) {
            ((ez9) m3aVar).a.c4(jn0Var);
        }
    }

    @Override
    public final boolean M(ix9 ix9Var) {
        return false;
    }

    @Override
    public final boolean Q1(boolean z) {
        return false;
    }

    @Override
    public final void a1(CharSequence charSequence) {
        m3a m3aVar = this.a.H;
        if (m3aVar != null) {
            ez9 ez9Var = (ez9) m3aVar;
            if (charSequence != null && charSequence.length() > 0) {
                ez9Var.a.D4(charSequence.toString());
            }
        }
    }

    @Override
    public final void e(ix9 ix9Var) {
        m3a m3aVar = this.a.H;
        if (m3aVar != null) {
            uz9 uz9Var = ((ez9) m3aVar).a;
            uz9Var.r4(ix9Var);
            uz9Var.s3.X(ix9Var, true);
        }
    }

    @Override
    public final boolean p() {
        p3a p3aVar = this.a;
        m3a m3aVar = p3aVar.H;
        if (m3aVar != null && p3aVar.y != null) {
            return ((ez9) m3aVar).a.e5();
        }
        return false;
    }

    @Override
    public final void v(int i, int i2) {
        iy9 iy9Var;
        p3a p3aVar = this.a;
        m3a m3aVar = p3aVar.H;
        if (m3aVar != null && p3aVar.y != null && (iy9Var = ((ez9) m3aVar).a.U3) != null) {
            iy9Var.f(i, i2);
        }
    }

    @Override
    public final boolean w0(ix9 ix9Var) {
        ix9 ix9Var2 = this.a.f;
        ix9Var2.P();
        ix9Var2.setSelection(ix9Var2.length());
        return true;
    }

    @Override
    public final void z1(Editable editable) {
        p3a p3aVar = this.a;
        if (p3aVar.y != null) {
            p3aVar.v();
            m3a m3aVar = p3aVar.H;
            if (m3aVar != null) {
                uz9 uz9Var = ((ez9) m3aVar).a;
                iy9 iy9Var = uz9Var.U3;
                if (iy9Var != null) {
                    iy9Var.g();
                }
                uz9Var.s3.onContentChanged();
            }
            TL_iv.PageBlock pageBlock = p3aVar.y.b;
            if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                p3aVar.invalidate();
            } else if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                p3aVar.invalidate();
                int measuredWidth = p3aVar.getMeasuredWidth();
                if (measuredWidth > 0) {
                    if (p3aVar.e(measuredWidth, p3aVar.getPaddingBottom() + p3aVar.h.getMeasuredHeight() + p3aVar.b.getMeasuredHeight() + p3aVar.getPaddingTop()) == p3aVar.S) {
                        return;
                    }
                }
                p3aVar.requestLayout();
            }
        }
    }

    @Override
    public final void x0() {
    }
}
