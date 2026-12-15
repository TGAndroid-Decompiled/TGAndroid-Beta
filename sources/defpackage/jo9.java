package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class jo9 implements yo9 {
    public final mo9 a;

    public jo9(mo9 mo9Var) {
        this.a = mo9Var;
    }

    @Override
    public final void F1(zo9 zo9Var) {
        wl0 wl0Var;
        kr9 kr9Var;
        ArrayList arrayList;
        int indexOf;
        mo9 mo9Var = this.a;
        tq9 tq9Var = mo9Var.h;
        if (tq9Var != null && (wl0Var = mo9Var.f) != null && (indexOf = (arrayList = (kr9Var = tq9Var.a).u3).indexOf(wl0Var)) >= 0) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) wl0Var.b;
            if (!pageblockdetails.open) {
                pageblockdetails.open = true;
                kr9Var.h3.O(true);
            }
            int i = indexOf + 1;
            if (i < arrayList.size() && !((wl0) arrayList.get(i)).i && !kr9.A3((wl0) arrayList.get(i))) {
                kr9Var.post(new gq9(kr9Var, (wl0) arrayList.get(i), (byte) 25));
            }
        }
    }

    @Override
    public final void I(zo9 zo9Var, int i, int i2) {
        tq9 tq9Var;
        hwb textSelectionHelper;
        mo9 mo9Var = this.a;
        if (!mo9Var.n && i != i2 && (tq9Var = mo9Var.h) != null && (textSelectionHelper = tq9Var.a.getTextSelectionHelper()) != null) {
            if (!textSelectionHelper.w() || textSelectionHelper.W != mo9Var) {
                mo9Var.post(new q01(this, zo9Var, i2, textSelectionHelper, i, (byte) 3));
            }
        }
    }

    @Override
    public final boolean O1(boolean z) {
        return false;
    }

    @Override
    public final boolean U(zo9 zo9Var) {
        return false;
    }

    @Override
    public final void U0(CharSequence charSequence) {
        tq9 tq9Var = this.a.h;
        if (tq9Var != null && charSequence != null && charSequence.length() > 0) {
            tq9Var.a.B4(charSequence.toString());
        }
    }

    @Override
    public final void d(zo9 zo9Var) {
        tq9 tq9Var = this.a.h;
        if (tq9Var != null) {
            kr9 kr9Var = tq9Var.a;
            kr9Var.p4(zo9Var);
            kr9Var.q3.r(zo9Var, true);
        }
    }

    @Override
    public final boolean l() {
        mo9 mo9Var = this.a;
        tq9 tq9Var = mo9Var.h;
        if (tq9Var != null && mo9Var.f != null) {
            return tq9Var.a.c5();
        }
        return false;
    }

    @Override
    public final void l1(Editable editable) {
        mo9 mo9Var = this.a;
        wl0 wl0Var = mo9Var.f;
        if (wl0Var != null) {
            wl0Var.s = true;
            wl0Var.r = mo9Var.d.r2;
        }
        if (wl0Var != null) {
            TL_iv.PageBlock pageBlock = wl0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockDetails) {
                ((TL_iv.pageBlockDetails) pageBlock).title = iv9.f(editable);
            }
        }
        tq9 tq9Var = mo9Var.h;
        if (tq9Var != null && mo9Var.f != null) {
            kr9 kr9Var = tq9Var.a;
            yp9 yp9Var = kr9Var.S3;
            if (yp9Var != null) {
                yp9Var.g();
            }
            kr9Var.q3.onContentChanged();
        }
    }

    @Override
    public final boolean s0(zo9 zo9Var) {
        mo9 mo9Var = this.a;
        if (mo9Var.h != null && mo9Var.f != null && zo9Var.length() == 0) {
            mo9Var.h.a(mo9Var.f);
            return true;
        }
        return false;
    }

    @Override
    public final void v0() {
        wl0 wl0Var;
        mo9 mo9Var = this.a;
        tq9 tq9Var = mo9Var.h;
        if (tq9Var != null && (wl0Var = mo9Var.f) != null) {
            tq9Var.a(wl0Var);
        }
    }

    @Override
    public final void z(int i, int i2) {
    }
}
