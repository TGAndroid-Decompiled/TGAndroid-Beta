package defpackage;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
public class em4 extends rh5 {
    public final SparseArray Q;
    public int R;
    public int S;
    public int T;
    public final int U;
    public final oo9 V;
    public boolean W;
    public boolean X;

    public em4(int i, yk5 yk5Var) {
        super(i, false);
        this.Q = new SparseArray();
        this.R = -1;
        this.W = true;
        this.X = true;
        this.V = yk5Var;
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
    public final void c0(vl2 vl2Var, mp9 mp9Var, int i, int i2) {
        int i3 = this.S;
        this.T = View.MeasureSpec.getSize(i);
        int size = View.MeasureSpec.getSize(i2);
        this.S = size;
        if (i3 != size) {
            z1();
        }
        super.c0(vl2Var, mp9Var, i, i2);
    }

    @Override
    public final boolean e() {
        return this.X;
    }

    @Override
    public final void v1(int i, View view, boolean z) {
        if (this.V.J(view).b() == A() - 1) {
            ((ViewGroup.MarginLayoutParams) ((bp9) view.getLayoutParams())).height = Math.max(this.R, 0);
        }
        super.v1(i, view, z);
    }

    public final void z1() {
        oo9 oo9Var;
        to9 adapter;
        int i;
        oo9 oo9Var2;
        if (this.S > 0 && A1() && (adapter = (oo9Var = this.V).getAdapter()) != null) {
            int i2 = this.J;
            boolean z = true;
            int b = adapter.b() - 1;
            xq xqVar = this.O;
            boolean z2 = true;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            while (true) {
                i = this.U;
                if (i3 < b) {
                    int i6 = xqVar.i(i3);
                    i4 += i6;
                    if (i6 == i2 || i4 > i2) {
                        z2 = z;
                        i4 = i6;
                    }
                    if (!z2) {
                        oo9Var2 = oo9Var;
                    } else {
                        int d = adapter.d(i3);
                        SparseArray sparseArray = this.Q;
                        pp9 pp9Var = (pp9) sparseArray.get(d, null);
                        if (pp9Var == null) {
                            pp9Var = adapter.a(oo9Var, d);
                            View view = pp9Var.a;
                            sparseArray.put(d, pp9Var);
                            if (view.getLayoutParams() == null) {
                                view.setLayoutParams(n());
                            }
                        }
                        View view2 = pp9Var.a;
                        if (this.W) {
                            adapter.t(pp9Var, i3);
                        }
                        bp9 bp9Var = (bp9) view2.getLayoutParams();
                        oo9Var2 = oo9Var;
                        view2.measure(ap9.s(d(), this.T, this.k, D() + C() + ((ViewGroup.MarginLayoutParams) bp9Var).leftMargin + ((ViewGroup.MarginLayoutParams) bp9Var).rightMargin, ((ViewGroup.MarginLayoutParams) bp9Var).width), ap9.s(this.X, this.S, this.l, B() + E() + ((ViewGroup.MarginLayoutParams) bp9Var).topMargin + ((ViewGroup.MarginLayoutParams) bp9Var).bottomMargin, ((ViewGroup.MarginLayoutParams) bp9Var).height));
                        i5 += view2.getMeasuredHeight();
                        if (i5 >= (this.S - i) - oo9Var2.getPaddingBottom()) {
                            break;
                        }
                        z2 = false;
                    }
                    i3++;
                    oo9Var = oo9Var2;
                    z = true;
                } else {
                    oo9Var2 = oo9Var;
                    break;
                }
            }
            this.R = Math.max(0, ((this.S - i5) - i) - oo9Var2.getPaddingBottom());
        }
    }

    public em4(int i, int i2, oo9 oo9Var) {
        super(i);
        this.Q = new SparseArray();
        this.R = -1;
        this.W = true;
        this.X = true;
        this.V = oo9Var;
        this.U = i2;
    }
}
