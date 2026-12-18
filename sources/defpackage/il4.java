package defpackage;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
public class il4 extends ug6 {
    public final SparseArray I;
    public int J;
    public int K;
    public int L;
    public int M;
    public final bn9 N;
    public boolean O;
    public boolean P;
    public final boolean Q;
    public boolean R;
    public int S;
    public final boolean T;

    public il4(int i, int i2, bn9 bn9Var) {
        super(1, false);
        this.I = new SparseArray();
        this.J = -1;
        this.P = true;
        this.Q = true;
        this.T = true;
        this.N = bn9Var;
        this.M = i;
    }

    @Override
    public final void O(View view) {
        co9 W;
        if (this.T) {
            bn9 bn9Var = this.N;
            View I = bn9Var.I(view);
            if (I == null) {
                W = null;
            } else {
                W = bn9Var.W(I);
            }
            if (W.b() == A() - 1) {
                ((ViewGroup.MarginLayoutParams) ((on9) view.getLayoutParams())).height = Math.max(this.J, 0);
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
    public final void c0(bl2 bl2Var, zn9 zn9Var, int i, int i2) {
        int i3 = this.K;
        this.L = View.MeasureSpec.getSize(i);
        int size = View.MeasureSpec.getSize(i2);
        this.K = size;
        if (i3 != size) {
            o1();
        }
        super.c0(bl2Var, zn9Var, i, i2);
    }

    @Override
    public final boolean e() {
        return this.Q;
    }

    public final void o1() {
        bn9 bn9Var;
        gn9 adapter;
        if (this.K <= 0 || (adapter = (bn9Var = this.N).getAdapter()) == null) {
            return;
        }
        int b = adapter.b() - 1;
        int i = 0;
        int i2 = 0;
        for (int i3 = this.O; i3 < b; i3++) {
            int d = adapter.d(i3);
            SparseArray sparseArray = this.I;
            co9 co9Var = (co9) sparseArray.get(d, null);
            if (co9Var == null) {
                co9Var = adapter.a(bn9Var, d);
                View view = co9Var.a;
                sparseArray.put(d, co9Var);
                if (view.getLayoutParams() == null) {
                    view.setLayoutParams(n());
                }
            }
            View view2 = co9Var.a;
            if (this.P) {
                adapter.t(co9Var, i3);
            }
            on9 on9Var = (on9) view2.getLayoutParams();
            view2.measure(nn9.s(d(), this.L, this.k, D() + C() + ((ViewGroup.MarginLayoutParams) on9Var).leftMargin + ((ViewGroup.MarginLayoutParams) on9Var).rightMargin, ((ViewGroup.MarginLayoutParams) on9Var).width), nn9.s(this.Q, this.K, this.l, B() + E() + ((ViewGroup.MarginLayoutParams) on9Var).topMargin + ((ViewGroup.MarginLayoutParams) on9Var).bottomMargin, ((ViewGroup.MarginLayoutParams) on9Var).height));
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
            this.J = Math.max(i5, ((i6 - this.M) - bn9Var.getPaddingBottom()) + i2);
        } else {
            this.J = Math.max(i5, (i6 - this.M) - bn9Var.getPaddingBottom());
        }
    }

    public il4(int i, bn9 bn9Var) {
        this.I = new SparseArray();
        this.J = -1;
        this.P = true;
        this.Q = true;
        this.T = true;
        this.N = bn9Var;
        this.M = i;
    }
}
