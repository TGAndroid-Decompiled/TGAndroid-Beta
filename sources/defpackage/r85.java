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
public class r85 extends a86 {
    public boolean I;
    public int J;
    public int[] K;
    public View[] L;
    public final SparseIntArray M;
    public final SparseIntArray N;
    public xo O;
    public final Rect P;

    public r85(int i) {
        this.I = false;
        this.J = -1;
        this.M = new SparseIntArray();
        this.N = new SparseIntArray();
        this.O = new fe3((byte) 1);
        this.P = new Rect();
        x1(i);
    }

    @Override
    public int H(qi2 qi2Var, wc9 wc9Var) {
        if (!this.o) {
            return this.J;
        }
        if (wc9Var.b() < 1) {
            return 0;
        }
        return s1(wc9Var.b() - 1, qi2Var, wc9Var) + 1;
    }

    @Override
    public final View P0(qi2 qi2Var, wc9 wc9Var, int i, int i2, int i3) {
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
            int G = kc9.G(q);
            if (G >= 0 && G < i3 && t1(G, qi2Var, wc9Var) == 0) {
                if (((lc9) q.getLayoutParams()).a.j()) {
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
    public final android.view.View Q(android.view.View r23, int r24, defpackage.qi2 r25, defpackage.wc9 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r85.Q(android.view.View, int, qi2, wc9):android.view.View");
    }

    @Override
    public void S(qi2 qi2Var, wc9 wc9Var, View view, v4 v4Var) {
        boolean z;
        boolean z2;
        AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof q85)) {
            T(view, v4Var);
            return;
        }
        q85 q85Var = (q85) layoutParams;
        int s1 = s1(q85Var.b(), qi2Var, wc9Var);
        boolean z3 = this.o;
        int i = q85Var.e;
        int i2 = q85Var.f;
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
    public void Y0(defpackage.qi2 r18, defpackage.wc9 r19, defpackage.y76 r20, defpackage.x76 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r85.Y0(qi2, wc9, y76, x76):void");
    }

    @Override
    public void Z(RecyclerView recyclerView, int i, int i2, Object obj) {
        this.O.j();
        ((SparseIntArray) this.O.b).clear();
    }

    @Override
    public final void Z0(qi2 qi2Var, wc9 wc9Var, w76 w76Var, int i) {
        boolean z;
        y1();
        if (wc9Var.b() > 0 && !wc9Var.g) {
            if (i == 1) {
                z = true;
            } else {
                z = false;
            }
            int t1 = t1(w76Var.b, qi2Var, wc9Var);
            if (z) {
                while (t1 > 0) {
                    int i2 = w76Var.b;
                    if (i2 <= 0) {
                        break;
                    }
                    int i3 = i2 - 1;
                    w76Var.b = i3;
                    t1 = t1(i3, qi2Var, wc9Var);
                }
            } else {
                int b = wc9Var.b() - 1;
                int i4 = w76Var.b;
                while (i4 < b) {
                    int i5 = i4 + 1;
                    int t12 = t1(i5, qi2Var, wc9Var);
                    if (t12 <= t1) {
                        break;
                    }
                    i4 = i5;
                    t1 = t12;
                }
                w76Var.b = i4;
            }
        }
        q1();
    }

    @Override
    public void a0(qi2 qi2Var, wc9 wc9Var) {
        boolean z = wc9Var.g;
        SparseIntArray sparseIntArray = this.N;
        SparseIntArray sparseIntArray2 = this.M;
        if (z) {
            int r = r();
            for (int i = 0; i < r; i++) {
                q85 q85Var = (q85) q(i).getLayoutParams();
                int b = q85Var.b();
                sparseIntArray2.put(b, q85Var.f);
                sparseIntArray.put(b, q85Var.e);
            }
        }
        super.a0(qi2Var, wc9Var);
        sparseIntArray2.clear();
        sparseIntArray.clear();
    }

    @Override
    public final void b0(wc9 wc9Var) {
        super.b0(wc9Var);
        this.I = false;
    }

    @Override
    public final boolean f(lc9 lc9Var) {
        return lc9Var instanceof q85;
    }

    @Override
    public final int h(wc9 wc9Var) {
        return B0(wc9Var);
    }

    @Override
    public final int i(wc9 wc9Var) {
        return C0(wc9Var);
    }

    @Override
    public int k(wc9 wc9Var) {
        return B0(wc9Var);
    }

    @Override
    public final void k1(boolean z) {
        throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
    }

    @Override
    public int l(wc9 wc9Var) {
        return C0(wc9Var);
    }

    @Override
    public final int l0(int i, qi2 qi2Var, wc9 wc9Var) {
        y1();
        q1();
        return super.l0(i, qi2Var, wc9Var);
    }

    @Override
    public final lc9 n() {
        if (!this.o) {
            return new q85(-2, -1);
        }
        return new q85(-1, -2);
    }

    @Override
    public int n0(int i, qi2 qi2Var, wc9 wc9Var) {
        y1();
        q1();
        return super.n0(i, qi2Var, wc9Var);
    }

    @Override
    public final lc9 o(Context context, AttributeSet attributeSet) {
        ?? lc9Var = new lc9(context, attributeSet);
        lc9Var.e = -1;
        lc9Var.f = 0;
        return lc9Var;
    }

    public final void o1(int i, qi2 qi2Var, wc9 wc9Var, boolean z) {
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
            q85 q85Var = (q85) view.getLayoutParams();
            int u1 = u1(((lc9) view.getLayoutParams()).b(), qi2Var, wc9Var);
            q85Var.f = u1;
            q85Var.e = i5;
            i5 += u1;
            i2 += i4;
        }
    }

    @Override
    public final lc9 p(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ?? lc9Var = new lc9((ViewGroup.MarginLayoutParams) layoutParams);
            lc9Var.e = -1;
            lc9Var.f = 0;
            return lc9Var;
        }
        ?? lc9Var2 = new lc9(layoutParams);
        lc9Var2.e = -1;
        lc9Var2.f = 0;
        return lc9Var2;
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
            WeakHashMap weakHashMap = pmc.a;
            g2 = kc9.g(i2, height, recyclerView.getMinimumHeight());
            int[] iArr = this.K;
            g = kc9.g(i, iArr[iArr.length - 1] + D, this.b.getMinimumWidth());
        } else {
            int width = rect.width() + D;
            RecyclerView recyclerView2 = this.b;
            WeakHashMap weakHashMap2 = pmc.a;
            g = kc9.g(i, width, recyclerView2.getMinimumWidth());
            int[] iArr2 = this.K;
            g2 = kc9.g(i2, iArr2[iArr2.length - 1] + B, this.b.getMinimumHeight());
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

    public final int s1(int i, qi2 qi2Var, wc9 wc9Var) {
        if (!wc9Var.g) {
            return this.O.g(i, this.J);
        }
        int b = qi2Var.b(i);
        if (b == -1) {
            Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i);
            return 0;
        }
        return this.O.g(b, this.J);
    }

    public final int t1(int i, qi2 qi2Var, wc9 wc9Var) {
        if (!wc9Var.g) {
            return this.O.h(i, this.J);
        }
        int i2 = this.N.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        int b = qi2Var.b(i);
        if (b == -1) {
            Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
            return 0;
        }
        return this.O.h(b, this.J);
    }

    @Override
    public int u(qi2 qi2Var, wc9 wc9Var) {
        if (this.o) {
            return this.J;
        }
        if (wc9Var.b() < 1) {
            return 0;
        }
        return s1(wc9Var.b() - 1, qi2Var, wc9Var) + 1;
    }

    public final int u1(int i, qi2 qi2Var, wc9 wc9Var) {
        if (!wc9Var.g) {
            return this.O.i(i);
        }
        int i2 = this.M.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        int b = qi2Var.b(i);
        if (b == -1) {
            Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
            return 1;
        }
        return this.O.i(b);
    }

    public void v1(int i, View view, boolean z) {
        int i2;
        int i3;
        q85 q85Var = (q85) view.getLayoutParams();
        Rect rect = q85Var.b;
        int i4 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) q85Var).topMargin + ((ViewGroup.MarginLayoutParams) q85Var).bottomMargin;
        int i5 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) q85Var).leftMargin + ((ViewGroup.MarginLayoutParams) q85Var).rightMargin;
        int r1 = r1(q85Var.e, q85Var.f);
        if (this.o) {
            i3 = kc9.s(false, r1, i, i5, ((ViewGroup.MarginLayoutParams) q85Var).width);
            i2 = kc9.s(true, this.q.k(), this.l, i4, ((ViewGroup.MarginLayoutParams) q85Var).height);
        } else {
            int s = kc9.s(false, r1, i, i4, ((ViewGroup.MarginLayoutParams) q85Var).height);
            int s2 = kc9.s(true, this.q.k(), this.k, i5, ((ViewGroup.MarginLayoutParams) q85Var).width);
            i2 = s;
            i3 = s2;
        }
        w1(i3, i2, view, z);
    }

    public final void w1(int i, int i2, View view, boolean z) {
        boolean t0;
        lc9 lc9Var = (lc9) view.getLayoutParams();
        if (z) {
            if (this.g && kc9.M(view.getMeasuredWidth(), i, ((ViewGroup.MarginLayoutParams) lc9Var).width) && kc9.M(view.getMeasuredHeight(), i2, ((ViewGroup.MarginLayoutParams) lc9Var).height)) {
                t0 = false;
            } else {
                t0 = true;
            }
        } else {
            t0 = t0(view, i, i2, lc9Var);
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
        te6.i(nm9.j(i, "Span count should be at least 1. Provided "));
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
    public final void z0(wc9 wc9Var, y76 y76Var, on onVar) {
        int i = this.J;
        for (int i2 = 0; i2 < this.J && y76Var.b(wc9Var) && i > 0; i2++) {
            int i3 = y76Var.d;
            onVar.b(i3, Math.max(0, y76Var.g));
            i -= this.O.i(i3);
            y76Var.d += y76Var.e;
        }
    }

    public r85(int i, boolean z) {
        super(1, z);
        this.I = false;
        this.J = -1;
        this.M = new SparseIntArray();
        this.N = new SparseIntArray();
        this.O = new fe3((byte) 1);
        this.P = new Rect();
        x1(i);
    }
}
