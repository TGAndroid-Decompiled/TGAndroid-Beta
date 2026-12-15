package defpackage;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
public class sh4 extends bc5 {
    public final SparseArray Q;
    public int R;
    public int S;
    public int T;
    public final int U;
    public final eg9 V;
    public boolean W;
    public boolean X;

    public sh4(int i, ef5 ef5Var) {
        super(i, false);
        this.Q = new SparseArray();
        this.R = -1;
        this.W = true;
        this.X = true;
        this.V = ef5Var;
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
    public final void c0(yj2 yj2Var, ch9 ch9Var, int i, int i2) {
        int i3 = this.S;
        this.T = View.MeasureSpec.getSize(i);
        int size = View.MeasureSpec.getSize(i2);
        this.S = size;
        if (i3 != size) {
            z1();
        }
        super.c0(yj2Var, ch9Var, i, i2);
    }

    @Override
    public final boolean e() {
        return this.X;
    }

    @Override
    public final void v1(int i, View view, boolean z) {
        if (this.V.I(view).b() == A() - 1) {
            ((ViewGroup.MarginLayoutParams) ((rg9) view.getLayoutParams())).height = Math.max(this.R, 0);
        }
        super.v1(i, view, z);
    }

    public final void z1() {
        eg9 eg9Var;
        jg9 adapter;
        int i;
        eg9 eg9Var2;
        if (this.S > 0 && A1() && (adapter = (eg9Var = this.V).getAdapter()) != null) {
            int i2 = this.J;
            boolean z = true;
            int b = adapter.b() - 1;
            yp ypVar = this.O;
            boolean z2 = true;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            while (true) {
                i = this.U;
                if (i3 < b) {
                    int i6 = ypVar.i(i3);
                    i4 += i6;
                    if (i6 == i2 || i4 > i2) {
                        z2 = z;
                        i4 = i6;
                    }
                    if (!z2) {
                        eg9Var2 = eg9Var;
                    } else {
                        int d = adapter.d(i3);
                        SparseArray sparseArray = this.Q;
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
                        if (this.W) {
                            adapter.t(fh9Var, i3);
                        }
                        rg9 rg9Var = (rg9) view2.getLayoutParams();
                        eg9Var2 = eg9Var;
                        view2.measure(qg9.s(d(), this.T, this.k, D() + C() + ((ViewGroup.MarginLayoutParams) rg9Var).leftMargin + ((ViewGroup.MarginLayoutParams) rg9Var).rightMargin, ((ViewGroup.MarginLayoutParams) rg9Var).width), qg9.s(this.X, this.S, this.l, B() + E() + ((ViewGroup.MarginLayoutParams) rg9Var).topMargin + ((ViewGroup.MarginLayoutParams) rg9Var).bottomMargin, ((ViewGroup.MarginLayoutParams) rg9Var).height));
                        i5 += view2.getMeasuredHeight();
                        if (i5 >= (this.S - i) - eg9Var2.getPaddingBottom()) {
                            break;
                        }
                        z2 = false;
                    }
                    i3++;
                    eg9Var = eg9Var2;
                    z = true;
                } else {
                    eg9Var2 = eg9Var;
                    break;
                }
            }
            this.R = Math.max(0, ((this.S - i5) - i) - eg9Var2.getPaddingBottom());
        }
    }

    public sh4(int i, int i2, eg9 eg9Var) {
        super(i);
        this.Q = new SparseArray();
        this.R = -1;
        this.W = true;
        this.X = true;
        this.V = eg9Var;
        this.U = i2;
    }
}
