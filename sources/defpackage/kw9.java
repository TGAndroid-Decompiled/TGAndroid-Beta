package defpackage;

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;
public final class kw9 implements vq9 {
    public final tw9 a;
    public final qw9 b;

    public kw9(qw9 qw9Var, tw9 tw9Var) {
        this.b = qw9Var;
        this.a = tw9Var;
    }

    @Override
    public final boolean E0(wq9 wq9Var) {
        return false;
    }

    @Override
    public final void H1(Editable editable) {
        TL_iv.pageTableCell pagetablecell = this.a.b;
        if (pagetablecell != null) {
            pvb.d(pagetablecell, editable);
        }
        qw9 qw9Var = this.b;
        qw9Var.w.requestLayout();
        ps9 ps9Var = qw9Var.F;
        if (ps9Var != null && qw9Var.a != null) {
            ps9Var.a();
        }
    }

    @Override
    public final void J(final wq9 wq9Var, final int i, final int i2) {
        ps9 ps9Var;
        final qyb textSelectionHelper;
        final int l;
        qw9 qw9Var = this.b;
        if (!qw9Var.H && i != i2 && (ps9Var = qw9Var.F) != null && (textSelectionHelper = ps9Var.a.getTextSelectionHelper()) != null) {
            if ((!textSelectionHelper.w() || textSelectionHelper.W != qw9Var) && (l = qw9Var.l(this.a.b)) >= 0) {
                qw9Var.post(new Runnable() {
                    @Override
                    public final void run() {
                        qw9 qw9Var2 = kw9.this.b;
                        wq9 wq9Var2 = wq9Var;
                        int length = wq9Var2.length();
                        int i3 = i2;
                        if (length >= i3 && wq9Var2.getSelectionStart() != wq9Var2.getSelectionEnd() && textSelectionHelper.i0(qw9Var2, l, i, i3)) {
                            qw9Var2.H = true;
                            wq9Var2.setSelection(i3);
                            qw9Var2.H = false;
                        }
                    }
                });
            }
        }
    }

    @Override
    public final boolean S(wq9 wq9Var) {
        return false;
    }

    @Override
    public final boolean b2(boolean z) {
        return this.b.u(this.a, z);
    }

    @Override
    public final void d(wq9 wq9Var) {
        ps9 ps9Var = this.b.F;
        if (ps9Var != null) {
            ht9 ht9Var = ps9Var.a;
            ht9Var.q4(wq9Var);
            ht9Var.p3.x(wq9Var, true);
        }
    }

    @Override
    public final void i1(CharSequence charSequence) {
        ps9 ps9Var = this.b.F;
        if (ps9Var != null && charSequence != null && charSequence.length() > 0) {
            ps9Var.a.C4(charSequence.toString());
        }
    }

    @Override
    public final boolean m() {
        qw9 qw9Var = this.b;
        ps9 ps9Var = qw9Var.F;
        if (ps9Var != null && qw9Var.a != null) {
            return ps9Var.a.d5();
        }
        return false;
    }

    @Override
    public final void y(int i, int i2) {
        wr9 wr9Var;
        qw9 qw9Var = this.b;
        ps9 ps9Var = qw9Var.F;
        if (ps9Var != null && qw9Var.a != null && (wr9Var = ps9Var.a.R3) != null) {
            wr9Var.f(i, i2);
        }
    }

    @Override
    public final void F0() {
    }

    @Override
    public final void T1(wq9 wq9Var) {
    }
}
