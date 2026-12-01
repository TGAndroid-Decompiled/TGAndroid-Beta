package defpackage;

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;
public final class kq9 implements vk9 {
    public final tq9 a;
    public final qq9 b;

    public kq9(qq9 qq9Var, tq9 tq9Var) {
        this.b = qq9Var;
        this.a = tq9Var;
    }

    @Override
    public final boolean H(wk9 wk9Var) {
        return false;
    }

    @Override
    public final void P(CharSequence charSequence) {
        pm9 pm9Var = this.b.F;
        if (pm9Var != null && charSequence != null && charSequence.length() > 0) {
            pm9Var.a.A4(charSequence.toString());
        }
    }

    @Override
    public final void T(Editable editable) {
        TL_iv.pageTableCell pagetablecell = this.a.b;
        if (pagetablecell != null) {
            dob.d(pagetablecell, editable);
        }
        qq9 qq9Var = this.b;
        qq9Var.w.requestLayout();
        pm9 pm9Var = qq9Var.F;
        if (pm9Var != null && qq9Var.a != null) {
            pm9Var.a();
        }
    }

    @Override
    public final boolean Y(boolean z) {
        return this.b.u(this.a, z);
    }

    @Override
    public final void e(wk9 wk9Var) {
        pm9 pm9Var = this.b.F;
        if (pm9Var != null) {
            hn9 hn9Var = pm9Var.a;
            hn9Var.o4(wk9Var);
            hn9Var.p3.g(wk9Var, true);
        }
    }

    @Override
    public final boolean h() {
        qq9 qq9Var = this.b;
        pm9 pm9Var = qq9Var.F;
        if (pm9Var != null && qq9Var.a != null) {
            return pm9Var.a.b5();
        }
        return false;
    }

    @Override
    public final void m(int i, int i2) {
        ul9 ul9Var;
        qq9 qq9Var = this.b;
        pm9 pm9Var = qq9Var.F;
        if (pm9Var != null && qq9Var.a != null && (ul9Var = pm9Var.a.R3) != null) {
            ul9Var.f(i, i2);
        }
    }

    @Override
    public final void u(final wk9 wk9Var, final int i, final int i2) {
        pm9 pm9Var;
        final erb textSelectionHelper;
        final int m;
        qq9 qq9Var = this.b;
        if (!qq9Var.H && i != i2 && (pm9Var = qq9Var.F) != null && (textSelectionHelper = pm9Var.a.getTextSelectionHelper()) != null) {
            if ((!textSelectionHelper.w() || textSelectionHelper.W != qq9Var) && (m = qq9Var.m(this.a.b)) >= 0) {
                qq9Var.post(new Runnable() {
                    @Override
                    public final void run() {
                        qq9 qq9Var2 = kq9.this.b;
                        wk9 wk9Var2 = wk9Var;
                        int length = wk9Var2.length();
                        int i3 = i2;
                        if (length >= i3 && wk9Var2.getSelectionStart() != wk9Var2.getSelectionEnd() && textSelectionHelper.i0(qq9Var2, m, i, i3)) {
                            qq9Var2.H = true;
                            wk9Var2.setSelection(i3);
                            qq9Var2.H = false;
                        }
                    }
                });
            }
        }
    }

    @Override
    public final boolean z(wk9 wk9Var) {
        return false;
    }

    @Override
    public final void I() {
    }

    @Override
    public final void W(wk9 wk9Var) {
    }
}
