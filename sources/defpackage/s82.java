package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
public final class s82 extends tq8 {
    public final t82 G;

    public s82(t82 t82Var, Context context, int i, o82 o82Var, yxb yxbVar) {
        super(context, i, o82Var, yxbVar);
        this.G = t82Var;
        ((v82) t82Var.e).L.getChildCount();
    }

    @Override
    public final boolean f() {
        eh9 V;
        v82 v82Var = (v82) this.G.e;
        syb sybVar = v82Var.L;
        View H = sybVar.H(this);
        if (H == null) {
            V = null;
        } else {
            V = sybVar.V(H);
        }
        if (V != null) {
            int b = V.b();
            int i = v82Var.b0;
            if (i == v82Var.V && b == (v82Var.F0 + i) - 1) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean g(tq8 tq8Var) {
        eh9 V;
        int b;
        v82 v82Var = (v82) this.G.e;
        syb sybVar = v82Var.L;
        View H = sybVar.H(tq8Var);
        if (H == null) {
            V = null;
        } else {
            V = sybVar.V(H);
        }
        if (V != null && (b = V.b()) != -1) {
            return v82Var.a0[b - v82Var.F0];
        }
        return false;
    }

    @Override
    public final void h(a00 a00Var, ActionMode actionMode) {
        v82 v82Var = (v82) this.G.e;
        if (v82Var.J && a00Var.isFocused() && a00Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                gw1.D6(menu, ((gw1) v82Var.d.k1).h, false, true, true, true);
            }
        }
    }

    @Override
    public final void i(tq8 tq8Var, boolean z) {
        eh9 V;
        int b;
        v82 v82Var = (v82) this.G.e;
        if (z && v82Var.o0 && !v82Var.n0) {
            Arrays.fill(v82Var.a0, false);
            for (int i = v82Var.F0; i < v82Var.F0 + v82Var.b0; i++) {
                eh9 M = v82Var.L.M(i);
                if (M != null) {
                    View view = M.a;
                    if (view instanceof tq8) {
                        ((tq8) view).r.a(false, true);
                    }
                }
            }
        }
        super.i(tq8Var, z);
        syb sybVar = v82Var.L;
        View H = sybVar.H(tq8Var);
        if (H == null) {
            V = null;
        } else {
            V = sybVar.V(H);
        }
        if (V != null && (b = V.b()) != -1) {
            v82Var.a0[b - v82Var.F0] = z;
        }
        v82Var.i0();
    }

    @Override
    public final void j(boolean z) {
        f73 f73Var = v82.E1;
        ((v82) this.G.e).q0(this, z);
    }

    @Override
    public final void k(tq8 tq8Var) {
        f73 f73Var = v82.E1;
        ((v82) this.G.e).r0(tq8Var);
    }

    @Override
    public final void l(a00 a00Var) {
        ((v82) this.G.e).d.A0(a00Var, true);
    }

    @Override
    public final boolean m(ArrayList arrayList) {
        v82 v82Var = (v82) this.G.e;
        if (!arrayList.isEmpty()) {
            v82Var.L.getClass();
            int T = RecyclerView.T(this) - v82Var.F0;
            if (T >= 0) {
                a00 a00Var = this.d;
                a00Var.getText().replace(a00Var.getSelectionStart(), a00Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
                int i = T + 1;
                while (!arrayList.isEmpty() && i < v82Var.V) {
                    for (int length = v82Var.W.length - 1; length > i; length--) {
                        CharSequence[] charSequenceArr = v82Var.W;
                        charSequenceArr[length] = charSequenceArr[length - 1];
                    }
                    v82Var.W[i] = (CharSequence) arrayList.remove(0);
                    v82Var.b0++;
                    i++;
                }
                v82Var.C0();
                v82Var.w0 = (v82Var.F0 + i) - 1;
                v82Var.L.setItemAnimator(v82Var.M);
                v82Var.K.f();
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean p() {
        return ((v82) this.G.e).o0;
    }
}
