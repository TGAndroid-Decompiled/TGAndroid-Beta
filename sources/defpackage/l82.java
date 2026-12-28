package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
public final class l82 extends lq8 {
    public final m82 J;

    public l82(m82 m82Var, Context context, int i, h82 h82Var, wie wieVar) {
        super(context, i, h82Var, wieVar);
        this.J = m82Var;
        ((o82) m82Var.e).O.getChildCount();
    }

    @Override
    public final boolean f() {
        kg9 W;
        o82 o82Var = (o82) this.J.e;
        qje qjeVar = o82Var.O;
        View I = qjeVar.I(this);
        if (I == null) {
            W = null;
        } else {
            W = qjeVar.W(I);
        }
        if (W != null) {
            int b = W.b();
            int i = o82Var.e0;
            if (i == o82Var.b0 && b == (o82Var.I0 + i) - 1) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean g(lq8 lq8Var) {
        kg9 W;
        int b;
        o82 o82Var = (o82) this.J.e;
        qje qjeVar = o82Var.O;
        View I = qjeVar.I(lq8Var);
        if (I == null) {
            W = null;
        } else {
            W = qjeVar.W(I);
        }
        if (W != null && (b = W.b()) != -1) {
            return o82Var.d0[b - o82Var.I0];
        }
        return false;
    }

    @Override
    public final void h(p00 p00Var, ActionMode actionMode) {
        o82 o82Var = (o82) this.J.e;
        if (o82Var.M && p00Var.isFocused() && p00Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                yv1.M6(menu, ((yv1) o82Var.d.n1).h, false, true, true, true);
            }
        }
    }

    @Override
    public final void i(lq8 lq8Var, boolean z) {
        kg9 W;
        int b;
        o82 o82Var = (o82) this.J.e;
        if (z && o82Var.r0 && !o82Var.q0) {
            Arrays.fill(o82Var.d0, false);
            for (int i = o82Var.I0; i < o82Var.I0 + o82Var.e0; i++) {
                kg9 N = o82Var.O.N(i);
                if (N != null) {
                    View view = N.a;
                    if (view instanceof lq8) {
                        ((lq8) view).r.a(false, true);
                    }
                }
            }
        }
        super.i(lq8Var, z);
        qje qjeVar = o82Var.O;
        View I = qjeVar.I(lq8Var);
        if (I == null) {
            W = null;
        } else {
            W = qjeVar.W(I);
        }
        if (W != null && (b = W.b()) != -1) {
            o82Var.d0[b - o82Var.I0] = z;
        }
        o82Var.i0();
    }

    @Override
    public final void j(boolean z) {
        h63 h63Var = o82.H1;
        ((o82) this.J.e).q0(this, z);
    }

    @Override
    public final void k(lq8 lq8Var) {
        h63 h63Var = o82.H1;
        ((o82) this.J.e).r0(lq8Var);
    }

    @Override
    public final void l(p00 p00Var) {
        ((o82) this.J.e).d.A0(p00Var, true);
    }

    @Override
    public final boolean m(ArrayList arrayList) {
        o82 o82Var = (o82) this.J.e;
        if (!arrayList.isEmpty()) {
            o82Var.O.getClass();
            int U = RecyclerView.U(this) - o82Var.I0;
            if (U >= 0) {
                p00 p00Var = this.d;
                p00Var.getText().replace(p00Var.getSelectionStart(), p00Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
                int i = U + 1;
                while (!arrayList.isEmpty() && i < o82Var.b0) {
                    for (int length = o82Var.c0.length - 1; length > i; length--) {
                        CharSequence[] charSequenceArr = o82Var.c0;
                        charSequenceArr[length] = charSequenceArr[length - 1];
                    }
                    o82Var.c0[i] = (CharSequence) arrayList.remove(0);
                    o82Var.e0++;
                    i++;
                }
                o82Var.C0();
                o82Var.z0 = (o82Var.I0 + i) - 1;
                o82Var.O.setItemAnimator(o82Var.P);
                o82Var.N.f();
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean p() {
        return ((o82) this.J.e).r0;
    }
}
