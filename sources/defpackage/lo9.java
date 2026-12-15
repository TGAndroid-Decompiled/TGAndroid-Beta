package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class lo9 implements ap9 {
    public final oo9 a;

    public lo9(oo9 oo9Var) {
        this.a = oo9Var;
    }

    @Override
    public final void F1(bp9 bp9Var) {
        wl0 wl0Var;
        mr9 mr9Var;
        ArrayList arrayList;
        int indexOf;
        oo9 oo9Var = this.a;
        vq9 vq9Var = oo9Var.h;
        if (vq9Var != null && (wl0Var = oo9Var.f) != null && (indexOf = (arrayList = (mr9Var = vq9Var.a).u3).indexOf(wl0Var)) >= 0) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) wl0Var.b;
            if (!pageblockdetails.open) {
                pageblockdetails.open = true;
                mr9Var.h3.O(true);
            }
            int i = indexOf + 1;
            if (i < arrayList.size() && !((wl0) arrayList.get(i)).i && !mr9.A3((wl0) arrayList.get(i))) {
                mr9Var.post(new iq9(mr9Var, (wl0) arrayList.get(i), (byte) 25));
            }
        }
    }

    @Override
    public final void I(bp9 bp9Var, int i, int i2) {
        vq9 vq9Var;
        jwb textSelectionHelper;
        oo9 oo9Var = this.a;
        if (!oo9Var.n && i != i2 && (vq9Var = oo9Var.h) != null && (textSelectionHelper = vq9Var.a.getTextSelectionHelper()) != null) {
            if (!textSelectionHelper.w() || textSelectionHelper.W != oo9Var) {
                oo9Var.post(new q01(this, bp9Var, i2, textSelectionHelper, i, (byte) 3));
            }
        }
    }

    @Override
    public final boolean O1(boolean z) {
        return false;
    }

    @Override
    public final boolean U(bp9 bp9Var) {
        return false;
    }

    @Override
    public final void U0(CharSequence charSequence) {
        vq9 vq9Var = this.a.h;
        if (vq9Var != null && charSequence != null && charSequence.length() > 0) {
            vq9Var.a.B4(charSequence.toString());
        }
    }

    @Override
    public final void d(bp9 bp9Var) {
        vq9 vq9Var = this.a.h;
        if (vq9Var != null) {
            mr9 mr9Var = vq9Var.a;
            mr9Var.p4(bp9Var);
            mr9Var.q3.r(bp9Var, true);
        }
    }

    @Override
    public final boolean l() {
        oo9 oo9Var = this.a;
        vq9 vq9Var = oo9Var.h;
        if (vq9Var != null && oo9Var.f != null) {
            return vq9Var.a.c5();
        }
        return false;
    }

    @Override
    public final void l1(Editable editable) {
        oo9 oo9Var = this.a;
        wl0 wl0Var = oo9Var.f;
        if (wl0Var != null) {
            wl0Var.s = true;
            wl0Var.r = oo9Var.d.r2;
        }
        if (wl0Var != null) {
            TL_iv.PageBlock pageBlock = wl0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockDetails) {
                ((TL_iv.pageBlockDetails) pageBlock).title = lv9.f(editable);
            }
        }
        vq9 vq9Var = oo9Var.h;
        if (vq9Var != null && oo9Var.f != null) {
            mr9 mr9Var = vq9Var.a;
            aq9 aq9Var = mr9Var.S3;
            if (aq9Var != null) {
                aq9Var.g();
            }
            mr9Var.q3.onContentChanged();
        }
    }

    @Override
    public final boolean s0(bp9 bp9Var) {
        oo9 oo9Var = this.a;
        if (oo9Var.h != null && oo9Var.f != null && bp9Var.length() == 0) {
            oo9Var.h.a(oo9Var.f);
            return true;
        }
        return false;
    }

    @Override
    public final void v0() {
        wl0 wl0Var;
        oo9 oo9Var = this.a;
        vq9 vq9Var = oo9Var.h;
        if (vq9Var != null && (wl0Var = oo9Var.f) != null) {
            vq9Var.a(wl0Var);
        }
    }

    @Override
    public final void z(int i, int i2) {
    }
}
