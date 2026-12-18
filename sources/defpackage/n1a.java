package defpackage;

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;
public final class n1a implements xv9 {
    public final w1a a;
    public final t1a b;

    public n1a(t1a t1aVar, w1a w1aVar) {
        this.b = t1aVar;
        this.a = w1aVar;
    }

    @Override
    public final void F(final yv9 yv9Var, final int i, final int i2) {
        rx9 rx9Var;
        final k4c textSelectionHelper;
        final int l;
        t1a t1aVar = this.b;
        if (!t1aVar.K && i != i2 && (rx9Var = t1aVar.I) != null && (textSelectionHelper = rx9Var.a.getTextSelectionHelper()) != null) {
            if ((!textSelectionHelper.w() || textSelectionHelper.W != t1aVar) && (l = t1aVar.l(this.a.b)) >= 0) {
                t1aVar.post(new Runnable() {
                    @Override
                    public final void run() {
                        t1a t1aVar2 = n1a.this.b;
                        yv9 yv9Var2 = yv9Var;
                        int length = yv9Var2.length();
                        int i3 = i2;
                        if (length >= i3 && yv9Var2.getSelectionStart() != yv9Var2.getSelectionEnd() && textSelectionHelper.i0(t1aVar2, l, i, i3)) {
                            t1aVar2.K = true;
                            yv9Var2.setSelection(i3);
                            t1aVar2.K = false;
                        }
                    }
                });
            }
        }
    }

    @Override
    public final boolean N(yv9 yv9Var) {
        return false;
    }

    @Override
    public final boolean N1(boolean z) {
        return this.b.u(this.a, z);
    }

    @Override
    public final void Z0(CharSequence charSequence) {
        rx9 rx9Var = this.b.I;
        if (rx9Var != null && charSequence != null && charSequence.length() > 0) {
            rx9Var.a.B4(charSequence.toString());
        }
    }

    @Override
    public final void a(yv9 yv9Var) {
        rx9 rx9Var = this.b.I;
        if (rx9Var != null) {
            ky9 ky9Var = rx9Var.a;
            ky9Var.p4(yv9Var);
            ky9Var.t3.x(yv9Var, true);
        }
    }

    @Override
    public final boolean l() {
        t1a t1aVar = this.b;
        rx9 rx9Var = t1aVar.I;
        if (rx9Var != null && t1aVar.a != null) {
            return rx9Var.a.c5();
        }
        return false;
    }

    @Override
    public final void u(int i, int i2) {
        xw9 xw9Var;
        t1a t1aVar = this.b;
        rx9 rx9Var = t1aVar.I;
        if (rx9Var != null && t1aVar.a != null && (xw9Var = rx9Var.a.V3) != null) {
            xw9Var.f(i, i2);
        }
    }

    @Override
    public final boolean w0(yv9 yv9Var) {
        return false;
    }

    @Override
    public final void w1(Editable editable) {
        TL_iv.pageTableCell pagetablecell = this.a.b;
        if (pagetablecell != null) {
            k1c.d(pagetablecell, editable);
        }
        t1a t1aVar = this.b;
        t1aVar.w.requestLayout();
        rx9 rx9Var = t1aVar.I;
        if (rx9Var != null && t1aVar.a != null) {
            rx9Var.a();
        }
    }

    @Override
    public final void x0() {
    }

    @Override
    public final void F1(yv9 yv9Var) {
    }
}
