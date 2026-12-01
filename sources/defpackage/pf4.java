package defpackage;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
public class pf4 extends r85 {
    public final SparseArray Q;
    public int R;
    public int S;
    public int T;
    public final int U;
    public final qb9 V;
    public boolean W;
    public boolean X;

    public pf4(int i, rb5 rb5Var) {
        super(i, false);
        this.Q = new SparseArray();
        this.R = -1;
        this.W = true;
        this.X = true;
        this.V = rb5Var;
        this.U = 0;
    }

    public boolean A1() {
        return true;
    }

    @Override
    public final void P() {
        this.Q.clear();
        z1();
    }

    @Override
    public final void U(RecyclerView recyclerView, int i, int i2) {
        super.U(recyclerView, i, i2);
        z1();
    }

    @Override
    public final void V(RecyclerView recyclerView) {
        this.Q.clear();
        z1();
        super.V(recyclerView);
    }

    @Override
    public final void W(RecyclerView recyclerView, int i, int i2) {
        super.W(recyclerView, i, i2);
        z1();
    }

    @Override
    public final void X(RecyclerView recyclerView, int i, int i2) {
        super.X(recyclerView, i, i2);
        z1();
    }

    @Override
    public final void Y() {
        z1();
    }

    @Override
    public final void Z(RecyclerView recyclerView, int i, int i2, Object obj) {
        super.Z(recyclerView, i, i2, obj);
        z1();
    }

    @Override
    public final void c0(qi2 qi2Var, sc9 sc9Var, int i, int i2) {
        int i3 = this.S;
        this.T = View.MeasureSpec.getSize(i);
        int size = View.MeasureSpec.getSize(i2);
        this.S = size;
        if (i3 != size) {
            z1();
        }
        super.c0(qi2Var, sc9Var, i, i2);
    }

    @Override
    public final boolean e() {
        return this.X;
    }

    @Override
    public final void v1(int i, View view, boolean z) {
        if (this.V.H(view).b() == A() - 1) {
            ((ViewGroup.MarginLayoutParams) ((hc9) view.getLayoutParams())).height = Math.max(this.R, 0);
        }
        super.v1(i, view, z);
    }

    public final void z1() {
        qb9 qb9Var;
        yb9 adapter;
        int i;
        qb9 qb9Var2;
        if (this.S > 0 && A1() && (adapter = (qb9Var = this.V).getAdapter()) != null) {
            int i2 = this.J;
            boolean z = true;
            int b = adapter.b() - 1;
            xo xoVar = this.O;
            boolean z2 = true;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            while (true) {
                i = this.U;
                if (i3 < b) {
                    int i6 = xoVar.i(i3);
                    i4 += i6;
                    if (i6 == i2 || i4 > i2) {
                        z2 = z;
                        i4 = i6;
                    }
                    if (!z2) {
                        qb9Var2 = qb9Var;
                    } else {
                        int d = adapter.d(i3);
                        SparseArray sparseArray = this.Q;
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
                        if (this.W) {
                            adapter.t(vc9Var, i3);
                        }
                        hc9 hc9Var = (hc9) view2.getLayoutParams();
                        qb9Var2 = qb9Var;
                        view2.measure(gc9.s(d(), this.T, this.k, D() + C() + ((ViewGroup.MarginLayoutParams) hc9Var).leftMargin + ((ViewGroup.MarginLayoutParams) hc9Var).rightMargin, ((ViewGroup.MarginLayoutParams) hc9Var).width), gc9.s(this.X, this.S, this.l, B() + E() + ((ViewGroup.MarginLayoutParams) hc9Var).topMargin + ((ViewGroup.MarginLayoutParams) hc9Var).bottomMargin, ((ViewGroup.MarginLayoutParams) hc9Var).height));
                        i5 += view2.getMeasuredHeight();
                        if (i5 >= (this.S - i) - qb9Var2.getPaddingBottom()) {
                            break;
                        }
                        z2 = false;
                    }
                    i3++;
                    qb9Var = qb9Var2;
                    z = true;
                } else {
                    qb9Var2 = qb9Var;
                    break;
                }
            }
            this.R = Math.max(0, ((this.S - i5) - i) - qb9Var2.getPaddingBottom());
        }
    }

    public pf4(int i, int i2, qb9 qb9Var) {
        super(i);
        this.Q = new SparseArray();
        this.R = -1;
        this.W = true;
        this.X = true;
        this.V = qb9Var;
        this.U = i2;
    }
}
