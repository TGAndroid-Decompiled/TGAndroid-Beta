package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
public final class m82 extends mo8 {
    public final q30 G;

    public m82(q30 q30Var, Context context, int i, i82 i82Var, hvb hvbVar) {
        super(context, i, i82Var, hvbVar);
        this.G = q30Var;
        ((o82) q30Var.e).L.getChildCount();
    }

    @Override
    public final boolean f() {
        ue9 U;
        o82 o82Var = (o82) this.G.e;
        bwb bwbVar = o82Var.L;
        View G = bwbVar.G(this);
        if (G == null) {
            U = null;
        } else {
            U = bwbVar.U(G);
        }
        if (U != null) {
            int b = U.b();
            int i = o82Var.b0;
            if (i == o82Var.V && b == (o82Var.F0 + i) - 1) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean g(mo8 mo8Var) {
        ue9 U;
        int b;
        o82 o82Var = (o82) this.G.e;
        bwb bwbVar = o82Var.L;
        View G = bwbVar.G(mo8Var);
        if (G == null) {
            U = null;
        } else {
            U = bwbVar.U(G);
        }
        if (U != null && (b = U.b()) != -1) {
            return o82Var.a0[b - o82Var.F0];
        }
        return false;
    }

    @Override
    public final void h(pz pzVar, ActionMode actionMode) {
        o82 o82Var = (o82) this.G.e;
        if (o82Var.J && pzVar.isFocused() && pzVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                bw1.E6(menu, ((bw1) o82Var.d.k1).h, false, true, true, true);
            }
        }
    }

    @Override
    public final void i(mo8 mo8Var, boolean z) {
        ue9 U;
        int b;
        o82 o82Var = (o82) this.G.e;
        if (z && o82Var.o0 && !o82Var.n0) {
            Arrays.fill(o82Var.a0, false);
            for (int i = o82Var.F0; i < o82Var.F0 + o82Var.b0; i++) {
                ue9 L = o82Var.L.L(i);
                if (L != null) {
                    View view = L.a;
                    if (view instanceof mo8) {
                        ((mo8) view).r.a(false, true);
                    }
                }
            }
        }
        super.i(mo8Var, z);
        bwb bwbVar = o82Var.L;
        View G = bwbVar.G(mo8Var);
        if (G == null) {
            U = null;
        } else {
            U = bwbVar.U(G);
        }
        if (U != null && (b = U.b()) != -1) {
            o82Var.a0[b - o82Var.F0] = z;
        }
        o82Var.h0();
    }

    @Override
    public final void j(boolean z) {
        j63 j63Var = o82.E1;
        ((o82) this.G.e).p0(this, z);
    }

    @Override
    public final void k(mo8 mo8Var) {
        j63 j63Var = o82.E1;
        ((o82) this.G.e).q0(mo8Var);
    }

    @Override
    public final void l(pz pzVar) {
        ((o82) this.G.e).d.A0(pzVar, true);
    }

    @Override
    public final boolean m(ArrayList arrayList) {
        o82 o82Var = (o82) this.G.e;
        if (!arrayList.isEmpty()) {
            o82Var.L.getClass();
            int S = RecyclerView.S(this) - o82Var.F0;
            if (S >= 0) {
                pz pzVar = this.d;
                pzVar.getText().replace(pzVar.getSelectionStart(), pzVar.getSelectionEnd(), (CharSequence) arrayList.remove(0));
                int i = S + 1;
                while (!arrayList.isEmpty() && i < o82Var.V) {
                    for (int length = o82Var.W.length - 1; length > i; length--) {
                        CharSequence[] charSequenceArr = o82Var.W;
                        charSequenceArr[length] = charSequenceArr[length - 1];
                    }
                    o82Var.W[i] = (CharSequence) arrayList.remove(0);
                    o82Var.b0++;
                    i++;
                }
                o82Var.B0();
                o82Var.w0 = (o82Var.F0 + i) - 1;
                o82Var.L.setItemAnimator(o82Var.M);
                o82Var.K.f();
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean p() {
        return ((o82) this.G.e).o0;
    }
}
