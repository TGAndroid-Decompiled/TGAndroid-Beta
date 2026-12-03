package defpackage;

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;
public final class ar9 implements ll9 {
    public final jr9 a;
    public final gr9 b;

    public ar9(gr9 gr9Var, jr9 jr9Var) {
        this.b = gr9Var;
        this.a = jr9Var;
    }

    @Override
    public final boolean F(ml9 ml9Var) {
        return false;
    }

    @Override
    public final void M(CharSequence charSequence) {
        fn9 fn9Var = this.b.F;
        if (fn9Var != null && charSequence != null && charSequence.length() > 0) {
            fn9Var.a.B4(charSequence.toString());
        }
    }

    @Override
    public final void O(Editable editable) {
        TL_iv.pageTableCell pagetablecell = this.a.b;
        if (pagetablecell != null) {
            wob.d(pagetablecell, editable);
        }
        gr9 gr9Var = this.b;
        gr9Var.w.requestLayout();
        fn9 fn9Var = gr9Var.F;
        if (fn9Var != null && gr9Var.a != null) {
            fn9Var.a();
        }
    }

    @Override
    public final boolean S(boolean z) {
        return this.b.u(this.a, z);
    }

    @Override
    public final void e(ml9 ml9Var) {
        fn9 fn9Var = this.b.F;
        if (fn9Var != null) {
            xn9 xn9Var = fn9Var.a;
            xn9Var.p4(ml9Var);
            xn9Var.p3.g(ml9Var, true);
        }
    }

    @Override
    public final boolean h() {
        gr9 gr9Var = this.b;
        fn9 fn9Var = gr9Var.F;
        if (fn9Var != null && gr9Var.a != null) {
            return fn9Var.a.c5();
        }
        return false;
    }

    @Override
    public final void p(int i, int i2) {
        km9 km9Var;
        gr9 gr9Var = this.b;
        fn9 fn9Var = gr9Var.F;
        if (fn9Var != null && gr9Var.a != null && (km9Var = fn9Var.a.R3) != null) {
            km9Var.f(i, i2);
        }
    }

    @Override
    public final void s(final ml9 ml9Var, final int i, final int i2) {
        fn9 fn9Var;
        final yrb textSelectionHelper;
        final int l;
        gr9 gr9Var = this.b;
        if (!gr9Var.H && i != i2 && (fn9Var = gr9Var.F) != null && (textSelectionHelper = fn9Var.a.getTextSelectionHelper()) != null) {
            if ((!textSelectionHelper.w() || textSelectionHelper.W != gr9Var) && (l = gr9Var.l(this.a.b)) >= 0) {
                gr9Var.post(new Runnable() {
                    @Override
                    public final void run() {
                        gr9 gr9Var2 = ar9.this.b;
                        ml9 ml9Var2 = ml9Var;
                        int length = ml9Var2.length();
                        int i3 = i2;
                        if (length >= i3 && ml9Var2.getSelectionStart() != ml9Var2.getSelectionEnd() && textSelectionHelper.i0(gr9Var2, l, i, i3)) {
                            gr9Var2.H = true;
                            ml9Var2.setSelection(i3);
                            gr9Var2.H = false;
                        }
                    }
                });
            }
        }
    }

    @Override
    public final boolean z(ml9 ml9Var) {
        return false;
    }

    @Override
    public final void G() {
    }

    @Override
    public final void P(ml9 ml9Var) {
    }
}
