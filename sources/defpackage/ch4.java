package defpackage;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
public class ch4 extends gb5 {
    public final SparseArray Q;
    public int R;
    public int S;
    public int T;
    public final int U;
    public final ye9 V;
    public boolean W;
    public boolean X;

    public ch4(int i, ge5 ge5Var) {
        super(i, false);
        this.Q = new SparseArray();
        this.R = -1;
        this.W = true;
        this.X = true;
        this.V = ge5Var;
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
    public final void c0(mj2 mj2Var, wf9 wf9Var, int i, int i2) {
        int i3 = this.S;
        this.T = View.MeasureSpec.getSize(i);
        int size = View.MeasureSpec.getSize(i2);
        this.S = size;
        if (i3 != size) {
            z1();
        }
        super.c0(mj2Var, wf9Var, i, i2);
    }

    @Override
    public final boolean e() {
        return this.X;
    }

    @Override
    public final void v1(int i, View view, boolean z) {
        if (this.V.H(view).b() == A() - 1) {
            ((ViewGroup.MarginLayoutParams) ((lf9) view.getLayoutParams())).height = Math.max(this.R, 0);
        }
        super.v1(i, view, z);
    }

    public final void z1() {
        ye9 ye9Var;
        df9 adapter;
        int i;
        ye9 ye9Var2;
        if (this.S > 0 && A1() && (adapter = (ye9Var = this.V).getAdapter()) != null) {
            int i2 = this.J;
            boolean z = true;
            int b = adapter.b() - 1;
            xp xpVar = this.O;
            boolean z2 = true;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            while (true) {
                i = this.U;
                if (i3 < b) {
                    int i6 = xpVar.i(i3);
                    i4 += i6;
                    if (i6 == i2 || i4 > i2) {
                        z2 = z;
                        i4 = i6;
                    }
                    if (!z2) {
                        ye9Var2 = ye9Var;
                    } else {
                        int d = adapter.d(i3);
                        SparseArray sparseArray = this.Q;
                        zf9 zf9Var = (zf9) sparseArray.get(d, null);
                        if (zf9Var == null) {
                            zf9Var = adapter.a(ye9Var, d);
                            View view = zf9Var.a;
                            sparseArray.put(d, zf9Var);
                            if (view.getLayoutParams() == null) {
                                view.setLayoutParams(n());
                            }
                        }
                        View view2 = zf9Var.a;
                        if (this.W) {
                            adapter.t(zf9Var, i3);
                        }
                        lf9 lf9Var = (lf9) view2.getLayoutParams();
                        ye9Var2 = ye9Var;
                        view2.measure(kf9.s(d(), this.T, this.k, D() + C() + ((ViewGroup.MarginLayoutParams) lf9Var).leftMargin + ((ViewGroup.MarginLayoutParams) lf9Var).rightMargin, ((ViewGroup.MarginLayoutParams) lf9Var).width), kf9.s(this.X, this.S, this.l, B() + E() + ((ViewGroup.MarginLayoutParams) lf9Var).topMargin + ((ViewGroup.MarginLayoutParams) lf9Var).bottomMargin, ((ViewGroup.MarginLayoutParams) lf9Var).height));
                        i5 += view2.getMeasuredHeight();
                        if (i5 >= (this.S - i) - ye9Var2.getPaddingBottom()) {
                            break;
                        }
                        z2 = false;
                    }
                    i3++;
                    ye9Var = ye9Var2;
                    z = true;
                } else {
                    ye9Var2 = ye9Var;
                    break;
                }
            }
            this.R = Math.max(0, ((this.S - i5) - i) - ye9Var2.getPaddingBottom());
        }
    }

    public ch4(int i, int i2, ye9 ye9Var) {
        super(i);
        this.Q = new SparseArray();
        this.R = -1;
        this.W = true;
        this.X = true;
        this.V = ye9Var;
        this.U = i2;
    }
}
