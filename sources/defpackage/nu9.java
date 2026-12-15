package defpackage;

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;
public final class nu9 implements yo9 {
    public final wu9 a;
    public final tu9 b;

    public nu9(tu9 tu9Var, wu9 wu9Var) {
        this.b = tu9Var;
        this.a = wu9Var;
    }

    @Override
    public final void I(final zo9 zo9Var, final int i, final int i2) {
        sq9 sq9Var;
        final hwb textSelectionHelper;
        final int l;
        tu9 tu9Var = this.b;
        if (!tu9Var.H && i != i2 && (sq9Var = tu9Var.F) != null && (textSelectionHelper = sq9Var.a.getTextSelectionHelper()) != null) {
            if ((!textSelectionHelper.w() || textSelectionHelper.W != tu9Var) && (l = tu9Var.l(this.a.b)) >= 0) {
                tu9Var.post(new Runnable() {
                    @Override
                    public final void run() {
                        tu9 tu9Var2 = nu9.this.b;
                        zo9 zo9Var2 = zo9Var;
                        int length = zo9Var2.length();
                        int i3 = i2;
                        if (length >= i3 && zo9Var2.getSelectionStart() != zo9Var2.getSelectionEnd() && textSelectionHelper.i0(tu9Var2, l, i, i3)) {
                            tu9Var2.H = true;
                            zo9Var2.setSelection(i3);
                            tu9Var2.H = false;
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
    public final boolean U(zo9 zo9Var) {
        return false;
    }

    @Override
    public final void U0(CharSequence charSequence) {
        sq9 sq9Var = this.b.F;
        if (sq9Var != null && charSequence != null && charSequence.length() > 0) {
            sq9Var.a.B4(charSequence.toString());
        }
    }

    @Override
    public final void d(zo9 zo9Var) {
        sq9 sq9Var = this.b.F;
        if (sq9Var != null) {
            kr9 kr9Var = sq9Var.a;
            kr9Var.p4(zo9Var);
            kr9Var.q3.r(zo9Var, true);
        }
    }

    @Override
    public final boolean l() {
        tu9 tu9Var = this.b;
        sq9 sq9Var = tu9Var.F;
        if (sq9Var != null && tu9Var.a != null) {
            return sq9Var.a.c5();
        }
        return false;
    }

    @Override
    public final void l1(Editable editable) {
        TL_iv.pageTableCell pagetablecell = this.a.b;
        if (pagetablecell != null) {
            gtb.d(pagetablecell, editable);
        }
        tu9 tu9Var = this.b;
        tu9Var.w.requestLayout();
        sq9 sq9Var = tu9Var.F;
        if (sq9Var != null && tu9Var.a != null) {
            sq9Var.a();
        }
    }

    @Override
    public final boolean s0(zo9 zo9Var) {
        return false;
    }

    @Override
    public final void z(int i, int i2) {
        yp9 yp9Var;
        tu9 tu9Var = this.b;
        sq9 sq9Var = tu9Var.F;
        if (sq9Var != null && tu9Var.a != null && (yp9Var = sq9Var.a.S3) != null) {
            yp9Var.f(i, i2);
        }
    }

    @Override
    public final void v0() {
    }

    @Override
    public final void F1(zo9 zo9Var) {
    }
}
