package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
public final class qa2 extends ay8 {
    public final ra2 J;

    public qa2(ra2 ra2Var, Context context, int i, ma2 ma2Var, z6c z6cVar) {
        super(context, i, ma2Var, z6cVar);
        this.J = ra2Var;
        ((ta2) ra2Var.e).O.getChildCount();
    }

    @Override
    public final boolean f() {
        vo9 W;
        ta2 ta2Var = (ta2) this.J.e;
        t7c t7cVar = ta2Var.O;
        View I = t7cVar.I(this);
        if (I == null) {
            W = null;
        } else {
            W = t7cVar.W(I);
        }
        if (W != null) {
            int b = W.b();
            int i = ta2Var.e0;
            if (i == ta2Var.b0 && b == (ta2Var.I0 + i) - 1) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean g(ay8 ay8Var) {
        vo9 W;
        int b;
        ta2 ta2Var = (ta2) this.J.e;
        t7c t7cVar = ta2Var.O;
        View I = t7cVar.I(ay8Var);
        if (I == null) {
            W = null;
        } else {
            W = t7cVar.W(I);
        }
        if (W != null && (b = W.b()) != -1) {
            return ta2Var.d0[b - ta2Var.I0];
        }
        return false;
    }

    @Override
    public final void h(g10 g10Var, ActionMode actionMode) {
        ta2 ta2Var = (ta2) this.J.e;
        if (ta2Var.M && g10Var.isFocused() && g10Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                wx1.L6(menu, ((wx1) ta2Var.d.n1).h, false, true, true, true);
            }
        }
    }

    @Override
    public final void i(ay8 ay8Var, boolean z) {
        vo9 W;
        int b;
        ta2 ta2Var = (ta2) this.J.e;
        if (z && ta2Var.r0 && !ta2Var.q0) {
            Arrays.fill(ta2Var.d0, false);
            for (int i = ta2Var.I0; i < ta2Var.I0 + ta2Var.e0; i++) {
                vo9 N = ta2Var.O.N(i);
                if (N != null) {
                    View view = N.a;
                    if (view instanceof ay8) {
                        ((ay8) view).r.a(false, true);
                    }
                }
            }
        }
        super.i(ay8Var, z);
        t7c t7cVar = ta2Var.O;
        View I = t7cVar.I(ay8Var);
        if (I == null) {
            W = null;
        } else {
            W = t7cVar.W(I);
        }
        if (W != null && (b = W.b()) != -1) {
            ta2Var.d0[b - ta2Var.I0] = z;
        }
        ta2Var.h0();
    }

    @Override
    public final void j(boolean z) {
        k93 k93Var = ta2.H1;
        ((ta2) this.J.e).p0(this, z);
    }

    @Override
    public final void k(ay8 ay8Var) {
        k93 k93Var = ta2.H1;
        ((ta2) this.J.e).q0(ay8Var);
    }

    @Override
    public final void l(g10 g10Var) {
        ((ta2) this.J.e).d.A0(g10Var, true);
    }

    @Override
    public final boolean m(ArrayList arrayList) {
        ta2 ta2Var = (ta2) this.J.e;
        if (!arrayList.isEmpty()) {
            ta2Var.O.getClass();
            int U = RecyclerView.U(this) - ta2Var.I0;
            if (U >= 0) {
                g10 g10Var = this.d;
                g10Var.getText().replace(g10Var.getSelectionStart(), g10Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
                int i = U + 1;
                while (!arrayList.isEmpty() && i < ta2Var.b0) {
                    for (int length = ta2Var.c0.length - 1; length > i; length--) {
                        CharSequence[] charSequenceArr = ta2Var.c0;
                        charSequenceArr[length] = charSequenceArr[length - 1];
                    }
                    ta2Var.c0[i] = (CharSequence) arrayList.remove(0);
                    ta2Var.e0++;
                    i++;
                }
                ta2Var.C0();
                ta2Var.z0 = (ta2Var.I0 + i) - 1;
                ta2Var.O.setItemAnimator(ta2Var.P);
                ta2Var.N.f();
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean p() {
        return ((ta2) this.J.e).r0;
    }
}
