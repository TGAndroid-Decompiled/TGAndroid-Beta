package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
public final class el8 extends kl8 {
    public final fl8 G;

    public el8(fl8 fl8Var, Context context, int i, tt7 tt7Var) {
        super(context, i, tt7Var, null);
        this.G = fl8Var;
    }

    @Override
    public final boolean f() {
        ub9 U;
        hl8 hl8Var = this.G.d;
        nsb nsbVar = hl8Var.c;
        View G = nsbVar.G(this);
        if (G == null) {
            U = null;
        } else {
            U = nsbVar.U(G);
        }
        if (U != null) {
            int b = U.b();
            int i = hl8Var.E;
            if (i == hl8Var.n && b == (hl8Var.o0 + i) - 1) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean g(kl8 kl8Var) {
        ub9 U;
        int b;
        hl8 hl8Var = this.G.d;
        nsb nsbVar = hl8Var.c;
        View G = nsbVar.G(kl8Var);
        if (G == null) {
            U = null;
        } else {
            U = nsbVar.U(G);
        }
        if (U != null && (b = U.b()) != -1) {
            return hl8Var.x[b - hl8Var.o0];
        }
        return false;
    }

    @Override
    public final void h(py pyVar, ActionMode actionMode) {
        if (pyVar.isFocused() && pyVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                cv1.D6(menu, this.G.d.f.h, false, true, true, true);
            }
        }
    }

    @Override
    public final void i(kl8 kl8Var, boolean z) {
        ub9 U;
        int b;
        hl8 hl8Var = this.G.d;
        hl8Var.c.getChildCount();
        if (z && hl8Var.M) {
            Arrays.fill(hl8Var.x, false);
            for (int i = hl8Var.o0; i < hl8Var.o0 + hl8Var.E; i++) {
                ub9 L = hl8Var.c.L(i);
                if (L != null) {
                    View view = L.a;
                    if (view instanceof kl8) {
                        ((kl8) view).r.a(false, true);
                    }
                }
            }
        }
        super.i(kl8Var, z);
        nsb nsbVar = hl8Var.c;
        View G = nsbVar.G(kl8Var);
        if (G == null) {
            U = null;
        } else {
            U = nsbVar.U(G);
        }
        if (U != null && (b = U.b()) != -1) {
            hl8Var.x[b - hl8Var.o0] = z;
        }
        hl8Var.j0();
    }

    @Override
    public final void j(boolean z) {
        this.G.d.n0(this, z);
    }

    @Override
    public final void k(kl8 kl8Var) {
        this.G.d.o0(kl8Var);
    }

    @Override
    public final boolean m(ArrayList arrayList) {
        hl8 hl8Var = this.G.d;
        if (!arrayList.isEmpty()) {
            hl8Var.c.getClass();
            int S = RecyclerView.S(this) - hl8Var.o0;
            if (S >= 0) {
                py pyVar = this.d;
                pyVar.getText().replace(pyVar.getSelectionStart(), pyVar.getSelectionEnd(), (CharSequence) arrayList.remove(0));
                int i = S + 1;
                while (!arrayList.isEmpty() && i < hl8Var.n) {
                    for (int length = hl8Var.w.length - 1; length > i; length--) {
                        CharSequence[] charSequenceArr = hl8Var.w;
                        charSequenceArr[length] = charSequenceArr[length - 1];
                    }
                    hl8Var.w[i] = (CharSequence) arrayList.remove(0);
                    hl8Var.E++;
                    i++;
                }
                hl8Var.u0();
                hl8Var.h0 = (hl8Var.o0 + i) - 1;
                hl8Var.b.f();
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean p() {
        return this.G.d.M;
    }
}
