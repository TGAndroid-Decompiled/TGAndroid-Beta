package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class ej9 implements sj9 {
    public final hj9 a;

    public ej9(hj9 hj9Var) {
        this.a = hj9Var;
    }

    @Override
    public final boolean E(tj9 tj9Var) {
        hj9 hj9Var = this.a;
        if (hj9Var.h != null && hj9Var.f != null && tj9Var.length() == 0) {
            hj9Var.h.a(hj9Var.f);
            return true;
        }
        return false;
    }

    @Override
    public final void F() {
        mk0 mk0Var;
        hj9 hj9Var = this.a;
        nl9 nl9Var = hj9Var.h;
        if (nl9Var != null && (mk0Var = hj9Var.f) != null) {
            nl9Var.a(mk0Var);
        }
    }

    @Override
    public final void K(CharSequence charSequence) {
        nl9 nl9Var = this.a.h;
        if (nl9Var != null && charSequence != null && charSequence.length() > 0) {
            nl9Var.a.x4(charSequence.toString());
        }
    }

    @Override
    public final void M(Editable editable) {
        hj9 hj9Var = this.a;
        mk0 mk0Var = hj9Var.f;
        if (mk0Var != null) {
            mk0Var.s = true;
            mk0Var.r = hj9Var.d.r2;
        }
        if (mk0Var != null) {
            TL_iv.PageBlock pageBlock = mk0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockDetails) {
                ((TL_iv.pageBlockDetails) pageBlock).title = cq9.f(editable);
            }
        }
        nl9 nl9Var = hj9Var.h;
        if (nl9Var != null && hj9Var.f != null) {
            em9 em9Var = nl9Var.a;
            rk9 rk9Var = em9Var.R3;
            if (rk9Var != null) {
                rk9Var.g();
            }
            em9Var.p3.onContentChanged();
        }
    }

    @Override
    public final void Q(tj9 tj9Var) {
        mk0 mk0Var;
        em9 em9Var;
        ArrayList arrayList;
        int indexOf;
        hj9 hj9Var = this.a;
        nl9 nl9Var = hj9Var.h;
        if (nl9Var != null && (mk0Var = hj9Var.f) != null && (indexOf = (arrayList = (em9Var = nl9Var.a).t3).indexOf(mk0Var)) >= 0) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) mk0Var.b;
            if (!pageblockdetails.open) {
                pageblockdetails.open = true;
                em9Var.g3.O(true);
            }
            int i = indexOf + 1;
            if (i < arrayList.size() && !((mk0) arrayList.get(i)).i && !em9.w3((mk0) arrayList.get(i))) {
                em9Var.post(new yk9(em9Var, (mk0) arrayList.get(i), (byte) 25));
            }
        }
    }

    @Override
    public final boolean S(boolean z) {
        return false;
    }

    @Override
    public final void e(tj9 tj9Var) {
        nl9 nl9Var = this.a.h;
        if (nl9Var != null) {
            em9 em9Var = nl9Var.a;
            em9Var.l4(tj9Var);
            em9Var.p3.u(tj9Var, true);
        }
    }

    @Override
    public final boolean h() {
        hj9 hj9Var = this.a;
        nl9 nl9Var = hj9Var.h;
        if (nl9Var != null && hj9Var.f != null) {
            return nl9Var.a.Y4();
        }
        return false;
    }

    @Override
    public final void q(tj9 tj9Var, int i, int i2) {
        nl9 nl9Var;
        ypb textSelectionHelper;
        hj9 hj9Var = this.a;
        if (!hj9Var.n && i != i2 && (nl9Var = hj9Var.h) != null && (textSelectionHelper = nl9Var.a.getTextSelectionHelper()) != null) {
            if (!textSelectionHelper.w() || textSelectionHelper.W != hj9Var) {
                hj9Var.post(new iz0(this, tj9Var, i2, textSelectionHelper, i, (byte) 3));
            }
        }
    }

    @Override
    public final boolean v(tj9 tj9Var) {
        return false;
    }

    @Override
    public final void m(int i, int i2) {
    }
}
