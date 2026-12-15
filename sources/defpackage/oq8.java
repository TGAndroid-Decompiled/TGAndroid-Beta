package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
public final class oq8 extends uq8 {
    public final pq8 G;

    public oq8(pq8 pq8Var, Context context, int i, ec7 ec7Var) {
        super(context, i, ec7Var, null);
        this.G = pq8Var;
    }

    @Override
    public final boolean f() {
        fh9 V;
        rq8 rq8Var = this.G.d;
        uyb uybVar = rq8Var.c;
        View H = uybVar.H(this);
        if (H == null) {
            V = null;
        } else {
            V = uybVar.V(H);
        }
        if (V != null) {
            int b = V.b();
            int i = rq8Var.E;
            if (i == rq8Var.n && b == (rq8Var.o0 + i) - 1) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean g(uq8 uq8Var) {
        fh9 V;
        int b;
        rq8 rq8Var = this.G.d;
        uyb uybVar = rq8Var.c;
        View H = uybVar.H(uq8Var);
        if (H == null) {
            V = null;
        } else {
            V = uybVar.V(H);
        }
        if (V != null && (b = V.b()) != -1) {
            return rq8Var.x[b - rq8Var.o0];
        }
        return false;
    }

    @Override
    public final void h(a00 a00Var, ActionMode actionMode) {
        if (a00Var.isFocused() && a00Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                gw1.D6(menu, this.G.d.f.h, false, true, true, true);
            }
        }
    }

    @Override
    public final void i(uq8 uq8Var, boolean z) {
        fh9 V;
        int b;
        rq8 rq8Var = this.G.d;
        rq8Var.c.getChildCount();
        if (z && rq8Var.M) {
            Arrays.fill(rq8Var.x, false);
            for (int i = rq8Var.o0; i < rq8Var.o0 + rq8Var.E; i++) {
                fh9 M = rq8Var.c.M(i);
                if (M != null) {
                    View view = M.a;
                    if (view instanceof uq8) {
                        ((uq8) view).r.a(false, true);
                    }
                }
            }
        }
        super.i(uq8Var, z);
        uyb uybVar = rq8Var.c;
        View H = uybVar.H(uq8Var);
        if (H == null) {
            V = null;
        } else {
            V = uybVar.V(H);
        }
        if (V != null && (b = V.b()) != -1) {
            rq8Var.x[b - rq8Var.o0] = z;
        }
        rq8Var.l0();
    }

    @Override
    public final void j(boolean z) {
        this.G.d.p0(this, z);
    }

    @Override
    public final void k(uq8 uq8Var) {
        this.G.d.q0(uq8Var);
    }

    @Override
    public final boolean m(ArrayList arrayList) {
        rq8 rq8Var = this.G.d;
        if (!arrayList.isEmpty()) {
            rq8Var.c.getClass();
            int T = RecyclerView.T(this) - rq8Var.o0;
            if (T >= 0) {
                a00 a00Var = this.d;
                a00Var.getText().replace(a00Var.getSelectionStart(), a00Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
                int i = T + 1;
                while (!arrayList.isEmpty() && i < rq8Var.n) {
                    for (int length = rq8Var.w.length - 1; length > i; length--) {
                        CharSequence[] charSequenceArr = rq8Var.w;
                        charSequenceArr[length] = charSequenceArr[length - 1];
                    }
                    rq8Var.w[i] = (CharSequence) arrayList.remove(0);
                    rq8Var.E++;
                    i++;
                }
                rq8Var.w0();
                rq8Var.h0 = (rq8Var.o0 + i) - 1;
                rq8Var.b.f();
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
