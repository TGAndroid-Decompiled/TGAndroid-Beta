package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class ek9 implements sk9 {
    public final hk9 a;

    public ek9(hk9 hk9Var) {
        this.a = hk9Var;
    }

    @Override
    public final boolean H(tk9 tk9Var) {
        hk9 hk9Var = this.a;
        if (hk9Var.h != null && hk9Var.f != null && tk9Var.length() == 0) {
            hk9Var.h.a(hk9Var.f);
            return true;
        }
        return false;
    }

    @Override
    public final void I() {
        xk0 xk0Var;
        hk9 hk9Var = this.a;
        nm9 nm9Var = hk9Var.h;
        if (nm9Var != null && (xk0Var = hk9Var.f) != null) {
            nm9Var.a(xk0Var);
        }
    }

    @Override
    public final void P(CharSequence charSequence) {
        nm9 nm9Var = this.a.h;
        if (nm9Var != null && charSequence != null && charSequence.length() > 0) {
            nm9Var.a.A4(charSequence.toString());
        }
    }

    @Override
    public final void T(Editable editable) {
        hk9 hk9Var = this.a;
        xk0 xk0Var = hk9Var.f;
        if (xk0Var != null) {
            xk0Var.s = true;
            xk0Var.r = hk9Var.d.r2;
        }
        if (xk0Var != null) {
            TL_iv.PageBlock pageBlock = xk0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockDetails) {
                ((TL_iv.pageBlockDetails) pageBlock).title = cr9.f(editable);
            }
        }
        nm9 nm9Var = hk9Var.h;
        if (nm9Var != null && hk9Var.f != null) {
            en9 en9Var = nm9Var.a;
            rl9 rl9Var = en9Var.R3;
            if (rl9Var != null) {
                rl9Var.g();
            }
            en9Var.p3.onContentChanged();
        }
    }

    @Override
    public final void W(tk9 tk9Var) {
        xk0 xk0Var;
        en9 en9Var;
        ArrayList arrayList;
        int indexOf;
        hk9 hk9Var = this.a;
        nm9 nm9Var = hk9Var.h;
        if (nm9Var != null && (xk0Var = hk9Var.f) != null && (indexOf = (arrayList = (en9Var = nm9Var.a).t3).indexOf(xk0Var)) >= 0) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) xk0Var.b;
            if (!pageblockdetails.open) {
                pageblockdetails.open = true;
                en9Var.g3.O(true);
            }
            int i = indexOf + 1;
            if (i < arrayList.size() && !((xk0) arrayList.get(i)).i && !en9.z3((xk0) arrayList.get(i))) {
                en9Var.post(new yl9(en9Var, (xk0) arrayList.get(i), (byte) 25));
            }
        }
    }

    @Override
    public final boolean Y(boolean z) {
        return false;
    }

    @Override
    public final void e(tk9 tk9Var) {
        nm9 nm9Var = this.a.h;
        if (nm9Var != null) {
            en9 en9Var = nm9Var.a;
            en9Var.o4(tk9Var);
            en9Var.p3.g(tk9Var, true);
        }
    }

    @Override
    public final boolean h() {
        hk9 hk9Var = this.a;
        nm9 nm9Var = hk9Var.h;
        if (nm9Var != null && hk9Var.f != null) {
            return nm9Var.a.b5();
        }
        return false;
    }

    @Override
    public final void u(tk9 tk9Var, int i, int i2) {
        nm9 nm9Var;
        brb textSelectionHelper;
        hk9 hk9Var = this.a;
        if (!hk9Var.n && i != i2 && (nm9Var = hk9Var.h) != null && (textSelectionHelper = nm9Var.a.getTextSelectionHelper()) != null) {
            if (!textSelectionHelper.w() || textSelectionHelper.W != hk9Var) {
                hk9Var.post(new tz0(this, tk9Var, i2, textSelectionHelper, i, (byte) 3));
            }
        }
    }

    @Override
    public final boolean z(tk9 tk9Var) {
        return false;
    }

    @Override
    public final void m(int i, int i2) {
    }
}
