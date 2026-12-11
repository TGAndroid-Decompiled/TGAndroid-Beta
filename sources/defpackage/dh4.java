package defpackage;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
public class dh4 extends pa6 {
    public final SparseArray I;
    public int J;
    public int K;
    public int L;
    public int M;
    public final ye9 N;
    public boolean O;
    public boolean P;
    public final boolean Q;
    public boolean R;
    public int S;
    public final boolean T;

    public dh4(int i, int i2, ye9 ye9Var) {
        super(1, false);
        this.I = new SparseArray();
        this.J = -1;
        this.P = true;
        this.Q = true;
        this.T = true;
        this.N = ye9Var;
        this.M = i;
    }

    @Override
    public final void O(View view) {
        zf9 U;
        if (this.T) {
            ye9 ye9Var = this.N;
            View G = ye9Var.G(view);
            if (G == null) {
                U = null;
            } else {
                U = ye9Var.U(G);
            }
            if (U.b() == A() - 1) {
                ((ViewGroup.MarginLayoutParams) ((lf9) view.getLayoutParams())).height = Math.max(this.J, 0);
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
    public final void c0(mj2 mj2Var, wf9 wf9Var, int i, int i2) {
        int i3 = this.K;
        this.L = View.MeasureSpec.getSize(i);
        int size = View.MeasureSpec.getSize(i2);
        this.K = size;
        if (i3 != size) {
            o1();
        }
        super.c0(mj2Var, wf9Var, i, i2);
    }

    @Override
    public final boolean e() {
        return this.Q;
    }

    public final void o1() {
        ye9 ye9Var;
        df9 adapter;
        if (this.K <= 0 || (adapter = (ye9Var = this.N).getAdapter()) == null) {
            return;
        }
        int b = adapter.b() - 1;
        int i = 0;
        int i2 = 0;
        for (int i3 = this.O; i3 < b; i3++) {
            int d = adapter.d(i3);
            SparseArray sparseArray = this.I;
            zf9 zf9Var = (zf9) sparseArray.get(d, null);
            if (zf9Var == null) {
                zf9Var = adapter.a(ye9Var, d);
                View view = zf9Var.a;
                sparseArray.put(d, zf9Var);
                if (view.getLayoutParams() == null) {
                    view.setLayoutParams(n());
                }
            }
            View view2 = zf9Var.a;
            if (this.P) {
                adapter.t(zf9Var, i3);
            }
            lf9 lf9Var = (lf9) view2.getLayoutParams();
            view2.measure(kf9.s(d(), this.L, this.k, D() + C() + ((ViewGroup.MarginLayoutParams) lf9Var).leftMargin + ((ViewGroup.MarginLayoutParams) lf9Var).rightMargin, ((ViewGroup.MarginLayoutParams) lf9Var).width), kf9.s(this.Q, this.K, this.l, B() + E() + ((ViewGroup.MarginLayoutParams) lf9Var).topMargin + ((ViewGroup.MarginLayoutParams) lf9Var).bottomMargin, ((ViewGroup.MarginLayoutParams) lf9Var).height));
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
            this.J = Math.max(i5, ((i6 - this.M) - ye9Var.getPaddingBottom()) + i2);
        } else {
            this.J = Math.max(i5, (i6 - this.M) - ye9Var.getPaddingBottom());
        }
    }

    public dh4(int i, ye9 ye9Var) {
        this.I = new SparseArray();
        this.J = -1;
        this.P = true;
        this.Q = true;
        this.T = true;
        this.N = ye9Var;
        this.M = i;
    }
}
