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
public abstract class go9 {
    public ma7 a;
    public RecyclerView b;
    public final f5b c;
    public final f5b d;
    public ro9 e;
    public boolean f;
    public final boolean g;
    public final boolean h;
    public int i;
    public boolean j;
    public int k;
    public int l;
    public int m;
    public int n;

    public go9() {
        dv8 dv8Var = new dv8(this, (byte) 7);
        ef9 ef9Var = new ef9(this, (byte) 3);
        this.c = new f5b(dv8Var);
        this.d = new f5b(ef9Var);
        this.f = false;
        this.g = true;
        this.h = true;
    }

    public static int G(View view) {
        return ((ho9) view.getLayoutParams()).a();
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
        ho9 ho9Var = (ho9) view.getLayoutParams();
        Rect rect = ho9Var.b;
        view.layout(i + rect.left + ((ViewGroup.MarginLayoutParams) ho9Var).leftMargin, i2 + rect.top + ((ViewGroup.MarginLayoutParams) ho9Var).topMargin, (i3 - rect.right) - ((ViewGroup.MarginLayoutParams) ho9Var).rightMargin, (i4 - rect.bottom) - ((ViewGroup.MarginLayoutParams) ho9Var).bottomMargin);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.go9.s(boolean, int, int, int, int):int");
    }

    public static int v(View view) {
        return view.getBottom() + ((ho9) view.getLayoutParams()).b.bottom;
    }

    public static int w(View view) {
        return view.getLeft() - ((ho9) view.getLayoutParams()).b.left;
    }

    public static void w0(View view) {
        vo9 X = RecyclerView.X(view);
        X.l &= -129;
        X.o();
        X.a(4);
    }

    public static int x(View view) {
        return view.getRight() + ((ho9) view.getLayoutParams()).b.right;
    }

    public static int y(View view) {
        return view.getTop() - ((ho9) view.getLayoutParams()).b.top;
    }

    public final int A() {
        zn9 zn9Var;
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            zn9Var = recyclerView.getAdapter();
        } else {
            zn9Var = null;
        }
        if (zn9Var != null) {
            return zn9Var.b();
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

    public int H(cm2 cm2Var, so9 so9Var) {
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
        Rect rect2 = ((ho9) view.getLayoutParams()).b;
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
            vo9 X = RecyclerView.X(view);
            X.a(128);
            this.b.f.C(X);
            return;
        }
        to6.k("View should be fully attached to be ignored".concat(this.b.F()));
    }

    public void O(View view) {
        ho9 ho9Var = (ho9) view.getLayoutParams();
        Rect a0 = this.b.a0(view);
        int i = a0.left + a0.right;
        int i2 = a0.top + a0.bottom;
        int s = s(d(), this.m, this.k, D() + C() + ((ViewGroup.MarginLayoutParams) ho9Var).leftMargin + ((ViewGroup.MarginLayoutParams) ho9Var).rightMargin + i, ((ViewGroup.MarginLayoutParams) ho9Var).width);
        int s2 = s(e(), this.n, this.l, B() + E() + ((ViewGroup.MarginLayoutParams) ho9Var).topMargin + ((ViewGroup.MarginLayoutParams) ho9Var).bottomMargin + i2, ((ViewGroup.MarginLayoutParams) ho9Var).height);
        if (t0(view, s, s2, ho9Var)) {
            view.measure(s, s2);
        }
    }

    public abstract View Q(View view, int i, cm2 cm2Var, so9 so9Var);

    public void R(cm2 cm2Var, so9 so9Var, v4 v4Var) {
        AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
        if (this.b.canScrollVertically(-1) || this.b.canScrollHorizontally(-1)) {
            v4Var.a(8192);
            accessibilityNodeInfo.setScrollable(true);
        }
        if (this.b.canScrollVertically(1) || this.b.canScrollHorizontally(1)) {
            v4Var.a(4096);
            accessibilityNodeInfo.setScrollable(true);
        }
        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(H(cm2Var, so9Var), u(cm2Var, so9Var), false, 0));
    }

    public void S(cm2 cm2Var, so9 so9Var, View view, v4 v4Var) {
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
        vo9 X = RecyclerView.X(view);
        if (X != null && !X.j()) {
            ma7 ma7Var = this.a;
            if (!((ArrayList) ma7Var.d).contains(X.a)) {
                RecyclerView recyclerView = this.b;
                S(recyclerView.b, recyclerView.y0, view, v4Var);
            }
        }
    }

    public void Z(RecyclerView recyclerView, int i, int i2, Object obj) {
        Y();
    }

    public final void a(int i, View view, boolean z) {
        int i2;
        vo9 X = RecyclerView.X(view);
        if (!z && !X.j()) {
            this.b.f.B(X);
        } else {
            ru ruVar = (ru) this.b.f.b;
            f3d f3dVar = (f3d) ruVar.get(X);
            if (f3dVar == null) {
                f3dVar = f3d.a();
                ruVar.put(X, f3dVar);
            }
            f3dVar.a |= 1;
        }
        ho9 ho9Var = (ho9) view.getLayoutParams();
        if (!X.s() && !X.k()) {
            ViewParent parent = view.getParent();
            RecyclerView recyclerView = this.b;
            ma7 ma7Var = this.a;
            if (parent == recyclerView) {
                nl2 nl2Var = (nl2) ma7Var.c;
                int indexOfChild = ((RecyclerView) ((ef9) ma7Var.b).b).indexOfChild(view);
                if (indexOfChild == -1 || nl2Var.F(indexOfChild)) {
                    i2 = -1;
                } else {
                    i2 = indexOfChild - nl2Var.C(indexOfChild);
                }
                if (i == -1) {
                    i = this.a.O();
                }
                if (i2 != -1) {
                    if (i2 != i) {
                        go9 go9Var = this.b.y;
                        View q = go9Var.q(i2);
                        if (q != null) {
                            go9Var.q(i2);
                            go9Var.a.t(i2);
                            ho9 ho9Var2 = (ho9) q.getLayoutParams();
                            vo9 X2 = RecyclerView.X(q);
                            boolean j = X2.j();
                            RecyclerView recyclerView2 = go9Var.b;
                            if (j) {
                                ru ruVar2 = (ru) recyclerView2.f.b;
                                f3d f3dVar2 = (f3d) ruVar2.get(X2);
                                if (f3dVar2 == null) {
                                    f3dVar2 = f3d.a();
                                    ruVar2.put(X2, f3dVar2);
                                }
                                f3dVar2.a |= 1;
                            } else {
                                recyclerView2.f.B(X2);
                            }
                            go9Var.a.l(q, i, ho9Var2, X2.j());
                        } else {
                            RecyclerView recyclerView3 = go9Var.b;
                            throw new IllegalArgumentException("Cannot move a child from non-existing index:" + i2 + recyclerView3.toString());
                        }
                    }
                } else {
                    throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.b.indexOfChild(view) + this.b.F());
                }
            } else {
                ma7Var.k(i, view, false);
                ho9Var.c = true;
                ro9 ro9Var = this.e;
                if (ro9Var != null && ro9Var.e) {
                    ro9Var.b.getClass();
                    if (RecyclerView.V(view) == ro9Var.a) {
                        ro9Var.f = view;
                    }
                }
            }
        } else {
            if (X.k()) {
                X.p.l(X);
            } else {
                X.l &= -33;
            }
            this.a.l(view, i, view.getLayoutParams(), false);
        }
        if (ho9Var.d) {
            X.a.invalidate();
            ho9Var.d = false;
        }
    }

    public abstract void a0(cm2 cm2Var, so9 so9Var);

    public abstract void b(String str);

    public abstract void b0(so9 so9Var);

    public final void c(View view, Rect rect) {
        RecyclerView recyclerView = this.b;
        if (recyclerView == null) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(recyclerView.a0(view));
        }
    }

    public void c0(cm2 cm2Var, so9 so9Var, int i, int i2) {
        this.b.t(i, i2);
    }

    public abstract boolean d();

    public abstract ai6 d0();

    public abstract boolean e();

    public boolean f(ho9 ho9Var) {
        return true;
    }

    public final void f0(cm2 cm2Var) {
        for (int r = r() - 1; r >= 0; r--) {
            if (!RecyclerView.X(q(r)).r()) {
                h0(r, cm2Var);
            }
        }
    }

    public final void g0(cm2 cm2Var) {
        ArrayList arrayList;
        int size = ((ArrayList) cm2Var.c).size();
        int i = size - 1;
        while (true) {
            arrayList = (ArrayList) cm2Var.c;
            if (i < 0) {
                break;
            }
            View view = ((vo9) arrayList.get(i)).a;
            vo9 X = RecyclerView.X(view);
            if (!X.r()) {
                X.q(false);
                if (X.l()) {
                    this.b.removeDetachedView(view, false);
                }
                eo9 eo9Var = this.b.g0;
                if (eo9Var != null) {
                    eo9Var.f(X);
                }
                X.q(true);
                vo9 X2 = RecyclerView.X(view);
                X2.p = null;
                X2.q = false;
                X2.l &= -33;
                cm2Var.i(X2);
            }
            i--;
        }
        arrayList.clear();
        ArrayList arrayList2 = (ArrayList) cm2Var.d;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        if (size > 0) {
            this.b.invalidate();
        }
    }

    public abstract int h(so9 so9Var);

    public final void h0(int i, cm2 cm2Var) {
        View q = q(i);
        if (RecyclerView.X(q).r()) {
            return;
        }
        i0(i);
        cm2Var.h(q);
    }

    public abstract int i(so9 so9Var);

    public final void i0(int i) {
        if (q(i) != null) {
            ma7 ma7Var = this.a;
            int U = ma7Var.U(i);
            ef9 ef9Var = (ef9) ma7Var.b;
            View childAt = ((RecyclerView) ef9Var.b).getChildAt(U);
            if (childAt != null) {
                if (((nl2) ma7Var.c).H(U)) {
                    ma7Var.E0(childAt);
                }
                ef9Var.j0(U);
            }
        }
    }

    public abstract int j(so9 so9Var);

    public final boolean j0(androidx.recyclerview.widget.RecyclerView r8, android.view.View r9, android.graphics.Rect r10, boolean r11, boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.go9.j0(androidx.recyclerview.widget.RecyclerView, android.view.View, android.graphics.Rect, boolean, boolean):boolean");
    }

    public abstract int k(so9 so9Var);

    public final void k0() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            recyclerView.requestLayout();
        }
    }

    public abstract int l(so9 so9Var);

    public abstract int l0(int i, cm2 cm2Var, so9 so9Var);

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
                vo9 X = RecyclerView.X(q2);
                if (X != null && X.c() == i && !X.r() && (this.b.y0.g || !X.j())) {
                    return q2;
                }
            }
            return null;
        }
        return null;
    }

    public abstract void m0(int i);

    public ho9 n() {
        return new ho9(-2, -2);
    }

    public abstract int n0(int i, cm2 cm2Var, so9 so9Var);

    public ho9 o(Context context, AttributeSet attributeSet) {
        return new ho9(context, attributeSet);
    }

    public final void o0(RecyclerView recyclerView) {
        p0(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
    }

    public ho9 p(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ho9) {
            return new ho9((ho9) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new ho9((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new ho9(layoutParams);
    }

    public final void p0(int i, int i2) {
        this.m = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        this.k = mode;
        if (mode == 0) {
            int[] iArr = RecyclerView.U0;
        }
        this.n = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        this.l = mode2;
        if (mode2 == 0) {
            int[] iArr2 = RecyclerView.U0;
        }
    }

    public final View q(int i) {
        ma7 ma7Var = this.a;
        if (ma7Var != null) {
            return ma7Var.N(i);
        }
        return null;
    }

    public void q0(Rect rect, int i, int i2) {
        int D = D() + C() + rect.width();
        int B = B() + E() + rect.height();
        RecyclerView recyclerView = this.b;
        WeakHashMap weakHashMap = b3d.a;
        this.b.setMeasuredDimension(g(i, D, recyclerView.getMinimumWidth()), g(i2, B, this.b.getMinimumHeight()));
    }

    public final int r() {
        ma7 ma7Var = this.a;
        if (ma7Var != null) {
            return ma7Var.O();
        }
        return 0;
    }

    public final void r0(int i, int i2) {
        int r = r();
        if (r == 0) {
            this.b.t(i, i2);
            return;
        }
        int i3 = Integer.MIN_VALUE;
        int i4 = Integer.MAX_VALUE;
        int i5 = Integer.MIN_VALUE;
        int i6 = Integer.MAX_VALUE;
        for (int i7 = 0; i7 < r; i7++) {
            View q = q(i7);
            Rect rect = this.b.r;
            RecyclerView.Y(q, rect);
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
        WeakHashMap weakHashMap = b3d.a;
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

    public final boolean t0(View view, int i, int i2, ho9 ho9Var) {
        if (!view.isLayoutRequested() && this.g && M(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) ho9Var).width) && M(view.getHeight(), i2, ((ViewGroup.MarginLayoutParams) ho9Var).height)) {
            return false;
        }
        return true;
    }

    public int u(cm2 cm2Var, so9 so9Var) {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null && recyclerView.x != null && d()) {
            return this.b.x.b();
        }
        return 1;
    }

    public void u0(RecyclerView recyclerView, so9 so9Var, int i) {
        ci6 ci6Var = new ci6(recyclerView.getContext());
        ci6Var.a = i;
        v0(ci6Var);
    }

    public final void v0(ro9 ro9Var) {
        ro9 ro9Var2 = this.e;
        if (ro9Var2 != null && ro9Var != ro9Var2 && ro9Var2.e) {
            ro9Var2.h();
        }
        this.e = ro9Var;
        RecyclerView recyclerView = this.b;
        ro9Var.getClass();
        recyclerView.S0 = true;
        uo9 uo9Var = recyclerView.v0;
        RecyclerView recyclerView2 = uo9Var.h;
        if (recyclerView2.S0) {
            recyclerView2.removeCallbacks(uo9Var);
            uo9Var.c.abortAnimation();
        }
        if (ro9Var.h) {
            Log.w("RecyclerView", "An instance of " + ro9Var.getClass().getSimpleName() + " was started more than once. Each instance of" + ro9Var.getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
        }
        ro9Var.b = recyclerView;
        ro9Var.c = this;
        int i = ro9Var.a;
        if (i != -1) {
            recyclerView.y0.a = i;
            ro9Var.e = true;
            ro9Var.d = true;
            ro9Var.f = recyclerView.y.m(i);
            ro9Var.e();
            ro9Var.b.v0.a();
            ro9Var.h = true;
            return;
        }
        to6.k("Invalid target position");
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
