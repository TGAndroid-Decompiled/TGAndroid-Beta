package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
public final class n82 extends ms8 {
    public final o82 G;

    public n82(o82 o82Var, Context context, int i, j82 j82Var, k0c k0cVar) {
        super(context, i, j82Var, k0cVar);
        this.G = o82Var;
        ((q82) o82Var.e).L.getChildCount();
    }

    @Override
    public final boolean f() {
        cj9 W;
        q82 q82Var = (q82) this.G.e;
        f1c f1cVar = q82Var.L;
        View I = f1cVar.I(this);
        if (I == null) {
            W = null;
        } else {
            W = f1cVar.W(I);
        }
        if (W != null) {
            int b = W.b();
            int i = q82Var.b0;
            if (i == q82Var.V && b == (q82Var.F0 + i) - 1) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean g(ms8 ms8Var) {
        cj9 W;
        int b;
        q82 q82Var = (q82) this.G.e;
        f1c f1cVar = q82Var.L;
        View I = f1cVar.I(ms8Var);
        if (I == null) {
            W = null;
        } else {
            W = f1cVar.W(I);
        }
        if (W != null && (b = W.b()) != -1) {
            return q82Var.a0[b - q82Var.F0];
        }
        return false;
    }

    @Override
    public final void h(b00 b00Var, ActionMode actionMode) {
        q82 q82Var = (q82) this.G.e;
        if (q82Var.J && b00Var.isFocused() && b00Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                zv1.D6(menu, ((zv1) q82Var.d.k1).h, false, true, true, true);
            }
        }
    }

    @Override
    public final void i(ms8 ms8Var, boolean z) {
        cj9 W;
        int b;
        q82 q82Var = (q82) this.G.e;
        if (z && q82Var.o0 && !q82Var.n0) {
            Arrays.fill(q82Var.a0, false);
            for (int i = q82Var.F0; i < q82Var.F0 + q82Var.b0; i++) {
                cj9 N = q82Var.L.N(i);
                if (N != null) {
                    View view = N.a;
                    if (view instanceof ms8) {
                        ((ms8) view).r.a(false, true);
                    }
                }
            }
        }
        super.i(ms8Var, z);
        f1c f1cVar = q82Var.L;
        View I = f1cVar.I(ms8Var);
        if (I == null) {
            W = null;
        } else {
            W = f1cVar.W(I);
        }
        if (W != null && (b = W.b()) != -1) {
            q82Var.a0[b - q82Var.F0] = z;
        }
        q82Var.h0();
    }

    @Override
    public final void j(boolean z) {
        a73 a73Var = q82.E1;
        ((q82) this.G.e).q0(this, z);
    }

    @Override
    public final void k(ms8 ms8Var) {
        a73 a73Var = q82.E1;
        ((q82) this.G.e).r0(ms8Var);
    }

    @Override
    public final void l(b00 b00Var) {
        ((q82) this.G.e).d.A0(b00Var, true);
    }

    @Override
    public final boolean m(ArrayList arrayList) {
        q82 q82Var = (q82) this.G.e;
        if (!arrayList.isEmpty()) {
            q82Var.L.getClass();
            int U = RecyclerView.U(this) - q82Var.F0;
            if (U >= 0) {
                b00 b00Var = this.d;
                b00Var.getText().replace(b00Var.getSelectionStart(), b00Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
                int i = U + 1;
                while (!arrayList.isEmpty() && i < q82Var.V) {
                    for (int length = q82Var.W.length - 1; length > i; length--) {
                        CharSequence[] charSequenceArr = q82Var.W;
                        charSequenceArr[length] = charSequenceArr[length - 1];
                    }
                    q82Var.W[i] = (CharSequence) arrayList.remove(0);
                    q82Var.b0++;
                    i++;
                }
                q82Var.C0();
                q82Var.w0 = (q82Var.F0 + i) - 1;
                q82Var.L.setItemAnimator(q82Var.M);
                q82Var.K.f();
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean p() {
        return ((q82) this.G.e).o0;
    }
}
