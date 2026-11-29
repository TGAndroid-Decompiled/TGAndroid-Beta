package defpackage;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
public class ve4 extends m75 {
    public final SparseArray Q;
    public int R;
    public int S;
    public int T;
    public final int U;
    public final u99 V;
    public boolean W;
    public boolean X;

    public ve4(int i, la5 la5Var) {
        super(i, false);
        this.Q = new SparseArray();
        this.R = -1;
        this.W = true;
        this.X = true;
        this.V = la5Var;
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
    public final void c0(vi2 vi2Var, ua9 ua9Var, int i, int i2) {
        int i3 = this.S;
        this.T = View.MeasureSpec.getSize(i);
        int size = View.MeasureSpec.getSize(i2);
        this.S = size;
        if (i3 != size) {
            z1();
        }
        super.c0(vi2Var, ua9Var, i, i2);
    }

    @Override
    public final boolean e() {
        return this.X;
    }

    @Override
    public final void v1(int i, View view, boolean z) {
        if (this.V.H(view).b() == A() - 1) {
            ((ViewGroup.MarginLayoutParams) ((ja9) view.getLayoutParams())).height = Math.max(this.R, 0);
        }
        super.v1(i, view, z);
    }

    public final void z1() {
        u99 u99Var;
        aa9 adapter;
        int i;
        u99 u99Var2;
        if (this.S > 0 && A1() && (adapter = (u99Var = this.V).getAdapter()) != null) {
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
                        u99Var2 = u99Var;
                    } else {
                        int d = adapter.d(i3);
                        SparseArray sparseArray = this.Q;
                        xa9 xa9Var = (xa9) sparseArray.get(d, null);
                        if (xa9Var == null) {
                            xa9Var = adapter.a(u99Var, d);
                            View view = xa9Var.a;
                            sparseArray.put(d, xa9Var);
                            if (view.getLayoutParams() == null) {
                                view.setLayoutParams(n());
                            }
                        }
                        View view2 = xa9Var.a;
                        if (this.W) {
                            adapter.t(xa9Var, i3);
                        }
                        ja9 ja9Var = (ja9) view2.getLayoutParams();
                        u99Var2 = u99Var;
                        view2.measure(ia9.s(d(), this.T, this.k, D() + C() + ((ViewGroup.MarginLayoutParams) ja9Var).leftMargin + ((ViewGroup.MarginLayoutParams) ja9Var).rightMargin, ((ViewGroup.MarginLayoutParams) ja9Var).width), ia9.s(this.X, this.S, this.l, B() + E() + ((ViewGroup.MarginLayoutParams) ja9Var).topMargin + ((ViewGroup.MarginLayoutParams) ja9Var).bottomMargin, ((ViewGroup.MarginLayoutParams) ja9Var).height));
                        i5 += view2.getMeasuredHeight();
                        if (i5 >= (this.S - i) - u99Var2.getPaddingBottom()) {
                            break;
                        }
                        z2 = false;
                    }
                    i3++;
                    u99Var = u99Var2;
                    z = true;
                } else {
                    u99Var2 = u99Var;
                    break;
                }
            }
            this.R = Math.max(0, ((this.S - i5) - i) - u99Var2.getPaddingBottom());
        }
    }

    public ve4(int i, int i2, u99 u99Var) {
        super(i);
        this.Q = new SparseArray();
        this.R = -1;
        this.W = true;
        this.X = true;
        this.V = u99Var;
        this.U = i2;
    }
}
