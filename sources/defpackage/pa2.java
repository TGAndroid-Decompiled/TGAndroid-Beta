package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import java.util.ArrayList;
public final class pa2 extends az8 {
    public final int J;
    public final ta2 K;

    public pa2(ta2 ta2Var, Context context, int i, h8c h8cVar, int i2) {
        super(context, i, null, h8cVar);
        this.K = ta2Var;
        this.J = i2;
    }

    @Override
    public final void h(g10 g10Var, ActionMode actionMode) {
        va2 va2Var = (va2) this.K.e;
        if (!va2Var.M && this.J == 11 && g10Var.isFocused() && g10Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                yx1.L6(menu, ((yx1) va2Var.d.n1).h, false, true, true, true);
            }
        }
    }

    @Override
    public final void j(boolean z) {
        m93 m93Var = va2.H1;
        ((va2) this.K.e).p0(this, z);
    }

    @Override
    public final void k(az8 az8Var) {
        m93 m93Var = va2.H1;
        ((va2) this.K.e).q0(az8Var);
    }

    @Override
    public final void l(g10 g10Var) {
        ((va2) this.K.e).d.A0(g10Var, true);
    }

    @Override
    public final boolean m(ArrayList arrayList) {
        va2 va2Var = (va2) this.K.e;
        if (arrayList.isEmpty()) {
            return false;
        }
        g10 g10Var = this.d;
        g10Var.getText().replace(g10Var.getSelectionStart(), g10Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
        int i = 0;
        while (!arrayList.isEmpty() && i < va2Var.b0) {
            for (int length = va2Var.c0.length - 1; length > i; length--) {
                CharSequence[] charSequenceArr = va2Var.c0;
                charSequenceArr[length] = charSequenceArr[length - 1];
            }
            va2Var.c0[i] = (CharSequence) arrayList.remove(0);
            va2Var.e0++;
            i++;
        }
        m93 m93Var = va2.H1;
        va2Var.C0();
        va2Var.z0 = (va2Var.I0 + i) - 1;
        va2Var.O.setItemAnimator(va2Var.P);
        va2Var.N.f();
        return true;
    }
}
