package defpackage;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
public class li4 extends nd5 {
    public final SparseArray Q;
    public int R;
    public int S;
    public int T;
    public final int U;
    public final kf9 V;
    public boolean W;
    public boolean X;

    public li4(int i, qx qxVar) {
        super(i, false);
        this.Q = new SparseArray();
        this.R = -1;
        this.W = true;
        this.X = true;
        this.V = qxVar;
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
    public final void c0(ij2 ij2Var, hg9 hg9Var, int i, int i2) {
        int i3 = this.S;
        this.T = View.MeasureSpec.getSize(i);
        int size = View.MeasureSpec.getSize(i2);
        this.S = size;
        if (i3 != size) {
            z1();
        }
        super.c0(ij2Var, hg9Var, i, i2);
    }

    @Override
    public final boolean e() {
        return this.X;
    }

    @Override
    public final void v1(int i, View view, boolean z) {
        if (this.V.J(view).b() == A() - 1) {
            ((ViewGroup.MarginLayoutParams) ((wf9) view.getLayoutParams())).height = Math.max(this.R, 0);
        }
        super.v1(i, view, z);
    }

    public final void z1() {
        kf9 kf9Var;
        of9 adapter;
        int i;
        kf9 kf9Var2;
        if (this.S > 0 && A1() && (adapter = (kf9Var = this.V).getAdapter()) != null) {
            int i2 = this.J;
            boolean z = true;
            int b = adapter.b() - 1;
            kq kqVar = this.O;
            boolean z2 = true;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            while (true) {
                i = this.U;
                if (i3 < b) {
                    int i6 = kqVar.i(i3);
                    i4 += i6;
                    if (i6 == i2 || i4 > i2) {
                        z2 = z;
                        i4 = i6;
                    }
                    if (!z2) {
                        kf9Var2 = kf9Var;
                    } else {
                        int d = adapter.d(i3);
                        SparseArray sparseArray = this.Q;
                        kg9 kg9Var = (kg9) sparseArray.get(d, null);
                        if (kg9Var == null) {
                            kg9Var = adapter.a(kf9Var, d);
                            View view = kg9Var.a;
                            sparseArray.put(d, kg9Var);
                            if (view.getLayoutParams() == null) {
                                view.setLayoutParams(n());
                            }
                        }
                        View view2 = kg9Var.a;
                        if (this.W) {
                            adapter.t(kg9Var, i3);
                        }
                        wf9 wf9Var = (wf9) view2.getLayoutParams();
                        kf9Var2 = kf9Var;
                        view2.measure(vf9.s(d(), this.T, this.k, D() + C() + ((ViewGroup.MarginLayoutParams) wf9Var).leftMargin + ((ViewGroup.MarginLayoutParams) wf9Var).rightMargin, ((ViewGroup.MarginLayoutParams) wf9Var).width), vf9.s(this.X, this.S, this.l, B() + E() + ((ViewGroup.MarginLayoutParams) wf9Var).topMargin + ((ViewGroup.MarginLayoutParams) wf9Var).bottomMargin, ((ViewGroup.MarginLayoutParams) wf9Var).height));
                        i5 += view2.getMeasuredHeight();
                        if (i5 >= (this.S - i) - kf9Var2.getPaddingBottom()) {
                            break;
                        }
                        z2 = false;
                    }
                    i3++;
                    kf9Var = kf9Var2;
                    z = true;
                } else {
                    kf9Var2 = kf9Var;
                    break;
                }
            }
            this.R = Math.max(0, ((this.S - i5) - i) - kf9Var2.getPaddingBottom());
        }
    }

    public li4(int i, int i2, kf9 kf9Var) {
        super(i);
        this.Q = new SparseArray();
        this.R = -1;
        this.W = true;
        this.X = true;
        this.V = kf9Var;
        this.U = i2;
    }
}
