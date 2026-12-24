package defpackage;

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;
public final class s3a implements ox9 {
    public final w3a a;

    public s3a(w3a w3aVar) {
        this.a = w3aVar;
    }

    @Override
    public final void F1(px9 px9Var) {
        nn0 nn0Var;
        w3a w3aVar = this.a;
        t3a t3aVar = w3aVar.H;
        if (t3aVar != null && (nn0Var = w3aVar.y) != null) {
            ((lz9) t3aVar).a.b4(nn0Var);
        }
    }

    @Override
    public final boolean L(px9 px9Var) {
        return false;
    }

    @Override
    public final boolean N1(boolean z) {
        return false;
    }

    @Override
    public final void Y0(CharSequence charSequence) {
        t3a t3aVar = this.a.H;
        if (t3aVar != null) {
            lz9 lz9Var = (lz9) t3aVar;
            if (charSequence != null && charSequence.length() > 0) {
                lz9Var.a.C4(charSequence.toString());
            }
        }
    }

    @Override
    public final void a(px9 px9Var) {
        t3a t3aVar = this.a.H;
        if (t3aVar != null) {
            b0a b0aVar = ((lz9) t3aVar).a;
            b0aVar.q4(px9Var);
            b0aVar.s3.B(px9Var, true);
        }
    }

    @Override
    public final boolean g() {
        w3a w3aVar = this.a;
        t3a t3aVar = w3aVar.H;
        if (t3aVar != null && w3aVar.y != null) {
            return ((lz9) t3aVar).a.d5();
        }
        return false;
    }

    @Override
    public final void t(int i, int i2) {
        py9 py9Var;
        w3a w3aVar = this.a;
        t3a t3aVar = w3aVar.H;
        if (t3aVar != null && w3aVar.y != null && (py9Var = ((lz9) t3aVar).a.U3) != null) {
            py9Var.f(i, i2);
        }
    }

    @Override
    public final boolean v0(px9 px9Var) {
        px9 px9Var2 = this.a.f;
        px9Var2.P();
        px9Var2.setSelection(px9Var2.length());
        return true;
    }

    @Override
    public final void v1(Editable editable) {
        w3a w3aVar = this.a;
        if (w3aVar.y != null) {
            w3aVar.v();
            t3a t3aVar = w3aVar.H;
            if (t3aVar != null) {
                b0a b0aVar = ((lz9) t3aVar).a;
                py9 py9Var = b0aVar.U3;
                if (py9Var != null) {
                    py9Var.g();
                }
                b0aVar.s3.onContentChanged();
            }
            TL_iv.PageBlock pageBlock = w3aVar.y.b;
            if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                w3aVar.invalidate();
            } else if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                w3aVar.invalidate();
                int measuredWidth = w3aVar.getMeasuredWidth();
                if (measuredWidth > 0) {
                    if (w3aVar.e(measuredWidth, w3aVar.getPaddingBottom() + w3aVar.h.getMeasuredHeight() + w3aVar.b.getMeasuredHeight() + w3aVar.getPaddingTop()) == w3aVar.S) {
                        return;
                    }
                }
                w3aVar.requestLayout();
            }
        }
    }

    @Override
    public final void x(px9 px9Var, int i, int i2) {
        t3a t3aVar;
        m6c textSelectionHelper;
        w3a w3aVar = this.a;
        if (!w3aVar.n && i != i2 && (t3aVar = w3aVar.H) != null && (textSelectionHelper = ((lz9) t3aVar).a.getTextSelectionHelper()) != null) {
            px9Var.post(new g21(this, px9Var, i2, textSelectionHelper, i, (byte) 7));
        }
    }

    @Override
    public final void w0() {
    }
}
