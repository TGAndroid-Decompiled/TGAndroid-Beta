package defpackage;

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;
public final class ju9 implements uo9 {
    public final su9 a;
    public final pu9 b;

    public ju9(pu9 pu9Var, su9 su9Var) {
        this.b = pu9Var;
        this.a = su9Var;
    }

    @Override
    public final void I(final vo9 vo9Var, final int i, final int i2) {
        oq9 oq9Var;
        final yvb textSelectionHelper;
        final int l;
        pu9 pu9Var = this.b;
        if (!pu9Var.H && i != i2 && (oq9Var = pu9Var.F) != null && (textSelectionHelper = oq9Var.a.getTextSelectionHelper()) != null) {
            if ((!textSelectionHelper.w() || textSelectionHelper.W != pu9Var) && (l = pu9Var.l(this.a.b)) >= 0) {
                pu9Var.post(new Runnable() {
                    @Override
                    public final void run() {
                        pu9 pu9Var2 = ju9.this.b;
                        vo9 vo9Var2 = vo9Var;
                        int length = vo9Var2.length();
                        int i3 = i2;
                        if (length >= i3 && vo9Var2.getSelectionStart() != vo9Var2.getSelectionEnd() && textSelectionHelper.i0(pu9Var2, l, i, i3)) {
                            pu9Var2.H = true;
                            vo9Var2.setSelection(i3);
                            pu9Var2.H = false;
                        }
                    }
                });
            }
        }
    }

    @Override
    public final boolean O1(boolean z) {
        return this.b.u(this.a, z);
    }

    @Override
    public final boolean U(vo9 vo9Var) {
        return false;
    }

    @Override
    public final void U0(CharSequence charSequence) {
        oq9 oq9Var = this.b.F;
        if (oq9Var != null && charSequence != null && charSequence.length() > 0) {
            oq9Var.a.B4(charSequence.toString());
        }
    }

    @Override
    public final void d(vo9 vo9Var) {
        oq9 oq9Var = this.b.F;
        if (oq9Var != null) {
            gr9 gr9Var = oq9Var.a;
            gr9Var.p4(vo9Var);
            gr9Var.q3.r(vo9Var, true);
        }
    }

    @Override
    public final boolean l() {
        pu9 pu9Var = this.b;
        oq9 oq9Var = pu9Var.F;
        if (oq9Var != null && pu9Var.a != null) {
            return oq9Var.a.c5();
        }
        return false;
    }

    @Override
    public final void l1(Editable editable) {
        TL_iv.pageTableCell pagetablecell = this.a.b;
        if (pagetablecell != null) {
            wsb.d(pagetablecell, editable);
        }
        pu9 pu9Var = this.b;
        pu9Var.w.requestLayout();
        oq9 oq9Var = pu9Var.F;
        if (oq9Var != null && pu9Var.a != null) {
            oq9Var.a();
        }
    }

    @Override
    public final boolean s0(vo9 vo9Var) {
        return false;
    }

    @Override
    public final void z(int i, int i2) {
        tp9 tp9Var;
        pu9 pu9Var = this.b;
        oq9 oq9Var = pu9Var.F;
        if (oq9Var != null && pu9Var.a != null && (tp9Var = oq9Var.a.S3) != null) {
            tp9Var.f(i, i2);
        }
    }

    @Override
    public final void v0() {
    }

    @Override
    public final void F1(vo9 vo9Var) {
    }
}
