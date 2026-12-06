package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
public final class r82 extends to8 {
    public final v30 G;

    public r82(v30 v30Var, Context context, int i, n82 n82Var, nvb nvbVar) {
        super(context, i, n82Var, nvbVar);
        this.G = v30Var;
        ((t82) v30Var.e).L.getChildCount();
    }

    @Override
    public final boolean f() {
        ef9 U;
        t82 t82Var = (t82) this.G.e;
        iwb iwbVar = t82Var.L;
        View G = iwbVar.G(this);
        if (G == null) {
            U = null;
        } else {
            U = iwbVar.U(G);
        }
        if (U != null) {
            int b = U.b();
            int i = t82Var.b0;
            if (i == t82Var.V && b == (t82Var.F0 + i) - 1) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean g(to8 to8Var) {
        ef9 U;
        int b;
        t82 t82Var = (t82) this.G.e;
        iwb iwbVar = t82Var.L;
        View G = iwbVar.G(to8Var);
        if (G == null) {
            U = null;
        } else {
            U = iwbVar.U(G);
        }
        if (U != null && (b = U.b()) != -1) {
            return t82Var.a0[b - t82Var.F0];
        }
        return false;
    }

    @Override
    public final void h(uz uzVar, ActionMode actionMode) {
        t82 t82Var = (t82) this.G.e;
        if (t82Var.J && uzVar.isFocused() && uzVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                gw1.E6(menu, ((gw1) t82Var.d.k1).h, false, true, true, true);
            }
        }
    }

    @Override
    public final void i(to8 to8Var, boolean z) {
        ef9 U;
        int b;
        t82 t82Var = (t82) this.G.e;
        if (z && t82Var.o0 && !t82Var.n0) {
            Arrays.fill(t82Var.a0, false);
            for (int i = t82Var.F0; i < t82Var.F0 + t82Var.b0; i++) {
                ef9 L = t82Var.L.L(i);
                if (L != null) {
                    View view = L.a;
                    if (view instanceof to8) {
                        ((to8) view).r.a(false, true);
                    }
                }
            }
        }
        super.i(to8Var, z);
        iwb iwbVar = t82Var.L;
        View G = iwbVar.G(to8Var);
        if (G == null) {
            U = null;
        } else {
            U = iwbVar.U(G);
        }
        if (U != null && (b = U.b()) != -1) {
            t82Var.a0[b - t82Var.F0] = z;
        }
        t82Var.h0();
    }

    @Override
    public final void j(boolean z) {
        n63 n63Var = t82.E1;
        ((t82) this.G.e).p0(this, z);
    }

    @Override
    public final void k(to8 to8Var) {
        n63 n63Var = t82.E1;
        ((t82) this.G.e).q0(to8Var);
    }

    @Override
    public final void l(uz uzVar) {
        ((t82) this.G.e).d.A0(uzVar, true);
    }

    @Override
    public final boolean m(ArrayList arrayList) {
        t82 t82Var = (t82) this.G.e;
        if (!arrayList.isEmpty()) {
            t82Var.L.getClass();
            int S = RecyclerView.S(this) - t82Var.F0;
            if (S >= 0) {
                uz uzVar = this.d;
                uzVar.getText().replace(uzVar.getSelectionStart(), uzVar.getSelectionEnd(), (CharSequence) arrayList.remove(0));
                int i = S + 1;
                while (!arrayList.isEmpty() && i < t82Var.V) {
                    for (int length = t82Var.W.length - 1; length > i; length--) {
                        CharSequence[] charSequenceArr = t82Var.W;
                        charSequenceArr[length] = charSequenceArr[length - 1];
                    }
                    t82Var.W[i] = (CharSequence) arrayList.remove(0);
                    t82Var.b0++;
                    i++;
                }
                t82Var.B0();
                t82Var.w0 = (t82Var.F0 + i) - 1;
                t82Var.L.setItemAnimator(t82Var.M);
                t82Var.K.f();
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean p() {
        return ((t82) this.G.e).o0;
    }
}
