package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
public final class fm8 extends lm8 {
    public final gm8 G;

    public fm8(gm8 gm8Var, Context context, int i, uu7 uu7Var) {
        super(context, i, uu7Var, null);
        this.G = gm8Var;
    }

    @Override
    public final boolean f() {
        vc9 U;
        im8 im8Var = this.G.d;
        ptb ptbVar = im8Var.c;
        View G = ptbVar.G(this);
        if (G == null) {
            U = null;
        } else {
            U = ptbVar.U(G);
        }
        if (U != null) {
            int b = U.b();
            int i = im8Var.E;
            if (i == im8Var.n && b == (im8Var.o0 + i) - 1) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean g(lm8 lm8Var) {
        vc9 U;
        int b;
        im8 im8Var = this.G.d;
        ptb ptbVar = im8Var.c;
        View G = ptbVar.G(lm8Var);
        if (G == null) {
            U = null;
        } else {
            U = ptbVar.U(G);
        }
        if (U != null && (b = U.b()) != -1) {
            return im8Var.x[b - im8Var.o0];
        }
        return false;
    }

    @Override
    public final void h(bz bzVar, ActionMode actionMode) {
        if (bzVar.isFocused() && bzVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                ov1.D6(menu, this.G.d.f.h, false, true, true, true);
            }
        }
    }

    @Override
    public final void i(lm8 lm8Var, boolean z) {
        vc9 U;
        int b;
        im8 im8Var = this.G.d;
        im8Var.c.getChildCount();
        if (z && im8Var.M) {
            Arrays.fill(im8Var.x, false);
            for (int i = im8Var.o0; i < im8Var.o0 + im8Var.E; i++) {
                vc9 L = im8Var.c.L(i);
                if (L != null) {
                    View view = L.a;
                    if (view instanceof lm8) {
                        ((lm8) view).r.a(false, true);
                    }
                }
            }
        }
        super.i(lm8Var, z);
        ptb ptbVar = im8Var.c;
        View G = ptbVar.G(lm8Var);
        if (G == null) {
            U = null;
        } else {
            U = ptbVar.U(G);
        }
        if (U != null && (b = U.b()) != -1) {
            im8Var.x[b - im8Var.o0] = z;
        }
        im8Var.j0();
    }

    @Override
    public final void j(boolean z) {
        this.G.d.n0(this, z);
    }

    @Override
    public final void k(lm8 lm8Var) {
        this.G.d.o0(lm8Var);
    }

    @Override
    public final boolean m(ArrayList arrayList) {
        im8 im8Var = this.G.d;
        if (!arrayList.isEmpty()) {
            im8Var.c.getClass();
            int S = RecyclerView.S(this) - im8Var.o0;
            if (S >= 0) {
                bz bzVar = this.d;
                bzVar.getText().replace(bzVar.getSelectionStart(), bzVar.getSelectionEnd(), (CharSequence) arrayList.remove(0));
                int i = S + 1;
                while (!arrayList.isEmpty() && i < im8Var.n) {
                    for (int length = im8Var.w.length - 1; length > i; length--) {
                        CharSequence[] charSequenceArr = im8Var.w;
                        charSequenceArr[length] = charSequenceArr[length - 1];
                    }
                    im8Var.w[i] = (CharSequence) arrayList.remove(0);
                    im8Var.E++;
                    i++;
                }
                im8Var.u0();
                im8Var.h0 = (im8Var.o0 + i) - 1;
                im8Var.b.f();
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
