package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import java.util.ArrayList;
public final class b72 extends bk8 {
    public final int G;
    public final s20 H;

    public b72(s20 s20Var, Context context, int i, kqb kqbVar, int i2) {
        super(context, i, null, kqbVar);
        this.H = s20Var;
        this.G = i2;
    }

    @Override
    public final void h(py pyVar, ActionMode actionMode) {
        g72 g72Var = (g72) this.H.e;
        if (!g72Var.n && this.G == 11 && pyVar.isFocused() && pyVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                cv1.D6(menu, ((cv1) g72Var.b.Z1).h, false, true, true, true);
            }
        }
    }

    @Override
    public final void j(boolean z) {
        ((g72) this.H.e).a0(this, z);
    }

    @Override
    public final void k(bk8 bk8Var) {
        ((g72) this.H.e).b0(bk8Var);
    }

    @Override
    public final void l(py pyVar) {
        ((g72) this.H.e).b.d1(pyVar, true);
    }

    @Override
    public final boolean m(ArrayList arrayList) {
        g72 g72Var = (g72) this.H.e;
        if (arrayList.isEmpty()) {
            return false;
        }
        py pyVar = this.d;
        pyVar.getText().replace(pyVar.getSelectionStart(), pyVar.getSelectionEnd(), (CharSequence) arrayList.remove(0));
        int i = 0;
        while (!arrayList.isEmpty() && i < g72Var.K) {
            for (int length = g72Var.L.length - 1; length > i; length--) {
                CharSequence[] charSequenceArr = g72Var.L;
                charSequenceArr[length] = charSequenceArr[length - 1];
            }
            g72Var.L[i] = (CharSequence) arrayList.remove(0);
            g72Var.N++;
            i++;
        }
        g72Var.m0();
        g72Var.l0 = (g72Var.u0 + i) - 1;
        g72Var.s.setItemAnimator(g72Var.w);
        g72Var.r.f();
        return true;
    }
}
