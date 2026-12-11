package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
public final class kp8 extends qp8 {
    public final lp8 G;

    public kp8(lp8 lp8Var, Context context, int i, fb7 fb7Var) {
        super(context, i, fb7Var, null);
        this.G = lp8Var;
    }

    @Override
    public final boolean f() {
        zf9 U;
        np8 np8Var = this.G.d;
        zwb zwbVar = np8Var.c;
        View G = zwbVar.G(this);
        if (G == null) {
            U = null;
        } else {
            U = zwbVar.U(G);
        }
        if (U != null) {
            int b = U.b();
            int i = np8Var.E;
            if (i == np8Var.n && b == (np8Var.o0 + i) - 1) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean g(qp8 qp8Var) {
        zf9 U;
        int b;
        np8 np8Var = this.G.d;
        zwb zwbVar = np8Var.c;
        View G = zwbVar.G(qp8Var);
        if (G == null) {
            U = null;
        } else {
            U = zwbVar.U(G);
        }
        if (U != null && (b = U.b()) != -1) {
            return np8Var.x[b - np8Var.o0];
        }
        return false;
    }

    @Override
    public final void h(zz zzVar, ActionMode actionMode) {
        if (zzVar.isFocused() && zzVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                hw1.F6(menu, this.G.d.f.h, false, true, true, true);
            }
        }
    }

    @Override
    public final void i(qp8 qp8Var, boolean z) {
        zf9 U;
        int b;
        np8 np8Var = this.G.d;
        np8Var.c.getChildCount();
        if (z && np8Var.M) {
            Arrays.fill(np8Var.x, false);
            for (int i = np8Var.o0; i < np8Var.o0 + np8Var.E; i++) {
                zf9 L = np8Var.c.L(i);
                if (L != null) {
                    View view = L.a;
                    if (view instanceof qp8) {
                        ((qp8) view).r.a(false, true);
                    }
                }
            }
        }
        super.i(qp8Var, z);
        zwb zwbVar = np8Var.c;
        View G = zwbVar.G(qp8Var);
        if (G == null) {
            U = null;
        } else {
            U = zwbVar.U(G);
        }
        if (U != null && (b = U.b()) != -1) {
            np8Var.x[b - np8Var.o0] = z;
        }
        np8Var.l0();
    }

    @Override
    public final void j(boolean z) {
        this.G.d.p0(this, z);
    }

    @Override
    public final void k(qp8 qp8Var) {
        this.G.d.q0(qp8Var);
    }

    @Override
    public final boolean m(ArrayList arrayList) {
        np8 np8Var = this.G.d;
        if (!arrayList.isEmpty()) {
            np8Var.c.getClass();
            int S = RecyclerView.S(this) - np8Var.o0;
            if (S >= 0) {
                zz zzVar = this.d;
                zzVar.getText().replace(zzVar.getSelectionStart(), zzVar.getSelectionEnd(), (CharSequence) arrayList.remove(0));
                int i = S + 1;
                while (!arrayList.isEmpty() && i < np8Var.n) {
                    for (int length = np8Var.w.length - 1; length > i; length--) {
                        CharSequence[] charSequenceArr = np8Var.w;
                        charSequenceArr[length] = charSequenceArr[length - 1];
                    }
                    np8Var.w[i] = (CharSequence) arrayList.remove(0);
                    np8Var.E++;
                    i++;
                }
                np8Var.w0();
                np8Var.h0 = (np8Var.o0 + i) - 1;
                np8Var.b.f();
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
