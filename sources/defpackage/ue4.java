package defpackage;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
public class ue4 extends u75 {
    public final SparseArray Q;
    public int R;
    public int S;
    public int T;
    public final int U;
    public final ra9 V;
    public boolean W;
    public boolean X;

    public ue4(int i, ua5 ua5Var) {
        super(i, false);
        this.Q = new SparseArray();
        this.R = -1;
        this.W = true;
        this.X = true;
        this.V = ua5Var;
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
    public final void c0(xh2 xh2Var, rb9 rb9Var, int i, int i2) {
        int i3 = this.S;
        this.T = View.MeasureSpec.getSize(i);
        int size = View.MeasureSpec.getSize(i2);
        this.S = size;
        if (i3 != size) {
            z1();
        }
        super.c0(xh2Var, rb9Var, i, i2);
    }

    @Override
    public final boolean e() {
        return this.X;
    }

    @Override
    public final void v1(int i, View view, boolean z) {
        if (this.V.H(view).b() == A() - 1) {
            ((ViewGroup.MarginLayoutParams) ((gb9) view.getLayoutParams())).height = Math.max(this.R, 0);
        }
        super.v1(i, view, z);
    }

    public final void z1() {
        ra9 ra9Var;
        xa9 adapter;
        int i;
        ra9 ra9Var2;
        if (this.S > 0 && A1() && (adapter = (ra9Var = this.V).getAdapter()) != null) {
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
                        ra9Var2 = ra9Var;
                    } else {
                        int d = adapter.d(i3);
                        SparseArray sparseArray = this.Q;
                        ub9 ub9Var = (ub9) sparseArray.get(d, null);
                        if (ub9Var == null) {
                            ub9Var = adapter.a(ra9Var, d);
                            View view = ub9Var.a;
                            sparseArray.put(d, ub9Var);
                            if (view.getLayoutParams() == null) {
                                view.setLayoutParams(n());
                            }
                        }
                        View view2 = ub9Var.a;
                        if (this.W) {
                            adapter.t(ub9Var, i3);
                        }
                        gb9 gb9Var = (gb9) view2.getLayoutParams();
                        ra9Var2 = ra9Var;
                        view2.measure(fb9.s(d(), this.T, this.k, D() + C() + ((ViewGroup.MarginLayoutParams) gb9Var).leftMargin + ((ViewGroup.MarginLayoutParams) gb9Var).rightMargin, ((ViewGroup.MarginLayoutParams) gb9Var).width), fb9.s(this.X, this.S, this.l, B() + E() + ((ViewGroup.MarginLayoutParams) gb9Var).topMargin + ((ViewGroup.MarginLayoutParams) gb9Var).bottomMargin, ((ViewGroup.MarginLayoutParams) gb9Var).height));
                        i5 += view2.getMeasuredHeight();
                        if (i5 >= (this.S - i) - ra9Var2.getPaddingBottom()) {
                            break;
                        }
                        z2 = false;
                    }
                    i3++;
                    ra9Var = ra9Var2;
                    z = true;
                } else {
                    ra9Var2 = ra9Var;
                    break;
                }
            }
            this.R = Math.max(0, ((this.S - i5) - i) - ra9Var2.getPaddingBottom());
        }
    }

    public ue4(int i, int i2, ra9 ra9Var) {
        super(i);
        this.Q = new SparseArray();
        this.R = -1;
        this.W = true;
        this.X = true;
        this.V = ra9Var;
        this.U = i2;
    }
}
