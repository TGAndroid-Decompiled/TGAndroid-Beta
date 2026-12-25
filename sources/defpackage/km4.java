package defpackage;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
public class km4 extends bi6 {
    public final SparseArray I;
    public int J;
    public int K;
    public int L;
    public int M;
    public final un9 N;
    public boolean O;
    public boolean P;
    public final boolean Q;
    public boolean R;
    public int S;
    public final boolean T;

    public km4(int i, int i2, un9 un9Var) {
        super(1, false);
        this.I = new SparseArray();
        this.J = -1;
        this.P = true;
        this.Q = true;
        this.T = true;
        this.N = un9Var;
        this.M = i;
    }

    @Override
    public final void O(View view) {
        vo9 W;
        if (this.T) {
            un9 un9Var = this.N;
            View I = un9Var.I(view);
            if (I == null) {
                W = null;
            } else {
                W = un9Var.W(I);
            }
            if (W.b() == A() - 1) {
                ((ViewGroup.MarginLayoutParams) ((ho9) view.getLayoutParams())).height = Math.max(this.J, 0);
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
    public final void c0(cm2 cm2Var, so9 so9Var, int i, int i2) {
        int i3 = this.K;
        this.L = View.MeasureSpec.getSize(i);
        int size = View.MeasureSpec.getSize(i2);
        this.K = size;
        if (i3 != size) {
            o1();
        }
        super.c0(cm2Var, so9Var, i, i2);
    }

    @Override
    public final boolean e() {
        return this.Q;
    }

    public final void o1() {
        un9 un9Var;
        zn9 adapter;
        if (this.K <= 0 || (adapter = (un9Var = this.N).getAdapter()) == null) {
            return;
        }
        int b = adapter.b() - 1;
        int i = 0;
        int i2 = 0;
        for (int i3 = this.O; i3 < b; i3++) {
            int d = adapter.d(i3);
            SparseArray sparseArray = this.I;
            vo9 vo9Var = (vo9) sparseArray.get(d, null);
            if (vo9Var == null) {
                vo9Var = adapter.a(un9Var, d);
                View view = vo9Var.a;
                sparseArray.put(d, vo9Var);
                if (view.getLayoutParams() == null) {
                    view.setLayoutParams(n());
                }
            }
            View view2 = vo9Var.a;
            if (this.P) {
                adapter.t(vo9Var, i3);
            }
            ho9 ho9Var = (ho9) view2.getLayoutParams();
            view2.measure(go9.s(d(), this.L, this.k, D() + C() + ((ViewGroup.MarginLayoutParams) ho9Var).leftMargin + ((ViewGroup.MarginLayoutParams) ho9Var).rightMargin, ((ViewGroup.MarginLayoutParams) ho9Var).width), go9.s(this.Q, this.K, this.l, B() + E() + ((ViewGroup.MarginLayoutParams) ho9Var).topMargin + ((ViewGroup.MarginLayoutParams) ho9Var).bottomMargin, ((ViewGroup.MarginLayoutParams) ho9Var).height));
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
            this.J = Math.max(i5, ((i6 - this.M) - un9Var.getPaddingBottom()) + i2);
        } else {
            this.J = Math.max(i5, (i6 - this.M) - un9Var.getPaddingBottom());
        }
    }

    public km4(int i, un9 un9Var) {
        this.I = new SparseArray();
        this.J = -1;
        this.P = true;
        this.Q = true;
        this.T = true;
        this.N = un9Var;
        this.M = i;
    }
}
