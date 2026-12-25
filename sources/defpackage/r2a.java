package defpackage;

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;
public final class r2a implements ow9 {
    public final v2a a;

    public r2a(v2a v2aVar) {
        this.a = v2aVar;
    }

    @Override
    public final void E1(pw9 pw9Var) {
        mn0 mn0Var;
        v2a v2aVar = this.a;
        s2a s2aVar = v2aVar.H;
        if (s2aVar != null && (mn0Var = v2aVar.y) != null) {
            ((jy9) s2aVar).a.c4(mn0Var);
        }
    }

    @Override
    public final boolean L(pw9 pw9Var) {
        return false;
    }

    @Override
    public final boolean N1(boolean z) {
        return false;
    }

    @Override
    public final void X0(CharSequence charSequence) {
        s2a s2aVar = this.a.H;
        if (s2aVar != null) {
            jy9 jy9Var = (jy9) s2aVar;
            if (charSequence != null && charSequence.length() > 0) {
                jy9Var.a.D4(charSequence.toString());
            }
        }
    }

    @Override
    public final void a(pw9 pw9Var) {
        s2a s2aVar = this.a.H;
        if (s2aVar != null) {
            az9 az9Var = ((jy9) s2aVar).a;
            az9Var.r4(pw9Var);
            az9Var.s3.B(pw9Var, true);
        }
    }

    @Override
    public final boolean g() {
        v2a v2aVar = this.a;
        s2a s2aVar = v2aVar.H;
        if (s2aVar != null && v2aVar.y != null) {
            return ((jy9) s2aVar).a.e5();
        }
        return false;
    }

    @Override
    public final void t(int i, int i2) {
        ox9 ox9Var;
        v2a v2aVar = this.a;
        s2a s2aVar = v2aVar.H;
        if (s2aVar != null && v2aVar.y != null && (ox9Var = ((jy9) s2aVar).a.U3) != null) {
            ox9Var.f(i, i2);
        }
    }

    @Override
    public final boolean u0(pw9 pw9Var) {
        pw9 pw9Var2 = this.a.f;
        pw9Var2.P();
        pw9Var2.setSelection(pw9Var2.length());
        return true;
    }

    @Override
    public final void u1(Editable editable) {
        v2a v2aVar = this.a;
        if (v2aVar.y != null) {
            v2aVar.v();
            s2a s2aVar = v2aVar.H;
            if (s2aVar != null) {
                az9 az9Var = ((jy9) s2aVar).a;
                ox9 ox9Var = az9Var.U3;
                if (ox9Var != null) {
                    ox9Var.g();
                }
                az9Var.s3.onContentChanged();
            }
            TL_iv.PageBlock pageBlock = v2aVar.y.b;
            if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                v2aVar.invalidate();
            } else if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                v2aVar.invalidate();
                int measuredWidth = v2aVar.getMeasuredWidth();
                if (measuredWidth > 0) {
                    if (v2aVar.e(measuredWidth, v2aVar.getPaddingBottom() + v2aVar.h.getMeasuredHeight() + v2aVar.b.getMeasuredHeight() + v2aVar.getPaddingTop()) == v2aVar.S) {
                        return;
                    }
                }
                v2aVar.requestLayout();
            }
        }
    }

    @Override
    public final void x(pw9 pw9Var, int i, int i2) {
        s2a s2aVar;
        f5c textSelectionHelper;
        v2a v2aVar = this.a;
        if (!v2aVar.n && i != i2 && (s2aVar = v2aVar.H) != null && (textSelectionHelper = ((jy9) s2aVar).a.getTextSelectionHelper()) != null) {
            pw9Var.post(new e21(this, pw9Var, i2, textSelectionHelper, i, (byte) 7));
        }
    }

    @Override
    public final void v0() {
    }
}
