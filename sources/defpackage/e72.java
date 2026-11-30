package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
public final class e72 extends bk8 {
    public final s20 G;

    public e72(s20 s20Var, Context context, int i, a72 a72Var, kqb kqbVar) {
        super(context, i, a72Var, kqbVar);
        this.G = s20Var;
        ((g72) s20Var.e).s.getChildCount();
    }

    @Override
    public final boolean f() {
        na9 U;
        g72 g72Var = (g72) this.G.e;
        frb frbVar = g72Var.s;
        View G = frbVar.G(this);
        if (G == null) {
            U = null;
        } else {
            U = frbVar.U(G);
        }
        if (U != null) {
            int b = U.b();
            int i = g72Var.N;
            if (i == g72Var.K && b == (g72Var.u0 + i) - 1) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean g(bk8 bk8Var) {
        na9 U;
        int b;
        g72 g72Var = (g72) this.G.e;
        frb frbVar = g72Var.s;
        View G = frbVar.G(bk8Var);
        if (G == null) {
            U = null;
        } else {
            U = frbVar.U(G);
        }
        if (U != null && (b = U.b()) != -1) {
            return g72Var.M[b - g72Var.u0];
        }
        return false;
    }

    @Override
    public final void h(py pyVar, ActionMode actionMode) {
        g72 g72Var = (g72) this.G.e;
        if (g72Var.n && pyVar.isFocused() && pyVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                cv1.D6(menu, ((cv1) g72Var.b.Z1).h, false, true, true, true);
            }
        }
    }

    @Override
    public final void i(bk8 bk8Var, boolean z) {
        na9 U;
        int b;
        g72 g72Var = (g72) this.G.e;
        if (z && g72Var.d0 && !g72Var.c0) {
            Arrays.fill(g72Var.M, false);
            for (int i = g72Var.u0; i < g72Var.u0 + g72Var.N; i++) {
                na9 L = g72Var.s.L(i);
                if (L != null) {
                    View view = L.a;
                    if (view instanceof bk8) {
                        ((bk8) view).r.a(false, true);
                    }
                }
            }
        }
        super.i(bk8Var, z);
        frb frbVar = g72Var.s;
        View G = frbVar.G(bk8Var);
        if (G == null) {
            U = null;
        } else {
            U = frbVar.U(G);
        }
        if (U != null && (b = U.b()) != -1) {
            g72Var.M[b - g72Var.u0] = z;
        }
        g72Var.S();
    }

    @Override
    public final void j(boolean z) {
        ((g72) this.G.e).a0(this, z);
    }

    @Override
    public final void k(bk8 bk8Var) {
        ((g72) this.G.e).b0(bk8Var);
    }

    @Override
    public final void l(py pyVar) {
        ((g72) this.G.e).b.d1(pyVar, true);
    }

    @Override
    public final boolean m(ArrayList arrayList) {
        g72 g72Var = (g72) this.G.e;
        if (!arrayList.isEmpty()) {
            g72Var.s.getClass();
            int S = RecyclerView.S(this) - g72Var.u0;
            if (S >= 0) {
                py pyVar = this.d;
                pyVar.getText().replace(pyVar.getSelectionStart(), pyVar.getSelectionEnd(), (CharSequence) arrayList.remove(0));
                int i = S + 1;
                while (!arrayList.isEmpty() && i < g72Var.K) {
                    for (int length = g72Var.L.length - 1; length > i; length--) {
                        CharSequence[] charSequenceArr = g72Var.L;
                        charSequenceArr[length] = charSequenceArr[length - 1];
                    }
                    g72Var.L[i] = (CharSequence) arrayList.remove(0);
                    g72Var.N++;
                    i++;
                }
                g72Var.m0();
                g72Var.l0 = (g72Var.u0 + i) - 1;
                g72Var.s.setItemAnimator(g72Var.w);
                g72Var.r.f();
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean p() {
        return ((g72) this.G.e).d0;
    }
}
