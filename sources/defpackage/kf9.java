package defpackage;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.WeakHashMap;
public abstract class kf9 {
    public x27 a;
    public RecyclerView b;
    public final sxa c;
    public final sxa d;
    public vf9 e;
    public boolean f;
    public final boolean g;
    public final boolean h;
    public int i;
    public boolean j;
    public int k;
    public int l;
    public int m;
    public int n;

    public kf9() {
        q79 q79Var = new q79(this, (byte) 2);
        tf8 tf8Var = new tf8(this, (byte) 10);
        this.c = new sxa(q79Var);
        this.d = new sxa(tf8Var);
        this.f = false;
        this.g = true;
        this.h = true;
    }

    public static int G(View view) {
        return ((lf9) view.getLayoutParams()).b();
    }

    public static boolean M(int i, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (i3 > 0 && i != i3) {
            return false;
        }
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                return true;
            }
            if (mode != 1073741824 || size != i) {
                return false;
            }
            return true;
        } else if (size < i) {
            return false;
        } else {
            return true;
        }
    }

    public static void N(View view, int i, int i2, int i3, int i4) {
        lf9 lf9Var = (lf9) view.getLayoutParams();
        Rect rect = lf9Var.b;
        view.layout(i + rect.left + ((ViewGroup.MarginLayoutParams) lf9Var).leftMargin, i2 + rect.top + ((ViewGroup.MarginLayoutParams) lf9Var).topMargin, (i3 - rect.right) - ((ViewGroup.MarginLayoutParams) lf9Var).rightMargin, (i4 - rect.bottom) - ((ViewGroup.MarginLayoutParams) lf9Var).bottomMargin);
    }

    public static int g(int i, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != Integer.MIN_VALUE) {
            if (mode != 1073741824) {
                return Math.max(i2, i3);
            }
            return size;
        }
        return Math.min(size, Math.max(i2, i3));
    }

    public static int s(boolean r4, int r5, int r6, int r7, int r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kf9.s(boolean, int, int, int, int):int");
    }

    public static int v(View view) {
        return view.getBottom() + ((lf9) view.getLayoutParams()).b.bottom;
    }

    public static int w(View view) {
        return view.getLeft() - ((lf9) view.getLayoutParams()).b.left;
    }

    public static void w0(View view) {
        zf9 V = RecyclerView.V(view);
        V.l &= -129;
        V.o();
        V.a(4);
    }

    public static int x(View view) {
        return view.getRight() + ((lf9) view.getLayoutParams()).b.right;
    }

    public static int y(View view) {
        return view.getTop() - ((lf9) view.getLayoutParams()).b.top;
    }

    public final int A() {
        df9 df9Var;
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            df9Var = recyclerView.getAdapter();
        } else {
            df9Var = null;
        }
        if (df9Var != null) {
            return df9Var.b();
        }
        return 0;
    }

    public final int B() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            return recyclerView.getPaddingBottom();
        }
        return 0;
    }

    public final int C() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            return recyclerView.getPaddingLeft();
        }
        return 0;
    }

    public final int D() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            return recyclerView.getPaddingRight();
        }
        return 0;
    }

    public final int E() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            return recyclerView.getPaddingTop();
        }
        return 0;
    }

    public int F() {
        return E();
    }

    public int H(mj2 mj2Var, wf9 wf9Var) {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null && recyclerView.x != null && e()) {
            return this.b.x.b();
        }
        return 1;
    }

    public int I() {
        return E();
    }

    public int J() {
        return (this.n - E()) - B();
    }

    public final void K(View view, Rect rect) {
        Matrix matrix;
        Rect rect2 = ((lf9) view.getLayoutParams()).b;
        rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
        if (this.b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
            RectF rectF = this.b.w;
            rectF.set(rect);
            matrix.mapRect(rectF);
            rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
        }
        rect.offset(view.getLeft(), view.getTop());
    }

    public final void L(View view) {
        ViewParent parent = view.getParent();
        RecyclerView recyclerView = this.b;
        if (parent == recyclerView && recyclerView.indexOfChild(view) != -1) {
            zf9 V = RecyclerView.V(view);
            V.a(128);
            this.b.f.v(V);
            return;
        }
        ih6.i("View should be fully attached to be ignored".concat(this.b.D()));
    }

    public void O(View view) {
        lf9 lf9Var = (lf9) view.getLayoutParams();
        Rect Y = this.b.Y(view);
        int i = Y.left + Y.right;
        int i2 = Y.top + Y.bottom;
        int s = s(d(), this.m, this.k, D() + C() + ((ViewGroup.MarginLayoutParams) lf9Var).leftMargin + ((ViewGroup.MarginLayoutParams) lf9Var).rightMargin + i, ((ViewGroup.MarginLayoutParams) lf9Var).width);
        int s2 = s(e(), this.n, this.l, B() + E() + ((ViewGroup.MarginLayoutParams) lf9Var).topMargin + ((ViewGroup.MarginLayoutParams) lf9Var).bottomMargin + i2, ((ViewGroup.MarginLayoutParams) lf9Var).height);
        if (t0(view, s, s2, lf9Var)) {
            view.measure(s, s2);
        }
    }

    public abstract View Q(View view, int i, mj2 mj2Var, wf9 wf9Var);

    public void R(mj2 mj2Var, wf9 wf9Var, v4 v4Var) {
        AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
        if (this.b.canScrollVertically(-1) || this.b.canScrollHorizontally(-1)) {
            v4Var.a(8192);
            accessibilityNodeInfo.setScrollable(true);
        }
        if (this.b.canScrollVertically(1) || this.b.canScrollHorizontally(1)) {
            v4Var.a(4096);
            accessibilityNodeInfo.setScrollable(true);
        }
        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(H(mj2Var, wf9Var), u(mj2Var, wf9Var), false, 0));
    }

    public void S(mj2 mj2Var, wf9 wf9Var, View view, v4 v4Var) {
        int i;
        int i2 = 0;
        if (e()) {
            i = G(view);
        } else {
            i = 0;
        }
        if (d()) {
            i2 = G(view);
        }
        v4Var.a.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(i, 1, i2, 1, false, false));
    }

    public final void T(View view, v4 v4Var) {
        zf9 V = RecyclerView.V(view);
        if (V != null && !V.j()) {
            x27 x27Var = this.a;
            if (!((ArrayList) x27Var.d).contains(V.a)) {
                RecyclerView recyclerView = this.b;
                S(recyclerView.b, recyclerView.v0, view, v4Var);
            }
        }
    }

    public void Z(RecyclerView recyclerView, int i, int i2, Object obj) {
        Y();
    }

    public final void a(int i, View view, boolean z) {
        int i2;
        zf9 V = RecyclerView.V(view);
        if (!z && !V.j()) {
            this.b.f.u(V);
        } else {
            ot otVar = (ot) this.b.f.b;
            upc upcVar = (upc) otVar.get(V);
            if (upcVar == null) {
                upcVar = upc.a();
                otVar.put(V, upcVar);
            }
            upcVar.a |= 1;
        }
        lf9 lf9Var = (lf9) view.getLayoutParams();
        if (!V.s() && !V.k()) {
            ViewParent parent = view.getParent();
            RecyclerView recyclerView = this.b;
            x27 x27Var = this.a;
            if (parent == recyclerView) {
                xi2 xi2Var = (xi2) x27Var.c;
                int indexOfChild = ((RecyclerView) ((tf8) x27Var.b).b).indexOfChild(view);
                if (indexOfChild == -1 || xi2Var.x(indexOfChild)) {
                    i2 = -1;
                } else {
                    i2 = indexOfChild - xi2Var.u(indexOfChild);
                }
                if (i == -1) {
                    i = this.a.L();
                }
                if (i2 != -1) {
                    if (i2 != i) {
                        kf9 kf9Var = this.b.y;
                        View q = kf9Var.q(i2);
                        if (q != null) {
                            kf9Var.q(i2);
                            kf9Var.a.B(i2);
                            lf9 lf9Var2 = (lf9) q.getLayoutParams();
                            zf9 V2 = RecyclerView.V(q);
                            boolean j = V2.j();
                            RecyclerView recyclerView2 = kf9Var.b;
                            if (j) {
                                ot otVar2 = (ot) recyclerView2.f.b;
                                upc upcVar2 = (upc) otVar2.get(V2);
                                if (upcVar2 == null) {
                                    upcVar2 = upc.a();
                                    otVar2.put(V2, upcVar2);
                                }
                                upcVar2.a |= 1;
                            } else {
                                recyclerView2.f.u(V2);
                            }
                            kf9Var.a.s(q, i, lf9Var2, V2.j());
                        } else {
                            RecyclerView recyclerView3 = kf9Var.b;
                            throw new IllegalArgumentException("Cannot move a child from non-existing index:" + i2 + recyclerView3.toString());
                        }
                    }
                } else {
                    throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.b.indexOfChild(view) + this.b.D());
                }
            } else {
                x27Var.j(i, view, false);
                lf9Var.c = true;
                vf9 vf9Var = this.e;
                if (vf9Var != null && vf9Var.e) {
                    vf9Var.b.getClass();
                    if (RecyclerView.T(view) == vf9Var.a) {
                        vf9Var.f = view;
                    }
                }
            }
        } else {
            if (V.k()) {
                V.p.l(V);
            } else {
                V.l &= -33;
            }
            this.a.s(view, i, view.getLayoutParams(), false);
        }
        if (lf9Var.d) {
            V.a.invalidate();
            lf9Var.d = false;
        }
    }

    public abstract void a0(mj2 mj2Var, wf9 wf9Var);

    public abstract void b(String str);

    public abstract void b0(wf9 wf9Var);

    public final void c(View view, Rect rect) {
        RecyclerView recyclerView = this.b;
        if (recyclerView == null) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(recyclerView.Y(view));
        }
    }

    public void c0(mj2 mj2Var, wf9 wf9Var, int i, int i2) {
        this.b.r(i, i2);
    }

    public abstract boolean d();

    public abstract oa6 d0();

    public abstract boolean e();

    public boolean f(lf9 lf9Var) {
        return true;
    }

    public final void f0(mj2 mj2Var) {
        for (int r = r() - 1; r >= 0; r--) {
            if (!RecyclerView.V(q(r)).r()) {
                h0(r, mj2Var);
            }
        }
    }

    public final void g0(mj2 mj2Var) {
        ArrayList arrayList;
        int size = ((ArrayList) mj2Var.c).size();
        int i = size - 1;
        while (true) {
            arrayList = (ArrayList) mj2Var.c;
            if (i < 0) {
                break;
            }
            View view = ((zf9) arrayList.get(i)).a;
            zf9 V = RecyclerView.V(view);
            if (!V.r()) {
                V.q(false);
                if (V.l()) {
                    this.b.removeDetachedView(view, false);
                }
                if9 if9Var = this.b.d0;
                if (if9Var != null) {
                    if9Var.f(V);
                }
                V.q(true);
                zf9 V2 = RecyclerView.V(view);
                V2.p = null;
                V2.q = false;
                V2.l &= -33;
                mj2Var.i(V2);
            }
            i--;
        }
        arrayList.clear();
        ArrayList arrayList2 = (ArrayList) mj2Var.d;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        if (size > 0) {
            this.b.invalidate();
        }
    }

    public abstract int h(wf9 wf9Var);

    public final void h0(int i, mj2 mj2Var) {
        View q = q(i);
        if (RecyclerView.V(q).r()) {
            return;
        }
        i0(i);
        mj2Var.h(q);
    }

    public abstract int i(wf9 wf9Var);

    public final void i0(int i) {
        if (q(i) != null) {
            x27 x27Var = this.a;
            int Q = x27Var.Q(i);
            tf8 tf8Var = (tf8) x27Var.b;
            View childAt = ((RecyclerView) tf8Var.b).getChildAt(Q);
            if (childAt != null) {
                if (((xi2) x27Var.c).z(Q)) {
                    x27Var.A0(childAt);
                }
                tf8Var.X(Q);
            }
        }
    }

    public abstract int j(wf9 wf9Var);

    public final boolean j0(androidx.recyclerview.widget.RecyclerView r8, android.view.View r9, android.graphics.Rect r10, boolean r11, boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kf9.j0(androidx.recyclerview.widget.RecyclerView, android.view.View, android.graphics.Rect, boolean, boolean):boolean");
    }

    public abstract int k(wf9 wf9Var);

    public final void k0() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            recyclerView.requestLayout();
        }
    }

    public abstract int l(wf9 wf9Var);

    public abstract int l0(int i, mj2 mj2Var, wf9 wf9Var);

    public final View m(int i) {
        int r = r();
        if (r != 0) {
            int G = i - G(q(0));
            if (G >= 0 && G < r) {
                View q = q(G);
                if (G(q) == i) {
                    return q;
                }
            }
            int r2 = r();
            for (int i2 = 0; i2 < r2; i2++) {
                View q2 = q(i2);
                zf9 V = RecyclerView.V(q2);
                if (V != null && V.c() == i && !V.r() && (this.b.v0.g || !V.j())) {
                    return q2;
                }
            }
            return null;
        }
        return null;
    }

    public abstract void m0(int i);

    public lf9 n() {
        return new lf9(-2, -2);
    }

    public abstract int n0(int i, mj2 mj2Var, wf9 wf9Var);

    public lf9 o(Context context, AttributeSet attributeSet) {
        return new lf9(context, attributeSet);
    }

    public final void o0(RecyclerView recyclerView) {
        p0(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
    }

    public lf9 p(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof lf9) {
            return new lf9((lf9) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new lf9((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new lf9(layoutParams);
    }

    public final void p0(int i, int i2) {
        this.m = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        this.k = mode;
        if (mode == 0) {
            int[] iArr = RecyclerView.R0;
        }
        this.n = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        this.l = mode2;
        if (mode2 == 0) {
            int[] iArr2 = RecyclerView.R0;
        }
    }

    public final View q(int i) {
        x27 x27Var = this.a;
        if (x27Var != null) {
            return x27Var.K(i);
        }
        return null;
    }

    public void q0(Rect rect, int i, int i2) {
        int D = D() + C() + rect.width();
        int B = B() + E() + rect.height();
        RecyclerView recyclerView = this.b;
        WeakHashMap weakHashMap = qpc.a;
        this.b.setMeasuredDimension(g(i, D, recyclerView.getMinimumWidth()), g(i2, B, this.b.getMinimumHeight()));
    }

    public final int r() {
        x27 x27Var = this.a;
        if (x27Var != null) {
            return x27Var.L();
        }
        return 0;
    }

    public final void r0(int i, int i2) {
        int r = r();
        if (r == 0) {
            this.b.r(i, i2);
            return;
        }
        int i3 = Integer.MIN_VALUE;
        int i4 = Integer.MAX_VALUE;
        int i5 = Integer.MIN_VALUE;
        int i6 = Integer.MAX_VALUE;
        for (int i7 = 0; i7 < r; i7++) {
            View q = q(i7);
            Rect rect = this.b.r;
            RecyclerView.W(q, rect);
            int i8 = rect.left;
            if (i8 < i6) {
                i6 = i8;
            }
            int i9 = rect.right;
            if (i9 > i3) {
                i3 = i9;
            }
            int i10 = rect.top;
            if (i10 < i4) {
                i4 = i10;
            }
            int i11 = rect.bottom;
            if (i11 > i5) {
                i5 = i11;
            }
        }
        this.b.r.set(i6, i4, i3, i5);
        q0(this.b.r, i, i2);
    }

    public final void s0(RecyclerView recyclerView) {
        if (recyclerView == null) {
            this.b = null;
            this.a = null;
            this.m = 0;
            this.n = 0;
        } else {
            this.b = recyclerView;
            this.a = recyclerView.e;
            this.m = recyclerView.getWidth();
            this.n = recyclerView.getHeight();
        }
        this.k = 1073741824;
        this.l = 1073741824;
    }

    public int[] t(View view, Rect rect) {
        int C = C();
        int E = E();
        int D = this.m - D();
        int B = this.n - B();
        int left = (view.getLeft() + rect.left) - view.getScrollX();
        int top = (view.getTop() + rect.top) - view.getScrollY();
        int width = rect.width() + left;
        int height = rect.height() + top;
        int i = left - C;
        int min = Math.min(0, i);
        int i2 = top - E;
        int min2 = Math.min(0, i2);
        int i3 = width - D;
        int max = Math.max(0, i3);
        int max2 = Math.max(0, height - B);
        RecyclerView recyclerView = this.b;
        WeakHashMap weakHashMap = qpc.a;
        if (recyclerView.getLayoutDirection() == 1) {
            if (max == 0) {
                max = Math.max(min, i3);
            }
        } else {
            if (min == 0) {
                min = Math.min(i, max);
            }
            max = min;
        }
        if (min2 == 0) {
            min2 = Math.min(i2, max2);
        }
        return new int[]{max, min2};
    }

    public final boolean t0(View view, int i, int i2, lf9 lf9Var) {
        if (!view.isLayoutRequested() && this.g && M(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) lf9Var).width) && M(view.getHeight(), i2, ((ViewGroup.MarginLayoutParams) lf9Var).height)) {
            return false;
        }
        return true;
    }

    public int u(mj2 mj2Var, wf9 wf9Var) {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null && recyclerView.x != null && d()) {
            return this.b.x.b();
        }
        return 1;
    }

    public void u0(RecyclerView recyclerView, wf9 wf9Var, int i) {
        qa6 qa6Var = new qa6(recyclerView.getContext());
        qa6Var.a = i;
        v0(qa6Var);
    }

    public final void v0(vf9 vf9Var) {
        vf9 vf9Var2 = this.e;
        if (vf9Var2 != null && vf9Var != vf9Var2 && vf9Var2.e) {
            vf9Var2.h();
        }
        this.e = vf9Var;
        RecyclerView recyclerView = this.b;
        vf9Var.getClass();
        recyclerView.P0 = true;
        yf9 yf9Var = recyclerView.s0;
        RecyclerView recyclerView2 = yf9Var.h;
        if (recyclerView2.P0) {
            recyclerView2.removeCallbacks(yf9Var);
            yf9Var.c.abortAnimation();
        }
        if (vf9Var.h) {
            Log.w("RecyclerView", "An instance of " + vf9Var.getClass().getSimpleName() + " was started more than once. Each instance of" + vf9Var.getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
        }
        vf9Var.b = recyclerView;
        vf9Var.c = this;
        int i = vf9Var.a;
        if (i != -1) {
            recyclerView.v0.a = i;
            vf9Var.e = true;
            vf9Var.d = true;
            vf9Var.f = recyclerView.y.m(i);
            vf9Var.e();
            vf9Var.b.s0.a();
            vf9Var.h = true;
            return;
        }
        ih6.i("Invalid target position");
    }

    public abstract boolean x0();

    public int z() {
        return A();
    }

    public void P() {
    }

    public void Y() {
    }

    public void e0() {
    }

    public void V(RecyclerView recyclerView) {
    }

    public void U(RecyclerView recyclerView, int i, int i2) {
    }

    public void W(RecyclerView recyclerView, int i, int i2) {
    }

    public void X(RecyclerView recyclerView, int i, int i2) {
    }
}
