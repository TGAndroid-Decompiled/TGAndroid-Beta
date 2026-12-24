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
public abstract class gp9 {
    public bb7 a;
    public RecyclerView b;
    public final e6b c;
    public final e6b d;
    public rp9 e;
    public boolean f;
    public final boolean g;
    public final boolean h;
    public int i;
    public boolean j;
    public int k;
    public int l;
    public int m;
    public int n;

    public gp9() {
        dw8 dw8Var = new dw8(this, (byte) 7);
        eg9 eg9Var = new eg9(this, (byte) 3);
        this.c = new e6b(dw8Var);
        this.d = new e6b(eg9Var);
        this.f = false;
        this.g = true;
        this.h = true;
    }

    public static int G(View view) {
        return ((hp9) view.getLayoutParams()).a();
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
        hp9 hp9Var = (hp9) view.getLayoutParams();
        Rect rect = hp9Var.b;
        view.layout(i + rect.left + ((ViewGroup.MarginLayoutParams) hp9Var).leftMargin, i2 + rect.top + ((ViewGroup.MarginLayoutParams) hp9Var).topMargin, (i3 - rect.right) - ((ViewGroup.MarginLayoutParams) hp9Var).rightMargin, (i4 - rect.bottom) - ((ViewGroup.MarginLayoutParams) hp9Var).bottomMargin);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gp9.s(boolean, int, int, int, int):int");
    }

    public static int v(View view) {
        return view.getBottom() + ((hp9) view.getLayoutParams()).b.bottom;
    }

    public static int w(View view) {
        return view.getLeft() - ((hp9) view.getLayoutParams()).b.left;
    }

    public static void w0(View view) {
        vp9 X = RecyclerView.X(view);
        X.l &= -129;
        X.o();
        X.a(4);
    }

    public static int x(View view) {
        return view.getRight() + ((hp9) view.getLayoutParams()).b.right;
    }

    public static int y(View view) {
        return view.getTop() - ((hp9) view.getLayoutParams()).b.top;
    }

    public final int A() {
        zo9 zo9Var;
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            zo9Var = recyclerView.getAdapter();
        } else {
            zo9Var = null;
        }
        if (zo9Var != null) {
            return zo9Var.b();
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

    public int H(em2 em2Var, sp9 sp9Var) {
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
        Rect rect2 = ((hp9) view.getLayoutParams()).b;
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
            vp9 X = RecyclerView.X(view);
            X.a(128);
            this.b.f.C(X);
            return;
        }
        wo6.j("View should be fully attached to be ignored".concat(this.b.F()));
    }

    public void O(View view) {
        hp9 hp9Var = (hp9) view.getLayoutParams();
        Rect a0 = this.b.a0(view);
        int i = a0.left + a0.right;
        int i2 = a0.top + a0.bottom;
        int s = s(d(), this.m, this.k, D() + C() + ((ViewGroup.MarginLayoutParams) hp9Var).leftMargin + ((ViewGroup.MarginLayoutParams) hp9Var).rightMargin + i, ((ViewGroup.MarginLayoutParams) hp9Var).width);
        int s2 = s(e(), this.n, this.l, B() + E() + ((ViewGroup.MarginLayoutParams) hp9Var).topMargin + ((ViewGroup.MarginLayoutParams) hp9Var).bottomMargin + i2, ((ViewGroup.MarginLayoutParams) hp9Var).height);
        if (t0(view, s, s2, hp9Var)) {
            view.measure(s, s2);
        }
    }

    public abstract View Q(View view, int i, em2 em2Var, sp9 sp9Var);

    public void R(em2 em2Var, sp9 sp9Var, v4 v4Var) {
        AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
        if (this.b.canScrollVertically(-1) || this.b.canScrollHorizontally(-1)) {
            v4Var.a(8192);
            accessibilityNodeInfo.setScrollable(true);
        }
        if (this.b.canScrollVertically(1) || this.b.canScrollHorizontally(1)) {
            v4Var.a(4096);
            accessibilityNodeInfo.setScrollable(true);
        }
        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(H(em2Var, sp9Var), u(em2Var, sp9Var), false, 0));
    }

    public void S(em2 em2Var, sp9 sp9Var, View view, v4 v4Var) {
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
        vp9 X = RecyclerView.X(view);
        if (X != null && !X.j()) {
            bb7 bb7Var = this.a;
            if (!((ArrayList) bb7Var.d).contains(X.a)) {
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
        vp9 X = RecyclerView.X(view);
        if (!z && !X.j()) {
            this.b.f.B(X);
        } else {
            ru ruVar = (ru) this.b.f.b;
            q4d q4dVar = (q4d) ruVar.get(X);
            if (q4dVar == null) {
                q4dVar = q4d.a();
                ruVar.put(X, q4dVar);
            }
            q4dVar.a |= 1;
        }
        hp9 hp9Var = (hp9) view.getLayoutParams();
        if (!X.s() && !X.k()) {
            ViewParent parent = view.getParent();
            RecyclerView recyclerView = this.b;
            bb7 bb7Var = this.a;
            if (parent == recyclerView) {
                pl2 pl2Var = (pl2) bb7Var.c;
                int indexOfChild = ((RecyclerView) ((eg9) bb7Var.b).b).indexOfChild(view);
                if (indexOfChild == -1 || pl2Var.F(indexOfChild)) {
                    i2 = -1;
                } else {
                    i2 = indexOfChild - pl2Var.C(indexOfChild);
                }
                if (i == -1) {
                    i = this.a.O();
                }
                if (i2 != -1) {
                    if (i2 != i) {
                        gp9 gp9Var = this.b.y;
                        View q = gp9Var.q(i2);
                        if (q != null) {
                            gp9Var.q(i2);
                            gp9Var.a.t(i2);
                            hp9 hp9Var2 = (hp9) q.getLayoutParams();
                            vp9 X2 = RecyclerView.X(q);
                            boolean j = X2.j();
                            RecyclerView recyclerView2 = gp9Var.b;
                            if (j) {
                                ru ruVar2 = (ru) recyclerView2.f.b;
                                q4d q4dVar2 = (q4d) ruVar2.get(X2);
                                if (q4dVar2 == null) {
                                    q4dVar2 = q4d.a();
                                    ruVar2.put(X2, q4dVar2);
                                }
                                q4dVar2.a |= 1;
                            } else {
                                recyclerView2.f.B(X2);
                            }
                            gp9Var.a.l(q, i, hp9Var2, X2.j());
                        } else {
                            RecyclerView recyclerView3 = gp9Var.b;
                            throw new IllegalArgumentException("Cannot move a child from non-existing index:" + i2 + recyclerView3.toString());
                        }
                    }
                } else {
                    throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.b.indexOfChild(view) + this.b.F());
                }
            } else {
                bb7Var.k(i, view, false);
                hp9Var.c = true;
                rp9 rp9Var = this.e;
                if (rp9Var != null && rp9Var.e) {
                    rp9Var.b.getClass();
                    if (RecyclerView.V(view) == rp9Var.a) {
                        rp9Var.f = view;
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
        if (hp9Var.d) {
            X.a.invalidate();
            hp9Var.d = false;
        }
    }

    public abstract void a0(em2 em2Var, sp9 sp9Var);

    public abstract void b(String str);

    public abstract void b0(sp9 sp9Var);

    public final void c(View view, Rect rect) {
        RecyclerView recyclerView = this.b;
        if (recyclerView == null) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(recyclerView.a0(view));
        }
    }

    public void c0(em2 em2Var, sp9 sp9Var, int i, int i2) {
        this.b.t(i, i2);
    }

    public abstract boolean d();

    public abstract ci6 d0();

    public abstract boolean e();

    public boolean f(hp9 hp9Var) {
        return true;
    }

    public final void f0(em2 em2Var) {
        for (int r = r() - 1; r >= 0; r--) {
            if (!RecyclerView.X(q(r)).r()) {
                h0(r, em2Var);
            }
        }
    }

    public final void g0(em2 em2Var) {
        ArrayList arrayList;
        int size = ((ArrayList) em2Var.c).size();
        int i = size - 1;
        while (true) {
            arrayList = (ArrayList) em2Var.c;
            if (i < 0) {
                break;
            }
            View view = ((vp9) arrayList.get(i)).a;
            vp9 X = RecyclerView.X(view);
            if (!X.r()) {
                X.q(false);
                if (X.l()) {
                    this.b.removeDetachedView(view, false);
                }
                ep9 ep9Var = this.b.g0;
                if (ep9Var != null) {
                    ep9Var.f(X);
                }
                X.q(true);
                vp9 X2 = RecyclerView.X(view);
                X2.p = null;
                X2.q = false;
                X2.l &= -33;
                em2Var.i(X2);
            }
            i--;
        }
        arrayList.clear();
        ArrayList arrayList2 = (ArrayList) em2Var.d;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        if (size > 0) {
            this.b.invalidate();
        }
    }

    public abstract int h(sp9 sp9Var);

    public final void h0(int i, em2 em2Var) {
        View q = q(i);
        if (RecyclerView.X(q).r()) {
            return;
        }
        i0(i);
        em2Var.h(q);
    }

    public abstract int i(sp9 sp9Var);

    public final void i0(int i) {
        if (q(i) != null) {
            bb7 bb7Var = this.a;
            int U = bb7Var.U(i);
            eg9 eg9Var = (eg9) bb7Var.b;
            View childAt = ((RecyclerView) eg9Var.b).getChildAt(U);
            if (childAt != null) {
                if (((pl2) bb7Var.c).H(U)) {
                    bb7Var.E0(childAt);
                }
                eg9Var.j0(U);
            }
        }
    }

    public abstract int j(sp9 sp9Var);

    public final boolean j0(androidx.recyclerview.widget.RecyclerView r8, android.view.View r9, android.graphics.Rect r10, boolean r11, boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gp9.j0(androidx.recyclerview.widget.RecyclerView, android.view.View, android.graphics.Rect, boolean, boolean):boolean");
    }

    public abstract int k(sp9 sp9Var);

    public final void k0() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            recyclerView.requestLayout();
        }
    }

    public abstract int l(sp9 sp9Var);

    public abstract int l0(int i, em2 em2Var, sp9 sp9Var);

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
                vp9 X = RecyclerView.X(q2);
                if (X != null && X.c() == i && !X.r() && (this.b.y0.g || !X.j())) {
                    return q2;
                }
            }
            return null;
        }
        return null;
    }

    public abstract void m0(int i);

    public hp9 n() {
        return new hp9(-2, -2);
    }

    public abstract int n0(int i, em2 em2Var, sp9 sp9Var);

    public hp9 o(Context context, AttributeSet attributeSet) {
        return new hp9(context, attributeSet);
    }

    public final void o0(RecyclerView recyclerView) {
        p0(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
    }

    public hp9 p(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof hp9) {
            return new hp9((hp9) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new hp9((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new hp9(layoutParams);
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
        bb7 bb7Var = this.a;
        if (bb7Var != null) {
            return bb7Var.N(i);
        }
        return null;
    }

    public void q0(Rect rect, int i, int i2) {
        int D = D() + C() + rect.width();
        int B = B() + E() + rect.height();
        RecyclerView recyclerView = this.b;
        WeakHashMap weakHashMap = m4d.a;
        this.b.setMeasuredDimension(g(i, D, recyclerView.getMinimumWidth()), g(i2, B, this.b.getMinimumHeight()));
    }

    public final int r() {
        bb7 bb7Var = this.a;
        if (bb7Var != null) {
            return bb7Var.O();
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
        WeakHashMap weakHashMap = m4d.a;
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

    public final boolean t0(View view, int i, int i2, hp9 hp9Var) {
        if (!view.isLayoutRequested() && this.g && M(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) hp9Var).width) && M(view.getHeight(), i2, ((ViewGroup.MarginLayoutParams) hp9Var).height)) {
            return false;
        }
        return true;
    }

    public int u(em2 em2Var, sp9 sp9Var) {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null && recyclerView.x != null && d()) {
            return this.b.x.b();
        }
        return 1;
    }

    public void u0(RecyclerView recyclerView, sp9 sp9Var, int i) {
        ei6 ei6Var = new ei6(recyclerView.getContext());
        ei6Var.a = i;
        v0(ei6Var);
    }

    public final void v0(rp9 rp9Var) {
        rp9 rp9Var2 = this.e;
        if (rp9Var2 != null && rp9Var != rp9Var2 && rp9Var2.e) {
            rp9Var2.h();
        }
        this.e = rp9Var;
        RecyclerView recyclerView = this.b;
        rp9Var.getClass();
        recyclerView.S0 = true;
        up9 up9Var = recyclerView.v0;
        RecyclerView recyclerView2 = up9Var.h;
        if (recyclerView2.S0) {
            recyclerView2.removeCallbacks(up9Var);
            up9Var.c.abortAnimation();
        }
        if (rp9Var.h) {
            Log.w("RecyclerView", "An instance of " + rp9Var.getClass().getSimpleName() + " was started more than once. Each instance of" + rp9Var.getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
        }
        rp9Var.b = recyclerView;
        rp9Var.c = this;
        int i = rp9Var.a;
        if (i != -1) {
            recyclerView.y0.a = i;
            rp9Var.e = true;
            rp9Var.d = true;
            rp9Var.f = recyclerView.y.m(i);
            rp9Var.e();
            rp9Var.b.v0.a();
            rp9Var.h = true;
            return;
        }
        wo6.j("Invalid target position");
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
