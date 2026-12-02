package defpackage;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
public class lg4 extends m95 {
    public final SparseArray Q;
    public int R;
    public int S;
    public int T;
    public final int U;
    public final mc9 V;
    public boolean W;
    public boolean X;

    public lg4(int i, mc5 mc5Var) {
        super(i, false);
        this.Q = new SparseArray();
        this.R = -1;
        this.W = true;
        this.X = true;
        this.V = mc5Var;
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
    public final void c0(dj2 dj2Var, md9 md9Var, int i, int i2) {
        int i3 = this.S;
        this.T = View.MeasureSpec.getSize(i);
        int size = View.MeasureSpec.getSize(i2);
        this.S = size;
        if (i3 != size) {
            z1();
        }
        super.c0(dj2Var, md9Var, i, i2);
    }

    @Override
    public final boolean e() {
        return this.X;
    }

    @Override
    public final void v1(int i, View view, boolean z) {
        if (this.V.H(view).b() == A() - 1) {
            ((ViewGroup.MarginLayoutParams) ((bd9) view.getLayoutParams())).height = Math.max(this.R, 0);
        }
        super.v1(i, view, z);
    }

    public final void z1() {
        mc9 mc9Var;
        sc9 adapter;
        int i;
        mc9 mc9Var2;
        if (this.S > 0 && A1() && (adapter = (mc9Var = this.V).getAdapter()) != null) {
            int i2 = this.J;
            boolean z = true;
            int b = adapter.b() - 1;
            kp kpVar = this.O;
            boolean z2 = true;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            while (true) {
                i = this.U;
                if (i3 < b) {
                    int i6 = kpVar.i(i3);
                    i4 += i6;
                    if (i6 == i2 || i4 > i2) {
                        z2 = z;
                        i4 = i6;
                    }
                    if (!z2) {
                        mc9Var2 = mc9Var;
                    } else {
                        int d = adapter.d(i3);
                        SparseArray sparseArray = this.Q;
                        pd9 pd9Var = (pd9) sparseArray.get(d, null);
                        if (pd9Var == null) {
                            pd9Var = adapter.a(mc9Var, d);
                            View view = pd9Var.a;
                            sparseArray.put(d, pd9Var);
                            if (view.getLayoutParams() == null) {
                                view.setLayoutParams(n());
                            }
                        }
                        View view2 = pd9Var.a;
                        if (this.W) {
                            adapter.t(pd9Var, i3);
                        }
                        bd9 bd9Var = (bd9) view2.getLayoutParams();
                        mc9Var2 = mc9Var;
                        view2.measure(ad9.s(d(), this.T, this.k, D() + C() + ((ViewGroup.MarginLayoutParams) bd9Var).leftMargin + ((ViewGroup.MarginLayoutParams) bd9Var).rightMargin, ((ViewGroup.MarginLayoutParams) bd9Var).width), ad9.s(this.X, this.S, this.l, B() + E() + ((ViewGroup.MarginLayoutParams) bd9Var).topMargin + ((ViewGroup.MarginLayoutParams) bd9Var).bottomMargin, ((ViewGroup.MarginLayoutParams) bd9Var).height));
                        i5 += view2.getMeasuredHeight();
                        if (i5 >= (this.S - i) - mc9Var2.getPaddingBottom()) {
                            break;
                        }
                        z2 = false;
                    }
                    i3++;
                    mc9Var = mc9Var2;
                    z = true;
                } else {
                    mc9Var2 = mc9Var;
                    break;
                }
            }
            this.R = Math.max(0, ((this.S - i5) - i) - mc9Var2.getPaddingBottom());
        }
    }

    public lg4(int i, int i2, mc9 mc9Var) {
        super(i);
        this.Q = new SparseArray();
        this.R = -1;
        this.W = true;
        this.X = true;
        this.V = mc9Var;
        this.U = i2;
    }
}
