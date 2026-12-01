package defpackage;

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;
public final class hq9 implements sk9 {
    public final qq9 a;
    public final nq9 b;

    public hq9(nq9 nq9Var, qq9 qq9Var) {
        this.b = nq9Var;
        this.a = qq9Var;
    }

    @Override
    public final boolean H(tk9 tk9Var) {
        return false;
    }

    @Override
    public final void P(CharSequence charSequence) {
        mm9 mm9Var = this.b.F;
        if (mm9Var != null && charSequence != null && charSequence.length() > 0) {
            mm9Var.a.A4(charSequence.toString());
        }
    }

    @Override
    public final void T(Editable editable) {
        TL_iv.pageTableCell pagetablecell = this.a.b;
        if (pagetablecell != null) {
            aob.d(pagetablecell, editable);
        }
        nq9 nq9Var = this.b;
        nq9Var.w.requestLayout();
        mm9 mm9Var = nq9Var.F;
        if (mm9Var != null && nq9Var.a != null) {
            mm9Var.a();
        }
    }

    @Override
    public final boolean Y(boolean z) {
        return this.b.u(this.a, z);
    }

    @Override
    public final void e(tk9 tk9Var) {
        mm9 mm9Var = this.b.F;
        if (mm9Var != null) {
            en9 en9Var = mm9Var.a;
            en9Var.o4(tk9Var);
            en9Var.p3.g(tk9Var, true);
        }
    }

    @Override
    public final boolean h() {
        nq9 nq9Var = this.b;
        mm9 mm9Var = nq9Var.F;
        if (mm9Var != null && nq9Var.a != null) {
            return mm9Var.a.b5();
        }
        return false;
    }

    @Override
    public final void m(int i, int i2) {
        rl9 rl9Var;
        nq9 nq9Var = this.b;
        mm9 mm9Var = nq9Var.F;
        if (mm9Var != null && nq9Var.a != null && (rl9Var = mm9Var.a.R3) != null) {
            rl9Var.f(i, i2);
        }
    }

    @Override
    public final void u(final tk9 tk9Var, final int i, final int i2) {
        mm9 mm9Var;
        final brb textSelectionHelper;
        final int m;
        nq9 nq9Var = this.b;
        if (!nq9Var.H && i != i2 && (mm9Var = nq9Var.F) != null && (textSelectionHelper = mm9Var.a.getTextSelectionHelper()) != null) {
            if ((!textSelectionHelper.w() || textSelectionHelper.W != nq9Var) && (m = nq9Var.m(this.a.b)) >= 0) {
                nq9Var.post(new Runnable() {
                    @Override
                    public final void run() {
                        nq9 nq9Var2 = hq9.this.b;
                        tk9 tk9Var2 = tk9Var;
                        int length = tk9Var2.length();
                        int i3 = i2;
                        if (length >= i3 && tk9Var2.getSelectionStart() != tk9Var2.getSelectionEnd() && textSelectionHelper.i0(nq9Var2, m, i, i3)) {
                            nq9Var2.H = true;
                            tk9Var2.setSelection(i3);
                            nq9Var2.H = false;
                        }
                    }
                });
            }
        }
    }

    @Override
    public final boolean z(tk9 tk9Var) {
        return false;
    }

    @Override
    public final void I() {
    }

    @Override
    public final void W(tk9 tk9Var) {
    }
}
