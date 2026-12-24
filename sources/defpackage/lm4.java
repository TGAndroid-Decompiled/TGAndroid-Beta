package defpackage;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
public class lm4 extends ai5 {
    public final SparseArray Q;
    public int R;
    public int S;
    public int T;
    public final int U;
    public final uo9 V;
    public boolean W;
    public boolean X;

    public lm4(int i, hl5 hl5Var) {
        super(i, false);
        this.Q = new SparseArray();
        this.R = -1;
        this.W = true;
        this.X = true;
        this.V = hl5Var;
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
    public final void c0(em2 em2Var, sp9 sp9Var, int i, int i2) {
        int i3 = this.S;
        this.T = View.MeasureSpec.getSize(i);
        int size = View.MeasureSpec.getSize(i2);
        this.S = size;
        if (i3 != size) {
            z1();
        }
        super.c0(em2Var, sp9Var, i, i2);
    }

    @Override
    public final boolean e() {
        return this.X;
    }

    @Override
    public final void v1(int i, View view, boolean z) {
        if (this.V.J(view).b() == A() - 1) {
            ((ViewGroup.MarginLayoutParams) ((hp9) view.getLayoutParams())).height = Math.max(this.R, 0);
        }
        super.v1(i, view, z);
    }

    public final void z1() {
        uo9 uo9Var;
        zo9 adapter;
        int i;
        uo9 uo9Var2;
        if (this.S > 0 && A1() && (adapter = (uo9Var = this.V).getAdapter()) != null) {
            int i2 = this.J;
            boolean z = true;
            int b = adapter.b() - 1;
            zq zqVar = this.O;
            boolean z2 = true;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            while (true) {
                i = this.U;
                if (i3 < b) {
                    int i6 = zqVar.i(i3);
                    i4 += i6;
                    if (i6 == i2 || i4 > i2) {
                        z2 = z;
                        i4 = i6;
                    }
                    if (!z2) {
                        uo9Var2 = uo9Var;
                    } else {
                        int d = adapter.d(i3);
                        SparseArray sparseArray = this.Q;
                        vp9 vp9Var = (vp9) sparseArray.get(d, null);
                        if (vp9Var == null) {
                            vp9Var = adapter.a(uo9Var, d);
                            View view = vp9Var.a;
                            sparseArray.put(d, vp9Var);
                            if (view.getLayoutParams() == null) {
                                view.setLayoutParams(n());
                            }
                        }
                        View view2 = vp9Var.a;
                        if (this.W) {
                            adapter.t(vp9Var, i3);
                        }
                        hp9 hp9Var = (hp9) view2.getLayoutParams();
                        uo9Var2 = uo9Var;
                        view2.measure(gp9.s(d(), this.T, this.k, D() + C() + ((ViewGroup.MarginLayoutParams) hp9Var).leftMargin + ((ViewGroup.MarginLayoutParams) hp9Var).rightMargin, ((ViewGroup.MarginLayoutParams) hp9Var).width), gp9.s(this.X, this.S, this.l, B() + E() + ((ViewGroup.MarginLayoutParams) hp9Var).topMargin + ((ViewGroup.MarginLayoutParams) hp9Var).bottomMargin, ((ViewGroup.MarginLayoutParams) hp9Var).height));
                        i5 += view2.getMeasuredHeight();
                        if (i5 >= (this.S - i) - uo9Var2.getPaddingBottom()) {
                            break;
                        }
                        z2 = false;
                    }
                    i3++;
                    uo9Var = uo9Var2;
                    z = true;
                } else {
                    uo9Var2 = uo9Var;
                    break;
                }
            }
            this.R = Math.max(0, ((this.S - i5) - i) - uo9Var2.getPaddingBottom());
        }
    }

    public lm4(int i, int i2, uo9 uo9Var) {
        super(i);
        this.Q = new SparseArray();
        this.R = -1;
        this.W = true;
        this.X = true;
        this.V = uo9Var;
        this.U = i2;
    }
}
