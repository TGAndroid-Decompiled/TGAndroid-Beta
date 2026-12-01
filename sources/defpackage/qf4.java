package defpackage;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
public class qf4 extends s85 {
    public final SparseArray Q;
    public int R;
    public int S;
    public int T;
    public final int U;
    public final tb9 V;
    public boolean W;
    public boolean X;

    public qf4(int i, sb5 sb5Var) {
        super(i, false);
        this.Q = new SparseArray();
        this.R = -1;
        this.W = true;
        this.X = true;
        this.V = sb5Var;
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
    public final void c0(qi2 qi2Var, vc9 vc9Var, int i, int i2) {
        int i3 = this.S;
        this.T = View.MeasureSpec.getSize(i);
        int size = View.MeasureSpec.getSize(i2);
        this.S = size;
        if (i3 != size) {
            z1();
        }
        super.c0(qi2Var, vc9Var, i, i2);
    }

    @Override
    public final boolean e() {
        return this.X;
    }

    @Override
    public final void v1(int i, View view, boolean z) {
        if (this.V.H(view).b() == A() - 1) {
            ((ViewGroup.MarginLayoutParams) ((kc9) view.getLayoutParams())).height = Math.max(this.R, 0);
        }
        super.v1(i, view, z);
    }

    public final void z1() {
        tb9 tb9Var;
        bc9 adapter;
        int i;
        tb9 tb9Var2;
        if (this.S > 0 && A1() && (adapter = (tb9Var = this.V).getAdapter()) != null) {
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
                        tb9Var2 = tb9Var;
                    } else {
                        int d = adapter.d(i3);
                        SparseArray sparseArray = this.Q;
                        yc9 yc9Var = (yc9) sparseArray.get(d, null);
                        if (yc9Var == null) {
                            yc9Var = adapter.a(tb9Var, d);
                            View view = yc9Var.a;
                            sparseArray.put(d, yc9Var);
                            if (view.getLayoutParams() == null) {
                                view.setLayoutParams(n());
                            }
                        }
                        View view2 = yc9Var.a;
                        if (this.W) {
                            adapter.t(yc9Var, i3);
                        }
                        kc9 kc9Var = (kc9) view2.getLayoutParams();
                        tb9Var2 = tb9Var;
                        view2.measure(jc9.s(d(), this.T, this.k, D() + C() + ((ViewGroup.MarginLayoutParams) kc9Var).leftMargin + ((ViewGroup.MarginLayoutParams) kc9Var).rightMargin, ((ViewGroup.MarginLayoutParams) kc9Var).width), jc9.s(this.X, this.S, this.l, B() + E() + ((ViewGroup.MarginLayoutParams) kc9Var).topMargin + ((ViewGroup.MarginLayoutParams) kc9Var).bottomMargin, ((ViewGroup.MarginLayoutParams) kc9Var).height));
                        i5 += view2.getMeasuredHeight();
                        if (i5 >= (this.S - i) - tb9Var2.getPaddingBottom()) {
                            break;
                        }
                        z2 = false;
                    }
                    i3++;
                    tb9Var = tb9Var2;
                    z = true;
                } else {
                    tb9Var2 = tb9Var;
                    break;
                }
            }
            this.R = Math.max(0, ((this.S - i5) - i) - tb9Var2.getPaddingBottom());
        }
    }

    public qf4(int i, int i2, tb9 tb9Var) {
        super(i);
        this.Q = new SparseArray();
        this.R = -1;
        this.W = true;
        this.X = true;
        this.V = tb9Var;
        this.U = i2;
    }
}
