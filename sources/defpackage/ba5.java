package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;
public class ba5 extends l96 {
    public boolean I;
    public int J;
    public int[] K;
    public View[] L;
    public final SparseIntArray M;
    public final SparseIntArray N;
    public qp O;
    public final Rect P;

    public ba5(int i) {
        this.I = false;
        this.J = -1;
        this.M = new SparseIntArray();
        this.N = new SparseIntArray();
        this.O = new ef3((byte) 1);
        this.P = new Rect();
        x1(i);
    }

    @Override
    public int H(ij2 ij2Var, bf9 bf9Var) {
        if (!this.o) {
            return this.J;
        }
        if (bf9Var.b() < 1) {
            return 0;
        }
        return s1(bf9Var.b() - 1, ij2Var, bf9Var) + 1;
    }

    @Override
    public final View P0(ij2 ij2Var, bf9 bf9Var, int i, int i2, int i3) {
        int i4;
        F0();
        int j = this.q.j();
        int f = this.q.f();
        if (i2 > i) {
            i4 = 1;
        } else {
            i4 = -1;
        }
        View view = null;
        View view2 = null;
        while (i != i2) {
            View q = q(i);
            int G = pe9.G(q);
            if (G >= 0 && G < i3 && t1(G, ij2Var, bf9Var) == 0) {
                if (((qe9) q.getLayoutParams()).a.j()) {
                    if (view2 == null) {
                        view2 = q;
                    }
                } else if (this.q.d(q) < f && this.q.a(q) >= j) {
                    return q;
                } else {
                    if (view == null) {
                        view = q;
                    }
                }
            }
            i += i4;
        }
        if (view != null) {
            return view;
        }
        return view2;
    }

    @Override
    public final android.view.View Q(android.view.View r23, int r24, defpackage.ij2 r25, defpackage.bf9 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ba5.Q(android.view.View, int, ij2, bf9):android.view.View");
    }

    @Override
    public void S(ij2 ij2Var, bf9 bf9Var, View view, v4 v4Var) {
        boolean z;
        boolean z2;
        AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof aa5)) {
            T(view, v4Var);
            return;
        }
        aa5 aa5Var = (aa5) layoutParams;
        int s1 = s1(aa5Var.b(), ij2Var, bf9Var);
        boolean z3 = this.o;
        int i = aa5Var.e;
        int i2 = aa5Var.f;
        if (!z3) {
            int i3 = this.J;
            if (i3 > 1 && i2 == i3) {
                z2 = true;
            } else {
                z2 = false;
            }
            accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(i, i2, s1, 1, z2, false));
            return;
        }
        int i4 = this.J;
        if (i4 > 1 && i2 == i4) {
            z = true;
        } else {
            z = false;
        }
        accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(s1, 1, i, i2, z, false));
    }

    @Override
    public void U(RecyclerView recyclerView, int i, int i2) {
        this.O.j();
        ((SparseIntArray) this.O.b).clear();
    }

    @Override
    public void V(RecyclerView recyclerView) {
        this.O.j();
        ((SparseIntArray) this.O.b).clear();
    }

    @Override
    public void W(RecyclerView recyclerView, int i, int i2) {
        this.O.j();
        ((SparseIntArray) this.O.b).clear();
    }

    @Override
    public void X(RecyclerView recyclerView, int i, int i2) {
        this.O.j();
        ((SparseIntArray) this.O.b).clear();
    }

    @Override
    public void Y0(defpackage.ij2 r18, defpackage.bf9 r19, defpackage.j96 r20, defpackage.i96 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ba5.Y0(ij2, bf9, j96, i96):void");
    }

    @Override
    public void Z(RecyclerView recyclerView, int i, int i2, Object obj) {
        this.O.j();
        ((SparseIntArray) this.O.b).clear();
    }

    @Override
    public final void Z0(ij2 ij2Var, bf9 bf9Var, h96 h96Var, int i) {
        boolean z;
        y1();
        if (bf9Var.b() > 0 && !bf9Var.g) {
            if (i == 1) {
                z = true;
            } else {
                z = false;
            }
            int t1 = t1(h96Var.b, ij2Var, bf9Var);
            if (z) {
                while (t1 > 0) {
                    int i2 = h96Var.b;
                    if (i2 <= 0) {
                        break;
                    }
                    int i3 = i2 - 1;
                    h96Var.b = i3;
                    t1 = t1(i3, ij2Var, bf9Var);
                }
            } else {
                int b = bf9Var.b() - 1;
                int i4 = h96Var.b;
                while (i4 < b) {
                    int i5 = i4 + 1;
                    int t12 = t1(i5, ij2Var, bf9Var);
                    if (t12 <= t1) {
                        break;
                    }
                    i4 = i5;
                    t1 = t12;
                }
                h96Var.b = i4;
            }
        }
        q1();
    }

    @Override
    public void a0(ij2 ij2Var, bf9 bf9Var) {
        boolean z = bf9Var.g;
        SparseIntArray sparseIntArray = this.N;
        SparseIntArray sparseIntArray2 = this.M;
        if (z) {
            int r = r();
            for (int i = 0; i < r; i++) {
                aa5 aa5Var = (aa5) q(i).getLayoutParams();
                int b = aa5Var.b();
                sparseIntArray2.put(b, aa5Var.f);
                sparseIntArray.put(b, aa5Var.e);
            }
        }
        super.a0(ij2Var, bf9Var);
        sparseIntArray2.clear();
        sparseIntArray.clear();
    }

    @Override
    public final void b0(bf9 bf9Var) {
        super.b0(bf9Var);
        this.I = false;
    }

    @Override
    public final boolean f(qe9 qe9Var) {
        return qe9Var instanceof aa5;
    }

    @Override
    public final int h(bf9 bf9Var) {
        return B0(bf9Var);
    }

    @Override
    public final int i(bf9 bf9Var) {
        return C0(bf9Var);
    }

    @Override
    public int k(bf9 bf9Var) {
        return B0(bf9Var);
    }

    @Override
    public final void k1(boolean z) {
        throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
    }

    @Override
    public int l(bf9 bf9Var) {
        return C0(bf9Var);
    }

    @Override
    public final int l0(int i, ij2 ij2Var, bf9 bf9Var) {
        y1();
        q1();
        return super.l0(i, ij2Var, bf9Var);
    }

    @Override
    public final qe9 n() {
        if (!this.o) {
            return new aa5(-2, -1);
        }
        return new aa5(-1, -2);
    }

    @Override
    public int n0(int i, ij2 ij2Var, bf9 bf9Var) {
        y1();
        q1();
        return super.n0(i, ij2Var, bf9Var);
    }

    @Override
    public final qe9 o(Context context, AttributeSet attributeSet) {
        ?? qe9Var = new qe9(context, attributeSet);
        qe9Var.e = -1;
        qe9Var.f = 0;
        return qe9Var;
    }

    public final void o1(int i, ij2 ij2Var, bf9 bf9Var, boolean z) {
        int i2;
        int i3;
        int i4;
        int i5 = 0;
        if (z) {
            i4 = 1;
            i3 = i;
            i2 = 0;
        } else {
            i2 = i - 1;
            i3 = -1;
            i4 = -1;
        }
        while (i2 != i3) {
            View view = this.L[i2];
            aa5 aa5Var = (aa5) view.getLayoutParams();
            int u1 = u1(((qe9) view.getLayoutParams()).b(), ij2Var, bf9Var);
            aa5Var.f = u1;
            aa5Var.e = i5;
            i5 += u1;
            i2 += i4;
        }
    }

    @Override
    public final qe9 p(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ?? qe9Var = new qe9((ViewGroup.MarginLayoutParams) layoutParams);
            qe9Var.e = -1;
            qe9Var.f = 0;
            return qe9Var;
        }
        ?? qe9Var2 = new qe9(layoutParams);
        qe9Var2.e = -1;
        qe9Var2.f = 0;
        return qe9Var2;
    }

    public int[] p1(int i, int i2, int[] iArr) {
        int i3;
        if (iArr == null || iArr.length != i + 1 || iArr[iArr.length - 1] != i2) {
            iArr = new int[i + 1];
        }
        int i4 = 0;
        iArr[0] = 0;
        int i5 = i2 / i;
        int i6 = i2 % i;
        int i7 = 0;
        for (int i8 = 1; i8 <= i; i8++) {
            i4 += i6;
            if (i4 > 0 && i - i4 < i6) {
                i3 = i5 + 1;
                i4 -= i;
            } else {
                i3 = i5;
            }
            i7 += i3;
            iArr[i8] = i7;
        }
        return iArr;
    }

    @Override
    public final void q0(Rect rect, int i, int i2) {
        int g;
        int g2;
        if (this.K == null) {
            super.q0(rect, i, i2);
        }
        int D = D() + C();
        int B = B() + E();
        if (this.o) {
            int height = rect.height() + B;
            RecyclerView recyclerView = this.b;
            WeakHashMap weakHashMap = gpc.a;
            g2 = pe9.g(i2, height, recyclerView.getMinimumHeight());
            int[] iArr = this.K;
            g = pe9.g(i, iArr[iArr.length - 1] + D, this.b.getMinimumWidth());
        } else {
            int width = rect.width() + D;
            RecyclerView recyclerView2 = this.b;
            WeakHashMap weakHashMap2 = gpc.a;
            g = pe9.g(i, width, recyclerView2.getMinimumWidth());
            int[] iArr2 = this.K;
            g2 = pe9.g(i2, iArr2[iArr2.length - 1] + B, this.b.getMinimumHeight());
        }
        this.b.setMeasuredDimension(g, g2);
    }

    public final void q1() {
        View[] viewArr = this.L;
        if (viewArr != null && viewArr.length == this.J) {
            return;
        }
        this.L = new View[this.J];
    }

    public final int r1(int i, int i2) {
        if (this.o && X0()) {
            int[] iArr = this.K;
            int i3 = this.J - i;
            return iArr[i3] - iArr[i3 - i2];
        }
        int[] iArr2 = this.K;
        return iArr2[i2 + i] - iArr2[i];
    }

    public final int s1(int i, ij2 ij2Var, bf9 bf9Var) {
        if (!bf9Var.g) {
            return this.O.g(i, this.J);
        }
        int b = ij2Var.b(i);
        if (b == -1) {
            Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i);
            return 0;
        }
        return this.O.g(b, this.J);
    }

    public final int t1(int i, ij2 ij2Var, bf9 bf9Var) {
        if (!bf9Var.g) {
            return this.O.h(i, this.J);
        }
        int i2 = this.N.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        int b = ij2Var.b(i);
        if (b == -1) {
            Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
            return 0;
        }
        return this.O.h(b, this.J);
    }

    @Override
    public int u(ij2 ij2Var, bf9 bf9Var) {
        if (this.o) {
            return this.J;
        }
        if (bf9Var.b() < 1) {
            return 0;
        }
        return s1(bf9Var.b() - 1, ij2Var, bf9Var) + 1;
    }

    public final int u1(int i, ij2 ij2Var, bf9 bf9Var) {
        if (!bf9Var.g) {
            return this.O.i(i);
        }
        int i2 = this.M.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        int b = ij2Var.b(i);
        if (b == -1) {
            Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
            return 1;
        }
        return this.O.i(b);
    }

    public void v1(int i, View view, boolean z) {
        int i2;
        int i3;
        aa5 aa5Var = (aa5) view.getLayoutParams();
        Rect rect = aa5Var.b;
        int i4 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) aa5Var).topMargin + ((ViewGroup.MarginLayoutParams) aa5Var).bottomMargin;
        int i5 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) aa5Var).leftMargin + ((ViewGroup.MarginLayoutParams) aa5Var).rightMargin;
        int r1 = r1(aa5Var.e, aa5Var.f);
        if (this.o) {
            i3 = pe9.s(false, r1, i, i5, ((ViewGroup.MarginLayoutParams) aa5Var).width);
            i2 = pe9.s(true, this.q.k(), this.l, i4, ((ViewGroup.MarginLayoutParams) aa5Var).height);
        } else {
            int s = pe9.s(false, r1, i, i4, ((ViewGroup.MarginLayoutParams) aa5Var).height);
            int s2 = pe9.s(true, this.q.k(), this.k, i5, ((ViewGroup.MarginLayoutParams) aa5Var).width);
            i2 = s;
            i3 = s2;
        }
        w1(i3, i2, view, z);
    }

    public final void w1(int i, int i2, View view, boolean z) {
        boolean t0;
        qe9 qe9Var = (qe9) view.getLayoutParams();
        if (z) {
            if (this.g && pe9.M(view.getMeasuredWidth(), i, ((ViewGroup.MarginLayoutParams) qe9Var).width) && pe9.M(view.getMeasuredHeight(), i2, ((ViewGroup.MarginLayoutParams) qe9Var).height)) {
                t0 = false;
            } else {
                t0 = true;
            }
        } else {
            t0 = t0(view, i, i2, qe9Var);
        }
        if (t0) {
            view.measure(i, i2);
        }
    }

    @Override
    public boolean x0() {
        if (this.B == null && !this.I) {
            return true;
        }
        return false;
    }

    public final void x1(int i) {
        if (i == this.J) {
            return;
        }
        this.I = true;
        if (i >= 1) {
            this.J = i;
            this.O.j();
            k0();
            return;
        }
        eg6.i(to9.k(i, "Span count should be at least 1. Provided "));
    }

    public final void y1() {
        int B;
        int E;
        if (this.o) {
            B = this.m - D();
            E = C();
        } else {
            B = this.n - B();
            E = E();
        }
        int i = B - E;
        this.K = p1(this.J, i, this.K);
    }

    @Override
    public final void z0(bf9 bf9Var, j96 j96Var, io ioVar) {
        int i = this.J;
        for (int i2 = 0; i2 < this.J && j96Var.b(bf9Var) && i > 0; i2++) {
            int i3 = j96Var.d;
            ioVar.b(i3, Math.max(0, j96Var.g));
            i -= this.O.i(i3);
            j96Var.d += j96Var.e;
        }
    }

    public ba5(int i, boolean z) {
        super(1, z);
        this.I = false;
        this.J = -1;
        this.M = new SparseIntArray();
        this.N = new SparseIntArray();
        this.O = new ef3((byte) 1);
        this.P = new Rect();
        x1(i);
    }
}
