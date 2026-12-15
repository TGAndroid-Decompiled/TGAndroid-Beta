package defpackage;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
public class th4 extends qb6 {
    public final SparseArray I;
    public int J;
    public int K;
    public int L;
    public int M;
    public final gg9 N;
    public boolean O;
    public boolean P;
    public final boolean Q;
    public boolean R;
    public int S;
    public final boolean T;

    public th4(int i, int i2, gg9 gg9Var) {
        super(1, false);
        this.I = new SparseArray();
        this.J = -1;
        this.P = true;
        this.Q = true;
        this.T = true;
        this.N = gg9Var;
        this.M = i;
    }

    @Override
    public final void O(View view) {
        hh9 V;
        if (this.T) {
            gg9 gg9Var = this.N;
            View H = gg9Var.H(view);
            if (H == null) {
                V = null;
            } else {
                V = gg9Var.V(H);
            }
            if (V.b() == A() - 1) {
                ((ViewGroup.MarginLayoutParams) ((tg9) view.getLayoutParams())).height = Math.max(this.J, 0);
            }
        }
        super.O(view);
    }

    @Override
    public final void P() {
        this.I.clear();
        o1();
    }

    @Override
    public final void U(RecyclerView recyclerView, int i, int i2) {
        o1();
    }

    @Override
    public final void V(RecyclerView recyclerView) {
        this.I.clear();
        o1();
    }

    @Override
    public final void W(RecyclerView recyclerView, int i, int i2) {
        o1();
    }

    @Override
    public final void X(RecyclerView recyclerView, int i, int i2) {
        o1();
    }

    @Override
    public final void Y() {
        o1();
    }

    @Override
    public final void Z(RecyclerView recyclerView, int i, int i2, Object obj) {
        o1();
        o1();
    }

    @Override
    public final void c0(yj2 yj2Var, eh9 eh9Var, int i, int i2) {
        int i3 = this.K;
        this.L = View.MeasureSpec.getSize(i);
        int size = View.MeasureSpec.getSize(i2);
        this.K = size;
        if (i3 != size) {
            o1();
        }
        super.c0(yj2Var, eh9Var, i, i2);
    }

    @Override
    public final boolean e() {
        return this.Q;
    }

    public final void o1() {
        gg9 gg9Var;
        lg9 adapter;
        if (this.K <= 0 || (adapter = (gg9Var = this.N).getAdapter()) == null) {
            return;
        }
        int b = adapter.b() - 1;
        int i = 0;
        int i2 = 0;
        for (int i3 = this.O; i3 < b; i3++) {
            int d = adapter.d(i3);
            SparseArray sparseArray = this.I;
            hh9 hh9Var = (hh9) sparseArray.get(d, null);
            if (hh9Var == null) {
                hh9Var = adapter.a(gg9Var, d);
                View view = hh9Var.a;
                sparseArray.put(d, hh9Var);
                if (view.getLayoutParams() == null) {
                    view.setLayoutParams(n());
                }
            }
            View view2 = hh9Var.a;
            if (this.P) {
                adapter.t(hh9Var, i3);
            }
            tg9 tg9Var = (tg9) view2.getLayoutParams();
            view2.measure(sg9.s(d(), this.L, this.k, D() + C() + ((ViewGroup.MarginLayoutParams) tg9Var).leftMargin + ((ViewGroup.MarginLayoutParams) tg9Var).rightMargin, ((ViewGroup.MarginLayoutParams) tg9Var).width), sg9.s(this.Q, this.K, this.l, B() + E() + ((ViewGroup.MarginLayoutParams) tg9Var).topMargin + ((ViewGroup.MarginLayoutParams) tg9Var).bottomMargin, ((ViewGroup.MarginLayoutParams) tg9Var).height));
            i += view2.getMeasuredHeight();
            if (i3 == 0) {
                i2 = view2.getMeasuredHeight();
            }
            boolean z = this.R;
            int i4 = this.K;
            if (z) {
                if (i >= i4 + i2) {
                    break;
                }
            } else if (i >= i4) {
                break;
            }
        }
        boolean z2 = this.R;
        int i5 = this.S;
        int i6 = this.K - i;
        if (z2) {
            this.J = Math.max(i5, ((i6 - this.M) - gg9Var.getPaddingBottom()) + i2);
        } else {
            this.J = Math.max(i5, (i6 - this.M) - gg9Var.getPaddingBottom());
        }
    }

    public th4(int i, gg9 gg9Var) {
        this.I = new SparseArray();
        this.J = -1;
        this.P = true;
        this.Q = true;
        this.T = true;
        this.N = gg9Var;
        this.M = i;
    }
}
