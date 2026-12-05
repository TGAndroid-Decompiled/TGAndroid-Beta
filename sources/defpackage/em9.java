package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class em9 implements sm9 {
    public final hm9 a;

    public em9(hm9 hm9Var) {
        this.a = hm9Var;
    }

    @Override
    public final boolean F(tm9 tm9Var) {
        hm9 hm9Var = this.a;
        if (hm9Var.h != null && hm9Var.f != null && tm9Var.length() == 0) {
            hm9Var.h.a(hm9Var.f);
            return true;
        }
        return false;
    }

    @Override
    public final void G() {
        kl0 kl0Var;
        hm9 hm9Var = this.a;
        mo9 mo9Var = hm9Var.h;
        if (mo9Var != null && (kl0Var = hm9Var.f) != null) {
            mo9Var.a(kl0Var);
        }
    }

    @Override
    public final void J(CharSequence charSequence) {
        mo9 mo9Var = this.a.h;
        if (mo9Var != null && charSequence != null && charSequence.length() > 0) {
            mo9Var.a.A4(charSequence.toString());
        }
    }

    @Override
    public final void M(Editable editable) {
        hm9 hm9Var = this.a;
        kl0 kl0Var = hm9Var.f;
        if (kl0Var != null) {
            kl0Var.s = true;
            kl0Var.r = hm9Var.d.r2;
        }
        if (kl0Var != null) {
            TL_iv.PageBlock pageBlock = kl0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockDetails) {
                ((TL_iv.pageBlockDetails) pageBlock).title = bt9.f(editable);
            }
        }
        mo9 mo9Var = hm9Var.h;
        if (mo9Var != null && hm9Var.f != null) {
            dp9 dp9Var = mo9Var.a;
            rn9 rn9Var = dp9Var.R3;
            if (rn9Var != null) {
                rn9Var.g();
            }
            dp9Var.p3.onContentChanged();
        }
    }

    @Override
    public final void P(tm9 tm9Var) {
        kl0 kl0Var;
        dp9 dp9Var;
        ArrayList arrayList;
        int indexOf;
        hm9 hm9Var = this.a;
        mo9 mo9Var = hm9Var.h;
        if (mo9Var != null && (kl0Var = hm9Var.f) != null && (indexOf = (arrayList = (dp9Var = mo9Var.a).t3).indexOf(kl0Var)) >= 0) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) kl0Var.b;
            if (!pageblockdetails.open) {
                pageblockdetails.open = true;
                dp9Var.g3.O(true);
            }
            int i = indexOf + 1;
            if (i < arrayList.size() && !((kl0) arrayList.get(i)).i && !dp9.z3((kl0) arrayList.get(i))) {
                dp9Var.post(new yn9(dp9Var, (kl0) arrayList.get(i), (byte) 25));
            }
        }
    }

    @Override
    public final boolean R(boolean z) {
        return false;
    }

    @Override
    public final void e(tm9 tm9Var) {
        mo9 mo9Var = this.a.h;
        if (mo9Var != null) {
            dp9 dp9Var = mo9Var.a;
            dp9Var.o4(tm9Var);
            dp9Var.p3.g(tm9Var, true);
        }
    }

    @Override
    public final boolean j() {
        hm9 hm9Var = this.a;
        mo9 mo9Var = hm9Var.h;
        if (mo9Var != null && hm9Var.f != null) {
            return mo9Var.a.b5();
        }
        return false;
    }

    @Override
    public final void s(tm9 tm9Var, int i, int i2) {
        mo9 mo9Var;
        mtb textSelectionHelper;
        hm9 hm9Var = this.a;
        if (!hm9Var.n && i != i2 && (mo9Var = hm9Var.h) != null && (textSelectionHelper = mo9Var.a.getTextSelectionHelper()) != null) {
            if (!textSelectionHelper.w() || textSelectionHelper.W != hm9Var) {
                hm9Var.post(new g01(this, tm9Var, i2, textSelectionHelper, i, (byte) 3));
            }
        }
    }

    @Override
    public final boolean w(tm9 tm9Var) {
        return false;
    }

    @Override
    public final void p(int i, int i2) {
    }
}
