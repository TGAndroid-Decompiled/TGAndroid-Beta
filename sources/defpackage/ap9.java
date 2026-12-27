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
public abstract class ap9 {
    public ta7 a;
    public RecyclerView b;
    public final x5b c;
    public final x5b d;
    public lp9 e;
    public boolean f;
    public final boolean g;
    public final boolean h;
    public int i;
    public boolean j;
    public int k;
    public int l;
    public int m;
    public int n;

    public ap9() {
        c89 c89Var = new c89(this, (byte) 4);
        kc5 kc5Var = new kc5(this, (byte) 24);
        this.c = new x5b(c89Var);
        this.d = new x5b(kc5Var);
        this.f = false;
        this.g = true;
        this.h = true;
    }

    public static int G(View view) {
        return ((bp9) view.getLayoutParams()).a();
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
        bp9 bp9Var = (bp9) view.getLayoutParams();
        Rect rect = bp9Var.b;
        view.layout(i + rect.left + ((ViewGroup.MarginLayoutParams) bp9Var).leftMargin, i2 + rect.top + ((ViewGroup.MarginLayoutParams) bp9Var).topMargin, (i3 - rect.right) - ((ViewGroup.MarginLayoutParams) bp9Var).rightMargin, (i4 - rect.bottom) - ((ViewGroup.MarginLayoutParams) bp9Var).bottomMargin);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ap9.s(boolean, int, int, int, int):int");
    }

    public static int v(View view) {
        return view.getBottom() + ((bp9) view.getLayoutParams()).b.bottom;
    }

    public static int w(View view) {
        return view.getLeft() - ((bp9) view.getLayoutParams()).b.left;
    }

    public static void w0(View view) {
        pp9 X = RecyclerView.X(view);
        X.l &= -129;
        X.o();
        X.a(4);
    }

    public static int x(View view) {
        return view.getRight() + ((bp9) view.getLayoutParams()).b.right;
    }

    public static int y(View view) {
        return view.getTop() - ((bp9) view.getLayoutParams()).b.top;
    }

    public final int A() {
        to9 to9Var;
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            to9Var = recyclerView.getAdapter();
        } else {
            to9Var = null;
        }
        if (to9Var != null) {
            return to9Var.b();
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

    public int H(vl2 vl2Var, mp9 mp9Var) {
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
        Rect rect2 = ((bp9) view.getLayoutParams()).b;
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
            pp9 X = RecyclerView.X(view);
            X.a(128);
            this.b.f.B(X);
            return;
        }
        po6.j("View should be fully attached to be ignored".concat(this.b.F()));
    }

    public void O(View view) {
        bp9 bp9Var = (bp9) view.getLayoutParams();
        Rect a0 = this.b.a0(view);
        int i = a0.left + a0.right;
        int i2 = a0.top + a0.bottom;
        int s = s(d(), this.m, this.k, D() + C() + ((ViewGroup.MarginLayoutParams) bp9Var).leftMargin + ((ViewGroup.MarginLayoutParams) bp9Var).rightMargin + i, ((ViewGroup.MarginLayoutParams) bp9Var).width);
        int s2 = s(e(), this.n, this.l, B() + E() + ((ViewGroup.MarginLayoutParams) bp9Var).topMargin + ((ViewGroup.MarginLayoutParams) bp9Var).bottomMargin + i2, ((ViewGroup.MarginLayoutParams) bp9Var).height);
        if (t0(view, s, s2, bp9Var)) {
            view.measure(s, s2);
        }
    }

    public abstract View Q(View view, int i, vl2 vl2Var, mp9 mp9Var);

    public void R(vl2 vl2Var, mp9 mp9Var, v4 v4Var) {
        AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
        if (this.b.canScrollVertically(-1) || this.b.canScrollHorizontally(-1)) {
            v4Var.a(8192);
            accessibilityNodeInfo.setScrollable(true);
        }
        if (this.b.canScrollVertically(1) || this.b.canScrollHorizontally(1)) {
            v4Var.a(4096);
            accessibilityNodeInfo.setScrollable(true);
        }
        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(H(vl2Var, mp9Var), u(vl2Var, mp9Var), false, 0));
    }

    public void S(vl2 vl2Var, mp9 mp9Var, View view, v4 v4Var) {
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
        pp9 X = RecyclerView.X(view);
        if (X != null && !X.j()) {
            ta7 ta7Var = this.a;
            if (!((ArrayList) ta7Var.d).contains(X.a)) {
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
        pp9 X = RecyclerView.X(view);
        if (!z && !X.j()) {
            this.b.f.A(X);
        } else {
            pu puVar = (pu) this.b.f.b;
            wne wneVar = (wne) puVar.get(X);
            if (wneVar == null) {
                wneVar = wne.a();
                puVar.put(X, wneVar);
            }
            wneVar.a |= 1;
        }
        bp9 bp9Var = (bp9) view.getLayoutParams();
        if (!X.s() && !X.k()) {
            ViewParent parent = view.getParent();
            RecyclerView recyclerView = this.b;
            ta7 ta7Var = this.a;
            if (parent == recyclerView) {
                gl2 gl2Var = (gl2) ta7Var.c;
                int indexOfChild = ((RecyclerView) ((kc5) ta7Var.b).b).indexOfChild(view);
                if (indexOfChild == -1 || gl2Var.F(indexOfChild)) {
                    i2 = -1;
                } else {
                    i2 = indexOfChild - gl2Var.z(indexOfChild);
                }
                if (i == -1) {
                    i = this.a.J();
                }
                if (i2 != -1) {
                    if (i2 != i) {
                        ap9 ap9Var = this.b.y;
                        View q = ap9Var.q(i2);
                        if (q != null) {
                            ap9Var.q(i2);
                            ap9Var.a.y(i2);
                            bp9 bp9Var2 = (bp9) q.getLayoutParams();
                            pp9 X2 = RecyclerView.X(q);
                            boolean j = X2.j();
                            RecyclerView recyclerView2 = ap9Var.b;
                            if (j) {
                                pu puVar2 = (pu) recyclerView2.f.b;
                                wne wneVar2 = (wne) puVar2.get(X2);
                                if (wneVar2 == null) {
                                    wneVar2 = wne.a();
                                    puVar2.put(X2, wneVar2);
                                }
                                wneVar2.a |= 1;
                            } else {
                                recyclerView2.f.A(X2);
                            }
                            ap9Var.a.m(q, i, bp9Var2, X2.j());
                        } else {
                            RecyclerView recyclerView3 = ap9Var.b;
                            throw new IllegalArgumentException("Cannot move a child from non-existing index:" + i2 + recyclerView3.toString());
                        }
                    }
                } else {
                    throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.b.indexOfChild(view) + this.b.F());
                }
            } else {
                ta7Var.l(i, view, false);
                bp9Var.c = true;
                lp9 lp9Var = this.e;
                if (lp9Var != null && lp9Var.e) {
                    lp9Var.b.getClass();
                    if (RecyclerView.V(view) == lp9Var.a) {
                        lp9Var.f = view;
                    }
                }
            }
        } else {
            if (X.k()) {
                X.p.l(X);
            } else {
                X.l &= -33;
            }
            this.a.m(view, i, view.getLayoutParams(), false);
        }
        if (bp9Var.d) {
            X.a.invalidate();
            bp9Var.d = false;
        }
    }

    public abstract void a0(vl2 vl2Var, mp9 mp9Var);

    public abstract void b(String str);

    public abstract void b0(mp9 mp9Var);

    public final void c(View view, Rect rect) {
        RecyclerView recyclerView = this.b;
        if (recyclerView == null) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(recyclerView.a0(view));
        }
    }

    public void c0(vl2 vl2Var, mp9 mp9Var, int i, int i2) {
        this.b.t(i, i2);
    }

    public abstract boolean d();

    public abstract wh6 d0();

    public abstract boolean e();

    public boolean f(bp9 bp9Var) {
        return true;
    }

    public final void f0(vl2 vl2Var) {
        for (int r = r() - 1; r >= 0; r--) {
            if (!RecyclerView.X(q(r)).r()) {
                h0(r, vl2Var);
            }
        }
    }

    public final void g0(vl2 vl2Var) {
        ArrayList arrayList;
        int size = ((ArrayList) vl2Var.c).size();
        int i = size - 1;
        while (true) {
            arrayList = (ArrayList) vl2Var.c;
            if (i < 0) {
                break;
            }
            View view = ((pp9) arrayList.get(i)).a;
            pp9 X = RecyclerView.X(view);
            if (!X.r()) {
                X.q(false);
                if (X.l()) {
                    this.b.removeDetachedView(view, false);
                }
                yo9 yo9Var = this.b.g0;
                if (yo9Var != null) {
                    yo9Var.f(X);
                }
                X.q(true);
                pp9 X2 = RecyclerView.X(view);
                X2.p = null;
                X2.q = false;
                X2.l &= -33;
                vl2Var.i(X2);
            }
            i--;
        }
        arrayList.clear();
        ArrayList arrayList2 = (ArrayList) vl2Var.d;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        if (size > 0) {
            this.b.invalidate();
        }
    }

    public abstract int h(mp9 mp9Var);

    public final void h0(int i, vl2 vl2Var) {
        View q = q(i);
        if (RecyclerView.X(q).r()) {
            return;
        }
        i0(i);
        vl2Var.h(q);
    }

    public abstract int i(mp9 mp9Var);

    public final void i0(int i) {
        if (q(i) != null) {
            ta7 ta7Var = this.a;
            int R = ta7Var.R(i);
            kc5 kc5Var = (kc5) ta7Var.b;
            View childAt = ((RecyclerView) kc5Var.b).getChildAt(R);
            if (childAt != null) {
                if (((gl2) ta7Var.c).H(R)) {
                    ta7Var.D0(childAt);
                }
                kc5Var.g1(R);
            }
        }
    }

    public abstract int j(mp9 mp9Var);

    public final boolean j0(androidx.recyclerview.widget.RecyclerView r8, android.view.View r9, android.graphics.Rect r10, boolean r11, boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ap9.j0(androidx.recyclerview.widget.RecyclerView, android.view.View, android.graphics.Rect, boolean, boolean):boolean");
    }

    public abstract int k(mp9 mp9Var);

    public final void k0() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            recyclerView.requestLayout();
        }
    }

    public abstract int l(mp9 mp9Var);

    public abstract int l0(int i, vl2 vl2Var, mp9 mp9Var);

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
                pp9 X = RecyclerView.X(q2);
                if (X != null && X.c() == i && !X.r() && (this.b.y0.g || !X.j())) {
                    return q2;
                }
            }
            return null;
        }
        return null;
    }

    public abstract void m0(int i);

    public bp9 n() {
        return new bp9(-2, -2);
    }

    public abstract int n0(int i, vl2 vl2Var, mp9 mp9Var);

    public bp9 o(Context context, AttributeSet attributeSet) {
        return new bp9(context, attributeSet);
    }

    public final void o0(RecyclerView recyclerView) {
        p0(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
    }

    public bp9 p(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof bp9) {
            return new bp9((bp9) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new bp9((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new bp9(layoutParams);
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
        ta7 ta7Var = this.a;
        if (ta7Var != null) {
            return ta7Var.H(i);
        }
        return null;
    }

    public void q0(Rect rect, int i, int i2) {
        int D = D() + C() + rect.width();
        int B = B() + E() + rect.height();
        RecyclerView recyclerView = this.b;
        WeakHashMap weakHashMap = sne.a;
        this.b.setMeasuredDimension(g(i, D, recyclerView.getMinimumWidth()), g(i2, B, this.b.getMinimumHeight()));
    }

    public final int r() {
        ta7 ta7Var = this.a;
        if (ta7Var != null) {
            return ta7Var.J();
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
        WeakHashMap weakHashMap = sne.a;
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

    public final boolean t0(View view, int i, int i2, bp9 bp9Var) {
        if (!view.isLayoutRequested() && this.g && M(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) bp9Var).width) && M(view.getHeight(), i2, ((ViewGroup.MarginLayoutParams) bp9Var).height)) {
            return false;
        }
        return true;
    }

    public int u(vl2 vl2Var, mp9 mp9Var) {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null && recyclerView.x != null && d()) {
            return this.b.x.b();
        }
        return 1;
    }

    public void u0(RecyclerView recyclerView, mp9 mp9Var, int i) {
        yh6 yh6Var = new yh6(recyclerView.getContext());
        yh6Var.a = i;
        v0(yh6Var);
    }

    public final void v0(lp9 lp9Var) {
        lp9 lp9Var2 = this.e;
        if (lp9Var2 != null && lp9Var != lp9Var2 && lp9Var2.e) {
            lp9Var2.h();
        }
        this.e = lp9Var;
        RecyclerView recyclerView = this.b;
        lp9Var.getClass();
        recyclerView.S0 = true;
        op9 op9Var = recyclerView.v0;
        RecyclerView recyclerView2 = op9Var.h;
        if (recyclerView2.S0) {
            recyclerView2.removeCallbacks(op9Var);
            op9Var.c.abortAnimation();
        }
        if (lp9Var.h) {
            Log.w("RecyclerView", "An instance of " + lp9Var.getClass().getSimpleName() + " was started more than once. Each instance of" + lp9Var.getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
        }
        lp9Var.b = recyclerView;
        lp9Var.c = this;
        int i = lp9Var.a;
        if (i != -1) {
            recyclerView.y0.a = i;
            lp9Var.e = true;
            lp9Var.d = true;
            lp9Var.f = recyclerView.y.m(i);
            lp9Var.e();
            lp9Var.b.v0.a();
            lp9Var.h = true;
            return;
        }
        po6.j("Invalid target position");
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
