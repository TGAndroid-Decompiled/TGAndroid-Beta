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
    public final qb9 N;
    public boolean O;
    public boolean P;
    public final boolean Q;
    public boolean R;
    public int S;
    public final boolean T;

    public qf4(int i, int i2, qb9 qb9Var) {
        super(1, false);
        this.I = new SparseArray();
        this.J = -1;
        this.P = true;
        this.Q = true;
        this.T = true;
        this.N = qb9Var;
        this.M = i;
    }

    @Override
    public final void O(View view) {
        vc9 U;
        if (this.T) {
            qb9 qb9Var = this.N;
            View G = qb9Var.G(view);
            if (G == null) {
                U = null;
            } else {
                U = qb9Var.U(G);
            }
            if (U.b() == A() - 1) {
                ((ViewGroup.MarginLayoutParams) ((hc9) view.getLayoutParams())).height = Math.max(this.J, 0);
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
    public final void c0(qi2 qi2Var, sc9 sc9Var, int i, int i2) {
        int i3 = this.K;
        this.L = View.MeasureSpec.getSize(i);
        int size = View.MeasureSpec.getSize(i2);
        this.K = size;
        if (i3 != size) {
            o1();
        }
        super.c0(qi2Var, sc9Var, i, i2);
    }

    @Override
    public final boolean e() {
        return this.Q;
    }

    public final void o1() {
        qb9 qb9Var;
        yb9 adapter;
        if (this.K <= 0 || (adapter = (qb9Var = this.N).getAdapter()) == null) {
            return;
        }
        int b = adapter.b() - 1;
        int i = 0;
        int i2 = 0;
        for (int i3 = this.O; i3 < b; i3++) {
            int d = adapter.d(i3);
            SparseArray sparseArray = this.I;
            vc9 vc9Var = (vc9) sparseArray.get(d, null);
            if (vc9Var == null) {
                vc9Var = adapter.a(qb9Var, d);
                View view = vc9Var.a;
                sparseArray.put(d, vc9Var);
                if (view.getLayoutParams() == null) {
                    view.setLayoutParams(n());
                }
            }
            View view2 = vc9Var.a;
            if (this.P) {
                adapter.t(vc9Var, i3);
            }
            hc9 hc9Var = (hc9) view2.getLayoutParams();
            view2.measure(gc9.s(d(), this.L, this.k, D() + C() + ((ViewGroup.MarginLayoutParams) hc9Var).leftMargin + ((ViewGroup.MarginLayoutParams) hc9Var).rightMargin, ((ViewGroup.MarginLayoutParams) hc9Var).width), gc9.s(this.Q, this.K, this.l, B() + E() + ((ViewGroup.MarginLayoutParams) hc9Var).topMargin + ((ViewGroup.MarginLayoutParams) hc9Var).bottomMargin, ((ViewGroup.MarginLayoutParams) hc9Var).height));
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
            this.J = Math.max(i5, ((i6 - this.M) - qb9Var.getPaddingBottom()) + i2);
        } else {
            this.J = Math.max(i5, (i6 - this.M) - qb9Var.getPaddingBottom());
        }
    }

    public qf4(int i, qb9 qb9Var) {
        this.I = new SparseArray();
        this.J = -1;
        this.P = true;
        this.Q = true;
        this.T = true;
        this.N = qb9Var;
        this.M = i;
    }
}
