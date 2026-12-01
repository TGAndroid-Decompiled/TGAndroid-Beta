package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class hk9 implements vk9 {
    public final kk9 a;

    public hk9(kk9 kk9Var) {
        this.a = kk9Var;
    }

    @Override
    public final boolean H(wk9 wk9Var) {
        kk9 kk9Var = this.a;
        if (kk9Var.h != null && kk9Var.f != null && wk9Var.length() == 0) {
            kk9Var.h.a(kk9Var.f);
            return true;
        }
        return false;
    }

    @Override
    public final void I() {
        xk0 xk0Var;
        kk9 kk9Var = this.a;
        qm9 qm9Var = kk9Var.h;
        if (qm9Var != null && (xk0Var = kk9Var.f) != null) {
            qm9Var.a(xk0Var);
        }
    }

    @Override
    public final void P(CharSequence charSequence) {
        qm9 qm9Var = this.a.h;
        if (qm9Var != null && charSequence != null && charSequence.length() > 0) {
            qm9Var.a.A4(charSequence.toString());
        }
    }

    @Override
    public final void T(Editable editable) {
        kk9 kk9Var = this.a;
        xk0 xk0Var = kk9Var.f;
        if (xk0Var != null) {
            xk0Var.s = true;
            xk0Var.r = kk9Var.d.r2;
        }
        if (xk0Var != null) {
            TL_iv.PageBlock pageBlock = xk0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockDetails) {
                ((TL_iv.pageBlockDetails) pageBlock).title = fr9.f(editable);
            }
        }
        qm9 qm9Var = kk9Var.h;
        if (qm9Var != null && kk9Var.f != null) {
            hn9 hn9Var = qm9Var.a;
            ul9 ul9Var = hn9Var.R3;
            if (ul9Var != null) {
                ul9Var.g();
            }
            hn9Var.p3.onContentChanged();
        }
    }

    @Override
    public final void W(wk9 wk9Var) {
        xk0 xk0Var;
        hn9 hn9Var;
        ArrayList arrayList;
        int indexOf;
        kk9 kk9Var = this.a;
        qm9 qm9Var = kk9Var.h;
        if (qm9Var != null && (xk0Var = kk9Var.f) != null && (indexOf = (arrayList = (hn9Var = qm9Var.a).t3).indexOf(xk0Var)) >= 0) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) xk0Var.b;
            if (!pageblockdetails.open) {
                pageblockdetails.open = true;
                hn9Var.g3.O(true);
            }
            int i = indexOf + 1;
            if (i < arrayList.size() && !((xk0) arrayList.get(i)).i && !hn9.z3((xk0) arrayList.get(i))) {
                hn9Var.post(new bm9(hn9Var, (xk0) arrayList.get(i), (byte) 25));
            }
        }
    }

    @Override
    public final boolean Y(boolean z) {
        return false;
    }

    @Override
    public final void e(wk9 wk9Var) {
        qm9 qm9Var = this.a.h;
        if (qm9Var != null) {
            hn9 hn9Var = qm9Var.a;
            hn9Var.o4(wk9Var);
            hn9Var.p3.g(wk9Var, true);
        }
    }

    @Override
    public final boolean h() {
        kk9 kk9Var = this.a;
        qm9 qm9Var = kk9Var.h;
        if (qm9Var != null && kk9Var.f != null) {
            return qm9Var.a.b5();
        }
        return false;
    }

    @Override
    public final void u(wk9 wk9Var, int i, int i2) {
        qm9 qm9Var;
        erb textSelectionHelper;
        kk9 kk9Var = this.a;
        if (!kk9Var.n && i != i2 && (qm9Var = kk9Var.h) != null && (textSelectionHelper = qm9Var.a.getTextSelectionHelper()) != null) {
            if (!textSelectionHelper.w() || textSelectionHelper.W != kk9Var) {
                kk9Var.post(new tz0(this, wk9Var, i2, textSelectionHelper, i, (byte) 3));
            }
        }
    }

    @Override
    public final boolean z(wk9 wk9Var) {
        return false;
    }

    @Override
    public final void m(int i, int i2) {
    }
}
