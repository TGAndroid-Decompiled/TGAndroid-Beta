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
    public final ub9 V;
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
    public final void c0(qi2 qi2Var, wc9 wc9Var, int i, int i2) {
        int i3 = this.S;
        this.T = View.MeasureSpec.getSize(i);
        int size = View.MeasureSpec.getSize(i2);
        this.S = size;
        if (i3 != size) {
            z1();
        }
        super.c0(qi2Var, wc9Var, i, i2);
    }

    @Override
    public final boolean e() {
        return this.X;
    }

    @Override
    public final void v1(int i, View view, boolean z) {
        if (this.V.H(view).b() == A() - 1) {
            ((ViewGroup.MarginLayoutParams) ((lc9) view.getLayoutParams())).height = Math.max(this.R, 0);
        }
        super.v1(i, view, z);
    }

    public final void z1() {
        ub9 ub9Var;
        cc9 adapter;
        int i;
        ub9 ub9Var2;
        if (this.S > 0 && A1() && (adapter = (ub9Var = this.V).getAdapter()) != null) {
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
                        ub9Var2 = ub9Var;
                    } else {
                        int d = adapter.d(i3);
                        SparseArray sparseArray = this.Q;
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
                        if (this.W) {
                            adapter.t(zc9Var, i3);
                        }
                        lc9 lc9Var = (lc9) view2.getLayoutParams();
                        ub9Var2 = ub9Var;
                        view2.measure(kc9.s(d(), this.T, this.k, D() + C() + ((ViewGroup.MarginLayoutParams) lc9Var).leftMargin + ((ViewGroup.MarginLayoutParams) lc9Var).rightMargin, ((ViewGroup.MarginLayoutParams) lc9Var).width), kc9.s(this.X, this.S, this.l, B() + E() + ((ViewGroup.MarginLayoutParams) lc9Var).topMargin + ((ViewGroup.MarginLayoutParams) lc9Var).bottomMargin, ((ViewGroup.MarginLayoutParams) lc9Var).height));
                        i5 += view2.getMeasuredHeight();
                        if (i5 >= (this.S - i) - ub9Var2.getPaddingBottom()) {
                            break;
                        }
                        z2 = false;
                    }
                    i3++;
                    ub9Var = ub9Var2;
                    z = true;
                } else {
                    ub9Var2 = ub9Var;
                    break;
                }
            }
            this.R = Math.max(0, ((this.S - i5) - i) - ub9Var2.getPaddingBottom());
        }
    }

    public pf4(int i, int i2, ub9 ub9Var) {
        super(i);
        this.Q = new SparseArray();
        this.R = -1;
        this.W = true;
        this.X = true;
        this.V = ub9Var;
        this.U = i2;
    }
}
