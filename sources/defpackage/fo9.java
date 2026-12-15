package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class fo9 implements uo9 {
    public final io9 a;

    public fo9(io9 io9Var) {
        this.a = io9Var;
    }

    @Override
    public final void F1(vo9 vo9Var) {
        wl0 wl0Var;
        gr9 gr9Var;
        ArrayList arrayList;
        int indexOf;
        io9 io9Var = this.a;
        pq9 pq9Var = io9Var.h;
        if (pq9Var != null && (wl0Var = io9Var.f) != null && (indexOf = (arrayList = (gr9Var = pq9Var.a).u3).indexOf(wl0Var)) >= 0) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) wl0Var.b;
            if (!pageblockdetails.open) {
                pageblockdetails.open = true;
                gr9Var.h3.O(true);
            }
            int i = indexOf + 1;
            if (i < arrayList.size() && !((wl0) arrayList.get(i)).i && !gr9.A3((wl0) arrayList.get(i))) {
                gr9Var.post(new bq9(gr9Var, (wl0) arrayList.get(i), (byte) 25));
            }
        }
    }

    @Override
    public final void I(vo9 vo9Var, int i, int i2) {
        pq9 pq9Var;
        yvb textSelectionHelper;
        io9 io9Var = this.a;
        if (!io9Var.n && i != i2 && (pq9Var = io9Var.h) != null && (textSelectionHelper = pq9Var.a.getTextSelectionHelper()) != null) {
            if (!textSelectionHelper.w() || textSelectionHelper.W != io9Var) {
                io9Var.post(new q01(this, vo9Var, i2, textSelectionHelper, i, (byte) 3));
            }
        }
    }

    @Override
    public final boolean O1(boolean z) {
        return false;
    }

    @Override
    public final boolean U(vo9 vo9Var) {
        return false;
    }

    @Override
    public final void U0(CharSequence charSequence) {
        pq9 pq9Var = this.a.h;
        if (pq9Var != null && charSequence != null && charSequence.length() > 0) {
            pq9Var.a.B4(charSequence.toString());
        }
    }

    @Override
    public final void d(vo9 vo9Var) {
        pq9 pq9Var = this.a.h;
        if (pq9Var != null) {
            gr9 gr9Var = pq9Var.a;
            gr9Var.p4(vo9Var);
            gr9Var.q3.r(vo9Var, true);
        }
    }

    @Override
    public final boolean l() {
        io9 io9Var = this.a;
        pq9 pq9Var = io9Var.h;
        if (pq9Var != null && io9Var.f != null) {
            return pq9Var.a.c5();
        }
        return false;
    }

    @Override
    public final void l1(Editable editable) {
        io9 io9Var = this.a;
        wl0 wl0Var = io9Var.f;
        if (wl0Var != null) {
            wl0Var.s = true;
            wl0Var.r = io9Var.d.r2;
        }
        if (wl0Var != null) {
            TL_iv.PageBlock pageBlock = wl0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockDetails) {
                ((TL_iv.pageBlockDetails) pageBlock).title = ev9.f(editable);
            }
        }
        pq9 pq9Var = io9Var.h;
        if (pq9Var != null && io9Var.f != null) {
            gr9 gr9Var = pq9Var.a;
            tp9 tp9Var = gr9Var.S3;
            if (tp9Var != null) {
                tp9Var.g();
            }
            gr9Var.q3.onContentChanged();
        }
    }

    @Override
    public final boolean s0(vo9 vo9Var) {
        io9 io9Var = this.a;
        if (io9Var.h != null && io9Var.f != null && vo9Var.length() == 0) {
            io9Var.h.a(io9Var.f);
            return true;
        }
        return false;
    }

    @Override
    public final void v0() {
        wl0 wl0Var;
        io9 io9Var = this.a;
        pq9 pq9Var = io9Var.h;
        if (pq9Var != null && (wl0Var = io9Var.f) != null) {
            pq9Var.a(wl0Var);
        }
    }

    @Override
    public final void z(int i, int i2) {
    }
}
