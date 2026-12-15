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
public abstract class pg9 {
    public v37 a;
    public RecyclerView b;
    public final eza c;
    public final eza d;
    public ah9 e;
    public boolean f;
    public final boolean g;
    public final boolean h;
    public int i;
    public boolean j;
    public int k;
    public int l;
    public int m;
    public int n;

    public pg9() {
        iv8 iv8Var = new iv8(this, (byte) 4);
        kx8 kx8Var = new kx8(this, (byte) 6);
        this.c = new eza(iv8Var);
        this.d = new eza(kx8Var);
        this.f = false;
        this.g = true;
        this.h = true;
    }

    public static int G(View view) {
        return ((qg9) view.getLayoutParams()).b();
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
        qg9 qg9Var = (qg9) view.getLayoutParams();
        Rect rect = qg9Var.b;
        view.layout(i + rect.left + ((ViewGroup.MarginLayoutParams) qg9Var).leftMargin, i2 + rect.top + ((ViewGroup.MarginLayoutParams) qg9Var).topMargin, (i3 - rect.right) - ((ViewGroup.MarginLayoutParams) qg9Var).rightMargin, (i4 - rect.bottom) - ((ViewGroup.MarginLayoutParams) qg9Var).bottomMargin);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pg9.s(boolean, int, int, int, int):int");
    }

    public static int v(View view) {
        return view.getBottom() + ((qg9) view.getLayoutParams()).b.bottom;
    }

    public static int w(View view) {
        return view.getLeft() - ((qg9) view.getLayoutParams()).b.left;
    }

    public static void w0(View view) {
        eh9 W = RecyclerView.W(view);
        W.l &= -129;
        W.o();
        W.a(4);
    }

    public static int x(View view) {
        return view.getRight() + ((qg9) view.getLayoutParams()).b.right;
    }

    public static int y(View view) {
        return view.getTop() - ((qg9) view.getLayoutParams()).b.top;
    }

    public final int A() {
        ig9 ig9Var;
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            ig9Var = recyclerView.getAdapter();
        } else {
            ig9Var = null;
        }
        if (ig9Var != null) {
            return ig9Var.b();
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

    public int H(yj2 yj2Var, bh9 bh9Var) {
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
        Rect rect2 = ((qg9) view.getLayoutParams()).b;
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
            eh9 W = RecyclerView.W(view);
            W.a(128);
            this.b.f.v(W);
            return;
        }
        gi6.j("View should be fully attached to be ignored".concat(this.b.E()));
    }

    public void O(View view) {
        qg9 qg9Var = (qg9) view.getLayoutParams();
        Rect Z = this.b.Z(view);
        int i = Z.left + Z.right;
        int i2 = Z.top + Z.bottom;
        int s = s(d(), this.m, this.k, D() + C() + ((ViewGroup.MarginLayoutParams) qg9Var).leftMargin + ((ViewGroup.MarginLayoutParams) qg9Var).rightMargin + i, ((ViewGroup.MarginLayoutParams) qg9Var).width);
        int s2 = s(e(), this.n, this.l, B() + E() + ((ViewGroup.MarginLayoutParams) qg9Var).topMargin + ((ViewGroup.MarginLayoutParams) qg9Var).bottomMargin + i2, ((ViewGroup.MarginLayoutParams) qg9Var).height);
        if (t0(view, s, s2, qg9Var)) {
            view.measure(s, s2);
        }
    }

    public abstract View Q(View view, int i, yj2 yj2Var, bh9 bh9Var);

    public void R(yj2 yj2Var, bh9 bh9Var, v4 v4Var) {
        AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
        if (this.b.canScrollVertically(-1) || this.b.canScrollHorizontally(-1)) {
            v4Var.a(8192);
            accessibilityNodeInfo.setScrollable(true);
        }
        if (this.b.canScrollVertically(1) || this.b.canScrollHorizontally(1)) {
            v4Var.a(4096);
            accessibilityNodeInfo.setScrollable(true);
        }
        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(H(yj2Var, bh9Var), u(yj2Var, bh9Var), false, 0));
    }

    public void S(yj2 yj2Var, bh9 bh9Var, View view, v4 v4Var) {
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
        eh9 W = RecyclerView.W(view);
        if (W != null && !W.j()) {
            v37 v37Var = this.a;
            if (!((ArrayList) v37Var.d).contains(W.a)) {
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
        eh9 W = RecyclerView.W(view);
        if (!z && !W.j()) {
            this.b.f.t(W);
        } else {
            pt ptVar = (pt) this.b.f.b;
            vrc vrcVar = (vrc) ptVar.get(W);
            if (vrcVar == null) {
                vrcVar = vrc.a();
                ptVar.put(W, vrcVar);
            }
            vrcVar.a |= 1;
        }
        qg9 qg9Var = (qg9) view.getLayoutParams();
        if (!W.s() && !W.k()) {
            ViewParent parent = view.getParent();
            RecyclerView recyclerView = this.b;
            v37 v37Var = this.a;
            if (parent == recyclerView) {
                jj2 jj2Var = (jj2) v37Var.c;
                int indexOfChild = ((RecyclerView) ((kx8) v37Var.b).b).indexOfChild(view);
                if (indexOfChild == -1 || jj2Var.v(indexOfChild)) {
                    i2 = -1;
                } else {
                    i2 = indexOfChild - jj2Var.r(indexOfChild);
                }
                if (i == -1) {
                    i = this.a.K();
                }
                if (i2 != -1) {
                    if (i2 != i) {
                        pg9 pg9Var = this.b.y;
                        View q = pg9Var.q(i2);
                        if (q != null) {
                            pg9Var.q(i2);
                            pg9Var.a.z(i2);
                            qg9 qg9Var2 = (qg9) q.getLayoutParams();
                            eh9 W2 = RecyclerView.W(q);
                            boolean j = W2.j();
                            RecyclerView recyclerView2 = pg9Var.b;
                            if (j) {
                                pt ptVar2 = (pt) recyclerView2.f.b;
                                vrc vrcVar2 = (vrc) ptVar2.get(W2);
                                if (vrcVar2 == null) {
                                    vrcVar2 = vrc.a();
                                    ptVar2.put(W2, vrcVar2);
                                }
                                vrcVar2.a |= 1;
                            } else {
                                recyclerView2.f.t(W2);
                            }
                            pg9Var.a.q(q, i, qg9Var2, W2.j());
                        } else {
                            RecyclerView recyclerView3 = pg9Var.b;
                            throw new IllegalArgumentException("Cannot move a child from non-existing index:" + i2 + recyclerView3.toString());
                        }
                    }
                } else {
                    throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.b.indexOfChild(view) + this.b.E());
                }
            } else {
                v37Var.p(i, view, false);
                qg9Var.c = true;
                ah9 ah9Var = this.e;
                if (ah9Var != null && ah9Var.e) {
                    ah9Var.b.getClass();
                    if (RecyclerView.U(view) == ah9Var.a) {
                        ah9Var.f = view;
                    }
                }
            }
        } else {
            if (W.k()) {
                W.p.l(W);
            } else {
                W.l &= -33;
            }
            this.a.q(view, i, view.getLayoutParams(), false);
        }
        if (qg9Var.d) {
            W.a.invalidate();
            qg9Var.d = false;
        }
    }

    public abstract void a0(yj2 yj2Var, bh9 bh9Var);

    public abstract void b(String str);

    public abstract void b0(bh9 bh9Var);

    public final void c(View view, Rect rect) {
        RecyclerView recyclerView = this.b;
        if (recyclerView == null) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(recyclerView.Z(view));
        }
    }

    public void c0(yj2 yj2Var, bh9 bh9Var, int i, int i2) {
        this.b.s(i, i2);
    }

    public abstract boolean d();

    public abstract mb6 d0();

    public abstract boolean e();

    public boolean f(qg9 qg9Var) {
        return true;
    }

    public final void f0(yj2 yj2Var) {
        for (int r = r() - 1; r >= 0; r--) {
            if (!RecyclerView.W(q(r)).r()) {
                h0(r, yj2Var);
            }
        }
    }

    public final void g0(yj2 yj2Var) {
        ArrayList arrayList;
        int size = ((ArrayList) yj2Var.c).size();
        int i = size - 1;
        while (true) {
            arrayList = (ArrayList) yj2Var.c;
            if (i < 0) {
                break;
            }
            View view = ((eh9) arrayList.get(i)).a;
            eh9 W = RecyclerView.W(view);
            if (!W.r()) {
                W.q(false);
                if (W.l()) {
                    this.b.removeDetachedView(view, false);
                }
                ng9 ng9Var = this.b.d0;
                if (ng9Var != null) {
                    ng9Var.f(W);
                }
                W.q(true);
                eh9 W2 = RecyclerView.W(view);
                W2.p = null;
                W2.q = false;
                W2.l &= -33;
                yj2Var.i(W2);
            }
            i--;
        }
        arrayList.clear();
        ArrayList arrayList2 = (ArrayList) yj2Var.d;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        if (size > 0) {
            this.b.invalidate();
        }
    }

    public abstract int h(bh9 bh9Var);

    public final void h0(int i, yj2 yj2Var) {
        View q = q(i);
        if (RecyclerView.W(q).r()) {
            return;
        }
        i0(i);
        yj2Var.h(q);
    }

    public abstract int i(bh9 bh9Var);

    public final void i0(int i) {
        if (q(i) != null) {
            v37 v37Var = this.a;
            int P = v37Var.P(i);
            kx8 kx8Var = (kx8) v37Var.b;
            View childAt = ((RecyclerView) kx8Var.b).getChildAt(P);
            if (childAt != null) {
                if (((jj2) v37Var.c).x(P)) {
                    v37Var.v0(childAt);
                }
                kx8Var.Q(P);
            }
        }
    }

    public abstract int j(bh9 bh9Var);

    public final boolean j0(androidx.recyclerview.widget.RecyclerView r8, android.view.View r9, android.graphics.Rect r10, boolean r11, boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pg9.j0(androidx.recyclerview.widget.RecyclerView, android.view.View, android.graphics.Rect, boolean, boolean):boolean");
    }

    public abstract int k(bh9 bh9Var);

    public final void k0() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            recyclerView.requestLayout();
        }
    }

    public abstract int l(bh9 bh9Var);

    public abstract int l0(int i, yj2 yj2Var, bh9 bh9Var);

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
                eh9 W = RecyclerView.W(q2);
                if (W != null && W.c() == i && !W.r() && (this.b.v0.g || !W.j())) {
                    return q2;
                }
            }
            return null;
        }
        return null;
    }

    public abstract void m0(int i);

    public qg9 n() {
        return new qg9(-2, -2);
    }

    public abstract int n0(int i, yj2 yj2Var, bh9 bh9Var);

    public qg9 o(Context context, AttributeSet attributeSet) {
        return new qg9(context, attributeSet);
    }

    public final void o0(RecyclerView recyclerView) {
        p0(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
    }

    public qg9 p(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof qg9) {
            return new qg9((qg9) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new qg9((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new qg9(layoutParams);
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
        v37 v37Var = this.a;
        if (v37Var != null) {
            return v37Var.J(i);
        }
        return null;
    }

    public void q0(Rect rect, int i, int i2) {
        int D = D() + C() + rect.width();
        int B = B() + E() + rect.height();
        RecyclerView recyclerView = this.b;
        WeakHashMap weakHashMap = rrc.a;
        this.b.setMeasuredDimension(g(i, D, recyclerView.getMinimumWidth()), g(i2, B, this.b.getMinimumHeight()));
    }

    public final int r() {
        v37 v37Var = this.a;
        if (v37Var != null) {
            return v37Var.K();
        }
        return 0;
    }

    public final void r0(int i, int i2) {
        int r = r();
        if (r == 0) {
            this.b.s(i, i2);
            return;
        }
        int i3 = Integer.MIN_VALUE;
        int i4 = Integer.MAX_VALUE;
        int i5 = Integer.MIN_VALUE;
        int i6 = Integer.MAX_VALUE;
        for (int i7 = 0; i7 < r; i7++) {
            View q = q(i7);
            Rect rect = this.b.r;
            RecyclerView.X(q, rect);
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
        WeakHashMap weakHashMap = rrc.a;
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

    public final boolean t0(View view, int i, int i2, qg9 qg9Var) {
        if (!view.isLayoutRequested() && this.g && M(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) qg9Var).width) && M(view.getHeight(), i2, ((ViewGroup.MarginLayoutParams) qg9Var).height)) {
            return false;
        }
        return true;
    }

    public int u(yj2 yj2Var, bh9 bh9Var) {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null && recyclerView.x != null && d()) {
            return this.b.x.b();
        }
        return 1;
    }

    public void u0(RecyclerView recyclerView, bh9 bh9Var, int i) {
        ob6 ob6Var = new ob6(recyclerView.getContext());
        ob6Var.a = i;
        v0(ob6Var);
    }

    public final void v0(ah9 ah9Var) {
        ah9 ah9Var2 = this.e;
        if (ah9Var2 != null && ah9Var != ah9Var2 && ah9Var2.e) {
            ah9Var2.h();
        }
        this.e = ah9Var;
        RecyclerView recyclerView = this.b;
        ah9Var.getClass();
        recyclerView.P0 = true;
        dh9 dh9Var = recyclerView.s0;
        RecyclerView recyclerView2 = dh9Var.h;
        if (recyclerView2.P0) {
            recyclerView2.removeCallbacks(dh9Var);
            dh9Var.c.abortAnimation();
        }
        if (ah9Var.h) {
            Log.w("RecyclerView", "An instance of " + ah9Var.getClass().getSimpleName() + " was started more than once. Each instance of" + ah9Var.getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
        }
        ah9Var.b = recyclerView;
        ah9Var.c = this;
        int i = ah9Var.a;
        if (i != -1) {
            recyclerView.v0.a = i;
            ah9Var.e = true;
            ah9Var.d = true;
            ah9Var.f = recyclerView.y.m(i);
            ah9Var.e();
            ah9Var.b.s0.a();
            ah9Var.h = true;
            return;
        }
        gi6.j("Invalid target position");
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
