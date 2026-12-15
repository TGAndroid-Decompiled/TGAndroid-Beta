package defpackage;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
public class qh4 extends lb6 {
    public final SparseArray I;
    public int J;
    public int K;
    public int L;
    public int M;
    public final ag9 N;
    public boolean O;
    public boolean P;
    public final boolean Q;
    public boolean R;
    public int S;
    public final boolean T;

    public qh4(int i, int i2, ag9 ag9Var) {
        super(1, false);
        this.I = new SparseArray();
        this.J = -1;
        this.P = true;
        this.Q = true;
        this.T = true;
        this.N = ag9Var;
        this.M = i;
    }

    @Override
    public final void O(View view) {
        bh9 V;
        if (this.T) {
            ag9 ag9Var = this.N;
            View H = ag9Var.H(view);
            if (H == null) {
                V = null;
            } else {
                V = ag9Var.V(H);
            }
            if (V.b() == A() - 1) {
                ((ViewGroup.MarginLayoutParams) ((ng9) view.getLayoutParams())).height = Math.max(this.J, 0);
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
    public final void c0(yj2 yj2Var, yg9 yg9Var, int i, int i2) {
        int i3 = this.K;
        this.L = View.MeasureSpec.getSize(i);
        int size = View.MeasureSpec.getSize(i2);
        this.K = size;
        if (i3 != size) {
            o1();
        }
        super.c0(yj2Var, yg9Var, i, i2);
    }

    @Override
    public final boolean e() {
        return this.Q;
    }

    public final void o1() {
        ag9 ag9Var;
        fg9 adapter;
        if (this.K <= 0 || (adapter = (ag9Var = this.N).getAdapter()) == null) {
            return;
        }
        int b = adapter.b() - 1;
        int i = 0;
        int i2 = 0;
        for (int i3 = this.O; i3 < b; i3++) {
            int d = adapter.d(i3);
            SparseArray sparseArray = this.I;
            bh9 bh9Var = (bh9) sparseArray.get(d, null);
            if (bh9Var == null) {
                bh9Var = adapter.a(ag9Var, d);
                View view = bh9Var.a;
                sparseArray.put(d, bh9Var);
                if (view.getLayoutParams() == null) {
                    view.setLayoutParams(n());
                }
            }
            View view2 = bh9Var.a;
            if (this.P) {
                adapter.t(bh9Var, i3);
            }
            ng9 ng9Var = (ng9) view2.getLayoutParams();
            view2.measure(mg9.s(d(), this.L, this.k, D() + C() + ((ViewGroup.MarginLayoutParams) ng9Var).leftMargin + ((ViewGroup.MarginLayoutParams) ng9Var).rightMargin, ((ViewGroup.MarginLayoutParams) ng9Var).width), mg9.s(this.Q, this.K, this.l, B() + E() + ((ViewGroup.MarginLayoutParams) ng9Var).topMargin + ((ViewGroup.MarginLayoutParams) ng9Var).bottomMargin, ((ViewGroup.MarginLayoutParams) ng9Var).height));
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
            this.J = Math.max(i5, ((i6 - this.M) - ag9Var.getPaddingBottom()) + i2);
        } else {
            this.J = Math.max(i5, (i6 - this.M) - ag9Var.getPaddingBottom());
        }
    }

    public qh4(int i, ag9 ag9Var) {
        this.I = new SparseArray();
        this.J = -1;
        this.P = true;
        this.Q = true;
        this.T = true;
        this.N = ag9Var;
        this.M = i;
    }
}
