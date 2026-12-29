package defpackage;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
public class mi4 extends pd5 {
    public final SparseArray Q;
    public int R;
    public int S;
    public int T;
    public final int U;
    public final ch9 V;
    public boolean W;
    public boolean X;

    public mi4(int i, qx qxVar) {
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
    public final void c0(jj2 jj2Var, zh9 zh9Var, int i, int i2) {
        int i3 = this.S;
        this.T = View.MeasureSpec.getSize(i);
        int size = View.MeasureSpec.getSize(i2);
        this.S = size;
        if (i3 != size) {
            z1();
        }
        super.c0(jj2Var, zh9Var, i, i2);
    }

    @Override
    public final boolean e() {
        return this.X;
    }

    @Override
    public final void v1(int i, View view, boolean z) {
        if (this.V.J(view).b() == A() - 1) {
            ((ViewGroup.MarginLayoutParams) ((oh9) view.getLayoutParams())).height = Math.max(this.R, 0);
        }
        super.v1(i, view, z);
    }

    public final void z1() {
        ch9 ch9Var;
        gh9 adapter;
        int i;
        ch9 ch9Var2;
        if (this.S > 0 && A1() && (adapter = (ch9Var = this.V).getAdapter()) != null) {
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
                        ch9Var2 = ch9Var;
                    } else {
                        int d = adapter.d(i3);
                        SparseArray sparseArray = this.Q;
                        ci9 ci9Var = (ci9) sparseArray.get(d, null);
                        if (ci9Var == null) {
                            ci9Var = adapter.a(ch9Var, d);
                            View view = ci9Var.a;
                            sparseArray.put(d, ci9Var);
                            if (view.getLayoutParams() == null) {
                                view.setLayoutParams(n());
                            }
                        }
                        View view2 = ci9Var.a;
                        if (this.W) {
                            adapter.t(ci9Var, i3);
                        }
                        oh9 oh9Var = (oh9) view2.getLayoutParams();
                        ch9Var2 = ch9Var;
                        view2.measure(nh9.s(d(), this.T, this.k, D() + C() + ((ViewGroup.MarginLayoutParams) oh9Var).leftMargin + ((ViewGroup.MarginLayoutParams) oh9Var).rightMargin, ((ViewGroup.MarginLayoutParams) oh9Var).width), nh9.s(this.X, this.S, this.l, B() + E() + ((ViewGroup.MarginLayoutParams) oh9Var).topMargin + ((ViewGroup.MarginLayoutParams) oh9Var).bottomMargin, ((ViewGroup.MarginLayoutParams) oh9Var).height));
                        i5 += view2.getMeasuredHeight();
                        if (i5 >= (this.S - i) - ch9Var2.getPaddingBottom()) {
                            break;
                        }
                        z2 = false;
                    }
                    i3++;
                    ch9Var = ch9Var2;
                    z = true;
                } else {
                    ch9Var2 = ch9Var;
                    break;
                }
            }
            this.R = Math.max(0, ((this.S - i5) - i) - ch9Var2.getPaddingBottom());
        }
    }

    public mi4(int i, int i2, ch9 ch9Var) {
        super(i);
        this.Q = new SparseArray();
        this.R = -1;
        this.W = true;
        this.X = true;
        this.V = ch9Var;
        this.U = i2;
    }
}
