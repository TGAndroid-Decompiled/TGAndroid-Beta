package defpackage;

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;
public final class qs9 implements dn9 {
    public final zs9 a;
    public final ws9 b;

    public qs9(ws9 ws9Var, zs9 zs9Var) {
        this.b = ws9Var;
        this.a = zs9Var;
    }

    @Override
    public final boolean E(en9 en9Var) {
        return false;
    }

    @Override
    public final void J(CharSequence charSequence) {
        wo9 wo9Var = this.b.F;
        if (wo9Var != null && charSequence != null && charSequence.length() > 0) {
            wo9Var.a.B4(charSequence.toString());
        }
    }

    @Override
    public final void M(Editable editable) {
        TL_iv.pageTableCell pagetablecell = this.a.b;
        if (pagetablecell != null) {
            sqb.d(pagetablecell, editable);
        }
        ws9 ws9Var = this.b;
        ws9Var.w.requestLayout();
        wo9 wo9Var = ws9Var.F;
        if (wo9Var != null && ws9Var.a != null) {
            wo9Var.a();
        }
    }

    @Override
    public final boolean R(boolean z) {
        return this.b.u(this.a, z);
    }

    @Override
    public final void d(en9 en9Var) {
        wo9 wo9Var = this.b.F;
        if (wo9Var != null) {
            op9 op9Var = wo9Var.a;
            op9Var.p4(en9Var);
            op9Var.q3.k(en9Var, true);
        }
    }

    @Override
    public final boolean i() {
        ws9 ws9Var = this.b;
        wo9 wo9Var = ws9Var.F;
        if (wo9Var != null && ws9Var.a != null) {
            return wo9Var.a.c5();
        }
        return false;
    }

    @Override
    public final void m(int i, int i2) {
        co9 co9Var;
        ws9 ws9Var = this.b;
        wo9 wo9Var = ws9Var.F;
        if (wo9Var != null && ws9Var.a != null && (co9Var = wo9Var.a.S3) != null) {
            co9Var.f(i, i2);
        }
    }

    @Override
    public final void q(final en9 en9Var, final int i, final int i2) {
        wo9 wo9Var;
        final ttb textSelectionHelper;
        final int l;
        ws9 ws9Var = this.b;
        if (!ws9Var.H && i != i2 && (wo9Var = ws9Var.F) != null && (textSelectionHelper = wo9Var.a.getTextSelectionHelper()) != null) {
            if ((!textSelectionHelper.w() || textSelectionHelper.W != ws9Var) && (l = ws9Var.l(this.a.b)) >= 0) {
                ws9Var.post(new Runnable() {
                    @Override
                    public final void run() {
                        ws9 ws9Var2 = qs9.this.b;
                        en9 en9Var2 = en9Var;
                        int length = en9Var2.length();
                        int i3 = i2;
                        if (length >= i3 && en9Var2.getSelectionStart() != en9Var2.getSelectionEnd() && textSelectionHelper.i0(ws9Var2, l, i, i3)) {
                            ws9Var2.H = true;
                            en9Var2.setSelection(i3);
                            ws9Var2.H = false;
                        }
                    }
                });
            }
        }
    }

    @Override
    public final boolean w(en9 en9Var) {
        return false;
    }

    @Override
    public final void F() {
    }

    @Override
    public final void P(en9 en9Var) {
    }
}
