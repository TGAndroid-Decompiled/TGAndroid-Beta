package defpackage;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
public class oe4 extends r65 {
    public final SparseArray Q;
    public int R;
    public int S;
    public int T;
    public final int U;
    public final l99 V;
    public boolean W;
    public boolean X;

    public oe4(int i, q95 q95Var) {
        super(i, false);
        this.Q = new SparseArray();
        this.R = -1;
        this.W = true;
        this.X = true;
        this.V = q95Var;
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
    public final void c0(wh2 wh2Var, ka9 ka9Var, int i, int i2) {
        int i3 = this.S;
        this.T = View.MeasureSpec.getSize(i);
        int size = View.MeasureSpec.getSize(i2);
        this.S = size;
        if (i3 != size) {
            z1();
        }
        super.c0(wh2Var, ka9Var, i, i2);
    }

    @Override
    public final boolean e() {
        return this.X;
    }

    @Override
    public final void v1(int i, View view, boolean z) {
        if (this.V.H(view).b() == A() - 1) {
            ((ViewGroup.MarginLayoutParams) ((z99) view.getLayoutParams())).height = Math.max(this.R, 0);
        }
        super.v1(i, view, z);
    }

    public final void z1() {
        l99 l99Var;
        r99 adapter;
        int i;
        l99 l99Var2;
        if (this.S > 0 && A1() && (adapter = (l99Var = this.V).getAdapter()) != null) {
            int i2 = this.J;
            boolean z = true;
            int b = adapter.b() - 1;
            yo yoVar = this.O;
            boolean z2 = true;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            while (true) {
                i = this.U;
                if (i3 < b) {
                    int i6 = yoVar.i(i3);
                    i4 += i6;
                    if (i6 == i2 || i4 > i2) {
                        z2 = z;
                        i4 = i6;
                    }
                    if (!z2) {
                        l99Var2 = l99Var;
                    } else {
                        int d = adapter.d(i3);
                        SparseArray sparseArray = this.Q;
                        na9 na9Var = (na9) sparseArray.get(d, null);
                        if (na9Var == null) {
                            na9Var = adapter.a(l99Var, d);
                            View view = na9Var.a;
                            sparseArray.put(d, na9Var);
                            if (view.getLayoutParams() == null) {
                                view.setLayoutParams(n());
                            }
                        }
                        View view2 = na9Var.a;
                        if (this.W) {
                            adapter.t(na9Var, i3);
                        }
                        z99 z99Var = (z99) view2.getLayoutParams();
                        l99Var2 = l99Var;
                        view2.measure(y99.s(d(), this.T, this.k, D() + C() + ((ViewGroup.MarginLayoutParams) z99Var).leftMargin + ((ViewGroup.MarginLayoutParams) z99Var).rightMargin, ((ViewGroup.MarginLayoutParams) z99Var).width), y99.s(this.X, this.S, this.l, B() + E() + ((ViewGroup.MarginLayoutParams) z99Var).topMargin + ((ViewGroup.MarginLayoutParams) z99Var).bottomMargin, ((ViewGroup.MarginLayoutParams) z99Var).height));
                        i5 += view2.getMeasuredHeight();
                        if (i5 >= (this.S - i) - l99Var2.getPaddingBottom()) {
                            break;
                        }
                        z2 = false;
                    }
                    i3++;
                    l99Var = l99Var2;
                    z = true;
                } else {
                    l99Var2 = l99Var;
                    break;
                }
            }
            this.R = Math.max(0, ((this.S - i5) - i) - l99Var2.getPaddingBottom());
        }
    }

    public oe4(int i, int i2, l99 l99Var) {
        super(i);
        this.Q = new SparseArray();
        this.R = -1;
        this.W = true;
        this.X = true;
        this.V = l99Var;
        this.U = i2;
    }
}
