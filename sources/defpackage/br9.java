package defpackage;

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;
public final class br9 implements ml9 {
    public final kr9 a;
    public final hr9 b;

    public br9(hr9 hr9Var, kr9 kr9Var) {
        this.b = hr9Var;
        this.a = kr9Var;
    }

    @Override
    public final boolean F(nl9 nl9Var) {
        return false;
    }

    @Override
    public final void M(CharSequence charSequence) {
        gn9 gn9Var = this.b.F;
        if (gn9Var != null && charSequence != null && charSequence.length() > 0) {
            gn9Var.a.B4(charSequence.toString());
        }
    }

    @Override
    public final void O(Editable editable) {
        TL_iv.pageTableCell pagetablecell = this.a.b;
        if (pagetablecell != null) {
            xob.d(pagetablecell, editable);
        }
        hr9 hr9Var = this.b;
        hr9Var.w.requestLayout();
        gn9 gn9Var = hr9Var.F;
        if (gn9Var != null && hr9Var.a != null) {
            gn9Var.a();
        }
    }

    @Override
    public final boolean S(boolean z) {
        return this.b.u(this.a, z);
    }

    @Override
    public final void e(nl9 nl9Var) {
        gn9 gn9Var = this.b.F;
        if (gn9Var != null) {
            yn9 yn9Var = gn9Var.a;
            yn9Var.p4(nl9Var);
            yn9Var.p3.g(nl9Var, true);
        }
    }

    @Override
    public final boolean h() {
        hr9 hr9Var = this.b;
        gn9 gn9Var = hr9Var.F;
        if (gn9Var != null && hr9Var.a != null) {
            return gn9Var.a.c5();
        }
        return false;
    }

    @Override
    public final void p(int i, int i2) {
        lm9 lm9Var;
        hr9 hr9Var = this.b;
        gn9 gn9Var = hr9Var.F;
        if (gn9Var != null && hr9Var.a != null && (lm9Var = gn9Var.a.R3) != null) {
            lm9Var.f(i, i2);
        }
    }

    @Override
    public final void s(final nl9 nl9Var, final int i, final int i2) {
        gn9 gn9Var;
        final zrb textSelectionHelper;
        final int l;
        hr9 hr9Var = this.b;
        if (!hr9Var.H && i != i2 && (gn9Var = hr9Var.F) != null && (textSelectionHelper = gn9Var.a.getTextSelectionHelper()) != null) {
            if ((!textSelectionHelper.w() || textSelectionHelper.W != hr9Var) && (l = hr9Var.l(this.a.b)) >= 0) {
                hr9Var.post(new Runnable() {
                    @Override
                    public final void run() {
                        hr9 hr9Var2 = br9.this.b;
                        nl9 nl9Var2 = nl9Var;
                        int length = nl9Var2.length();
                        int i3 = i2;
                        if (length >= i3 && nl9Var2.getSelectionStart() != nl9Var2.getSelectionEnd() && textSelectionHelper.i0(hr9Var2, l, i, i3)) {
                            hr9Var2.H = true;
                            nl9Var2.setSelection(i3);
                            hr9Var2.H = false;
                        }
                    }
                });
            }
        }
    }

    @Override
    public final boolean z(nl9 nl9Var) {
        return false;
    }

    @Override
    public final void G() {
    }

    @Override
    public final void P(nl9 nl9Var) {
    }
}
