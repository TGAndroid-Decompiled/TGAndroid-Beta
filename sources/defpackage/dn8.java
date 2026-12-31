package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
public final class dn8 extends in8 {
    public final st J;

    public dn8(st stVar, Context context, int i, ln6 ln6Var) {
        super(context, i, ln6Var, null);
        this.J = stVar;
    }

    @Override
    public final boolean f() {
        rc9 W;
        fn8 fn8Var = (fn8) this.J.e;
        pve pveVar = fn8Var.c;
        View I = pveVar.I(this);
        if (I == null) {
            W = null;
        } else {
            W = pveVar.W(I);
        }
        if (W != null) {
            int b = W.b();
            int i = fn8Var.H;
            if (i == fn8Var.n && b == (fn8Var.r0 + i) - 1) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean g(in8 in8Var) {
        rc9 W;
        int b;
        fn8 fn8Var = (fn8) this.J.e;
        pve pveVar = fn8Var.c;
        View I = pveVar.I(in8Var);
        if (I == null) {
            W = null;
        } else {
            W = pveVar.W(I);
        }
        if (W != null && (b = W.b()) != -1) {
            return fn8Var.x[b - fn8Var.r0];
        }
        return false;
    }

    @Override
    public final void h(l00 l00Var, ActionMode actionMode) {
        if (l00Var.isFocused() && l00Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                wu1.M6(menu, ((fn8) this.J.e).f.h, false, true, true, true);
            }
        }
    }

    @Override
    public final void i(in8 in8Var, boolean z) {
        rc9 W;
        int b;
        fn8 fn8Var = (fn8) this.J.e;
        fn8Var.c.getChildCount();
        if (z && fn8Var.P) {
            Arrays.fill(fn8Var.x, false);
            for (int i = fn8Var.r0; i < fn8Var.r0 + fn8Var.H; i++) {
                rc9 N = fn8Var.c.N(i);
                if (N != null) {
                    View view = N.a;
                    if (view instanceof in8) {
                        ((in8) view).r.a(false, true);
                    }
                }
            }
        }
        super.i(in8Var, z);
        pve pveVar = fn8Var.c;
        View I = pveVar.I(in8Var);
        if (I == null) {
            W = null;
        } else {
            W = pveVar.W(I);
        }
        if (W != null && (b = W.b()) != -1) {
            fn8Var.x[b - fn8Var.r0] = z;
        }
        fn8Var.r0();
    }

    @Override
    public final void j(boolean z) {
        ((fn8) this.J.e).v0(this, z);
    }

    @Override
    public final void k(in8 in8Var) {
        ((fn8) this.J.e).w0(in8Var);
    }

    @Override
    public final boolean m(ArrayList arrayList) {
        fn8 fn8Var = (fn8) this.J.e;
        if (!arrayList.isEmpty()) {
            fn8Var.c.getClass();
            int U = RecyclerView.U(this) - fn8Var.r0;
            if (U >= 0) {
                l00 l00Var = this.d;
                l00Var.getText().replace(l00Var.getSelectionStart(), l00Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
                int i = U + 1;
                while (!arrayList.isEmpty() && i < fn8Var.n) {
                    for (int length = fn8Var.w.length - 1; length > i; length--) {
                        CharSequence[] charSequenceArr = fn8Var.w;
                        charSequenceArr[length] = charSequenceArr[length - 1];
                    }
                    fn8Var.w[i] = (CharSequence) arrayList.remove(0);
                    fn8Var.H++;
                    i++;
                }
                fn8Var.C0();
                fn8Var.k0 = (fn8Var.r0 + i) - 1;
                fn8Var.b.f();
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean p() {
        return ((fn8) this.J.e).P;
    }
}
