package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
public final class ux8 extends ay8 {
    public final vx8 J;

    public ux8(vx8 vx8Var, Context context, int i, tw6 tw6Var) {
        super(context, i, tw6Var, null);
        this.J = vx8Var;
    }

    @Override
    public final boolean f() {
        vo9 W;
        xx8 xx8Var = this.J.d;
        t7c t7cVar = xx8Var.c;
        View I = t7cVar.I(this);
        if (I == null) {
            W = null;
        } else {
            W = t7cVar.W(I);
        }
        if (W != null) {
            int b = W.b();
            int i = xx8Var.H;
            if (i == xx8Var.n && b == (xx8Var.r0 + i) - 1) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean g(ay8 ay8Var) {
        vo9 W;
        int b;
        xx8 xx8Var = this.J.d;
        t7c t7cVar = xx8Var.c;
        View I = t7cVar.I(ay8Var);
        if (I == null) {
            W = null;
        } else {
            W = t7cVar.W(I);
        }
        if (W != null && (b = W.b()) != -1) {
            return xx8Var.x[b - xx8Var.r0];
        }
        return false;
    }

    @Override
    public final void h(g10 g10Var, ActionMode actionMode) {
        if (g10Var.isFocused() && g10Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                wx1.L6(menu, this.J.d.f.h, false, true, true, true);
            }
        }
    }

    @Override
    public final void i(ay8 ay8Var, boolean z) {
        vo9 W;
        int b;
        xx8 xx8Var = this.J.d;
        xx8Var.c.getChildCount();
        if (z && xx8Var.P) {
            Arrays.fill(xx8Var.x, false);
            for (int i = xx8Var.r0; i < xx8Var.r0 + xx8Var.H; i++) {
                vo9 N = xx8Var.c.N(i);
                if (N != null) {
                    View view = N.a;
                    if (view instanceof ay8) {
                        ((ay8) view).r.a(false, true);
                    }
                }
            }
        }
        super.i(ay8Var, z);
        t7c t7cVar = xx8Var.c;
        View I = t7cVar.I(ay8Var);
        if (I == null) {
            W = null;
        } else {
            W = t7cVar.W(I);
        }
        if (W != null && (b = W.b()) != -1) {
            xx8Var.x[b - xx8Var.r0] = z;
        }
        xx8Var.r0();
    }

    @Override
    public final void j(boolean z) {
        this.J.d.w0(this, z);
    }

    @Override
    public final void k(ay8 ay8Var) {
        this.J.d.x0(ay8Var);
    }

    @Override
    public final boolean m(ArrayList arrayList) {
        xx8 xx8Var = this.J.d;
        if (!arrayList.isEmpty()) {
            xx8Var.c.getClass();
            int U = RecyclerView.U(this) - xx8Var.r0;
            if (U >= 0) {
                g10 g10Var = this.d;
                g10Var.getText().replace(g10Var.getSelectionStart(), g10Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
                int i = U + 1;
                while (!arrayList.isEmpty() && i < xx8Var.n) {
                    for (int length = xx8Var.w.length - 1; length > i; length--) {
                        CharSequence[] charSequenceArr = xx8Var.w;
                        charSequenceArr[length] = charSequenceArr[length - 1];
                    }
                    xx8Var.w[i] = (CharSequence) arrayList.remove(0);
                    xx8Var.H++;
                    i++;
                }
                xx8Var.D0();
                xx8Var.k0 = (xx8Var.r0 + i) - 1;
                xx8Var.b.f();
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean p() {
        return this.J.d.P;
    }
}
