package defpackage;

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;
public final class fs9 implements sm9 {
    public final os9 a;
    public final ls9 b;

    public fs9(ls9 ls9Var, os9 os9Var) {
        this.b = ls9Var;
        this.a = os9Var;
    }

    @Override
    public final boolean F(tm9 tm9Var) {
        return false;
    }

    @Override
    public final void J(CharSequence charSequence) {
        lo9 lo9Var = this.b.F;
        if (lo9Var != null && charSequence != null && charSequence.length() > 0) {
            lo9Var.a.A4(charSequence.toString());
        }
    }

    @Override
    public final void M(Editable editable) {
        TL_iv.pageTableCell pagetablecell = this.a.b;
        if (pagetablecell != null) {
            kqb.d(pagetablecell, editable);
        }
        ls9 ls9Var = this.b;
        ls9Var.w.requestLayout();
        lo9 lo9Var = ls9Var.F;
        if (lo9Var != null && ls9Var.a != null) {
            lo9Var.a();
        }
    }

    @Override
    public final boolean R(boolean z) {
        return this.b.u(this.a, z);
    }

    @Override
    public final void e(tm9 tm9Var) {
        lo9 lo9Var = this.b.F;
        if (lo9Var != null) {
            dp9 dp9Var = lo9Var.a;
            dp9Var.o4(tm9Var);
            dp9Var.p3.g(tm9Var, true);
        }
    }

    @Override
    public final boolean j() {
        ls9 ls9Var = this.b;
        lo9 lo9Var = ls9Var.F;
        if (lo9Var != null && ls9Var.a != null) {
            return lo9Var.a.b5();
        }
        return false;
    }

    @Override
    public final void p(int i, int i2) {
        rn9 rn9Var;
        ls9 ls9Var = this.b;
        lo9 lo9Var = ls9Var.F;
        if (lo9Var != null && ls9Var.a != null && (rn9Var = lo9Var.a.R3) != null) {
            rn9Var.f(i, i2);
        }
    }

    @Override
    public final void s(final tm9 tm9Var, final int i, final int i2) {
        lo9 lo9Var;
        final mtb textSelectionHelper;
        final int l;
        ls9 ls9Var = this.b;
        if (!ls9Var.H && i != i2 && (lo9Var = ls9Var.F) != null && (textSelectionHelper = lo9Var.a.getTextSelectionHelper()) != null) {
            if ((!textSelectionHelper.w() || textSelectionHelper.W != ls9Var) && (l = ls9Var.l(this.a.b)) >= 0) {
                ls9Var.post(new Runnable() {
                    @Override
                    public final void run() {
                        ls9 ls9Var2 = fs9.this.b;
                        tm9 tm9Var2 = tm9Var;
                        int length = tm9Var2.length();
                        int i3 = i2;
                        if (length >= i3 && tm9Var2.getSelectionStart() != tm9Var2.getSelectionEnd() && textSelectionHelper.i0(ls9Var2, l, i, i3)) {
                            ls9Var2.H = true;
                            tm9Var2.setSelection(i3);
                            ls9Var2.H = false;
                        }
                    }
                });
            }
        }
    }

    @Override
    public final boolean w(tm9 tm9Var) {
        return false;
    }

    @Override
    public final void G() {
    }

    @Override
    public final void P(tm9 tm9Var) {
    }
}
