package defpackage;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
public class rf4 extends b86 {
    public final SparseArray I;
    public int J;
    public int K;
    public int L;
    public int M;
    public final tb9 N;
    public boolean O;
    public boolean P;
    public final boolean Q;
    public boolean R;
    public int S;
    public final boolean T;

    public rf4(int i, int i2, tb9 tb9Var) {
        super(1, false);
        this.I = new SparseArray();
        this.J = -1;
        this.P = true;
        this.Q = true;
        this.T = true;
        this.N = tb9Var;
        this.M = i;
    }

    @Override
    public final void O(View view) {
        yc9 U;
        if (this.T) {
            tb9 tb9Var = this.N;
            View G = tb9Var.G(view);
            if (G == null) {
                U = null;
            } else {
                U = tb9Var.U(G);
            }
            if (U.b() == A() - 1) {
                ((ViewGroup.MarginLayoutParams) ((kc9) view.getLayoutParams())).height = Math.max(this.J, 0);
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
    public final void c0(qi2 qi2Var, vc9 vc9Var, int i, int i2) {
        int i3 = this.K;
        this.L = View.MeasureSpec.getSize(i);
        int size = View.MeasureSpec.getSize(i2);
        this.K = size;
        if (i3 != size) {
            o1();
        }
        super.c0(qi2Var, vc9Var, i, i2);
    }

    @Override
    public final boolean e() {
        return this.Q;
    }

    public final void o1() {
        tb9 tb9Var;
        bc9 adapter;
        if (this.K <= 0 || (adapter = (tb9Var = this.N).getAdapter()) == null) {
            return;
        }
        int b = adapter.b() - 1;
        int i = 0;
        int i2 = 0;
        for (int i3 = this.O; i3 < b; i3++) {
            int d = adapter.d(i3);
            SparseArray sparseArray = this.I;
            yc9 yc9Var = (yc9) sparseArray.get(d, null);
            if (yc9Var == null) {
                yc9Var = adapter.a(tb9Var, d);
                View view = yc9Var.a;
                sparseArray.put(d, yc9Var);
                if (view.getLayoutParams() == null) {
                    view.setLayoutParams(n());
                }
            }
            View view2 = yc9Var.a;
            if (this.P) {
                adapter.t(yc9Var, i3);
            }
            kc9 kc9Var = (kc9) view2.getLayoutParams();
            view2.measure(jc9.s(d(), this.L, this.k, D() + C() + ((ViewGroup.MarginLayoutParams) kc9Var).leftMargin + ((ViewGroup.MarginLayoutParams) kc9Var).rightMargin, ((ViewGroup.MarginLayoutParams) kc9Var).width), jc9.s(this.Q, this.K, this.l, B() + E() + ((ViewGroup.MarginLayoutParams) kc9Var).topMargin + ((ViewGroup.MarginLayoutParams) kc9Var).bottomMargin, ((ViewGroup.MarginLayoutParams) kc9Var).height));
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
            this.J = Math.max(i5, ((i6 - this.M) - tb9Var.getPaddingBottom()) + i2);
        } else {
            this.J = Math.max(i5, (i6 - this.M) - tb9Var.getPaddingBottom());
        }
    }

    public rf4(int i, tb9 tb9Var) {
        this.I = new SparseArray();
        this.J = -1;
        this.P = true;
        this.Q = true;
        this.T = true;
        this.N = tb9Var;
        this.M = i;
    }
}
