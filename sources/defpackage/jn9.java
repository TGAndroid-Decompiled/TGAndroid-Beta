package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class jn9 implements xn9 {
    public final mn9 a;

    public jn9(mn9 mn9Var) {
        this.a = mn9Var;
    }

    @Override
    public final boolean E(yn9 yn9Var) {
        mn9 mn9Var = this.a;
        if (mn9Var.h != null && mn9Var.f != null && yn9Var.length() == 0) {
            mn9Var.h.a(mn9Var.f);
            return true;
        }
        return false;
    }

    @Override
    public final void G() {
        vl0 vl0Var;
        mn9 mn9Var = this.a;
        sp9 sp9Var = mn9Var.h;
        if (sp9Var != null && (vl0Var = mn9Var.f) != null) {
            sp9Var.a(vl0Var);
        }
    }

    @Override
    public final void L(CharSequence charSequence) {
        sp9 sp9Var = this.a.h;
        if (sp9Var != null && charSequence != null && charSequence.length() > 0) {
            sp9Var.a.B4(charSequence.toString());
        }
    }

    @Override
    public final void Q(Editable editable) {
        mn9 mn9Var = this.a;
        vl0 vl0Var = mn9Var.f;
        if (vl0Var != null) {
            vl0Var.s = true;
            vl0Var.r = mn9Var.d.r2;
        }
        if (vl0Var != null) {
            TL_iv.PageBlock pageBlock = vl0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockDetails) {
                ((TL_iv.pageBlockDetails) pageBlock).title = hu9.f(editable);
            }
        }
        sp9 sp9Var = mn9Var.h;
        if (sp9Var != null && mn9Var.f != null) {
            jq9 jq9Var = sp9Var.a;
            wo9 wo9Var = jq9Var.S3;
            if (wo9Var != null) {
                wo9Var.g();
            }
            jq9Var.q3.onContentChanged();
        }
    }

    @Override
    public final void T(yn9 yn9Var) {
        vl0 vl0Var;
        jq9 jq9Var;
        ArrayList arrayList;
        int indexOf;
        mn9 mn9Var = this.a;
        sp9 sp9Var = mn9Var.h;
        if (sp9Var != null && (vl0Var = mn9Var.f) != null && (indexOf = (arrayList = (jq9Var = sp9Var.a).u3).indexOf(vl0Var)) >= 0) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) vl0Var.b;
            if (!pageblockdetails.open) {
                pageblockdetails.open = true;
                jq9Var.h3.O(true);
            }
            int i = indexOf + 1;
            if (i < arrayList.size() && !((vl0) arrayList.get(i)).i && !jq9.A3((vl0) arrayList.get(i))) {
                jq9Var.post(new dp9(jq9Var, (vl0) arrayList.get(i), (byte) 25));
            }
        }
    }

    @Override
    public final boolean V(boolean z) {
        return false;
    }

    @Override
    public final void d(yn9 yn9Var) {
        sp9 sp9Var = this.a.h;
        if (sp9Var != null) {
            jq9 jq9Var = sp9Var.a;
            jq9Var.p4(yn9Var);
            jq9Var.q3.m(yn9Var, true);
        }
    }

    @Override
    public final boolean h() {
        mn9 mn9Var = this.a;
        sp9 sp9Var = mn9Var.h;
        if (sp9Var != null && mn9Var.f != null) {
            return sp9Var.a.c5();
        }
        return false;
    }

    @Override
    public final void t(yn9 yn9Var, int i, int i2) {
        sp9 sp9Var;
        pub textSelectionHelper;
        mn9 mn9Var = this.a;
        if (!mn9Var.n && i != i2 && (sp9Var = mn9Var.h) != null && (textSelectionHelper = sp9Var.a.getTextSelectionHelper()) != null) {
            if (!textSelectionHelper.w() || textSelectionHelper.W != mn9Var) {
                mn9Var.post(new q01(this, yn9Var, i2, textSelectionHelper, i, (byte) 3));
            }
        }
    }

    @Override
    public final boolean y(yn9 yn9Var) {
        return false;
    }

    @Override
    public final void k(int i, int i2) {
    }
}
