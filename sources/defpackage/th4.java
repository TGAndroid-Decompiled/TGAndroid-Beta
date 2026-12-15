package defpackage;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
public class th4 extends ob6 {
    public final SparseArray I;
    public int J;
    public int K;
    public int L;
    public int M;
    public final eg9 N;
    public boolean O;
    public boolean P;
    public final boolean Q;
    public boolean R;
    public int S;
    public final boolean T;

    public th4(int i, int i2, eg9 eg9Var) {
        super(1, false);
        this.I = new SparseArray();
        this.J = -1;
        this.P = true;
        this.Q = true;
        this.T = true;
        this.N = eg9Var;
        this.M = i;
    }

    @Override
    public final void O(View view) {
        fh9 V;
        if (this.T) {
            eg9 eg9Var = this.N;
            View H = eg9Var.H(view);
            if (H == null) {
                V = null;
            } else {
                V = eg9Var.V(H);
            }
            if (V.b() == A() - 1) {
                ((ViewGroup.MarginLayoutParams) ((rg9) view.getLayoutParams())).height = Math.max(this.J, 0);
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
    public final void c0(yj2 yj2Var, ch9 ch9Var, int i, int i2) {
        int i3 = this.K;
        this.L = View.MeasureSpec.getSize(i);
        int size = View.MeasureSpec.getSize(i2);
        this.K = size;
        if (i3 != size) {
            o1();
        }
        super.c0(yj2Var, ch9Var, i, i2);
    }

    @Override
    public final boolean e() {
        return this.Q;
    }

    public final void o1() {
        eg9 eg9Var;
        jg9 adapter;
        if (this.K <= 0 || (adapter = (eg9Var = this.N).getAdapter()) == null) {
            return;
        }
        int b = adapter.b() - 1;
        int i = 0;
        int i2 = 0;
        for (int i3 = this.O; i3 < b; i3++) {
            int d = adapter.d(i3);
            SparseArray sparseArray = this.I;
            fh9 fh9Var = (fh9) sparseArray.get(d, null);
            if (fh9Var == null) {
                fh9Var = adapter.a(eg9Var, d);
                View view = fh9Var.a;
                sparseArray.put(d, fh9Var);
                if (view.getLayoutParams() == null) {
                    view.setLayoutParams(n());
                }
            }
            View view2 = fh9Var.a;
            if (this.P) {
                adapter.t(fh9Var, i3);
            }
            rg9 rg9Var = (rg9) view2.getLayoutParams();
            view2.measure(qg9.s(d(), this.L, this.k, D() + C() + ((ViewGroup.MarginLayoutParams) rg9Var).leftMargin + ((ViewGroup.MarginLayoutParams) rg9Var).rightMargin, ((ViewGroup.MarginLayoutParams) rg9Var).width), qg9.s(this.Q, this.K, this.l, B() + E() + ((ViewGroup.MarginLayoutParams) rg9Var).topMargin + ((ViewGroup.MarginLayoutParams) rg9Var).bottomMargin, ((ViewGroup.MarginLayoutParams) rg9Var).height));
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
            this.J = Math.max(i5, ((i6 - this.M) - eg9Var.getPaddingBottom()) + i2);
        } else {
            this.J = Math.max(i5, (i6 - this.M) - eg9Var.getPaddingBottom());
        }
    }

    public th4(int i, eg9 eg9Var) {
        this.I = new SparseArray();
        this.J = -1;
        this.P = true;
        this.Q = true;
        this.T = true;
        this.N = eg9Var;
        this.M = i;
    }
}
