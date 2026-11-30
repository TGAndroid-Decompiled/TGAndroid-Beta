package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
public final class vj8 extends bk8 {
    public final wj8 G;

    public vj8(wj8 wj8Var, Context context, int i, ls7 ls7Var) {
        super(context, i, ls7Var, null);
        this.G = wj8Var;
    }

    @Override
    public final boolean f() {
        na9 U;
        yj8 yj8Var = this.G.d;
        frb frbVar = yj8Var.c;
        View G = frbVar.G(this);
        if (G == null) {
            U = null;
        } else {
            U = frbVar.U(G);
        }
        if (U != null) {
            int b = U.b();
            int i = yj8Var.E;
            if (i == yj8Var.n && b == (yj8Var.o0 + i) - 1) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean g(bk8 bk8Var) {
        na9 U;
        int b;
        yj8 yj8Var = this.G.d;
        frb frbVar = yj8Var.c;
        View G = frbVar.G(bk8Var);
        if (G == null) {
            U = null;
        } else {
            U = frbVar.U(G);
        }
        if (U != null && (b = U.b()) != -1) {
            return yj8Var.x[b - yj8Var.o0];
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
    public final void i(bk8 bk8Var, boolean z) {
        na9 U;
        int b;
        yj8 yj8Var = this.G.d;
        yj8Var.c.getChildCount();
        if (z && yj8Var.M) {
            Arrays.fill(yj8Var.x, false);
            for (int i = yj8Var.o0; i < yj8Var.o0 + yj8Var.E; i++) {
                na9 L = yj8Var.c.L(i);
                if (L != null) {
                    View view = L.a;
                    if (view instanceof bk8) {
                        ((bk8) view).r.a(false, true);
                    }
                }
            }
        }
        super.i(bk8Var, z);
        frb frbVar = yj8Var.c;
        View G = frbVar.G(bk8Var);
        if (G == null) {
            U = null;
        } else {
            U = frbVar.U(G);
        }
        if (U != null && (b = U.b()) != -1) {
            yj8Var.x[b - yj8Var.o0] = z;
        }
        yj8Var.i0();
    }

    @Override
    public final void j(boolean z) {
        this.G.d.m0(this, z);
    }

    @Override
    public final void k(bk8 bk8Var) {
        this.G.d.n0(bk8Var);
    }

    @Override
    public final boolean m(ArrayList arrayList) {
        yj8 yj8Var = this.G.d;
        if (!arrayList.isEmpty()) {
            yj8Var.c.getClass();
            int S = RecyclerView.S(this) - yj8Var.o0;
            if (S >= 0) {
                py pyVar = this.d;
                pyVar.getText().replace(pyVar.getSelectionStart(), pyVar.getSelectionEnd(), (CharSequence) arrayList.remove(0));
                int i = S + 1;
                while (!arrayList.isEmpty() && i < yj8Var.n) {
                    for (int length = yj8Var.w.length - 1; length > i; length--) {
                        CharSequence[] charSequenceArr = yj8Var.w;
                        charSequenceArr[length] = charSequenceArr[length - 1];
                    }
                    yj8Var.w[i] = (CharSequence) arrayList.remove(0);
                    yj8Var.E++;
                    i++;
                }
                yj8Var.t0();
                yj8Var.h0 = (yj8Var.o0 + i) - 1;
                yj8Var.b.f();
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
