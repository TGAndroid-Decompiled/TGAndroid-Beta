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
public abstract class qg9 {
    public w37 a;
    public RecyclerView b;
    public final fza c;
    public final fza d;
    public bh9 e;
    public boolean f;
    public final boolean g;
    public final boolean h;
    public int i;
    public boolean j;
    public int k;
    public int l;
    public int m;
    public int n;

    public qg9() {
        jv8 jv8Var = new jv8(this, (byte) 4);
        lx8 lx8Var = new lx8(this, (byte) 6);
        this.c = new fza(jv8Var);
        this.d = new fza(lx8Var);
        this.f = false;
        this.g = true;
        this.h = true;
    }

    public static int G(View view) {
        return ((rg9) view.getLayoutParams()).b();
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
        rg9 rg9Var = (rg9) view.getLayoutParams();
        Rect rect = rg9Var.b;
        view.layout(i + rect.left + ((ViewGroup.MarginLayoutParams) rg9Var).leftMargin, i2 + rect.top + ((ViewGroup.MarginLayoutParams) rg9Var).topMargin, (i3 - rect.right) - ((ViewGroup.MarginLayoutParams) rg9Var).rightMargin, (i4 - rect.bottom) - ((ViewGroup.MarginLayoutParams) rg9Var).bottomMargin);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qg9.s(boolean, int, int, int, int):int");
    }

    public static int v(View view) {
        return view.getBottom() + ((rg9) view.getLayoutParams()).b.bottom;
    }

    public static int w(View view) {
        return view.getLeft() - ((rg9) view.getLayoutParams()).b.left;
    }

    public static void w0(View view) {
        fh9 W = RecyclerView.W(view);
        W.l &= -129;
        W.o();
        W.a(4);
    }

    public static int x(View view) {
        return view.getRight() + ((rg9) view.getLayoutParams()).b.right;
    }

    public static int y(View view) {
        return view.getTop() - ((rg9) view.getLayoutParams()).b.top;
    }

    public final int A() {
        jg9 jg9Var;
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            jg9Var = recyclerView.getAdapter();
        } else {
            jg9Var = null;
        }
        if (jg9Var != null) {
            return jg9Var.b();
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

    public int H(yj2 yj2Var, ch9 ch9Var) {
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
        Rect rect2 = ((rg9) view.getLayoutParams()).b;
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
            fh9 W = RecyclerView.W(view);
            W.a(128);
            this.b.f.v(W);
            return;
        }
        hi6.j("View should be fully attached to be ignored".concat(this.b.E()));
    }

    public void O(View view) {
        rg9 rg9Var = (rg9) view.getLayoutParams();
        Rect Z = this.b.Z(view);
        int i = Z.left + Z.right;
        int i2 = Z.top + Z.bottom;
        int s = s(d(), this.m, this.k, D() + C() + ((ViewGroup.MarginLayoutParams) rg9Var).leftMargin + ((ViewGroup.MarginLayoutParams) rg9Var).rightMargin + i, ((ViewGroup.MarginLayoutParams) rg9Var).width);
        int s2 = s(e(), this.n, this.l, B() + E() + ((ViewGroup.MarginLayoutParams) rg9Var).topMargin + ((ViewGroup.MarginLayoutParams) rg9Var).bottomMargin + i2, ((ViewGroup.MarginLayoutParams) rg9Var).height);
        if (t0(view, s, s2, rg9Var)) {
            view.measure(s, s2);
        }
    }

    public abstract View Q(View view, int i, yj2 yj2Var, ch9 ch9Var);

    public void R(yj2 yj2Var, ch9 ch9Var, v4 v4Var) {
        AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
        if (this.b.canScrollVertically(-1) || this.b.canScrollHorizontally(-1)) {
            v4Var.a(8192);
            accessibilityNodeInfo.setScrollable(true);
        }
        if (this.b.canScrollVertically(1) || this.b.canScrollHorizontally(1)) {
            v4Var.a(4096);
            accessibilityNodeInfo.setScrollable(true);
        }
        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(H(yj2Var, ch9Var), u(yj2Var, ch9Var), false, 0));
    }

    public void S(yj2 yj2Var, ch9 ch9Var, View view, v4 v4Var) {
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
        fh9 W = RecyclerView.W(view);
        if (W != null && !W.j()) {
            w37 w37Var = this.a;
            if (!((ArrayList) w37Var.d).contains(W.a)) {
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
        fh9 W = RecyclerView.W(view);
        if (!z && !W.j()) {
            this.b.f.t(W);
        } else {
            pt ptVar = (pt) this.b.f.b;
            xrc xrcVar = (xrc) ptVar.get(W);
            if (xrcVar == null) {
                xrcVar = xrc.a();
                ptVar.put(W, xrcVar);
            }
            xrcVar.a |= 1;
        }
        rg9 rg9Var = (rg9) view.getLayoutParams();
        if (!W.s() && !W.k()) {
            ViewParent parent = view.getParent();
            RecyclerView recyclerView = this.b;
            w37 w37Var = this.a;
            if (parent == recyclerView) {
                jj2 jj2Var = (jj2) w37Var.c;
                int indexOfChild = ((RecyclerView) ((lx8) w37Var.b).b).indexOfChild(view);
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
                        qg9 qg9Var = this.b.y;
                        View q = qg9Var.q(i2);
                        if (q != null) {
                            qg9Var.q(i2);
                            qg9Var.a.z(i2);
                            rg9 rg9Var2 = (rg9) q.getLayoutParams();
                            fh9 W2 = RecyclerView.W(q);
                            boolean j = W2.j();
                            RecyclerView recyclerView2 = qg9Var.b;
                            if (j) {
                                pt ptVar2 = (pt) recyclerView2.f.b;
                                xrc xrcVar2 = (xrc) ptVar2.get(W2);
                                if (xrcVar2 == null) {
                                    xrcVar2 = xrc.a();
                                    ptVar2.put(W2, xrcVar2);
                                }
                                xrcVar2.a |= 1;
                            } else {
                                recyclerView2.f.t(W2);
                            }
                            qg9Var.a.q(q, i, rg9Var2, W2.j());
                        } else {
                            RecyclerView recyclerView3 = qg9Var.b;
                            throw new IllegalArgumentException("Cannot move a child from non-existing index:" + i2 + recyclerView3.toString());
                        }
                    }
                } else {
                    throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.b.indexOfChild(view) + this.b.E());
                }
            } else {
                w37Var.p(i, view, false);
                rg9Var.c = true;
                bh9 bh9Var = this.e;
                if (bh9Var != null && bh9Var.e) {
                    bh9Var.b.getClass();
                    if (RecyclerView.U(view) == bh9Var.a) {
                        bh9Var.f = view;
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
        if (rg9Var.d) {
            W.a.invalidate();
            rg9Var.d = false;
        }
    }

    public abstract void a0(yj2 yj2Var, ch9 ch9Var);

    public abstract void b(String str);

    public abstract void b0(ch9 ch9Var);

    public final void c(View view, Rect rect) {
        RecyclerView recyclerView = this.b;
        if (recyclerView == null) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(recyclerView.Z(view));
        }
    }

    public void c0(yj2 yj2Var, ch9 ch9Var, int i, int i2) {
        this.b.s(i, i2);
    }

    public abstract boolean d();

    public abstract nb6 d0();

    public abstract boolean e();

    public boolean f(rg9 rg9Var) {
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
            View view = ((fh9) arrayList.get(i)).a;
            fh9 W = RecyclerView.W(view);
            if (!W.r()) {
                W.q(false);
                if (W.l()) {
                    this.b.removeDetachedView(view, false);
                }
                og9 og9Var = this.b.d0;
                if (og9Var != null) {
                    og9Var.f(W);
                }
                W.q(true);
                fh9 W2 = RecyclerView.W(view);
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

    public abstract int h(ch9 ch9Var);

    public final void h0(int i, yj2 yj2Var) {
        View q = q(i);
        if (RecyclerView.W(q).r()) {
            return;
        }
        i0(i);
        yj2Var.h(q);
    }

    public abstract int i(ch9 ch9Var);

    public final void i0(int i) {
        if (q(i) != null) {
            w37 w37Var = this.a;
            int P = w37Var.P(i);
            lx8 lx8Var = (lx8) w37Var.b;
            View childAt = ((RecyclerView) lx8Var.b).getChildAt(P);
            if (childAt != null) {
                if (((jj2) w37Var.c).x(P)) {
                    w37Var.v0(childAt);
                }
                lx8Var.Q(P);
            }
        }
    }

    public abstract int j(ch9 ch9Var);

    public final boolean j0(androidx.recyclerview.widget.RecyclerView r8, android.view.View r9, android.graphics.Rect r10, boolean r11, boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qg9.j0(androidx.recyclerview.widget.RecyclerView, android.view.View, android.graphics.Rect, boolean, boolean):boolean");
    }

    public abstract int k(ch9 ch9Var);

    public final void k0() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            recyclerView.requestLayout();
        }
    }

    public abstract int l(ch9 ch9Var);

    public abstract int l0(int i, yj2 yj2Var, ch9 ch9Var);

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
                fh9 W = RecyclerView.W(q2);
                if (W != null && W.c() == i && !W.r() && (this.b.v0.g || !W.j())) {
                    return q2;
                }
            }
            return null;
        }
        return null;
    }

    public abstract void m0(int i);

    public rg9 n() {
        return new rg9(-2, -2);
    }

    public abstract int n0(int i, yj2 yj2Var, ch9 ch9Var);

    public rg9 o(Context context, AttributeSet attributeSet) {
        return new rg9(context, attributeSet);
    }

    public final void o0(RecyclerView recyclerView) {
        p0(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
    }

    public rg9 p(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof rg9) {
            return new rg9((rg9) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new rg9((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new rg9(layoutParams);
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
        w37 w37Var = this.a;
        if (w37Var != null) {
            return w37Var.J(i);
        }
        return null;
    }

    public void q0(Rect rect, int i, int i2) {
        int D = D() + C() + rect.width();
        int B = B() + E() + rect.height();
        RecyclerView recyclerView = this.b;
        WeakHashMap weakHashMap = trc.a;
        this.b.setMeasuredDimension(g(i, D, recyclerView.getMinimumWidth()), g(i2, B, this.b.getMinimumHeight()));
    }

    public final int r() {
        w37 w37Var = this.a;
        if (w37Var != null) {
            return w37Var.K();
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
        WeakHashMap weakHashMap = trc.a;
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

    public final boolean t0(View view, int i, int i2, rg9 rg9Var) {
        if (!view.isLayoutRequested() && this.g && M(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) rg9Var).width) && M(view.getHeight(), i2, ((ViewGroup.MarginLayoutParams) rg9Var).height)) {
            return false;
        }
        return true;
    }

    public int u(yj2 yj2Var, ch9 ch9Var) {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null && recyclerView.x != null && d()) {
            return this.b.x.b();
        }
        return 1;
    }

    public void u0(RecyclerView recyclerView, ch9 ch9Var, int i) {
        pb6 pb6Var = new pb6(recyclerView.getContext());
        pb6Var.a = i;
        v0(pb6Var);
    }

    public final void v0(bh9 bh9Var) {
        bh9 bh9Var2 = this.e;
        if (bh9Var2 != null && bh9Var != bh9Var2 && bh9Var2.e) {
            bh9Var2.h();
        }
        this.e = bh9Var;
        RecyclerView recyclerView = this.b;
        bh9Var.getClass();
        recyclerView.P0 = true;
        eh9 eh9Var = recyclerView.s0;
        RecyclerView recyclerView2 = eh9Var.h;
        if (recyclerView2.P0) {
            recyclerView2.removeCallbacks(eh9Var);
            eh9Var.c.abortAnimation();
        }
        if (bh9Var.h) {
            Log.w("RecyclerView", "An instance of " + bh9Var.getClass().getSimpleName() + " was started more than once. Each instance of" + bh9Var.getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
        }
        bh9Var.b = recyclerView;
        bh9Var.c = this;
        int i = bh9Var.a;
        if (i != -1) {
            recyclerView.v0.a = i;
            bh9Var.e = true;
            bh9Var.d = true;
            bh9Var.f = recyclerView.y.m(i);
            bh9Var.e();
            bh9Var.b.s0.a();
            bh9Var.h = true;
            return;
        }
        hi6.j("Invalid target position");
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
