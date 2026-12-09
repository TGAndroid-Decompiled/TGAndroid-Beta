package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
public final class up8 extends aq8 {
    public final vp8 G;

    public up8(vp8 vp8Var, Context context, int i, sc7 sc7Var) {
        super(context, i, sc7Var, null);
        this.G = vp8Var;
    }

    @Override
    public final boolean f() {
        ig9 U;
        xp8 xp8Var = this.G.d;
        dxb dxbVar = xp8Var.c;
        View G = dxbVar.G(this);
        if (G == null) {
            U = null;
        } else {
            U = dxbVar.U(G);
        }
        if (U != null) {
            int b = U.b();
            int i = xp8Var.E;
            if (i == xp8Var.n && b == (xp8Var.o0 + i) - 1) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean g(aq8 aq8Var) {
        ig9 U;
        int b;
        xp8 xp8Var = this.G.d;
        dxb dxbVar = xp8Var.c;
        View G = dxbVar.G(aq8Var);
        if (G == null) {
            U = null;
        } else {
            U = dxbVar.U(G);
        }
        if (U != null && (b = U.b()) != -1) {
            return xp8Var.x[b - xp8Var.o0];
        }
        return false;
    }

    @Override
    public final void h(a00 a00Var, ActionMode actionMode) {
        if (a00Var.isFocused() && a00Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                kw1.E6(menu, this.G.d.f.h, false, true, true, true);
            }
        }
    }

    @Override
    public final void i(aq8 aq8Var, boolean z) {
        ig9 U;
        int b;
        xp8 xp8Var = this.G.d;
        xp8Var.c.getChildCount();
        if (z && xp8Var.M) {
            Arrays.fill(xp8Var.x, false);
            for (int i = xp8Var.o0; i < xp8Var.o0 + xp8Var.E; i++) {
                ig9 L = xp8Var.c.L(i);
                if (L != null) {
                    View view = L.a;
                    if (view instanceof aq8) {
                        ((aq8) view).r.a(false, true);
                    }
                }
            }
        }
        super.i(aq8Var, z);
        dxb dxbVar = xp8Var.c;
        View G = dxbVar.G(aq8Var);
        if (G == null) {
            U = null;
        } else {
            U = dxbVar.U(G);
        }
        if (U != null && (b = U.b()) != -1) {
            xp8Var.x[b - xp8Var.o0] = z;
        }
        xp8Var.k0();
    }

    @Override
    public final void j(boolean z) {
        this.G.d.o0(this, z);
    }

    @Override
    public final void k(aq8 aq8Var) {
        this.G.d.p0(aq8Var);
    }

    @Override
    public final boolean m(ArrayList arrayList) {
        xp8 xp8Var = this.G.d;
        if (!arrayList.isEmpty()) {
            xp8Var.c.getClass();
            int S = RecyclerView.S(this) - xp8Var.o0;
            if (S >= 0) {
                a00 a00Var = this.d;
                a00Var.getText().replace(a00Var.getSelectionStart(), a00Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
                int i = S + 1;
                while (!arrayList.isEmpty() && i < xp8Var.n) {
                    for (int length = xp8Var.w.length - 1; length > i; length--) {
                        CharSequence[] charSequenceArr = xp8Var.w;
                        charSequenceArr[length] = charSequenceArr[length - 1];
                    }
                    xp8Var.w[i] = (CharSequence) arrayList.remove(0);
                    xp8Var.E++;
                    i++;
                }
                xp8Var.v0();
                xp8Var.h0 = (xp8Var.o0 + i) - 1;
                xp8Var.b.f();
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
