package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class aw9 implements ow9 {
    public final dw9 a;

    public aw9(dw9 dw9Var) {
        this.a = dw9Var;
    }

    @Override
    public final void E1(pw9 pw9Var) {
        mn0 mn0Var;
        az9 az9Var;
        ArrayList arrayList;
        int indexOf;
        dw9 dw9Var = this.a;
        iy9 iy9Var = dw9Var.h;
        if (iy9Var != null && (mn0Var = dw9Var.f) != null && (indexOf = (arrayList = (az9Var = iy9Var.a).w3).indexOf(mn0Var)) >= 0) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) mn0Var.b;
            if (!pageblockdetails.open) {
                pageblockdetails.open = true;
                az9Var.j3.O(true);
            }
            int i = indexOf + 1;
            if (i < arrayList.size() && !((mn0) arrayList.get(i)).i && !az9.C3((mn0) arrayList.get(i))) {
                az9Var.post(new vx9(az9Var, (mn0) arrayList.get(i), (byte) 25));
            }
        }
    }

    @Override
    public final boolean L(pw9 pw9Var) {
        return false;
    }

    @Override
    public final boolean N1(boolean z) {
        return false;
    }

    @Override
    public final void X0(CharSequence charSequence) {
        iy9 iy9Var = this.a.h;
        if (iy9Var != null && charSequence != null && charSequence.length() > 0) {
            iy9Var.a.D4(charSequence.toString());
        }
    }

    @Override
    public final void a(pw9 pw9Var) {
        iy9 iy9Var = this.a.h;
        if (iy9Var != null) {
            az9 az9Var = iy9Var.a;
            az9Var.r4(pw9Var);
            az9Var.s3.B(pw9Var, true);
        }
    }

    @Override
    public final boolean g() {
        dw9 dw9Var = this.a;
        iy9 iy9Var = dw9Var.h;
        if (iy9Var != null && dw9Var.f != null) {
            return iy9Var.a.e5();
        }
        return false;
    }

    @Override
    public final boolean u0(pw9 pw9Var) {
        dw9 dw9Var = this.a;
        if (dw9Var.h != null && dw9Var.f != null && pw9Var.length() == 0) {
            dw9Var.h.a(dw9Var.f);
            return true;
        }
        return false;
    }

    @Override
    public final void u1(Editable editable) {
        dw9 dw9Var = this.a;
        mn0 mn0Var = dw9Var.f;
        if (mn0Var != null) {
            mn0Var.s = true;
            mn0Var.r = dw9Var.d.u2;
        }
        if (mn0Var != null) {
            TL_iv.PageBlock pageBlock = mn0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockDetails) {
                ((TL_iv.pageBlockDetails) pageBlock).title = x2a.f(editable);
            }
        }
        iy9 iy9Var = dw9Var.h;
        if (iy9Var != null && dw9Var.f != null) {
            az9 az9Var = iy9Var.a;
            ox9 ox9Var = az9Var.U3;
            if (ox9Var != null) {
                ox9Var.g();
            }
            az9Var.s3.onContentChanged();
        }
    }

    @Override
    public final void v0() {
        mn0 mn0Var;
        dw9 dw9Var = this.a;
        iy9 iy9Var = dw9Var.h;
        if (iy9Var != null && (mn0Var = dw9Var.f) != null) {
            iy9Var.a(mn0Var);
        }
    }

    @Override
    public final void x(pw9 pw9Var, int i, int i2) {
        iy9 iy9Var;
        f5c textSelectionHelper;
        dw9 dw9Var = this.a;
        if (!dw9Var.n && i != i2 && (iy9Var = dw9Var.h) != null && (textSelectionHelper = iy9Var.a.getTextSelectionHelper()) != null) {
            if (!textSelectionHelper.w() || textSelectionHelper.W != dw9Var) {
                dw9Var.post(new e21(this, pw9Var, i2, textSelectionHelper, i, (byte) 3));
            }
        }
    }

    @Override
    public final void t(int i, int i2) {
    }
}
