package defpackage;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
public class pe4 extends a66 {
    public final SparseArray I;
    public int J;
    public int K;
    public int L;
    public int M;
    public final l99 N;
    public boolean O;
    public boolean P;
    public final boolean Q;
    public boolean R;
    public int S;
    public final boolean T;

    public pe4(int i, int i2, l99 l99Var) {
        super(1, false);
        this.I = new SparseArray();
        this.J = -1;
        this.P = true;
        this.Q = true;
        this.T = true;
        this.N = l99Var;
        this.M = i;
    }

    @Override
    public final void O(View view) {
        na9 U;
        if (this.T) {
            l99 l99Var = this.N;
            View G = l99Var.G(view);
            if (G == null) {
                U = null;
            } else {
                U = l99Var.U(G);
            }
            if (U.b() == A() - 1) {
                ((ViewGroup.MarginLayoutParams) ((z99) view.getLayoutParams())).height = Math.max(this.J, 0);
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
    public final void c0(wh2 wh2Var, ka9 ka9Var, int i, int i2) {
        int i3 = this.K;
        this.L = View.MeasureSpec.getSize(i);
        int size = View.MeasureSpec.getSize(i2);
        this.K = size;
        if (i3 != size) {
            o1();
        }
        super.c0(wh2Var, ka9Var, i, i2);
    }

    @Override
    public final boolean e() {
        return this.Q;
    }

    public final void o1() {
        l99 l99Var;
        r99 adapter;
        if (this.K <= 0 || (adapter = (l99Var = this.N).getAdapter()) == null) {
            return;
        }
        int b = adapter.b() - 1;
        int i = 0;
        int i2 = 0;
        for (int i3 = this.O; i3 < b; i3++) {
            int d = adapter.d(i3);
            SparseArray sparseArray = this.I;
            na9 na9Var = (na9) sparseArray.get(d, null);
            if (na9Var == null) {
                na9Var = adapter.a(l99Var, d);
                View view = na9Var.a;
                sparseArray.put(d, na9Var);
                if (view.getLayoutParams() == null) {
                    view.setLayoutParams(n());
                }
            }
            View view2 = na9Var.a;
            if (this.P) {
                adapter.t(na9Var, i3);
            }
            z99 z99Var = (z99) view2.getLayoutParams();
            view2.measure(y99.s(d(), this.L, this.k, D() + C() + ((ViewGroup.MarginLayoutParams) z99Var).leftMargin + ((ViewGroup.MarginLayoutParams) z99Var).rightMargin, ((ViewGroup.MarginLayoutParams) z99Var).width), y99.s(this.Q, this.K, this.l, B() + E() + ((ViewGroup.MarginLayoutParams) z99Var).topMargin + ((ViewGroup.MarginLayoutParams) z99Var).bottomMargin, ((ViewGroup.MarginLayoutParams) z99Var).height));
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
            this.J = Math.max(i5, ((i6 - this.M) - l99Var.getPaddingBottom()) + i2);
        } else {
            this.J = Math.max(i5, (i6 - this.M) - l99Var.getPaddingBottom());
        }
    }

    public pe4(int i, l99 l99Var) {
        this.I = new SparseArray();
        this.J = -1;
        this.P = true;
        this.Q = true;
        this.T = true;
        this.N = l99Var;
        this.M = i;
    }
}
