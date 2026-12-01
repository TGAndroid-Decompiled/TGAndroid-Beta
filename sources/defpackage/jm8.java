package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
public final class jm8 extends pm8 {
    public final km8 G;

    public jm8(km8 km8Var, Context context, int i, yu7 yu7Var) {
        super(context, i, yu7Var, null);
        this.G = km8Var;
    }

    @Override
    public final boolean f() {
        zc9 U;
        mm8 mm8Var = this.G.d;
        utb utbVar = mm8Var.c;
        View G = utbVar.G(this);
        if (G == null) {
            U = null;
        } else {
            U = utbVar.U(G);
        }
        if (U != null) {
            int b = U.b();
            int i = mm8Var.E;
            if (i == mm8Var.n && b == (mm8Var.o0 + i) - 1) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean g(pm8 pm8Var) {
        zc9 U;
        int b;
        mm8 mm8Var = this.G.d;
        utb utbVar = mm8Var.c;
        View G = utbVar.G(pm8Var);
        if (G == null) {
            U = null;
        } else {
            U = utbVar.U(G);
        }
        if (U != null && (b = U.b()) != -1) {
            return mm8Var.x[b - mm8Var.o0];
        }
        return false;
    }

    @Override
    public final void h(bz bzVar, ActionMode actionMode) {
        if (bzVar.isFocused() && bzVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                ov1.E6(menu, this.G.d.f.h, false, true, true, true);
            }
        }
    }

    @Override
    public final void i(pm8 pm8Var, boolean z) {
        zc9 U;
        int b;
        mm8 mm8Var = this.G.d;
        mm8Var.c.getChildCount();
        if (z && mm8Var.M) {
            Arrays.fill(mm8Var.x, false);
            for (int i = mm8Var.o0; i < mm8Var.o0 + mm8Var.E; i++) {
                zc9 L = mm8Var.c.L(i);
                if (L != null) {
                    View view = L.a;
                    if (view instanceof pm8) {
                        ((pm8) view).r.a(false, true);
                    }
                }
            }
        }
        super.i(pm8Var, z);
        utb utbVar = mm8Var.c;
        View G = utbVar.G(pm8Var);
        if (G == null) {
            U = null;
        } else {
            U = utbVar.U(G);
        }
        if (U != null && (b = U.b()) != -1) {
            mm8Var.x[b - mm8Var.o0] = z;
        }
        mm8Var.k0();
    }

    @Override
    public final void j(boolean z) {
        this.G.d.o0(this, z);
    }

    @Override
    public final void k(pm8 pm8Var) {
        this.G.d.p0(pm8Var);
    }

    @Override
    public final boolean m(ArrayList arrayList) {
        mm8 mm8Var = this.G.d;
        if (!arrayList.isEmpty()) {
            mm8Var.c.getClass();
            int S = RecyclerView.S(this) - mm8Var.o0;
            if (S >= 0) {
                bz bzVar = this.d;
                bzVar.getText().replace(bzVar.getSelectionStart(), bzVar.getSelectionEnd(), (CharSequence) arrayList.remove(0));
                int i = S + 1;
                while (!arrayList.isEmpty() && i < mm8Var.n) {
                    for (int length = mm8Var.w.length - 1; length > i; length--) {
                        CharSequence[] charSequenceArr = mm8Var.w;
                        charSequenceArr[length] = charSequenceArr[length - 1];
                    }
                    mm8Var.w[i] = (CharSequence) arrayList.remove(0);
                    mm8Var.E++;
                    i++;
                }
                mm8Var.v0();
                mm8Var.h0 = (mm8Var.o0 + i) - 1;
                mm8Var.b.f();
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
