package defpackage;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
public class jg4 extends l86 {
    public final SparseArray I;
    public int J;
    public int K;
    public int L;
    public int M;
    public final rb9 N;
    public boolean O;
    public boolean P;
    public final boolean Q;
    public boolean R;
    public int S;
    public final boolean T;

    public jg4(int i, int i2, rb9 rb9Var) {
        super(1, false);
        this.I = new SparseArray();
        this.J = -1;
        this.P = true;
        this.Q = true;
        this.T = true;
        this.N = rb9Var;
        this.M = i;
    }

    @Override
    public final void O(View view) {
        rc9 W;
        if (this.T) {
            rb9 rb9Var = this.N;
            View I = rb9Var.I(view);
            if (I == null) {
                W = null;
            } else {
                W = rb9Var.W(I);
            }
            if (W.b() == A() - 1) {
                ((ViewGroup.MarginLayoutParams) ((dc9) view.getLayoutParams())).height = Math.max(this.J, 0);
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
    public final void c0(xh2 xh2Var, oc9 oc9Var, int i, int i2) {
        int i3 = this.K;
        this.L = View.MeasureSpec.getSize(i);
        int size = View.MeasureSpec.getSize(i2);
        this.K = size;
        if (i3 != size) {
            o1();
        }
        super.c0(xh2Var, oc9Var, i, i2);
    }

    @Override
    public final boolean e() {
        return this.Q;
    }

    public final void o1() {
        rb9 rb9Var;
        vb9 adapter;
        if (this.K <= 0 || (adapter = (rb9Var = this.N).getAdapter()) == null) {
            return;
        }
        int b = adapter.b() - 1;
        int i = 0;
        int i2 = 0;
        for (int i3 = this.O; i3 < b; i3++) {
            int d = adapter.d(i3);
            SparseArray sparseArray = this.I;
            rc9 rc9Var = (rc9) sparseArray.get(d, null);
            if (rc9Var == null) {
                rc9Var = adapter.a(rb9Var, d);
                View view = rc9Var.a;
                sparseArray.put(d, rc9Var);
                if (view.getLayoutParams() == null) {
                    view.setLayoutParams(n());
                }
            }
            View view2 = rc9Var.a;
            if (this.P) {
                adapter.t(rc9Var, i3);
            }
            dc9 dc9Var = (dc9) view2.getLayoutParams();
            view2.measure(cc9.s(d(), this.L, this.k, D() + C() + ((ViewGroup.MarginLayoutParams) dc9Var).leftMargin + ((ViewGroup.MarginLayoutParams) dc9Var).rightMargin, ((ViewGroup.MarginLayoutParams) dc9Var).width), cc9.s(this.Q, this.K, this.l, B() + E() + ((ViewGroup.MarginLayoutParams) dc9Var).topMargin + ((ViewGroup.MarginLayoutParams) dc9Var).bottomMargin, ((ViewGroup.MarginLayoutParams) dc9Var).height));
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
            this.J = Math.max(i5, ((i6 - this.M) - rb9Var.getPaddingBottom()) + i2);
        } else {
            this.J = Math.max(i5, (i6 - this.M) - rb9Var.getPaddingBottom());
        }
    }

    public jg4(int i, rb9 rb9Var) {
        this.I = new SparseArray();
        this.J = -1;
        this.P = true;
        this.Q = true;
        this.T = true;
        this.N = rb9Var;
        this.M = i;
    }
}
