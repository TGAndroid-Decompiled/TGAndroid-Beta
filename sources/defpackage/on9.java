package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class on9 implements co9 {
    public final rn9 a;

    public on9(rn9 rn9Var) {
        this.a = rn9Var;
    }

    @Override
    public final boolean C1(boolean z) {
        return false;
    }

    @Override
    public final void D(do9 do9Var, int i, int i2) {
        vp9 vp9Var;
        che textSelectionHelper;
        rn9 rn9Var = this.a;
        if (!rn9Var.n && i != i2 && (vp9Var = rn9Var.h) != null && (textSelectionHelper = vp9Var.a.getTextSelectionHelper()) != null) {
            if (!textSelectionHelper.w() || textSelectionHelper.W != rn9Var) {
                rn9Var.post(new y01(this, do9Var, i2, textSelectionHelper, i, (byte) 3));
            }
        }
    }

    @Override
    public final void F0(CharSequence charSequence) {
        vp9 vp9Var = this.a.h;
        if (vp9Var != null && charSequence != null && charSequence.length() > 0) {
            vp9Var.a.D4(charSequence.toString());
        }
    }

    @Override
    public final boolean M(do9 do9Var) {
        return false;
    }

    @Override
    public final boolean S(do9 do9Var) {
        rn9 rn9Var = this.a;
        if (rn9Var.h != null && rn9Var.f != null && do9Var.length() == 0) {
            rn9Var.h.a(rn9Var.f);
            return true;
        }
        return false;
    }

    @Override
    public final void a(do9 do9Var) {
        vp9 vp9Var = this.a.h;
        if (vp9Var != null) {
            mq9 mq9Var = vp9Var.a;
            mq9Var.r4(do9Var);
            mq9Var.s3.L(do9Var, true);
        }
    }

    @Override
    public final boolean h() {
        rn9 rn9Var = this.a;
        vp9 vp9Var = rn9Var.h;
        if (vp9Var != null && rn9Var.f != null) {
            return vp9Var.a.e5();
        }
        return false;
    }

    @Override
    public final void h1(Editable editable) {
        rn9 rn9Var = this.a;
        nm0 nm0Var = rn9Var.f;
        if (nm0Var != null) {
            nm0Var.s = true;
            nm0Var.r = rn9Var.d.u2;
        }
        if (nm0Var != null) {
            TL_iv.PageBlock pageBlock = nm0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockDetails) {
                ((TL_iv.pageBlockDetails) pageBlock).title = ju9.f(editable);
            }
        }
        vp9 vp9Var = rn9Var.h;
        if (vp9Var != null && rn9Var.f != null) {
            mq9 mq9Var = vp9Var.a;
            bp9 bp9Var = mq9Var.U3;
            if (bp9Var != null) {
                bp9Var.g();
            }
            mq9Var.s3.onContentChanged();
        }
    }

    @Override
    public final void q0() {
        nm0 nm0Var;
        rn9 rn9Var = this.a;
        vp9 vp9Var = rn9Var.h;
        if (vp9Var != null && (nm0Var = rn9Var.f) != null) {
            vp9Var.a(nm0Var);
        }
    }

    @Override
    public final void w1(do9 do9Var) {
        nm0 nm0Var;
        mq9 mq9Var;
        ArrayList arrayList;
        int indexOf;
        rn9 rn9Var = this.a;
        vp9 vp9Var = rn9Var.h;
        if (vp9Var != null && (nm0Var = rn9Var.f) != null && (indexOf = (arrayList = (mq9Var = vp9Var.a).w3).indexOf(nm0Var)) >= 0) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) nm0Var.b;
            if (!pageblockdetails.open) {
                pageblockdetails.open = true;
                mq9Var.j3.O(true);
            }
            int i = indexOf + 1;
            if (i < arrayList.size() && !((nm0) arrayList.get(i)).i && !mq9.C3((nm0) arrayList.get(i))) {
                mq9Var.post(new ip9(mq9Var, (nm0) arrayList.get(i), (byte) 25));
            }
        }
    }

    @Override
    public final void x(int i, int i2) {
    }
}
