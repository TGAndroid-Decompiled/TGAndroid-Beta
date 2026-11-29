package defpackage;

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;
public final class jo9 implements ui9 {
    public final so9 a;
    public final po9 b;

    public jo9(po9 po9Var, so9 so9Var) {
        this.b = po9Var;
        this.a = so9Var;
    }

    @Override
    public final boolean E(vi9 vi9Var) {
        return false;
    }

    @Override
    public final void K(CharSequence charSequence) {
        pk9 pk9Var = this.b.F;
        if (pk9Var != null && charSequence != null && charSequence.length() > 0) {
            pk9Var.a.w4(charSequence.toString());
        }
    }

    @Override
    public final void M(Editable editable) {
        TL_iv.pageTableCell pagetablecell = this.a.b;
        if (pagetablecell != null) {
            amb.d(pagetablecell, editable);
        }
        po9 po9Var = this.b;
        po9Var.w.requestLayout();
        pk9 pk9Var = po9Var.F;
        if (pk9Var != null && po9Var.a != null) {
            pk9Var.a();
        }
    }

    @Override
    public final boolean S(boolean z) {
        return this.b.u(this.a, z);
    }

    @Override
    public final void e(vi9 vi9Var) {
        pk9 pk9Var = this.b.F;
        if (pk9Var != null) {
            hl9 hl9Var = pk9Var.a;
            hl9Var.k4(vi9Var);
            hl9Var.p3.k(vi9Var, true);
        }
    }

    @Override
    public final boolean h() {
        po9 po9Var = this.b;
        pk9 pk9Var = po9Var.F;
        if (pk9Var != null && po9Var.a != null) {
            return pk9Var.a.X4();
        }
        return false;
    }

    @Override
    public final void m(int i, int i2) {
        uj9 uj9Var;
        po9 po9Var = this.b;
        pk9 pk9Var = po9Var.F;
        if (pk9Var != null && po9Var.a != null && (uj9Var = pk9Var.a.R3) != null) {
            uj9Var.f(i, i2);
        }
    }

    @Override
    public final void q(final vi9 vi9Var, final int i, final int i2) {
        pk9 pk9Var;
        final cpb textSelectionHelper;
        final int m;
        po9 po9Var = this.b;
        if (!po9Var.H && i != i2 && (pk9Var = po9Var.F) != null && (textSelectionHelper = pk9Var.a.getTextSelectionHelper()) != null) {
            if ((!textSelectionHelper.w() || textSelectionHelper.W != po9Var) && (m = po9Var.m(this.a.b)) >= 0) {
                po9Var.post(new Runnable() {
                    @Override
                    public final void run() {
                        po9 po9Var2 = jo9.this.b;
                        vi9 vi9Var2 = vi9Var;
                        int length = vi9Var2.length();
                        int i3 = i2;
                        if (length >= i3 && vi9Var2.getSelectionStart() != vi9Var2.getSelectionEnd() && textSelectionHelper.i0(po9Var2, m, i, i3)) {
                            po9Var2.H = true;
                            vi9Var2.setSelection(i3);
                            po9Var2.H = false;
                        }
                    }
                });
            }
        }
    }

    @Override
    public final boolean v(vi9 vi9Var) {
        return false;
    }

    @Override
    public final void F() {
    }

    @Override
    public final void P(vi9 vi9Var) {
    }
}
