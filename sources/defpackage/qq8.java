package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
public final class qq8 extends wq8 {
    public final rq8 G;

    public qq8(rq8 rq8Var, Context context, int i, gc7 gc7Var) {
        super(context, i, gc7Var, null);
        this.G = rq8Var;
    }

    @Override
    public final boolean f() {
        hh9 V;
        tq8 tq8Var = this.G.d;
        wyb wybVar = tq8Var.c;
        View H = wybVar.H(this);
        if (H == null) {
            V = null;
        } else {
            V = wybVar.V(H);
        }
        if (V != null) {
            int b = V.b();
            int i = tq8Var.E;
            if (i == tq8Var.n && b == (tq8Var.o0 + i) - 1) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean g(wq8 wq8Var) {
        hh9 V;
        int b;
        tq8 tq8Var = this.G.d;
        wyb wybVar = tq8Var.c;
        View H = wybVar.H(wq8Var);
        if (H == null) {
            V = null;
        } else {
            V = wybVar.V(H);
        }
        if (V != null && (b = V.b()) != -1) {
            return tq8Var.x[b - tq8Var.o0];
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
    public final void i(wq8 wq8Var, boolean z) {
        hh9 V;
        int b;
        tq8 tq8Var = this.G.d;
        tq8Var.c.getChildCount();
        if (z && tq8Var.M) {
            Arrays.fill(tq8Var.x, false);
            for (int i = tq8Var.o0; i < tq8Var.o0 + tq8Var.E; i++) {
                hh9 M = tq8Var.c.M(i);
                if (M != null) {
                    View view = M.a;
                    if (view instanceof wq8) {
                        ((wq8) view).r.a(false, true);
                    }
                }
            }
        }
        super.i(wq8Var, z);
        wyb wybVar = tq8Var.c;
        View H = wybVar.H(wq8Var);
        if (H == null) {
            V = null;
        } else {
            V = wybVar.V(H);
        }
        if (V != null && (b = V.b()) != -1) {
            tq8Var.x[b - tq8Var.o0] = z;
        }
        tq8Var.l0();
    }

    @Override
    public final void j(boolean z) {
        this.G.d.p0(this, z);
    }

    @Override
    public final void k(wq8 wq8Var) {
        this.G.d.q0(wq8Var);
    }

    @Override
    public final boolean m(ArrayList arrayList) {
        tq8 tq8Var = this.G.d;
        if (!arrayList.isEmpty()) {
            tq8Var.c.getClass();
            int T = RecyclerView.T(this) - tq8Var.o0;
            if (T >= 0) {
                a00 a00Var = this.d;
                a00Var.getText().replace(a00Var.getSelectionStart(), a00Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
                int i = T + 1;
                while (!arrayList.isEmpty() && i < tq8Var.n) {
                    for (int length = tq8Var.w.length - 1; length > i; length--) {
                        CharSequence[] charSequenceArr = tq8Var.w;
                        charSequenceArr[length] = charSequenceArr[length - 1];
                    }
                    tq8Var.w[i] = (CharSequence) arrayList.remove(0);
                    tq8Var.E++;
                    i++;
                }
                tq8Var.w0();
                tq8Var.h0 = (tq8Var.o0 + i) - 1;
                tq8Var.b.f();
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
