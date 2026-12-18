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
public abstract class nn9 {
    public p97 a;
    public RecyclerView b;
    public final hsa c;
    public final hsa d;
    public yn9 e;
    public boolean f;
    public final boolean g;
    public final boolean h;
    public int i;
    public boolean j;
    public int k;
    public int l;
    public int m;
    public int n;

    public nn9() {
        it8 it8Var = new it8(this, (byte) 6);
        kf8 kf8Var = new kf8(this, (byte) 13);
        this.c = new hsa(it8Var);
        this.d = new hsa(kf8Var);
        this.f = false;
        this.g = true;
        this.h = true;
    }

    public static int G(View view) {
        return ((on9) view.getLayoutParams()).a();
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
        on9 on9Var = (on9) view.getLayoutParams();
        Rect rect = on9Var.b;
        view.layout(i + rect.left + ((ViewGroup.MarginLayoutParams) on9Var).leftMargin, i2 + rect.top + ((ViewGroup.MarginLayoutParams) on9Var).topMargin, (i3 - rect.right) - ((ViewGroup.MarginLayoutParams) on9Var).rightMargin, (i4 - rect.bottom) - ((ViewGroup.MarginLayoutParams) on9Var).bottomMargin);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nn9.s(boolean, int, int, int, int):int");
    }

    public static int v(View view) {
        return view.getBottom() + ((on9) view.getLayoutParams()).b.bottom;
    }

    public static int w(View view) {
        return view.getLeft() - ((on9) view.getLayoutParams()).b.left;
    }

    public static void w0(View view) {
        co9 X = RecyclerView.X(view);
        X.l &= -129;
        X.o();
        X.a(4);
    }

    public static int x(View view) {
        return view.getRight() + ((on9) view.getLayoutParams()).b.right;
    }

    public static int y(View view) {
        return view.getTop() - ((on9) view.getLayoutParams()).b.top;
    }

    public final int A() {
        gn9 gn9Var;
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            gn9Var = recyclerView.getAdapter();
        } else {
            gn9Var = null;
        }
        if (gn9Var != null) {
            return gn9Var.b();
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

    public int H(bl2 bl2Var, zn9 zn9Var) {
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
        Rect rect2 = ((on9) view.getLayoutParams()).b;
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
            co9 X = RecyclerView.X(view);
            X.a(128);
            this.b.f.I(X);
            return;
        }
        nn6.k("View should be fully attached to be ignored".concat(this.b.F()));
    }

    public void O(View view) {
        on9 on9Var = (on9) view.getLayoutParams();
        Rect a0 = this.b.a0(view);
        int i = a0.left + a0.right;
        int i2 = a0.top + a0.bottom;
        int s = s(d(), this.m, this.k, D() + C() + ((ViewGroup.MarginLayoutParams) on9Var).leftMargin + ((ViewGroup.MarginLayoutParams) on9Var).rightMargin + i, ((ViewGroup.MarginLayoutParams) on9Var).width);
        int s2 = s(e(), this.n, this.l, B() + E() + ((ViewGroup.MarginLayoutParams) on9Var).topMargin + ((ViewGroup.MarginLayoutParams) on9Var).bottomMargin + i2, ((ViewGroup.MarginLayoutParams) on9Var).height);
        if (t0(view, s, s2, on9Var)) {
            view.measure(s, s2);
        }
    }

    public abstract View Q(View view, int i, bl2 bl2Var, zn9 zn9Var);

    public void R(bl2 bl2Var, zn9 zn9Var, v4 v4Var) {
        AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
        if (this.b.canScrollVertically(-1) || this.b.canScrollHorizontally(-1)) {
            v4Var.a(8192);
            accessibilityNodeInfo.setScrollable(true);
        }
        if (this.b.canScrollVertically(1) || this.b.canScrollHorizontally(1)) {
            v4Var.a(4096);
            accessibilityNodeInfo.setScrollable(true);
        }
        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(H(bl2Var, zn9Var), u(bl2Var, zn9Var), false, 0));
    }

    public void S(bl2 bl2Var, zn9 zn9Var, View view, v4 v4Var) {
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
        co9 X = RecyclerView.X(view);
        if (X != null && !X.j()) {
            p97 p97Var = this.a;
            if (!((ArrayList) p97Var.d).contains(X.a)) {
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
        co9 X = RecyclerView.X(view);
        if (!z && !X.j()) {
            this.b.f.H(X);
        } else {
            rt rtVar = (rt) this.b.f.b;
            g2d g2dVar = (g2d) rtVar.get(X);
            if (g2dVar == null) {
                g2dVar = g2d.a();
                rtVar.put(X, g2dVar);
            }
            g2dVar.a |= 1;
        }
        on9 on9Var = (on9) view.getLayoutParams();
        if (!X.s() && !X.k()) {
            ViewParent parent = view.getParent();
            RecyclerView recyclerView = this.b;
            p97 p97Var = this.a;
            if (parent == recyclerView) {
                mk2 mk2Var = (mk2) p97Var.c;
                int indexOfChild = ((RecyclerView) ((kf8) p97Var.b).b).indexOfChild(view);
                if (indexOfChild == -1 || mk2Var.F(indexOfChild)) {
                    i2 = -1;
                } else {
                    i2 = indexOfChild - mk2Var.z(indexOfChild);
                }
                if (i == -1) {
                    i = this.a.M();
                }
                if (i2 != -1) {
                    if (i2 != i) {
                        nn9 nn9Var = this.b.y;
                        View q = nn9Var.q(i2);
                        if (q != null) {
                            nn9Var.q(i2);
                            nn9Var.a.w(i2);
                            on9 on9Var2 = (on9) q.getLayoutParams();
                            co9 X2 = RecyclerView.X(q);
                            boolean j = X2.j();
                            RecyclerView recyclerView2 = nn9Var.b;
                            if (j) {
                                rt rtVar2 = (rt) recyclerView2.f.b;
                                g2d g2dVar2 = (g2d) rtVar2.get(X2);
                                if (g2dVar2 == null) {
                                    g2dVar2 = g2d.a();
                                    rtVar2.put(X2, g2dVar2);
                                }
                                g2dVar2.a |= 1;
                            } else {
                                recyclerView2.f.H(X2);
                            }
                            nn9Var.a.l(q, i, on9Var2, X2.j());
                        } else {
                            RecyclerView recyclerView3 = nn9Var.b;
                            throw new IllegalArgumentException("Cannot move a child from non-existing index:" + i2 + recyclerView3.toString());
                        }
                    }
                } else {
                    throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.b.indexOfChild(view) + this.b.F());
                }
            } else {
                p97Var.k(i, view, false);
                on9Var.c = true;
                yn9 yn9Var = this.e;
                if (yn9Var != null && yn9Var.e) {
                    yn9Var.b.getClass();
                    if (RecyclerView.V(view) == yn9Var.a) {
                        yn9Var.f = view;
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
        if (on9Var.d) {
            X.a.invalidate();
            on9Var.d = false;
        }
    }

    public abstract void a0(bl2 bl2Var, zn9 zn9Var);

    public abstract void b(String str);

    public abstract void b0(zn9 zn9Var);

    public final void c(View view, Rect rect) {
        RecyclerView recyclerView = this.b;
        if (recyclerView == null) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(recyclerView.a0(view));
        }
    }

    public void c0(bl2 bl2Var, zn9 zn9Var, int i, int i2) {
        this.b.t(i, i2);
    }

    public abstract boolean d();

    public abstract tg6 d0();

    public abstract boolean e();

    public boolean f(on9 on9Var) {
        return true;
    }

    public final void f0(bl2 bl2Var) {
        for (int r = r() - 1; r >= 0; r--) {
            if (!RecyclerView.X(q(r)).r()) {
                h0(r, bl2Var);
            }
        }
    }

    public final void g0(bl2 bl2Var) {
        ArrayList arrayList;
        int size = ((ArrayList) bl2Var.c).size();
        int i = size - 1;
        while (true) {
            arrayList = (ArrayList) bl2Var.c;
            if (i < 0) {
                break;
            }
            View view = ((co9) arrayList.get(i)).a;
            co9 X = RecyclerView.X(view);
            if (!X.r()) {
                X.q(false);
                if (X.l()) {
                    this.b.removeDetachedView(view, false);
                }
                ln9 ln9Var = this.b.g0;
                if (ln9Var != null) {
                    ln9Var.f(X);
                }
                X.q(true);
                co9 X2 = RecyclerView.X(view);
                X2.p = null;
                X2.q = false;
                X2.l &= -33;
                bl2Var.i(X2);
            }
            i--;
        }
        arrayList.clear();
        ArrayList arrayList2 = (ArrayList) bl2Var.d;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        if (size > 0) {
            this.b.invalidate();
        }
    }

    public abstract int h(zn9 zn9Var);

    public final void h0(int i, bl2 bl2Var) {
        View q = q(i);
        if (RecyclerView.X(q).r()) {
            return;
        }
        i0(i);
        bl2Var.h(q);
    }

    public abstract int i(zn9 zn9Var);

    public final void i0(int i) {
        if (q(i) != null) {
            p97 p97Var = this.a;
            int U = p97Var.U(i);
            kf8 kf8Var = (kf8) p97Var.b;
            View childAt = ((RecyclerView) kf8Var.b).getChildAt(U);
            if (childAt != null) {
                if (((mk2) p97Var.c).H(U)) {
                    p97Var.D0(childAt);
                }
                kf8Var.W(U);
            }
        }
    }

    public abstract int j(zn9 zn9Var);

    public final boolean j0(androidx.recyclerview.widget.RecyclerView r8, android.view.View r9, android.graphics.Rect r10, boolean r11, boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nn9.j0(androidx.recyclerview.widget.RecyclerView, android.view.View, android.graphics.Rect, boolean, boolean):boolean");
    }

    public abstract int k(zn9 zn9Var);

    public final void k0() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            recyclerView.requestLayout();
        }
    }

    public abstract int l(zn9 zn9Var);

    public abstract int l0(int i, bl2 bl2Var, zn9 zn9Var);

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
                co9 X = RecyclerView.X(q2);
                if (X != null && X.c() == i && !X.r() && (this.b.y0.g || !X.j())) {
                    return q2;
                }
            }
            return null;
        }
        return null;
    }

    public abstract void m0(int i);

    public on9 n() {
        return new on9(-2, -2);
    }

    public abstract int n0(int i, bl2 bl2Var, zn9 zn9Var);

    public on9 o(Context context, AttributeSet attributeSet) {
        return new on9(context, attributeSet);
    }

    public final void o0(RecyclerView recyclerView) {
        p0(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
    }

    public on9 p(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof on9) {
            return new on9((on9) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new on9((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new on9(layoutParams);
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
        p97 p97Var = this.a;
        if (p97Var != null) {
            return p97Var.L(i);
        }
        return null;
    }

    public void q0(Rect rect, int i, int i2) {
        int D = D() + C() + rect.width();
        int B = B() + E() + rect.height();
        RecyclerView recyclerView = this.b;
        WeakHashMap weakHashMap = c2d.a;
        this.b.setMeasuredDimension(g(i, D, recyclerView.getMinimumWidth()), g(i2, B, this.b.getMinimumHeight()));
    }

    public final int r() {
        p97 p97Var = this.a;
        if (p97Var != null) {
            return p97Var.M();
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
        WeakHashMap weakHashMap = c2d.a;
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

    public final boolean t0(View view, int i, int i2, on9 on9Var) {
        if (!view.isLayoutRequested() && this.g && M(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) on9Var).width) && M(view.getHeight(), i2, ((ViewGroup.MarginLayoutParams) on9Var).height)) {
            return false;
        }
        return true;
    }

    public int u(bl2 bl2Var, zn9 zn9Var) {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null && recyclerView.x != null && d()) {
            return this.b.x.b();
        }
        return 1;
    }

    public void u0(RecyclerView recyclerView, zn9 zn9Var, int i) {
        vg6 vg6Var = new vg6(recyclerView.getContext());
        vg6Var.a = i;
        v0(vg6Var);
    }

    public final void v0(yn9 yn9Var) {
        yn9 yn9Var2 = this.e;
        if (yn9Var2 != null && yn9Var != yn9Var2 && yn9Var2.e) {
            yn9Var2.h();
        }
        this.e = yn9Var;
        RecyclerView recyclerView = this.b;
        yn9Var.getClass();
        recyclerView.S0 = true;
        bo9 bo9Var = recyclerView.v0;
        RecyclerView recyclerView2 = bo9Var.h;
        if (recyclerView2.S0) {
            recyclerView2.removeCallbacks(bo9Var);
            bo9Var.c.abortAnimation();
        }
        if (yn9Var.h) {
            Log.w("RecyclerView", "An instance of " + yn9Var.getClass().getSimpleName() + " was started more than once. Each instance of" + yn9Var.getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
        }
        yn9Var.b = recyclerView;
        yn9Var.c = this;
        int i = yn9Var.a;
        if (i != -1) {
            recyclerView.y0.a = i;
            yn9Var.e = true;
            yn9Var.d = true;
            yn9Var.f = recyclerView.y.m(i);
            yn9Var.e();
            yn9Var.b.v0.a();
            yn9Var.h = true;
            return;
        }
        nn6.k("Invalid target position");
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
