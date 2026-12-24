package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
public final class gs8 extends ms8 {
    public final hs8 G;

    public gs8(hs8 hs8Var, Context context, int i, v17 v17Var) {
        super(context, i, v17Var, null);
        this.G = hs8Var;
    }

    @Override
    public final boolean f() {
        cj9 W;
        js8 js8Var = this.G.d;
        f1c f1cVar = js8Var.c;
        View I = f1cVar.I(this);
        if (I == null) {
            W = null;
        } else {
            W = f1cVar.W(I);
        }
        if (W != null) {
            int b = W.b();
            int i = js8Var.E;
            if (i == js8Var.n && b == (js8Var.o0 + i) - 1) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean g(ms8 ms8Var) {
        cj9 W;
        int b;
        js8 js8Var = this.G.d;
        f1c f1cVar = js8Var.c;
        View I = f1cVar.I(ms8Var);
        if (I == null) {
            W = null;
        } else {
            W = f1cVar.W(I);
        }
        if (W != null && (b = W.b()) != -1) {
            return js8Var.x[b - js8Var.o0];
        }
        return false;
    }

    @Override
    public final void h(b00 b00Var, ActionMode actionMode) {
        if (b00Var.isFocused() && b00Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                zv1.D6(menu, this.G.d.f.h, false, true, true, true);
            }
        }
    }

    @Override
    public final void i(ms8 ms8Var, boolean z) {
        cj9 W;
        int b;
        js8 js8Var = this.G.d;
        js8Var.c.getChildCount();
        if (z && js8Var.M) {
            Arrays.fill(js8Var.x, false);
            for (int i = js8Var.o0; i < js8Var.o0 + js8Var.E; i++) {
                cj9 N = js8Var.c.N(i);
                if (N != null) {
                    View view = N.a;
                    if (view instanceof ms8) {
                        ((ms8) view).r.a(false, true);
                    }
                }
            }
        }
        super.i(ms8Var, z);
        f1c f1cVar = js8Var.c;
        View I = f1cVar.I(ms8Var);
        if (I == null) {
            W = null;
        } else {
            W = f1cVar.W(I);
        }
        if (W != null && (b = W.b()) != -1) {
            js8Var.x[b - js8Var.o0] = z;
        }
        js8Var.k0();
    }

    @Override
    public final void j(boolean z) {
        this.G.d.p0(this, z);
    }

    @Override
    public final void k(ms8 ms8Var) {
        this.G.d.q0(ms8Var);
    }

    @Override
    public final boolean m(ArrayList arrayList) {
        js8 js8Var = this.G.d;
        if (!arrayList.isEmpty()) {
            js8Var.c.getClass();
            int U = RecyclerView.U(this) - js8Var.o0;
            if (U >= 0) {
                b00 b00Var = this.d;
                b00Var.getText().replace(b00Var.getSelectionStart(), b00Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
                int i = U + 1;
                while (!arrayList.isEmpty() && i < js8Var.n) {
                    for (int length = js8Var.w.length - 1; length > i; length--) {
                        CharSequence[] charSequenceArr = js8Var.w;
                        charSequenceArr[length] = charSequenceArr[length - 1];
                    }
                    js8Var.w[i] = (CharSequence) arrayList.remove(0);
                    js8Var.E++;
                    i++;
                }
                js8Var.w0();
                js8Var.h0 = (js8Var.o0 + i) - 1;
                js8Var.b.f();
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
