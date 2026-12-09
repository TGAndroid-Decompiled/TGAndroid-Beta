package defpackage;

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;
public final class lt9 implements xn9 {
    public final ut9 a;
    public final rt9 b;

    public lt9(rt9 rt9Var, ut9 ut9Var) {
        this.b = rt9Var;
        this.a = ut9Var;
    }

    @Override
    public final boolean E(yn9 yn9Var) {
        return false;
    }

    @Override
    public final void L(CharSequence charSequence) {
        rp9 rp9Var = this.b.F;
        if (rp9Var != null && charSequence != null && charSequence.length() > 0) {
            rp9Var.a.B4(charSequence.toString());
        }
    }

    @Override
    public final void Q(Editable editable) {
        TL_iv.pageTableCell pagetablecell = this.a.b;
        if (pagetablecell != null) {
            orb.d(pagetablecell, editable);
        }
        rt9 rt9Var = this.b;
        rt9Var.w.requestLayout();
        rp9 rp9Var = rt9Var.F;
        if (rp9Var != null && rt9Var.a != null) {
            rp9Var.a();
        }
    }

    @Override
    public final boolean V(boolean z) {
        return this.b.u(this.a, z);
    }

    @Override
    public final void d(yn9 yn9Var) {
        rp9 rp9Var = this.b.F;
        if (rp9Var != null) {
            jq9 jq9Var = rp9Var.a;
            jq9Var.p4(yn9Var);
            jq9Var.q3.m(yn9Var, true);
        }
    }

    @Override
    public final boolean h() {
        rt9 rt9Var = this.b;
        rp9 rp9Var = rt9Var.F;
        if (rp9Var != null && rt9Var.a != null) {
            return rp9Var.a.c5();
        }
        return false;
    }

    @Override
    public final void k(int i, int i2) {
        wo9 wo9Var;
        rt9 rt9Var = this.b;
        rp9 rp9Var = rt9Var.F;
        if (rp9Var != null && rt9Var.a != null && (wo9Var = rp9Var.a.S3) != null) {
            wo9Var.f(i, i2);
        }
    }

    @Override
    public final void t(final yn9 yn9Var, final int i, final int i2) {
        rp9 rp9Var;
        final pub textSelectionHelper;
        final int l;
        rt9 rt9Var = this.b;
        if (!rt9Var.H && i != i2 && (rp9Var = rt9Var.F) != null && (textSelectionHelper = rp9Var.a.getTextSelectionHelper()) != null) {
            if ((!textSelectionHelper.w() || textSelectionHelper.W != rt9Var) && (l = rt9Var.l(this.a.b)) >= 0) {
                rt9Var.post(new Runnable() {
                    @Override
                    public final void run() {
                        rt9 rt9Var2 = lt9.this.b;
                        yn9 yn9Var2 = yn9Var;
                        int length = yn9Var2.length();
                        int i3 = i2;
                        if (length >= i3 && yn9Var2.getSelectionStart() != yn9Var2.getSelectionEnd() && textSelectionHelper.i0(rt9Var2, l, i, i3)) {
                            rt9Var2.H = true;
                            yn9Var2.setSelection(i3);
                            rt9Var2.H = false;
                        }
                    }
                });
            }
        }
    }

    @Override
    public final boolean y(yn9 yn9Var) {
        return false;
    }

    @Override
    public final void G() {
    }

    @Override
    public final void T(yn9 yn9Var) {
    }
}
