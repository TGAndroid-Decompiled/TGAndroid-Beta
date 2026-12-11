package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class an9 implements on9 {
    public final dn9 a;

    public an9(dn9 dn9Var) {
        this.a = dn9Var;
    }

    @Override
    public final void A() {
        wl0 wl0Var;
        dn9 dn9Var = this.a;
        kp9 kp9Var = dn9Var.h;
        if (kp9Var != null && (wl0Var = dn9Var.f) != null) {
            kp9Var.a(wl0Var);
        }
    }

    @Override
    public final void G(CharSequence charSequence) {
        kp9 kp9Var = this.a.h;
        if (kp9Var != null && charSequence != null && charSequence.length() > 0) {
            kp9Var.a.B4(charSequence.toString());
        }
    }

    @Override
    public final void I(Editable editable) {
        dn9 dn9Var = this.a;
        wl0 wl0Var = dn9Var.f;
        if (wl0Var != null) {
            wl0Var.s = true;
            wl0Var.r = dn9Var.d.r2;
        }
        if (wl0Var != null) {
            TL_iv.PageBlock pageBlock = wl0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockDetails) {
                ((TL_iv.pageBlockDetails) pageBlock).title = zt9.f(editable);
            }
        }
        kp9 kp9Var = dn9Var.h;
        if (kp9Var != null && dn9Var.f != null) {
            cq9 cq9Var = kp9Var.a;
            oo9 oo9Var = cq9Var.S3;
            if (oo9Var != null) {
                oo9Var.g();
            }
            cq9Var.q3.onContentChanged();
        }
    }

    @Override
    public final void M(pn9 pn9Var) {
        wl0 wl0Var;
        cq9 cq9Var;
        ArrayList arrayList;
        int indexOf;
        dn9 dn9Var = this.a;
        kp9 kp9Var = dn9Var.h;
        if (kp9Var != null && (wl0Var = dn9Var.f) != null && (indexOf = (arrayList = (cq9Var = kp9Var.a).u3).indexOf(wl0Var)) >= 0) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) wl0Var.b;
            if (!pageblockdetails.open) {
                pageblockdetails.open = true;
                cq9Var.h3.O(true);
            }
            int i = indexOf + 1;
            if (i < arrayList.size() && !((wl0) arrayList.get(i)).i && !cq9.A3((wl0) arrayList.get(i))) {
                cq9Var.post(new vo9(cq9Var, (wl0) arrayList.get(i), (byte) 25));
            }
        }
    }

    @Override
    public final boolean O(boolean z) {
        return false;
    }

    @Override
    public final void d(pn9 pn9Var) {
        kp9 kp9Var = this.a.h;
        if (kp9Var != null) {
            cq9 cq9Var = kp9Var.a;
            cq9Var.p4(pn9Var);
            cq9Var.q3.j(pn9Var, true);
        }
    }

    @Override
    public final boolean h() {
        dn9 dn9Var = this.a;
        kp9 kp9Var = dn9Var.h;
        if (kp9Var != null && dn9Var.f != null) {
            return kp9Var.a.c5();
        }
        return false;
    }

    @Override
    public final void n(pn9 pn9Var, int i, int i2) {
        kp9 kp9Var;
        lub textSelectionHelper;
        dn9 dn9Var = this.a;
        if (!dn9Var.n && i != i2 && (kp9Var = dn9Var.h) != null && (textSelectionHelper = kp9Var.a.getTextSelectionHelper()) != null) {
            if (!textSelectionHelper.w() || textSelectionHelper.W != dn9Var) {
                dn9Var.post(new q01(this, pn9Var, i2, textSelectionHelper, i, (byte) 3));
            }
        }
    }

    @Override
    public final boolean x(pn9 pn9Var) {
        return false;
    }

    @Override
    public final boolean z(pn9 pn9Var) {
        dn9 dn9Var = this.a;
        if (dn9Var.h != null && dn9Var.f != null && pn9Var.length() == 0) {
            dn9Var.h.a(dn9Var.f);
            return true;
        }
        return false;
    }

    @Override
    public final void k(int i, int i2) {
    }
}
