package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
public final class sa2 extends az8 {
    public final ta2 J;

    public sa2(ta2 ta2Var, Context context, int i, oa2 oa2Var, h8c h8cVar) {
        super(context, i, oa2Var, h8cVar);
        this.J = ta2Var;
        ((va2) ta2Var.e).O.getChildCount();
    }

    @Override
    public final boolean f() {
        vp9 W;
        va2 va2Var = (va2) this.J.e;
        b9c b9cVar = va2Var.O;
        View I = b9cVar.I(this);
        if (I == null) {
            W = null;
        } else {
            W = b9cVar.W(I);
        }
        if (W != null) {
            int b = W.b();
            int i = va2Var.e0;
            if (i == va2Var.b0 && b == (va2Var.I0 + i) - 1) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean g(az8 az8Var) {
        vp9 W;
        int b;
        va2 va2Var = (va2) this.J.e;
        b9c b9cVar = va2Var.O;
        View I = b9cVar.I(az8Var);
        if (I == null) {
            W = null;
        } else {
            W = b9cVar.W(I);
        }
        if (W != null && (b = W.b()) != -1) {
            return va2Var.d0[b - va2Var.I0];
        }
        return false;
    }

    @Override
    public final void h(g10 g10Var, ActionMode actionMode) {
        va2 va2Var = (va2) this.J.e;
        if (va2Var.M && g10Var.isFocused() && g10Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                yx1.L6(menu, ((yx1) va2Var.d.n1).h, false, true, true, true);
            }
        }
    }

    @Override
    public final void i(az8 az8Var, boolean z) {
        vp9 W;
        int b;
        va2 va2Var = (va2) this.J.e;
        if (z && va2Var.r0 && !va2Var.q0) {
            Arrays.fill(va2Var.d0, false);
            for (int i = va2Var.I0; i < va2Var.I0 + va2Var.e0; i++) {
                vp9 N = va2Var.O.N(i);
                if (N != null) {
                    View view = N.a;
                    if (view instanceof az8) {
                        ((az8) view).r.a(false, true);
                    }
                }
            }
        }
        super.i(az8Var, z);
        b9c b9cVar = va2Var.O;
        View I = b9cVar.I(az8Var);
        if (I == null) {
            W = null;
        } else {
            W = b9cVar.W(I);
        }
        if (W != null && (b = W.b()) != -1) {
            va2Var.d0[b - va2Var.I0] = z;
        }
        va2Var.h0();
    }

    @Override
    public final void j(boolean z) {
        m93 m93Var = va2.H1;
        ((va2) this.J.e).p0(this, z);
    }

    @Override
    public final void k(az8 az8Var) {
        m93 m93Var = va2.H1;
        ((va2) this.J.e).q0(az8Var);
    }

    @Override
    public final void l(g10 g10Var) {
        ((va2) this.J.e).d.A0(g10Var, true);
    }

    @Override
    public final boolean m(ArrayList arrayList) {
        va2 va2Var = (va2) this.J.e;
        if (!arrayList.isEmpty()) {
            va2Var.O.getClass();
            int U = RecyclerView.U(this) - va2Var.I0;
            if (U >= 0) {
                g10 g10Var = this.d;
                g10Var.getText().replace(g10Var.getSelectionStart(), g10Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
                int i = U + 1;
                while (!arrayList.isEmpty() && i < va2Var.b0) {
                    for (int length = va2Var.c0.length - 1; length > i; length--) {
                        CharSequence[] charSequenceArr = va2Var.c0;
                        charSequenceArr[length] = charSequenceArr[length - 1];
                    }
                    va2Var.c0[i] = (CharSequence) arrayList.remove(0);
                    va2Var.e0++;
                    i++;
                }
                va2Var.C0();
                va2Var.z0 = (va2Var.I0 + i) - 1;
                va2Var.O.setItemAnimator(va2Var.P);
                va2Var.N.f();
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean p() {
        return ((va2) this.J.e).r0;
    }
}
