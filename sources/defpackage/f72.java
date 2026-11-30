package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
public final class f72 extends kl8 {
    public final s20 G;

    public f72(s20 s20Var, Context context, int i, b72 b72Var, trb trbVar) {
        super(context, i, b72Var, trbVar);
        this.G = s20Var;
        ((h72) s20Var.e).s.getChildCount();
    }

    @Override
    public final boolean f() {
        ub9 U;
        h72 h72Var = (h72) this.G.e;
        nsb nsbVar = h72Var.s;
        View G = nsbVar.G(this);
        if (G == null) {
            U = null;
        } else {
            U = nsbVar.U(G);
        }
        if (U != null) {
            int b = U.b();
            int i = h72Var.N;
            if (i == h72Var.K && b == (h72Var.u0 + i) - 1) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean g(kl8 kl8Var) {
        ub9 U;
        int b;
        h72 h72Var = (h72) this.G.e;
        nsb nsbVar = h72Var.s;
        View G = nsbVar.G(kl8Var);
        if (G == null) {
            U = null;
        } else {
            U = nsbVar.U(G);
        }
        if (U != null && (b = U.b()) != -1) {
            return h72Var.M[b - h72Var.u0];
        }
        return false;
    }

    @Override
    public final void h(py pyVar, ActionMode actionMode) {
        h72 h72Var = (h72) this.G.e;
        if (h72Var.n && pyVar.isFocused() && pyVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                cv1.D6(menu, ((cv1) h72Var.b.Z1).h, false, true, true, true);
            }
        }
    }

    @Override
    public final void i(kl8 kl8Var, boolean z) {
        ub9 U;
        int b;
        h72 h72Var = (h72) this.G.e;
        if (z && h72Var.d0 && !h72Var.c0) {
            Arrays.fill(h72Var.M, false);
            for (int i = h72Var.u0; i < h72Var.u0 + h72Var.N; i++) {
                ub9 L = h72Var.s.L(i);
                if (L != null) {
                    View view = L.a;
                    if (view instanceof kl8) {
                        ((kl8) view).r.a(false, true);
                    }
                }
            }
        }
        super.i(kl8Var, z);
        nsb nsbVar = h72Var.s;
        View G = nsbVar.G(kl8Var);
        if (G == null) {
            U = null;
        } else {
            U = nsbVar.U(G);
        }
        if (U != null && (b = U.b()) != -1) {
            h72Var.M[b - h72Var.u0] = z;
        }
        h72Var.S();
    }

    @Override
    public final void j(boolean z) {
        ((h72) this.G.e).b0(this, z);
    }

    @Override
    public final void k(kl8 kl8Var) {
        ((h72) this.G.e).c0(kl8Var);
    }

    @Override
    public final void l(py pyVar) {
        ((h72) this.G.e).b.d1(pyVar, true);
    }

    @Override
    public final boolean m(ArrayList arrayList) {
        h72 h72Var = (h72) this.G.e;
        if (!arrayList.isEmpty()) {
            h72Var.s.getClass();
            int S = RecyclerView.S(this) - h72Var.u0;
            if (S >= 0) {
                py pyVar = this.d;
                pyVar.getText().replace(pyVar.getSelectionStart(), pyVar.getSelectionEnd(), (CharSequence) arrayList.remove(0));
                int i = S + 1;
                while (!arrayList.isEmpty() && i < h72Var.K) {
                    for (int length = h72Var.L.length - 1; length > i; length--) {
                        CharSequence[] charSequenceArr = h72Var.L;
                        charSequenceArr[length] = charSequenceArr[length - 1];
                    }
                    h72Var.L[i] = (CharSequence) arrayList.remove(0);
                    h72Var.N++;
                    i++;
                }
                h72Var.n0();
                h72Var.l0 = (h72Var.u0 + i) - 1;
                h72Var.s.setItemAnimator(h72Var.w);
                h72Var.r.f();
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean p() {
        return ((h72) this.G.e).d0;
    }
}
