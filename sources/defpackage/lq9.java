package defpackage;

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;
public final class lq9 implements wk9 {
    public final uq9 a;
    public final rq9 b;

    public lq9(rq9 rq9Var, uq9 uq9Var) {
        this.b = rq9Var;
        this.a = uq9Var;
    }

    @Override
    public final boolean H(xk9 xk9Var) {
        return false;
    }

    @Override
    public final void P(CharSequence charSequence) {
        qm9 qm9Var = this.b.F;
        if (qm9Var != null && charSequence != null && charSequence.length() > 0) {
            qm9Var.a.A4(charSequence.toString());
        }
    }

    @Override
    public final void T(Editable editable) {
        TL_iv.pageTableCell pagetablecell = this.a.b;
        if (pagetablecell != null) {
            eob.d(pagetablecell, editable);
        }
        rq9 rq9Var = this.b;
        rq9Var.w.requestLayout();
        qm9 qm9Var = rq9Var.F;
        if (qm9Var != null && rq9Var.a != null) {
            qm9Var.a();
        }
    }

    @Override
    public final boolean Y(boolean z) {
        return this.b.u(this.a, z);
    }

    @Override
    public final void e(xk9 xk9Var) {
        qm9 qm9Var = this.b.F;
        if (qm9Var != null) {
            in9 in9Var = qm9Var.a;
            in9Var.o4(xk9Var);
            in9Var.p3.g(xk9Var, true);
        }
    }

    @Override
    public final boolean h() {
        rq9 rq9Var = this.b;
        qm9 qm9Var = rq9Var.F;
        if (qm9Var != null && rq9Var.a != null) {
            return qm9Var.a.b5();
        }
        return false;
    }

    @Override
    public final void m(int i, int i2) {
        vl9 vl9Var;
        rq9 rq9Var = this.b;
        qm9 qm9Var = rq9Var.F;
        if (qm9Var != null && rq9Var.a != null && (vl9Var = qm9Var.a.R3) != null) {
            vl9Var.f(i, i2);
        }
    }

    @Override
    public final void u(final xk9 xk9Var, final int i, final int i2) {
        qm9 qm9Var;
        final grb textSelectionHelper;
        final int m;
        rq9 rq9Var = this.b;
        if (!rq9Var.H && i != i2 && (qm9Var = rq9Var.F) != null && (textSelectionHelper = qm9Var.a.getTextSelectionHelper()) != null) {
            if ((!textSelectionHelper.w() || textSelectionHelper.W != rq9Var) && (m = rq9Var.m(this.a.b)) >= 0) {
                rq9Var.post(new Runnable() {
                    @Override
                    public final void run() {
                        rq9 rq9Var2 = lq9.this.b;
                        xk9 xk9Var2 = xk9Var;
                        int length = xk9Var2.length();
                        int i3 = i2;
                        if (length >= i3 && xk9Var2.getSelectionStart() != xk9Var2.getSelectionEnd() && textSelectionHelper.i0(rq9Var2, m, i, i3)) {
                            rq9Var2.H = true;
                            xk9Var2.setSelection(i3);
                            rq9Var2.H = false;
                        }
                    }
                });
            }
        }
    }

    @Override
    public final boolean z(xk9 xk9Var) {
        return false;
    }

    @Override
    public final void I() {
    }

    @Override
    public final void W(xk9 xk9Var) {
    }
}
