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
public abstract class ia9 {
    public oz6 a;
    public RecyclerView b;
    public final nmb c;
    public final nmb d;
    public ta9 e;
    public boolean f;
    public final boolean g;
    public final boolean h;
    public int i;
    public boolean j;
    public int k;
    public int l;
    public int m;
    public int n;

    public ia9() {
        dr8 dr8Var = new dr8(this, (byte) 5);
        ha9 ha9Var = new ha9(this, (byte) 0);
        this.c = new nmb(dr8Var);
        this.d = new nmb(ha9Var);
        this.f = false;
        this.g = true;
        this.h = true;
    }

    public static int G(View view) {
        return ((ja9) view.getLayoutParams()).b();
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
        ja9 ja9Var = (ja9) view.getLayoutParams();
        Rect rect = ja9Var.b;
        view.layout(i + rect.left + ((ViewGroup.MarginLayoutParams) ja9Var).leftMargin, i2 + rect.top + ((ViewGroup.MarginLayoutParams) ja9Var).topMargin, (i3 - rect.right) - ((ViewGroup.MarginLayoutParams) ja9Var).rightMargin, (i4 - rect.bottom) - ((ViewGroup.MarginLayoutParams) ja9Var).bottomMargin);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ia9.s(boolean, int, int, int, int):int");
    }

    public static int v(View view) {
        return view.getBottom() + ((ja9) view.getLayoutParams()).b.bottom;
    }

    public static int w(View view) {
        return view.getLeft() - ((ja9) view.getLayoutParams()).b.left;
    }

    public static void w0(View view) {
        xa9 V = RecyclerView.V(view);
        V.l &= -129;
        V.o();
        V.a(4);
    }

    public static int x(View view) {
        return view.getRight() + ((ja9) view.getLayoutParams()).b.right;
    }

    public static int y(View view) {
        return view.getTop() - ((ja9) view.getLayoutParams()).b.top;
    }

    public final int A() {
        aa9 aa9Var;
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            aa9Var = recyclerView.getAdapter();
        } else {
            aa9Var = null;
        }
        if (aa9Var != null) {
            return aa9Var.b();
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

    public int H(vi2 vi2Var, ua9 ua9Var) {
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
        Rect rect2 = ((ja9) view.getLayoutParams()).b;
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
            xa9 V = RecyclerView.V(view);
            V.a(128);
            this.b.f.p(V);
            return;
        }
        no5.i("View should be fully attached to be ignored".concat(this.b.D()));
    }

    public void O(View view) {
        ja9 ja9Var = (ja9) view.getLayoutParams();
        Rect Y = this.b.Y(view);
        int i = Y.left + Y.right;
        int i2 = Y.top + Y.bottom;
        int s = s(d(), this.m, this.k, D() + C() + ((ViewGroup.MarginLayoutParams) ja9Var).leftMargin + ((ViewGroup.MarginLayoutParams) ja9Var).rightMargin + i, ((ViewGroup.MarginLayoutParams) ja9Var).width);
        int s2 = s(e(), this.n, this.l, B() + E() + ((ViewGroup.MarginLayoutParams) ja9Var).topMargin + ((ViewGroup.MarginLayoutParams) ja9Var).bottomMargin + i2, ((ViewGroup.MarginLayoutParams) ja9Var).height);
        if (t0(view, s, s2, ja9Var)) {
            view.measure(s, s2);
        }
    }

    public abstract View Q(View view, int i, vi2 vi2Var, ua9 ua9Var);

    public void R(vi2 vi2Var, ua9 ua9Var, v4 v4Var) {
        AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
        if (this.b.canScrollVertically(-1) || this.b.canScrollHorizontally(-1)) {
            v4Var.a(8192);
            accessibilityNodeInfo.setScrollable(true);
        }
        if (this.b.canScrollVertically(1) || this.b.canScrollHorizontally(1)) {
            v4Var.a(4096);
            accessibilityNodeInfo.setScrollable(true);
        }
        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(H(vi2Var, ua9Var), u(vi2Var, ua9Var), false, 0));
    }

    public void S(vi2 vi2Var, ua9 ua9Var, View view, v4 v4Var) {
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
        xa9 V = RecyclerView.V(view);
        if (V != null && !V.j()) {
            oz6 oz6Var = this.a;
            if (!((ArrayList) oz6Var.d).contains(V.a)) {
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
        xa9 V = RecyclerView.V(view);
        if (!z && !V.j()) {
            this.b.f.o(V);
        } else {
            qt qtVar = (qt) this.b.f.b;
            pkc pkcVar = (pkc) qtVar.get(V);
            if (pkcVar == null) {
                pkcVar = pkc.a();
                qtVar.put(V, pkcVar);
            }
            pkcVar.a |= 1;
        }
        ja9 ja9Var = (ja9) view.getLayoutParams();
        if (!V.s() && !V.k()) {
            ViewParent parent = view.getParent();
            RecyclerView recyclerView = this.b;
            oz6 oz6Var = this.a;
            if (parent == recyclerView) {
                gi2 gi2Var = (gi2) oz6Var.c;
                int indexOfChild = ((RecyclerView) ((a54) oz6Var.b).b).indexOfChild(view);
                if (indexOfChild == -1 || gi2Var.x(indexOfChild)) {
                    i2 = -1;
                } else {
                    i2 = indexOfChild - gi2Var.q(indexOfChild);
                }
                if (i == -1) {
                    i = this.a.K();
                }
                if (i2 != -1) {
                    if (i2 != i) {
                        ia9 ia9Var = this.b.y;
                        View q = ia9Var.q(i2);
                        if (q != null) {
                            ia9Var.q(i2);
                            ia9Var.a.z(i2);
                            ja9 ja9Var2 = (ja9) q.getLayoutParams();
                            xa9 V2 = RecyclerView.V(q);
                            boolean j = V2.j();
                            RecyclerView recyclerView2 = ia9Var.b;
                            if (j) {
                                qt qtVar2 = (qt) recyclerView2.f.b;
                                pkc pkcVar2 = (pkc) qtVar2.get(V2);
                                if (pkcVar2 == null) {
                                    pkcVar2 = pkc.a();
                                    qtVar2.put(V2, pkcVar2);
                                }
                                pkcVar2.a |= 1;
                            } else {
                                recyclerView2.f.o(V2);
                            }
                            ia9Var.a.t(q, i, ja9Var2, V2.j());
                        } else {
                            RecyclerView recyclerView3 = ia9Var.b;
                            throw new IllegalArgumentException("Cannot move a child from non-existing index:" + i2 + recyclerView3.toString());
                        }
                    }
                } else {
                    throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.b.indexOfChild(view) + this.b.D());
                }
            } else {
                oz6Var.r(i, view, false);
                ja9Var.c = true;
                ta9 ta9Var = this.e;
                if (ta9Var != null && ta9Var.e) {
                    ta9Var.b.getClass();
                    if (RecyclerView.T(view) == ta9Var.a) {
                        ta9Var.f = view;
                    }
                }
            }
        } else {
            if (V.k()) {
                V.p.l(V);
            } else {
                V.l &= -33;
            }
            this.a.t(view, i, view.getLayoutParams(), false);
        }
        if (ja9Var.d) {
            V.a.invalidate();
            ja9Var.d = false;
        }
    }

    public abstract void a0(vi2 vi2Var, ua9 ua9Var);

    public abstract void b(String str);

    public abstract void b0(ua9 ua9Var);

    public final void c(View view, Rect rect) {
        RecyclerView recyclerView = this.b;
        if (recyclerView == null) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(recyclerView.Y(view));
        }
    }

    public void c0(vi2 vi2Var, ua9 ua9Var, int i, int i2) {
        this.b.r(i, i2);
    }

    public abstract boolean d();

    public abstract u66 d0();

    public abstract boolean e();

    public boolean f(ja9 ja9Var) {
        return true;
    }

    public final void f0(vi2 vi2Var) {
        for (int r = r() - 1; r >= 0; r--) {
            if (!RecyclerView.V(q(r)).r()) {
                h0(r, vi2Var);
            }
        }
    }

    public final void g0(vi2 vi2Var) {
        ArrayList arrayList;
        int size = ((ArrayList) vi2Var.c).size();
        int i = size - 1;
        while (true) {
            arrayList = (ArrayList) vi2Var.c;
            if (i < 0) {
                break;
            }
            View view = ((xa9) arrayList.get(i)).a;
            xa9 V = RecyclerView.V(view);
            if (!V.r()) {
                V.q(false);
                if (V.l()) {
                    this.b.removeDetachedView(view, false);
                }
                fa9 fa9Var = this.b.d0;
                if (fa9Var != null) {
                    fa9Var.f(V);
                }
                V.q(true);
                xa9 V2 = RecyclerView.V(view);
                V2.p = null;
                V2.q = false;
                V2.l &= -33;
                vi2Var.i(V2);
            }
            i--;
        }
        arrayList.clear();
        ArrayList arrayList2 = (ArrayList) vi2Var.d;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        if (size > 0) {
            this.b.invalidate();
        }
    }

    public abstract int h(ua9 ua9Var);

    public final void h0(int i, vi2 vi2Var) {
        View q = q(i);
        if (RecyclerView.V(q).r()) {
            return;
        }
        i0(i);
        vi2Var.h(q);
    }

    public abstract int i(ua9 ua9Var);

    public final void i0(int i) {
        if (q(i) != null) {
            oz6 oz6Var = this.a;
            int P = oz6Var.P(i);
            a54 a54Var = (a54) oz6Var.b;
            View childAt = ((RecyclerView) a54Var.b).getChildAt(P);
            if (childAt != null) {
                if (((gi2) oz6Var.c).z(P)) {
                    oz6Var.x0(childAt);
                }
                a54Var.W(P);
            }
        }
    }

    public abstract int j(ua9 ua9Var);

    public final boolean j0(androidx.recyclerview.widget.RecyclerView r8, android.view.View r9, android.graphics.Rect r10, boolean r11, boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ia9.j0(androidx.recyclerview.widget.RecyclerView, android.view.View, android.graphics.Rect, boolean, boolean):boolean");
    }

    public abstract int k(ua9 ua9Var);

    public final void k0() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            recyclerView.requestLayout();
        }
    }

    public abstract int l(ua9 ua9Var);

    public abstract int l0(int i, vi2 vi2Var, ua9 ua9Var);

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
                xa9 V = RecyclerView.V(q2);
                if (V != null && V.c() == i && !V.r() && (this.b.v0.g || !V.j())) {
                    return q2;
                }
            }
            return null;
        }
        return null;
    }

    public abstract void m0(int i);

    public ja9 n() {
        return new ja9(-2, -2);
    }

    public abstract int n0(int i, vi2 vi2Var, ua9 ua9Var);

    public ja9 o(Context context, AttributeSet attributeSet) {
        return new ja9(context, attributeSet);
    }

    public final void o0(RecyclerView recyclerView) {
        p0(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
    }

    public ja9 p(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ja9) {
            return new ja9((ja9) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new ja9((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new ja9(layoutParams);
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
        oz6 oz6Var = this.a;
        if (oz6Var != null) {
            return oz6Var.I(i);
        }
        return null;
    }

    public void q0(Rect rect, int i, int i2) {
        int D = D() + C() + rect.width();
        int B = B() + E() + rect.height();
        RecyclerView recyclerView = this.b;
        WeakHashMap weakHashMap = lkc.a;
        this.b.setMeasuredDimension(g(i, D, recyclerView.getMinimumWidth()), g(i2, B, this.b.getMinimumHeight()));
    }

    public final int r() {
        oz6 oz6Var = this.a;
        if (oz6Var != null) {
            return oz6Var.K();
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
        WeakHashMap weakHashMap = lkc.a;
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

    public final boolean t0(View view, int i, int i2, ja9 ja9Var) {
        if (!view.isLayoutRequested() && this.g && M(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) ja9Var).width) && M(view.getHeight(), i2, ((ViewGroup.MarginLayoutParams) ja9Var).height)) {
            return false;
        }
        return true;
    }

    public int u(vi2 vi2Var, ua9 ua9Var) {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null && recyclerView.x != null && d()) {
            return this.b.x.b();
        }
        return 1;
    }

    public void u0(RecyclerView recyclerView, ua9 ua9Var, int i) {
        w66 w66Var = new w66(recyclerView.getContext());
        w66Var.a = i;
        v0(w66Var);
    }

    public final void v0(ta9 ta9Var) {
        ta9 ta9Var2 = this.e;
        if (ta9Var2 != null && ta9Var != ta9Var2 && ta9Var2.e) {
            ta9Var2.h();
        }
        this.e = ta9Var;
        RecyclerView recyclerView = this.b;
        ta9Var.getClass();
        recyclerView.P0 = true;
        wa9 wa9Var = recyclerView.s0;
        RecyclerView recyclerView2 = wa9Var.h;
        if (recyclerView2.P0) {
            recyclerView2.removeCallbacks(wa9Var);
            wa9Var.c.abortAnimation();
        }
        if (ta9Var.h) {
            Log.w("RecyclerView", "An instance of " + ta9Var.getClass().getSimpleName() + " was started more than once. Each instance of" + ta9Var.getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
        }
        ta9Var.b = recyclerView;
        ta9Var.c = this;
        int i = ta9Var.a;
        if (i != -1) {
            recyclerView.v0.a = i;
            ta9Var.e = true;
            ta9Var.d = true;
            ta9Var.f = recyclerView.y.m(i);
            ta9Var.e();
            ta9Var.b.s0.a();
            ta9Var.h = true;
            return;
        }
        no5.i("Invalid target position");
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
