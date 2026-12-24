package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class gq9 implements vq9 {
    public final jq9 a;

    public gq9(jq9 jq9Var) {
        this.a = jq9Var;
    }

    @Override
    public final boolean E0(wq9 wq9Var) {
        jq9 jq9Var = this.a;
        if (jq9Var.h != null && jq9Var.f != null && wq9Var.length() == 0) {
            jq9Var.h.a(jq9Var.f);
            return true;
        }
        return false;
    }

    @Override
    public final void F0() {
        vl0 vl0Var;
        jq9 jq9Var = this.a;
        qs9 qs9Var = jq9Var.h;
        if (qs9Var != null && (vl0Var = jq9Var.f) != null) {
            qs9Var.a(vl0Var);
        }
    }

    @Override
    public final void H1(Editable editable) {
        jq9 jq9Var = this.a;
        vl0 vl0Var = jq9Var.f;
        if (vl0Var != null) {
            vl0Var.s = true;
            vl0Var.r = jq9Var.d.r2;
        }
        if (vl0Var != null) {
            TL_iv.PageBlock pageBlock = vl0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockDetails) {
                ((TL_iv.pageBlockDetails) pageBlock).title = fx9.f(editable);
            }
        }
        qs9 qs9Var = jq9Var.h;
        if (qs9Var != null && jq9Var.f != null) {
            ht9 ht9Var = qs9Var.a;
            wr9 wr9Var = ht9Var.R3;
            if (wr9Var != null) {
                wr9Var.g();
            }
            ht9Var.p3.onContentChanged();
        }
    }

    @Override
    public final void J(wq9 wq9Var, int i, int i2) {
        qs9 qs9Var;
        qyb textSelectionHelper;
        jq9 jq9Var = this.a;
        if (!jq9Var.n && i != i2 && (qs9Var = jq9Var.h) != null && (textSelectionHelper = qs9Var.a.getTextSelectionHelper()) != null) {
            if (!textSelectionHelper.w() || textSelectionHelper.W != jq9Var) {
                jq9Var.post(new n01(this, wq9Var, i2, textSelectionHelper, i, (byte) 3));
            }
        }
    }

    @Override
    public final boolean S(wq9 wq9Var) {
        return false;
    }

    @Override
    public final void T1(wq9 wq9Var) {
        vl0 vl0Var;
        ht9 ht9Var;
        ArrayList arrayList;
        int indexOf;
        jq9 jq9Var = this.a;
        qs9 qs9Var = jq9Var.h;
        if (qs9Var != null && (vl0Var = jq9Var.f) != null && (indexOf = (arrayList = (ht9Var = qs9Var.a).t3).indexOf(vl0Var)) >= 0) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) vl0Var.b;
            if (!pageblockdetails.open) {
                pageblockdetails.open = true;
                ht9Var.g3.O(true);
            }
            int i = indexOf + 1;
            if (i < arrayList.size() && !((vl0) arrayList.get(i)).i && !ht9.B3((vl0) arrayList.get(i))) {
                ht9Var.post(new ds9(ht9Var, (vl0) arrayList.get(i), (byte) 25));
            }
        }
    }

    @Override
    public final boolean b2(boolean z) {
        return false;
    }

    @Override
    public final void d(wq9 wq9Var) {
        qs9 qs9Var = this.a.h;
        if (qs9Var != null) {
            ht9 ht9Var = qs9Var.a;
            ht9Var.q4(wq9Var);
            ht9Var.p3.x(wq9Var, true);
        }
    }

    @Override
    public final void i1(CharSequence charSequence) {
        qs9 qs9Var = this.a.h;
        if (qs9Var != null && charSequence != null && charSequence.length() > 0) {
            qs9Var.a.C4(charSequence.toString());
        }
    }

    @Override
    public final boolean m() {
        jq9 jq9Var = this.a;
        qs9 qs9Var = jq9Var.h;
        if (qs9Var != null && jq9Var.f != null) {
            return qs9Var.a.d5();
        }
        return false;
    }

    @Override
    public final void y(int i, int i2) {
    }
}
