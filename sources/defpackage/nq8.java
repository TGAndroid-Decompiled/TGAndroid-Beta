package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
public final class nq8 extends tq8 {
    public final oq8 G;

    public nq8(oq8 oq8Var, Context context, int i, dc7 dc7Var) {
        super(context, i, dc7Var, null);
        this.G = oq8Var;
    }

    @Override
    public final boolean f() {
        eh9 V;
        qq8 qq8Var = this.G.d;
        syb sybVar = qq8Var.c;
        View H = sybVar.H(this);
        if (H == null) {
            V = null;
        } else {
            V = sybVar.V(H);
        }
        if (V != null) {
            int b = V.b();
            int i = qq8Var.E;
            if (i == qq8Var.n && b == (qq8Var.o0 + i) - 1) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean g(tq8 tq8Var) {
        eh9 V;
        int b;
        qq8 qq8Var = this.G.d;
        syb sybVar = qq8Var.c;
        View H = sybVar.H(tq8Var);
        if (H == null) {
            V = null;
        } else {
            V = sybVar.V(H);
        }
        if (V != null && (b = V.b()) != -1) {
            return qq8Var.x[b - qq8Var.o0];
        }
        return false;
    }

    @Override
    public final void h(a00 a00Var, ActionMode actionMode) {
        if (a00Var.isFocused() && a00Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                gw1.D6(menu, this.G.d.f.h, false, true, true, true);
            }
        }
    }

    @Override
    public final void i(tq8 tq8Var, boolean z) {
        eh9 V;
        int b;
        qq8 qq8Var = this.G.d;
        qq8Var.c.getChildCount();
        if (z && qq8Var.M) {
            Arrays.fill(qq8Var.x, false);
            for (int i = qq8Var.o0; i < qq8Var.o0 + qq8Var.E; i++) {
                eh9 M = qq8Var.c.M(i);
                if (M != null) {
                    View view = M.a;
                    if (view instanceof tq8) {
                        ((tq8) view).r.a(false, true);
                    }
                }
            }
        }
        super.i(tq8Var, z);
        syb sybVar = qq8Var.c;
        View H = sybVar.H(tq8Var);
        if (H == null) {
            V = null;
        } else {
            V = sybVar.V(H);
        }
        if (V != null && (b = V.b()) != -1) {
            qq8Var.x[b - qq8Var.o0] = z;
        }
        qq8Var.l0();
    }

    @Override
    public final void j(boolean z) {
        this.G.d.p0(this, z);
    }

    @Override
    public final void k(tq8 tq8Var) {
        this.G.d.q0(tq8Var);
    }

    @Override
    public final boolean m(ArrayList arrayList) {
        qq8 qq8Var = this.G.d;
        if (!arrayList.isEmpty()) {
            qq8Var.c.getClass();
            int T = RecyclerView.T(this) - qq8Var.o0;
            if (T >= 0) {
                a00 a00Var = this.d;
                a00Var.getText().replace(a00Var.getSelectionStart(), a00Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
                int i = T + 1;
                while (!arrayList.isEmpty() && i < qq8Var.n) {
                    for (int length = qq8Var.w.length - 1; length > i; length--) {
                        CharSequence[] charSequenceArr = qq8Var.w;
                        charSequenceArr[length] = charSequenceArr[length - 1];
                    }
                    qq8Var.w[i] = (CharSequence) arrayList.remove(0);
                    qq8Var.E++;
                    i++;
                }
                qq8Var.w0();
                qq8Var.h0 = (qq8Var.o0 + i) - 1;
                qq8Var.b.f();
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
