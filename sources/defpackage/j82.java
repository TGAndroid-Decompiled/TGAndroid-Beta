package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import java.util.ArrayList;
public final class j82 extends en8 {
    public final int G;
    public final p30 H;

    public j82(p30 p30Var, Context context, int i, rtb rtbVar, int i2) {
        super(context, i, null, rtbVar);
        this.H = p30Var;
        this.G = i2;
    }

    @Override
    public final void h(oz ozVar, ActionMode actionMode) {
        o82 o82Var = (o82) this.H.e;
        if (!o82Var.J && this.G == 11 && ozVar.isFocused() && ozVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                bw1.E6(menu, ((bw1) o82Var.d.k1).h, false, true, true, true);
            }
        }
    }

    @Override
    public final void j(boolean z) {
        j63 j63Var = o82.E1;
        ((o82) this.H.e).p0(this, z);
    }

    @Override
    public final void k(en8 en8Var) {
        j63 j63Var = o82.E1;
        ((o82) this.H.e).q0(en8Var);
    }

    @Override
    public final void l(oz ozVar) {
        ((o82) this.H.e).d.A0(ozVar, true);
    }

    @Override
    public final boolean m(ArrayList arrayList) {
        o82 o82Var = (o82) this.H.e;
        if (arrayList.isEmpty()) {
            return false;
        }
        oz ozVar = this.d;
        ozVar.getText().replace(ozVar.getSelectionStart(), ozVar.getSelectionEnd(), (CharSequence) arrayList.remove(0));
        int i = 0;
        while (!arrayList.isEmpty() && i < o82Var.V) {
            for (int length = o82Var.W.length - 1; length > i; length--) {
                CharSequence[] charSequenceArr = o82Var.W;
                charSequenceArr[length] = charSequenceArr[length - 1];
            }
            o82Var.W[i] = (CharSequence) arrayList.remove(0);
            o82Var.b0++;
            i++;
        }
        j63 j63Var = o82.E1;
        o82Var.B0();
        o82Var.w0 = (o82Var.F0 + i) - 1;
        o82Var.L.setItemAnimator(o82Var.M);
        o82Var.K.f();
        return true;
    }
}
