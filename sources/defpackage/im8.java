package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
public final class im8 extends om8 {
    public final jm8 G;

    public im8(jm8 jm8Var, Context context, int i, xu7 xu7Var) {
        super(context, i, xu7Var, null);
        this.G = jm8Var;
    }

    @Override
    public final boolean f() {
        yc9 U;
        lm8 lm8Var = this.G.d;
        stb stbVar = lm8Var.c;
        View G = stbVar.G(this);
        if (G == null) {
            U = null;
        } else {
            U = stbVar.U(G);
        }
        if (U != null) {
            int b = U.b();
            int i = lm8Var.E;
            if (i == lm8Var.n && b == (lm8Var.o0 + i) - 1) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean g(om8 om8Var) {
        yc9 U;
        int b;
        lm8 lm8Var = this.G.d;
        stb stbVar = lm8Var.c;
        View G = stbVar.G(om8Var);
        if (G == null) {
            U = null;
        } else {
            U = stbVar.U(G);
        }
        if (U != null && (b = U.b()) != -1) {
            return lm8Var.x[b - lm8Var.o0];
        }
        return false;
    }

    @Override
    public final void h(bz bzVar, ActionMode actionMode) {
        if (bzVar.isFocused() && bzVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                ov1.D6(menu, this.G.d.f.h, false, true, true, true);
            }
        }
    }

    @Override
    public final void i(om8 om8Var, boolean z) {
        yc9 U;
        int b;
        lm8 lm8Var = this.G.d;
        lm8Var.c.getChildCount();
        if (z && lm8Var.M) {
            Arrays.fill(lm8Var.x, false);
            for (int i = lm8Var.o0; i < lm8Var.o0 + lm8Var.E; i++) {
                yc9 L = lm8Var.c.L(i);
                if (L != null) {
                    View view = L.a;
                    if (view instanceof om8) {
                        ((om8) view).r.a(false, true);
                    }
                }
            }
        }
        super.i(om8Var, z);
        stb stbVar = lm8Var.c;
        View G = stbVar.G(om8Var);
        if (G == null) {
            U = null;
        } else {
            U = stbVar.U(G);
        }
        if (U != null && (b = U.b()) != -1) {
            lm8Var.x[b - lm8Var.o0] = z;
        }
        lm8Var.j0();
    }

    @Override
    public final void j(boolean z) {
        this.G.d.n0(this, z);
    }

    @Override
    public final void k(om8 om8Var) {
        this.G.d.o0(om8Var);
    }

    @Override
    public final boolean m(ArrayList arrayList) {
        lm8 lm8Var = this.G.d;
        if (!arrayList.isEmpty()) {
            lm8Var.c.getClass();
            int S = RecyclerView.S(this) - lm8Var.o0;
            if (S >= 0) {
                bz bzVar = this.d;
                bzVar.getText().replace(bzVar.getSelectionStart(), bzVar.getSelectionEnd(), (CharSequence) arrayList.remove(0));
                int i = S + 1;
                while (!arrayList.isEmpty() && i < lm8Var.n) {
                    for (int length = lm8Var.w.length - 1; length > i; length--) {
                        CharSequence[] charSequenceArr = lm8Var.w;
                        charSequenceArr[length] = charSequenceArr[length - 1];
                    }
                    lm8Var.w[i] = (CharSequence) arrayList.remove(0);
                    lm8Var.E++;
                    i++;
                }
                lm8Var.u0();
                lm8Var.h0 = (lm8Var.o0 + i) - 1;
                lm8Var.b.f();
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
