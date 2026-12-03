package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
public final class m82 extends en8 {
    public final p30 G;

    public m82(p30 p30Var, Context context, int i, i82 i82Var, rtb rtbVar) {
        super(context, i, i82Var, rtbVar);
        this.G = p30Var;
        ((o82) p30Var.e).L.getChildCount();
    }

    @Override
    public final boolean f() {
        od9 U;
        o82 o82Var = (o82) this.G.e;
        mub mubVar = o82Var.L;
        View G = mubVar.G(this);
        if (G == null) {
            U = null;
        } else {
            U = mubVar.U(G);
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
    public final boolean g(en8 en8Var) {
        od9 U;
        int b;
        o82 o82Var = (o82) this.G.e;
        mub mubVar = o82Var.L;
        View G = mubVar.G(en8Var);
        if (G == null) {
            U = null;
        } else {
            U = mubVar.U(G);
        }
        if (U != null && (b = U.b()) != -1) {
            return o82Var.a0[b - o82Var.F0];
        }
        return false;
    }

    @Override
    public final void h(oz ozVar, ActionMode actionMode) {
        o82 o82Var = (o82) this.G.e;
        if (o82Var.J && ozVar.isFocused() && ozVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                bw1.E6(menu, ((bw1) o82Var.d.k1).h, false, true, true, true);
            }
        }
    }

    @Override
    public final void i(en8 en8Var, boolean z) {
        od9 U;
        int b;
        o82 o82Var = (o82) this.G.e;
        if (z && o82Var.o0 && !o82Var.n0) {
            Arrays.fill(o82Var.a0, false);
            for (int i = o82Var.F0; i < o82Var.F0 + o82Var.b0; i++) {
                od9 L = o82Var.L.L(i);
                if (L != null) {
                    View view = L.a;
                    if (view instanceof en8) {
                        ((en8) view).r.a(false, true);
                    }
                }
            }
        }
        super.i(en8Var, z);
        mub mubVar = o82Var.L;
        View G = mubVar.G(en8Var);
        if (G == null) {
            U = null;
        } else {
            U = mubVar.U(G);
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
    public final void k(en8 en8Var) {
        j63 j63Var = o82.E1;
        ((o82) this.G.e).q0(en8Var);
    }

    @Override
    public final void l(oz ozVar) {
        ((o82) this.G.e).d.A0(ozVar, true);
    }

    @Override
    public final boolean m(ArrayList arrayList) {
        o82 o82Var = (o82) this.G.e;
        if (!arrayList.isEmpty()) {
            o82Var.L.getClass();
            int S = RecyclerView.S(this) - o82Var.F0;
            if (S >= 0) {
                oz ozVar = this.d;
                ozVar.getText().replace(ozVar.getSelectionStart(), ozVar.getSelectionEnd(), (CharSequence) arrayList.remove(0));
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
