package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
public final class v82 extends aq8 {
    public final a40 G;

    public v82(a40 a40Var, Context context, int i, r82 r82Var, iwb iwbVar) {
        super(context, i, r82Var, iwbVar);
        this.G = a40Var;
        ((x82) a40Var.e).L.getChildCount();
    }

    @Override
    public final boolean f() {
        ig9 U;
        x82 x82Var = (x82) this.G.e;
        dxb dxbVar = x82Var.L;
        View G = dxbVar.G(this);
        if (G == null) {
            U = null;
        } else {
            U = dxbVar.U(G);
        }
        if (U != null) {
            int b = U.b();
            int i = x82Var.b0;
            if (i == x82Var.V && b == (x82Var.F0 + i) - 1) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean g(aq8 aq8Var) {
        ig9 U;
        int b;
        x82 x82Var = (x82) this.G.e;
        dxb dxbVar = x82Var.L;
        View G = dxbVar.G(aq8Var);
        if (G == null) {
            U = null;
        } else {
            U = dxbVar.U(G);
        }
        if (U != null && (b = U.b()) != -1) {
            return x82Var.a0[b - x82Var.F0];
        }
        return false;
    }

    @Override
    public final void h(a00 a00Var, ActionMode actionMode) {
        x82 x82Var = (x82) this.G.e;
        if (x82Var.J && a00Var.isFocused() && a00Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                kw1.E6(menu, ((kw1) x82Var.d.k1).h, false, true, true, true);
            }
        }
    }

    @Override
    public final void i(aq8 aq8Var, boolean z) {
        ig9 U;
        int b;
        x82 x82Var = (x82) this.G.e;
        if (z && x82Var.o0 && !x82Var.n0) {
            Arrays.fill(x82Var.a0, false);
            for (int i = x82Var.F0; i < x82Var.F0 + x82Var.b0; i++) {
                ig9 L = x82Var.L.L(i);
                if (L != null) {
                    View view = L.a;
                    if (view instanceof aq8) {
                        ((aq8) view).r.a(false, true);
                    }
                }
            }
        }
        super.i(aq8Var, z);
        dxb dxbVar = x82Var.L;
        View G = dxbVar.G(aq8Var);
        if (G == null) {
            U = null;
        } else {
            U = dxbVar.U(G);
        }
        if (U != null && (b = U.b()) != -1) {
            x82Var.a0[b - x82Var.F0] = z;
        }
        x82Var.h0();
    }

    @Override
    public final void j(boolean z) {
        t63 t63Var = x82.E1;
        ((x82) this.G.e).p0(this, z);
    }

    @Override
    public final void k(aq8 aq8Var) {
        t63 t63Var = x82.E1;
        ((x82) this.G.e).q0(aq8Var);
    }

    @Override
    public final void l(a00 a00Var) {
        ((x82) this.G.e).d.A0(a00Var, true);
    }

    @Override
    public final boolean m(ArrayList arrayList) {
        x82 x82Var = (x82) this.G.e;
        if (!arrayList.isEmpty()) {
            x82Var.L.getClass();
            int S = RecyclerView.S(this) - x82Var.F0;
            if (S >= 0) {
                a00 a00Var = this.d;
                a00Var.getText().replace(a00Var.getSelectionStart(), a00Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
                int i = S + 1;
                while (!arrayList.isEmpty() && i < x82Var.V) {
                    for (int length = x82Var.W.length - 1; length > i; length--) {
                        CharSequence[] charSequenceArr = x82Var.W;
                        charSequenceArr[length] = charSequenceArr[length - 1];
                    }
                    x82Var.W[i] = (CharSequence) arrayList.remove(0);
                    x82Var.b0++;
                    i++;
                }
                x82Var.B0();
                x82Var.w0 = (x82Var.F0 + i) - 1;
                x82Var.L.setItemAnimator(x82Var.M);
                x82Var.K.f();
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean p() {
        return ((x82) this.G.e).o0;
    }
}
