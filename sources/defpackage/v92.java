package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
public final class v92 extends nx8 {
    public final w92 J;

    public v92(w92 w92Var, Context context, int i, r92 r92Var, f6c f6cVar) {
        super(context, i, r92Var, f6cVar);
        this.J = w92Var;
        ((y92) w92Var.e).O.getChildCount();
    }

    @Override
    public final boolean f() {
        co9 W;
        y92 y92Var = (y92) this.J.e;
        a7c a7cVar = y92Var.O;
        View I = a7cVar.I(this);
        if (I == null) {
            W = null;
        } else {
            W = a7cVar.W(I);
        }
        if (W != null) {
            int b = W.b();
            int i = y92Var.e0;
            if (i == y92Var.b0 && b == (y92Var.I0 + i) - 1) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean g(nx8 nx8Var) {
        co9 W;
        int b;
        y92 y92Var = (y92) this.J.e;
        a7c a7cVar = y92Var.O;
        View I = a7cVar.I(nx8Var);
        if (I == null) {
            W = null;
        } else {
            W = a7cVar.W(I);
        }
        if (W != null && (b = W.b()) != -1) {
            return y92Var.d0[b - y92Var.I0];
        }
        return false;
    }

    @Override
    public final void h(g00 g00Var, ActionMode actionMode) {
        y92 y92Var = (y92) this.J.e;
        if (y92Var.M && g00Var.isFocused() && g00Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                zw1.K6(menu, ((zw1) y92Var.d.n1).h, false, true, true, true);
            }
        }
    }

    @Override
    public final void i(nx8 nx8Var, boolean z) {
        co9 W;
        int b;
        y92 y92Var = (y92) this.J.e;
        if (z && y92Var.r0 && !y92Var.q0) {
            Arrays.fill(y92Var.d0, false);
            for (int i = y92Var.I0; i < y92Var.I0 + y92Var.e0; i++) {
                co9 N = y92Var.O.N(i);
                if (N != null) {
                    View view = N.a;
                    if (view instanceof nx8) {
                        ((nx8) view).r.a(false, true);
                    }
                }
            }
        }
        super.i(nx8Var, z);
        a7c a7cVar = y92Var.O;
        View I = a7cVar.I(nx8Var);
        if (I == null) {
            W = null;
        } else {
            W = a7cVar.W(I);
        }
        if (W != null && (b = W.b()) != -1) {
            y92Var.d0[b - y92Var.I0] = z;
        }
        y92Var.h0();
    }

    @Override
    public final void j(boolean z) {
        i83 i83Var = y92.H1;
        ((y92) this.J.e).p0(this, z);
    }

    @Override
    public final void k(nx8 nx8Var) {
        i83 i83Var = y92.H1;
        ((y92) this.J.e).q0(nx8Var);
    }

    @Override
    public final void l(g00 g00Var) {
        ((y92) this.J.e).d.A0(g00Var, true);
    }

    @Override
    public final boolean m(ArrayList arrayList) {
        y92 y92Var = (y92) this.J.e;
        if (!arrayList.isEmpty()) {
            y92Var.O.getClass();
            int U = RecyclerView.U(this) - y92Var.I0;
            if (U >= 0) {
                g00 g00Var = this.d;
                g00Var.getText().replace(g00Var.getSelectionStart(), g00Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
                int i = U + 1;
                while (!arrayList.isEmpty() && i < y92Var.b0) {
                    for (int length = y92Var.c0.length - 1; length > i; length--) {
                        CharSequence[] charSequenceArr = y92Var.c0;
                        charSequenceArr[length] = charSequenceArr[length - 1];
                    }
                    y92Var.c0[i] = (CharSequence) arrayList.remove(0);
                    y92Var.e0++;
                    i++;
                }
                y92Var.C0();
                y92Var.z0 = (y92Var.I0 + i) - 1;
                y92Var.O.setItemAnimator(y92Var.P);
                y92Var.N.f();
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean p() {
        return ((y92) this.J.e).r0;
    }
}
