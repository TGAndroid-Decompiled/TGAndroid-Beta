package defpackage;

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;
public final class hp9 implements sj9 {
    public final qp9 a;
    public final np9 b;

    public hp9(np9 np9Var, qp9 qp9Var) {
        this.b = np9Var;
        this.a = qp9Var;
    }

    @Override
    public final boolean E(tj9 tj9Var) {
        return false;
    }

    @Override
    public final void K(CharSequence charSequence) {
        ml9 ml9Var = this.b.F;
        if (ml9Var != null && charSequence != null && charSequence.length() > 0) {
            ml9Var.a.x4(charSequence.toString());
        }
    }

    @Override
    public final void M(Editable editable) {
        TL_iv.pageTableCell pagetablecell = this.a.b;
        if (pagetablecell != null) {
            xmb.d(pagetablecell, editable);
        }
        np9 np9Var = this.b;
        np9Var.w.requestLayout();
        ml9 ml9Var = np9Var.F;
        if (ml9Var != null && np9Var.a != null) {
            ml9Var.a();
        }
    }

    @Override
    public final boolean S(boolean z) {
        return this.b.u(this.a, z);
    }

    @Override
    public final void e(tj9 tj9Var) {
        ml9 ml9Var = this.b.F;
        if (ml9Var != null) {
            em9 em9Var = ml9Var.a;
            em9Var.l4(tj9Var);
            em9Var.p3.u(tj9Var, true);
        }
    }

    @Override
    public final boolean h() {
        np9 np9Var = this.b;
        ml9 ml9Var = np9Var.F;
        if (ml9Var != null && np9Var.a != null) {
            return ml9Var.a.Y4();
        }
        return false;
    }

    @Override
    public final void m(int i, int i2) {
        rk9 rk9Var;
        np9 np9Var = this.b;
        ml9 ml9Var = np9Var.F;
        if (ml9Var != null && np9Var.a != null && (rk9Var = ml9Var.a.R3) != null) {
            rk9Var.f(i, i2);
        }
    }

    @Override
    public final void q(final tj9 tj9Var, final int i, final int i2) {
        ml9 ml9Var;
        final ypb textSelectionHelper;
        final int m;
        np9 np9Var = this.b;
        if (!np9Var.H && i != i2 && (ml9Var = np9Var.F) != null && (textSelectionHelper = ml9Var.a.getTextSelectionHelper()) != null) {
            if ((!textSelectionHelper.w() || textSelectionHelper.W != np9Var) && (m = np9Var.m(this.a.b)) >= 0) {
                np9Var.post(new Runnable() {
                    @Override
                    public final void run() {
                        np9 np9Var2 = hp9.this.b;
                        tj9 tj9Var2 = tj9Var;
                        int length = tj9Var2.length();
                        int i3 = i2;
                        if (length >= i3 && tj9Var2.getSelectionStart() != tj9Var2.getSelectionEnd() && textSelectionHelper.i0(np9Var2, m, i, i3)) {
                            np9Var2.H = true;
                            tj9Var2.setSelection(i3);
                            np9Var2.H = false;
                        }
                    }
                });
            }
        }
    }

    @Override
    public final boolean v(tj9 tj9Var) {
        return false;
    }

    @Override
    public final void F() {
    }

    @Override
    public final void Q(tj9 tj9Var) {
    }
}
