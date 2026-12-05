package defpackage;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
public class vg4 extends v95 {
    public final SparseArray Q;
    public int R;
    public int S;
    public int T;
    public final int U;
    public final td9 V;
    public boolean W;
    public boolean X;

    public vg4(int i, vc5 vc5Var) {
        super(i, false);
        this.Q = new SparseArray();
        this.R = -1;
        this.W = true;
        this.X = true;
        this.V = vc5Var;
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
    public final void c0(dj2 dj2Var, re9 re9Var, int i, int i2) {
        int i3 = this.S;
        this.T = View.MeasureSpec.getSize(i);
        int size = View.MeasureSpec.getSize(i2);
        this.S = size;
        if (i3 != size) {
            z1();
        }
        super.c0(dj2Var, re9Var, i, i2);
    }

    @Override
    public final boolean e() {
        return this.X;
    }

    @Override
    public final void v1(int i, View view, boolean z) {
        if (this.V.H(view).b() == A() - 1) {
            ((ViewGroup.MarginLayoutParams) ((ge9) view.getLayoutParams())).height = Math.max(this.R, 0);
        }
        super.v1(i, view, z);
    }

    public final void z1() {
        td9 td9Var;
        yd9 adapter;
        int i;
        td9 td9Var2;
        if (this.S > 0 && A1() && (adapter = (td9Var = this.V).getAdapter()) != null) {
            int i2 = this.J;
            boolean z = true;
            int b = adapter.b() - 1;
            lp lpVar = this.O;
            boolean z2 = true;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            while (true) {
                i = this.U;
                if (i3 < b) {
                    int i6 = lpVar.i(i3);
                    i4 += i6;
                    if (i6 == i2 || i4 > i2) {
                        z2 = z;
                        i4 = i6;
                    }
                    if (!z2) {
                        td9Var2 = td9Var;
                    } else {
                        int d = adapter.d(i3);
                        SparseArray sparseArray = this.Q;
                        ue9 ue9Var = (ue9) sparseArray.get(d, null);
                        if (ue9Var == null) {
                            ue9Var = adapter.a(td9Var, d);
                            View view = ue9Var.a;
                            sparseArray.put(d, ue9Var);
                            if (view.getLayoutParams() == null) {
                                view.setLayoutParams(n());
                            }
                        }
                        View view2 = ue9Var.a;
                        if (this.W) {
                            adapter.t(ue9Var, i3);
                        }
                        ge9 ge9Var = (ge9) view2.getLayoutParams();
                        td9Var2 = td9Var;
                        view2.measure(fe9.s(d(), this.T, this.k, D() + C() + ((ViewGroup.MarginLayoutParams) ge9Var).leftMargin + ((ViewGroup.MarginLayoutParams) ge9Var).rightMargin, ((ViewGroup.MarginLayoutParams) ge9Var).width), fe9.s(this.X, this.S, this.l, B() + E() + ((ViewGroup.MarginLayoutParams) ge9Var).topMargin + ((ViewGroup.MarginLayoutParams) ge9Var).bottomMargin, ((ViewGroup.MarginLayoutParams) ge9Var).height));
                        i5 += view2.getMeasuredHeight();
                        if (i5 >= (this.S - i) - td9Var2.getPaddingBottom()) {
                            break;
                        }
                        z2 = false;
                    }
                    i3++;
                    td9Var = td9Var2;
                    z = true;
                } else {
                    td9Var2 = td9Var;
                    break;
                }
            }
            this.R = Math.max(0, ((this.S - i5) - i) - td9Var2.getPaddingBottom());
        }
    }

    public vg4(int i, int i2, td9 td9Var) {
        super(i);
        this.Q = new SparseArray();
        this.R = -1;
        this.W = true;
        this.X = true;
        this.V = td9Var;
        this.U = i2;
    }
}
