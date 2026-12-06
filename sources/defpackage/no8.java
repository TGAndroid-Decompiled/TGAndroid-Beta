package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
public final class no8 extends to8 {
    public final oo8 G;

    public no8(oo8 oo8Var, Context context, int i, os7 os7Var) {
        super(context, i, os7Var, null);
        this.G = oo8Var;
    }

    @Override
    public final boolean f() {
        ef9 U;
        qo8 qo8Var = this.G.d;
        iwb iwbVar = qo8Var.c;
        View G = iwbVar.G(this);
        if (G == null) {
            U = null;
        } else {
            U = iwbVar.U(G);
        }
        if (U != null) {
            int b = U.b();
            int i = qo8Var.E;
            if (i == qo8Var.n && b == (qo8Var.o0 + i) - 1) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean g(to8 to8Var) {
        ef9 U;
        int b;
        qo8 qo8Var = this.G.d;
        iwb iwbVar = qo8Var.c;
        View G = iwbVar.G(to8Var);
        if (G == null) {
            U = null;
        } else {
            U = iwbVar.U(G);
        }
        if (U != null && (b = U.b()) != -1) {
            return qo8Var.x[b - qo8Var.o0];
        }
        return false;
    }

    @Override
    public final void h(uz uzVar, ActionMode actionMode) {
        if (uzVar.isFocused() && uzVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                gw1.E6(menu, this.G.d.f.h, false, true, true, true);
            }
        }
    }

    @Override
    public final void i(to8 to8Var, boolean z) {
        ef9 U;
        int b;
        qo8 qo8Var = this.G.d;
        qo8Var.c.getChildCount();
        if (z && qo8Var.M) {
            Arrays.fill(qo8Var.x, false);
            for (int i = qo8Var.o0; i < qo8Var.o0 + qo8Var.E; i++) {
                ef9 L = qo8Var.c.L(i);
                if (L != null) {
                    View view = L.a;
                    if (view instanceof to8) {
                        ((to8) view).r.a(false, true);
                    }
                }
            }
        }
        super.i(to8Var, z);
        iwb iwbVar = qo8Var.c;
        View G = iwbVar.G(to8Var);
        if (G == null) {
            U = null;
        } else {
            U = iwbVar.U(G);
        }
        if (U != null && (b = U.b()) != -1) {
            qo8Var.x[b - qo8Var.o0] = z;
        }
        qo8Var.k0();
    }

    @Override
    public final void j(boolean z) {
        this.G.d.o0(this, z);
    }

    @Override
    public final void k(to8 to8Var) {
        this.G.d.p0(to8Var);
    }

    @Override
    public final boolean m(ArrayList arrayList) {
        qo8 qo8Var = this.G.d;
        if (!arrayList.isEmpty()) {
            qo8Var.c.getClass();
            int S = RecyclerView.S(this) - qo8Var.o0;
            if (S >= 0) {
                uz uzVar = this.d;
                uzVar.getText().replace(uzVar.getSelectionStart(), uzVar.getSelectionEnd(), (CharSequence) arrayList.remove(0));
                int i = S + 1;
                while (!arrayList.isEmpty() && i < qo8Var.n) {
                    for (int length = qo8Var.w.length - 1; length > i; length--) {
                        CharSequence[] charSequenceArr = qo8Var.w;
                        charSequenceArr[length] = charSequenceArr[length - 1];
                    }
                    qo8Var.w[i] = (CharSequence) arrayList.remove(0);
                    qo8Var.E++;
                    i++;
                }
                qo8Var.v0();
                qo8Var.h0 = (qo8Var.o0 + i) - 1;
                qo8Var.b.f();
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
