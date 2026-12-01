package defpackage;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
public class qf4 extends a86 {
    public final SparseArray I;
    public int J;
    public int K;
    public int L;
    public int M;
    public final ub9 N;
    public boolean O;
    public boolean P;
    public final boolean Q;
    public boolean R;
    public int S;
    public final boolean T;

    public qf4(int i, int i2, ub9 ub9Var) {
        super(1, false);
        this.I = new SparseArray();
        this.J = -1;
        this.P = true;
        this.Q = true;
        this.T = true;
        this.N = ub9Var;
        this.M = i;
    }

    @Override
    public final void O(View view) {
        zc9 U;
        if (this.T) {
            ub9 ub9Var = this.N;
            View G = ub9Var.G(view);
            if (G == null) {
                U = null;
            } else {
                U = ub9Var.U(G);
            }
            if (U.b() == A() - 1) {
                ((ViewGroup.MarginLayoutParams) ((lc9) view.getLayoutParams())).height = Math.max(this.J, 0);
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
    public final void c0(qi2 qi2Var, wc9 wc9Var, int i, int i2) {
        int i3 = this.K;
        this.L = View.MeasureSpec.getSize(i);
        int size = View.MeasureSpec.getSize(i2);
        this.K = size;
        if (i3 != size) {
            o1();
        }
        super.c0(qi2Var, wc9Var, i, i2);
    }

    @Override
    public final boolean e() {
        return this.Q;
    }

    public final void o1() {
        ub9 ub9Var;
        cc9 adapter;
        if (this.K <= 0 || (adapter = (ub9Var = this.N).getAdapter()) == null) {
            return;
        }
        int b = adapter.b() - 1;
        int i = 0;
        int i2 = 0;
        for (int i3 = this.O; i3 < b; i3++) {
            int d = adapter.d(i3);
            SparseArray sparseArray = this.I;
            zc9 zc9Var = (zc9) sparseArray.get(d, null);
            if (zc9Var == null) {
                zc9Var = adapter.a(ub9Var, d);
                View view = zc9Var.a;
                sparseArray.put(d, zc9Var);
                if (view.getLayoutParams() == null) {
                    view.setLayoutParams(n());
                }
            }
            View view2 = zc9Var.a;
            if (this.P) {
                adapter.t(zc9Var, i3);
            }
            lc9 lc9Var = (lc9) view2.getLayoutParams();
            view2.measure(kc9.s(d(), this.L, this.k, D() + C() + ((ViewGroup.MarginLayoutParams) lc9Var).leftMargin + ((ViewGroup.MarginLayoutParams) lc9Var).rightMargin, ((ViewGroup.MarginLayoutParams) lc9Var).width), kc9.s(this.Q, this.K, this.l, B() + E() + ((ViewGroup.MarginLayoutParams) lc9Var).topMargin + ((ViewGroup.MarginLayoutParams) lc9Var).bottomMargin, ((ViewGroup.MarginLayoutParams) lc9Var).height));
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
            this.J = Math.max(i5, ((i6 - this.M) - ub9Var.getPaddingBottom()) + i2);
        } else {
            this.J = Math.max(i5, (i6 - this.M) - ub9Var.getPaddingBottom());
        }
    }

    public qf4(int i, ub9 ub9Var) {
        this.I = new SparseArray();
        this.J = -1;
        this.P = true;
        this.Q = true;
        this.T = true;
        this.N = ub9Var;
        this.M = i;
    }
}
