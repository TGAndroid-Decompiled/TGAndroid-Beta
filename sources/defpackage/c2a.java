package defpackage;

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;
public final class c2a implements ow9 {
    public final l2a a;
    public final i2a b;

    public c2a(i2a i2aVar, l2a l2aVar) {
        this.b = i2aVar;
        this.a = l2aVar;
    }

    @Override
    public final boolean L(pw9 pw9Var) {
        return false;
    }

    @Override
    public final boolean N1(boolean z) {
        return this.b.u(this.a, z);
    }

    @Override
    public final void X0(CharSequence charSequence) {
        hy9 hy9Var = this.b.I;
        if (hy9Var != null && charSequence != null && charSequence.length() > 0) {
            hy9Var.a.D4(charSequence.toString());
        }
    }

    @Override
    public final void a(pw9 pw9Var) {
        hy9 hy9Var = this.b.I;
        if (hy9Var != null) {
            az9 az9Var = hy9Var.a;
            az9Var.r4(pw9Var);
            az9Var.s3.B(pw9Var, true);
        }
    }

    @Override
    public final boolean g() {
        i2a i2aVar = this.b;
        hy9 hy9Var = i2aVar.I;
        if (hy9Var != null && i2aVar.a != null) {
            return hy9Var.a.e5();
        }
        return false;
    }

    @Override
    public final void t(int i, int i2) {
        ox9 ox9Var;
        i2a i2aVar = this.b;
        hy9 hy9Var = i2aVar.I;
        if (hy9Var != null && i2aVar.a != null && (ox9Var = hy9Var.a.U3) != null) {
            ox9Var.f(i, i2);
        }
    }

    @Override
    public final boolean u0(pw9 pw9Var) {
        return false;
    }

    @Override
    public final void u1(Editable editable) {
        TL_iv.pageTableCell pagetablecell = this.a.b;
        if (pagetablecell != null) {
            f2c.d(pagetablecell, editable);
        }
        i2a i2aVar = this.b;
        i2aVar.w.requestLayout();
        hy9 hy9Var = i2aVar.I;
        if (hy9Var != null && i2aVar.a != null) {
            hy9Var.a();
        }
    }

    @Override
    public final void x(final pw9 pw9Var, final int i, final int i2) {
        hy9 hy9Var;
        final f5c textSelectionHelper;
        final int l;
        i2a i2aVar = this.b;
        if (!i2aVar.K && i != i2 && (hy9Var = i2aVar.I) != null && (textSelectionHelper = hy9Var.a.getTextSelectionHelper()) != null) {
            if ((!textSelectionHelper.w() || textSelectionHelper.W != i2aVar) && (l = i2aVar.l(this.a.b)) >= 0) {
                i2aVar.post(new Runnable() {
                    @Override
                    public final void run() {
                        i2a i2aVar2 = c2a.this.b;
                        pw9 pw9Var2 = pw9Var;
                        int length = pw9Var2.length();
                        int i3 = i2;
                        if (length >= i3 && pw9Var2.getSelectionStart() != pw9Var2.getSelectionEnd() && textSelectionHelper.i0(i2aVar2, l, i, i3)) {
                            i2aVar2.K = true;
                            pw9Var2.setSelection(i3);
                            i2aVar2.K = false;
                        }
                    }
                });
            }
        }
    }

    @Override
    public final void v0() {
    }

    @Override
    public final void E1(pw9 pw9Var) {
    }
}
