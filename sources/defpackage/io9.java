package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class io9 implements xo9 {
    public final lo9 a;

    public io9(lo9 lo9Var) {
        this.a = lo9Var;
    }

    @Override
    public final void F1(yo9 yo9Var) {
        wl0 wl0Var;
        jr9 jr9Var;
        ArrayList arrayList;
        int indexOf;
        lo9 lo9Var = this.a;
        sq9 sq9Var = lo9Var.h;
        if (sq9Var != null && (wl0Var = lo9Var.f) != null && (indexOf = (arrayList = (jr9Var = sq9Var.a).u3).indexOf(wl0Var)) >= 0) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) wl0Var.b;
            if (!pageblockdetails.open) {
                pageblockdetails.open = true;
                jr9Var.h3.O(true);
            }
            int i = indexOf + 1;
            if (i < arrayList.size() && !((wl0) arrayList.get(i)).i && !jr9.A3((wl0) arrayList.get(i))) {
                jr9Var.post(new fq9(jr9Var, (wl0) arrayList.get(i), (byte) 25));
            }
        }
    }

    @Override
    public final void I(yo9 yo9Var, int i, int i2) {
        sq9 sq9Var;
        fwb textSelectionHelper;
        lo9 lo9Var = this.a;
        if (!lo9Var.n && i != i2 && (sq9Var = lo9Var.h) != null && (textSelectionHelper = sq9Var.a.getTextSelectionHelper()) != null) {
            if (!textSelectionHelper.w() || textSelectionHelper.W != lo9Var) {
                lo9Var.post(new q01(this, yo9Var, i2, textSelectionHelper, i, (byte) 3));
            }
        }
    }

    @Override
    public final boolean O1(boolean z) {
        return false;
    }

    @Override
    public final boolean U(yo9 yo9Var) {
        return false;
    }

    @Override
    public final void U0(CharSequence charSequence) {
        sq9 sq9Var = this.a.h;
        if (sq9Var != null && charSequence != null && charSequence.length() > 0) {
            sq9Var.a.B4(charSequence.toString());
        }
    }

    @Override
    public final void d(yo9 yo9Var) {
        sq9 sq9Var = this.a.h;
        if (sq9Var != null) {
            jr9 jr9Var = sq9Var.a;
            jr9Var.p4(yo9Var);
            jr9Var.q3.r(yo9Var, true);
        }
    }

    @Override
    public final boolean l() {
        lo9 lo9Var = this.a;
        sq9 sq9Var = lo9Var.h;
        if (sq9Var != null && lo9Var.f != null) {
            return sq9Var.a.c5();
        }
        return false;
    }

    @Override
    public final void l1(Editable editable) {
        lo9 lo9Var = this.a;
        wl0 wl0Var = lo9Var.f;
        if (wl0Var != null) {
            wl0Var.s = true;
            wl0Var.r = lo9Var.d.r2;
        }
        if (wl0Var != null) {
            TL_iv.PageBlock pageBlock = wl0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockDetails) {
                ((TL_iv.pageBlockDetails) pageBlock).title = hv9.f(editable);
            }
        }
        sq9 sq9Var = lo9Var.h;
        if (sq9Var != null && lo9Var.f != null) {
            jr9 jr9Var = sq9Var.a;
            xp9 xp9Var = jr9Var.S3;
            if (xp9Var != null) {
                xp9Var.g();
            }
            jr9Var.q3.onContentChanged();
        }
    }

    @Override
    public final boolean s0(yo9 yo9Var) {
        lo9 lo9Var = this.a;
        if (lo9Var.h != null && lo9Var.f != null && yo9Var.length() == 0) {
            lo9Var.h.a(lo9Var.f);
            return true;
        }
        return false;
    }

    @Override
    public final void v0() {
        wl0 wl0Var;
        lo9 lo9Var = this.a;
        sq9 sq9Var = lo9Var.h;
        if (sq9Var != null && (wl0Var = lo9Var.f) != null) {
            sq9Var.a(wl0Var);
        }
    }

    @Override
    public final void z(int i, int i2) {
    }
}
