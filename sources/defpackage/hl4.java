package defpackage;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
public class hl4 extends tg5 {
    public final SparseArray Q;
    public int R;
    public int S;
    public int T;
    public final int U;
    public final bn9 V;
    public boolean W;
    public boolean X;

    public hl4(int i, zj5 zj5Var) {
        super(i, false);
        this.Q = new SparseArray();
        this.R = -1;
        this.W = true;
        this.X = true;
        this.V = zj5Var;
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
    public final void c0(bl2 bl2Var, zn9 zn9Var, int i, int i2) {
        int i3 = this.S;
        this.T = View.MeasureSpec.getSize(i);
        int size = View.MeasureSpec.getSize(i2);
        this.S = size;
        if (i3 != size) {
            z1();
        }
        super.c0(bl2Var, zn9Var, i, i2);
    }

    @Override
    public final boolean e() {
        return this.X;
    }

    @Override
    public final void v1(int i, View view, boolean z) {
        if (this.V.J(view).b() == A() - 1) {
            ((ViewGroup.MarginLayoutParams) ((on9) view.getLayoutParams())).height = Math.max(this.R, 0);
        }
        super.v1(i, view, z);
    }

    public final void z1() {
        bn9 bn9Var;
        gn9 adapter;
        int i;
        bn9 bn9Var2;
        if (this.S > 0 && A1() && (adapter = (bn9Var = this.V).getAdapter()) != null) {
            int i2 = this.J;
            boolean z = true;
            int b = adapter.b() - 1;
            zp zpVar = this.O;
            boolean z2 = true;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            while (true) {
                i = this.U;
                if (i3 < b) {
                    int i6 = zpVar.i(i3);
                    i4 += i6;
                    if (i6 == i2 || i4 > i2) {
                        z2 = z;
                        i4 = i6;
                    }
                    if (!z2) {
                        bn9Var2 = bn9Var;
                    } else {
                        int d = adapter.d(i3);
                        SparseArray sparseArray = this.Q;
                        co9 co9Var = (co9) sparseArray.get(d, null);
                        if (co9Var == null) {
                            co9Var = adapter.a(bn9Var, d);
                            View view = co9Var.a;
                            sparseArray.put(d, co9Var);
                            if (view.getLayoutParams() == null) {
                                view.setLayoutParams(n());
                            }
                        }
                        View view2 = co9Var.a;
                        if (this.W) {
                            adapter.t(co9Var, i3);
                        }
                        on9 on9Var = (on9) view2.getLayoutParams();
                        bn9Var2 = bn9Var;
                        view2.measure(nn9.s(d(), this.T, this.k, D() + C() + ((ViewGroup.MarginLayoutParams) on9Var).leftMargin + ((ViewGroup.MarginLayoutParams) on9Var).rightMargin, ((ViewGroup.MarginLayoutParams) on9Var).width), nn9.s(this.X, this.S, this.l, B() + E() + ((ViewGroup.MarginLayoutParams) on9Var).topMargin + ((ViewGroup.MarginLayoutParams) on9Var).bottomMargin, ((ViewGroup.MarginLayoutParams) on9Var).height));
                        i5 += view2.getMeasuredHeight();
                        if (i5 >= (this.S - i) - bn9Var2.getPaddingBottom()) {
                            break;
                        }
                        z2 = false;
                    }
                    i3++;
                    bn9Var = bn9Var2;
                    z = true;
                } else {
                    bn9Var2 = bn9Var;
                    break;
                }
            }
            this.R = Math.max(0, ((this.S - i5) - i) - bn9Var2.getPaddingBottom());
        }
    }

    public hl4(int i, int i2, bn9 bn9Var) {
        super(i);
        this.Q = new SparseArray();
        this.R = -1;
        this.W = true;
        this.X = true;
        this.V = bn9Var;
        this.U = i2;
    }
}
