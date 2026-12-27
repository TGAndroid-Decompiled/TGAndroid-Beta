package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.os.SystemClock;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
public class k3b extends FrameLayout implements dz7 {
    public final yu7 H;
    public oo9 I;
    public RecyclerView J;
    public RecyclerView K;
    public fpe L;
    public View M;
    public View N;
    public View O;
    public View P;
    public h3b Q;
    public g3b R;
    public i3b S;
    public View T;
    public int U;
    public int V;
    public int W;
    public boolean a;
    public int a0;
    public int b;
    public float b0;
    public int c;
    public float c0;
    public long d;
    public float d0;
    public long e;
    public float e0;
    public long f;
    public float f0;
    public boolean g0;
    public long h;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public boolean l0;
    public final g9a m0;
    public int n;
    public final bk7 n0;
    public final gc o0;
    public int r;
    public final RectF s;
    public final af6 w;
    public final ai9 x;
    public final int[] y;

    public k3b(Context context) {
        super(context);
        this.s = new RectF();
        this.x = new ai9((byte) 3);
        this.y = new int[2];
        this.H = new Object();
        this.m0 = new g9a(this, (byte) 5);
        this.n0 = new bk7(this, (byte) 27);
        this.o0 = new gc(this, (byte) 10);
        setClipChildren(false);
        setClipToPadding(false);
        af6 af6Var = new af6(this, context);
        this.w = af6Var;
        addView(af6Var, new FrameLayout.LayoutParams(-1, -1));
    }

    public static String h(View view) {
        int b;
        if (view == null) {
            return "null";
        }
        String str = view.getClass().getSimpleName() + "@" + Integer.toHexString(System.identityHashCode(view)) + "(x=" + view.getTranslationX() + ",y=" + view.getTranslationY() + ",w=" + view.getWidth() + ",visibility=" + view.getVisibility() + ",attached=" + view.isAttachedToWindow() + ",top=" + view.getTop() + ",height=" + view.getHeight() + ",layoutRequested=" + view.isLayoutRequested();
        if (view instanceof RecyclerView) {
            RecyclerView recyclerView = (RecyclerView) view;
            StringBuilder l = w50.l(str, ",scrollState=");
            l.append(recyclerView.getScrollState());
            l.append(",up=");
            l.append(recyclerView.canScrollVertically(-1));
            l.append(",down=");
            l.append(recyclerView.canScrollVertically(1));
            l.append(",layout=");
            l.append(recyclerView.g0());
            l.append(",pendingUpdates=");
            l.append(recyclerView.d0());
            l.append(",animating=");
            l.append(recyclerView.f0());
            l.append(",paddingTop=");
            l.append(recyclerView.getPaddingTop());
            l.append(",count=");
            if (recyclerView.getAdapter() == null) {
                b = 0;
            } else {
                b = recyclerView.getAdapter().b();
            }
            l.append(b);
            str = l.toString();
        }
        return str.concat(")");
    }

    public static float j(RecyclerView recyclerView) {
        ap9 layoutManager = recyclerView.getLayoutManager();
        if (layoutManager == null || !recyclerView.canScrollVertically(-1)) {
            return 0.0f;
        }
        View m = layoutManager.m(0);
        if (m == null) {
            return Float.POSITIVE_INFINITY;
        }
        return Math.max(0.0f, (recyclerView.getPaddingTop() - ap9.y(m)) + ((ViewGroup.MarginLayoutParams) ((bp9) m.getLayoutParams())).topMargin);
    }

    private void setBleed(RecyclerView recyclerView) {
        ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            int i = marginLayoutParams.topMargin;
            int i2 = this.W;
            if (i == (-i2) && marginLayoutParams.bottomMargin == (-this.a0)) {
                return;
            }
            marginLayoutParams.topMargin = -i2;
            marginLayoutParams.bottomMargin = -this.a0;
            recyclerView.setLayoutParams(marginLayoutParams);
        }
    }

    private void setTabsPinned(boolean z) {
        String str;
        if (this.i0 == z) {
            return;
        }
        this.i0 = z;
        if (z) {
            str = "TABS_PINNED";
        } else {
            str = "TABS_UNPINNED";
        }
        f(str, this.I, 0, 0, true);
        this.Q.r(z);
    }

    public static void w(RecyclerView recyclerView, int i, int i2) {
        View view;
        int i3;
        if (recyclerView.getPaddingTop() != i || recyclerView.getPaddingBottom() != i2) {
            ap9 layoutManager = recyclerView.getLayoutManager();
            int i4 = 0;
            if (layoutManager != null && layoutManager.r() != 0) {
                view = layoutManager.q(0);
            } else {
                view = null;
            }
            if (view == null) {
                i3 = -1;
            } else {
                layoutManager.getClass();
                int a = ((bp9) view.getLayoutParams()).a();
                int y = (ap9.y(view) - recyclerView.getPaddingTop()) - ((ViewGroup.MarginLayoutParams) ((bp9) view.getLayoutParams())).topMargin;
                i3 = a;
                i4 = y;
            }
            recyclerView.setPadding(recyclerView.getPaddingLeft(), i, recyclerView.getPaddingRight(), i2);
            if (i3 != -1 && (layoutManager instanceof xh6)) {
                ((xh6) layoutManager).g1(i3, i4);
            }
        }
    }

    public final void A(int i, int i2) {
        this.W = Math.max(0, i);
        this.a0 = Math.max(0, i2);
        requestLayout();
        C();
    }

    public final void B() {
        View[] viewPages;
        f("STOP_SCROLLING", null, 0, 0, true);
        oo9 oo9Var = this.I;
        if (oo9Var != null) {
            oo9Var.I0();
        }
        fpe fpeVar = this.L;
        if (fpeVar != null && this.S != null) {
            for (View view : fpeVar.getViewPages()) {
                if (view != null) {
                    this.S.i(view).I0();
                }
            }
        }
    }

    public final void C() {
        View[] viewPages;
        float g;
        View view;
        yu7 yu7Var = this.H;
        if (!this.g0 && this.Q != null) {
            boolean z = true;
            this.g0 = true;
            try {
                float f = this.e0;
                D();
                oo9 oo9Var = this.I;
                if (oo9Var != null && !this.l0) {
                    setBleed(oo9Var);
                    oo9 oo9Var2 = this.I;
                    int i = this.W;
                    this.Q.getClass();
                    w(oo9Var2, i, this.a0);
                }
                fpe fpeVar = this.L;
                if (fpeVar != null && this.S != null && this.N != null) {
                    for (View view2 : fpeVar.getViewPages()) {
                        if (view2 != null && view2.getParent() == this.L) {
                            b(this.S.i(view2));
                        }
                    }
                    t();
                    float p = p();
                    boolean isInfinite = Float.isInfinite(p);
                    af6 af6Var = this.w;
                    float f2 = 0.0f;
                    if (isInfinite) {
                        this.e0 = Float.POSITIVE_INFINITY;
                        this.M.setVisibility(4);
                        this.N.setVisibility(4);
                        oo9 oo9Var3 = this.I;
                        if (oo9Var3 != null) {
                            oo9Var3.setTranslationY(0.0f);
                        }
                        setTabsPinned(false);
                        if (f != this.e0) {
                            af6Var.invalidate();
                        }
                    } else {
                        float f3 = this.b0;
                        if (p > f3 + 0.5f) {
                            f3 = p;
                        }
                        this.d0 = f3;
                        this.M.setVisibility(0);
                        this.N.setVisibility(0);
                        if (this.h0) {
                            this.e0 = yu7Var.b();
                            this.f0 = Math.max(yu7Var.d, yu7Var.b());
                            View view3 = this.O;
                            float max = Math.max(0.0f, yu7Var.a - yu7Var.d);
                            if (!yu7Var.f) {
                                f2 = yu7Var.b() - yu7Var.b;
                            }
                            x(view3, max + f2);
                            x(this.P, Math.max(yu7Var.d, yu7Var.b()) - yu7Var.d);
                        } else {
                            RecyclerView recyclerView = this.J;
                            if (recyclerView == null) {
                                g = 0.0f;
                            } else {
                                g = this.S.g(recyclerView);
                            }
                            float max2 = this.d0 - Math.max(0.0f, Math.min(g, Math.max(0.0f, this.b0 - this.c0)));
                            this.e0 = max2;
                            this.f0 = Math.max(this.b0, max2);
                            x(this.L.getCurrentView(), Math.max(0.0f, this.d0 - this.b0));
                        }
                        this.I.setTranslationY(this.e0 - p);
                        this.N.setTranslationY(this.f0 - view.getTop());
                        if (this.f0 > this.b0 + 0.5f) {
                            z = false;
                        }
                        setTabsPinned(z);
                        this.Q.getClass();
                        if (f != this.e0) {
                            af6Var.invalidate();
                        }
                    }
                }
            } finally {
                this.g0 = false;
            }
        }
    }

    public final void D() {
        boolean z;
        h3b h3bVar = this.Q;
        if (h3bVar == null) {
            return;
        }
        float b0 = h3bVar.b0();
        this.Q.getClass();
        if (!Float.isNaN(b0) && !Float.isInfinite(b0) && b0 >= 0.0f) {
            if (this.j0 && (b0 != this.b0 || 0.0f != this.c0)) {
                float p = p();
                if (!Float.isInfinite(p)) {
                    float f = this.b0;
                    if (p > 0.5f + f && p >= b0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z && b0 != f) {
                        this.k0 = true;
                    }
                    if (this.h0) {
                        yu7 yu7Var = this.H;
                        float f2 = yu7Var.e;
                        if (z) {
                            p = b0;
                        }
                        i3b i3bVar = this.S;
                        yu7Var.a(p, i3bVar.g(i3bVar.i(this.O)), b0, 0.0f);
                        yu7Var.e = Math.max(0.0f, Math.min(1.0f, f2));
                        this.w.invalidate();
                    }
                }
            }
            this.b0 = b0;
            this.c0 = 0.0f;
            this.j0 = true;
            return;
        }
        po6.j("Require finite 0 <= commonHiddenTop <= tabsPinnedTop");
    }

    public final void a() {
        g3b g3bVar;
        f("ALIGN_BOUNDARY", this.I, 0, 0, true);
        if (this.I != null && (g3bVar = this.R) != null && this.Q != null) {
            int b = g3bVar.b();
            ap9 layoutManager = this.I.getLayoutManager();
            if (b != -1 && (layoutManager instanceof xh6)) {
                D();
                ((xh6) layoutManager).g1(b, (Math.round(this.b0) - this.I.getTop()) - this.I.getPaddingTop());
                this.k0 = true;
                requestLayout();
            }
        }
    }

    public final void b(RecyclerView recyclerView) {
        int i;
        if (this.Q != null && recyclerView != null) {
            D();
            View view = this.N;
            if (view == null) {
                i = 0;
            } else {
                int height = view.getHeight();
                View view2 = this.N;
                if (height > 0) {
                    i = view2.getHeight();
                } else {
                    i = view2.getLayoutParams().height;
                }
            }
            setBleed(recyclerView);
            w(recyclerView, Math.max(0, i) + Math.round(this.b0) + this.W, this.Q.f0() + this.a0);
            if (!recyclerView.isNestedScrollingEnabled()) {
                recyclerView.setNestedScrollingEnabled(true);
            }
        }
    }

    public final boolean c() {
        fpe fpeVar = this.L;
        if (fpeVar != null && fpeVar.getCurrentView() != null && !Float.isInfinite(p()) && this.f0 < getHeight()) {
            return true;
        }
        return false;
    }

    public final void d(android.graphics.Canvas r6, android.graphics.RectF r7, defpackage.j3b r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k3b.d(android.graphics.Canvas, android.graphics.RectF, j3b):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        k3b k3bVar;
        String str;
        if (motionEvent.getActionMasked() == 0) {
            if (this.a) {
                this.n++;
                this.e = 0L;
                k3bVar = this;
                k3bVar.f("TOUCH_DOWN", null, 0, 0, true);
            } else {
                k3bVar = this;
            }
            k3bVar.B();
        } else {
            k3bVar = this;
            if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
                if (motionEvent.getActionMasked() == 1) {
                    str = "TOUCH_UP";
                } else {
                    str = "TOUCH_CANCEL";
                }
                k3bVar.f(str, null, 0, 0, true);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e(String str, View view, int i, int i2) {
        String str2;
        if (this.a) {
            long uptimeMillis = SystemClock.uptimeMillis();
            if (uptimeMillis - this.e < 250) {
                return;
            }
            this.e = uptimeMillis;
            if (i2 == 0) {
                str2 = "_TOUCH";
            } else {
                str2 = "_NON_TOUCH";
            }
            f(str.concat(str2), view, i, i, true);
        }
    }

    public final void f(String str, View view, int i, int i2, boolean z) {
        View view2;
        View view3;
        long j;
        int b;
        ap9 layoutManager;
        int top;
        int height;
        float f;
        i3b i3bVar;
        if (this.a) {
            long uptimeMillis = SystemClock.uptimeMillis();
            if (!z) {
                if (uptimeMillis - this.d < 250) {
                    return;
                }
                this.d = uptimeMillis;
            }
            fpe fpeVar = this.L;
            int i3 = 0;
            View view4 = null;
            if (fpeVar == null) {
                view2 = null;
            } else {
                view2 = fpeVar.getViewPages()[0];
            }
            fpe fpeVar2 = this.L;
            if (fpeVar2 == null) {
                view3 = null;
            } else {
                view3 = fpeVar2.getViewPages()[1];
            }
            StringBuilder sb = new StringBuilder("root=");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" gesture=");
            sb.append(this.n);
            sb.append(" transition=");
            sb.append(this.r);
            sb.append(" event=");
            sb.append(str);
            sb.append(" target=");
            sb.append(h(view));
            sb.append(" dy=");
            sb.append(i);
            sb.append(" used=");
            sb.append(i2);
            sb.append(" transitioning=");
            sb.append(this.h0);
            sb.append(" progress=");
            sb.append(this.H.e);
            sb.append(" ageMs=");
            long j2 = 0;
            if (this.h0) {
                j = uptimeMillis - this.f;
            } else {
                j = 0;
            }
            sb.append(j);
            sb.append(" unchangedMs=");
            if (this.h0) {
                j2 = uptimeMillis - this.h;
            }
            sb.append(j2);
            sb.append(" depth=");
            sb.append(this.U);
            sb.append(" updating=");
            sb.append(this.g0);
            sb.append(" callback=");
            sb.append(h(this.T));
            sb.append(" common=");
            sb.append(h(this.I));
            sb.append(" active=");
            sb.append(h(this.J));
            sb.append(" current=");
            sb.append(h(view2));
            sb.append(" other=");
            sb.append(h(view3));
            sb.append(" source=");
            sb.append(h(this.O));
            sb.append(" incoming=");
            sb.append(h(this.P));
            sb.append(" boundary=");
            sb.append(p());
            sb.append(" pin=");
            sb.append(this.b0);
            sb.append(" tail=");
            sb.append(this.e0);
            sb.append(" alignPending=");
            sb.append(this.k0);
            g3b g3bVar = this.R;
            int i4 = -1;
            if (g3bVar == null) {
                b = -1;
            } else {
                b = g3bVar.b();
            }
            oo9 oo9Var = this.I;
            if (oo9Var == null) {
                layoutManager = null;
            } else {
                layoutManager = oo9Var.getLayoutManager();
            }
            if (layoutManager != null && b != -1) {
                view4 = layoutManager.m(b);
            }
            StringBuilder l = ayb.l(b, " row=", " anchor=");
            l.append(h(view4));
            l.append(" anchorTop=");
            if (view4 == null) {
                top = 0;
            } else {
                top = view4.getTop();
            }
            l.append(top);
            l.append(" anchorHeight=");
            if (view4 == null) {
                height = 0;
            } else {
                height = view4.getHeight();
            }
            l.append(height);
            l.append(" decoratedTop=");
            if (view4 != null) {
                layoutManager.getClass();
                i3 = ap9.y(view4);
            }
            l.append(i3);
            l.append(" adapterPosition=");
            if (view4 != null) {
                this.I.getClass();
                i4 = RecyclerView.U(view4);
            }
            l.append(i4);
            l.append(" pageOffset=");
            RecyclerView recyclerView = this.J;
            if (recyclerView != null && (i3bVar = this.S) != null) {
                f = i3bVar.g(recyclerView);
            } else {
                f = 0.0f;
            }
            l.append(f);
            l.append(" tabsTop=");
            l.append(this.f0);
            l.append(" draw=");
            l.append(this.c);
            sb.append(l.toString());
            Log.d("SiblingScroll", sb.toString());
        }
    }

    public final void g(String str) {
        f(str, this.L, 0, 0, true);
    }

    public int getBottomBleed() {
        return this.a0;
    }

    @Override
    public int getNestedScrollAxes() {
        return this.x.b();
    }

    public float getTabsTop() {
        return this.f0;
    }

    public int getTopBleed() {
        return this.W;
    }

    public final void i(String str) {
        k3b k3bVar;
        if (this.a) {
            k3bVar = this;
            k3bVar.f("TRANSITION_END_".concat(str), null, 0, 0, true);
        } else {
            k3bVar = this;
        }
        k3bVar.h0 = false;
        k3bVar.P = null;
        k3bVar.O = null;
        k3bVar.w.invalidate();
    }

    @Override
    public final void k(int i, View view) {
        String str;
        if (i == 0) {
            str = "NESTED_STOP_TOUCH";
        } else {
            str = "NESTED_STOP_NON_TOUCH";
        }
        f(str, view, 0, 0, true);
        ai9 ai9Var = this.x;
        if (i == 1) {
            ai9Var.c = 0;
        } else {
            ai9Var.b = 0;
        }
    }

    @Override
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        oo9 oo9Var;
        boolean z;
        if (this.U == 0 && (view == (oo9Var = this.I) || view == this.J)) {
            if (this.h0) {
                e("POST_BLOCKED", view, i4, i5);
                iArr[1] = iArr[1] + i4;
                return;
            }
            this.T = view;
            try {
                g9a g9aVar = this.m0;
                int i6 = 0;
                if (view == oo9Var) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && i2 > 0 && i4 > 0) {
                    k3b k3bVar = (k3b) g9aVar.b;
                    g3b g3bVar = k3bVar.R;
                    if (g3bVar != null && g3bVar.b() != -1) {
                        i6 = k3bVar.u(k3bVar.J, i4);
                    }
                } else if (!z && i4 < 0) {
                    k3b k3bVar2 = (k3b) g9aVar.b;
                    i6 = k3bVar2.u(k3bVar2.I, i4);
                }
                iArr[1] = iArr[1] + i6;
                f("POST", view, i4, i6, false);
                return;
            } finally {
                this.T = null;
                C();
            }
        }
        f("POST_IGNORED", view, i4, 0, false);
    }

    @Override
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
        int[] iArr = this.y;
        iArr[1] = 0;
        iArr[0] = 0;
        l(view, i, i2, i3, i4, i5, iArr);
    }

    @Override
    public final boolean n(View view, View view2, int i, int i2) {
        boolean z;
        String str;
        boolean z2 = false;
        if ((i & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (this.U == 0 && z && (view2 == this.I || view2 == this.J)) {
            z2 = true;
        }
        if (this.a) {
            if (z2) {
                str = "NESTED_START";
            } else {
                str = "NESTED_REJECT";
            }
            f(str + "_axes=" + i + "_type=" + i2, view2, 0, 0, true);
        }
        return z2;
    }

    public final boolean o(float r4, float r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k3b.o(float, float):boolean");
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnPreDrawListener(this.o0);
    }

    @Override
    public void onDetachedFromWindow() {
        B();
        getViewTreeObserver().removeOnPreDrawListener(this.o0);
        super.onDetachedFromWindow();
    }

    @Override
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        return false;
    }

    @Override
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        r(view, i, i2, iArr, 0);
    }

    @Override
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        m(view, i, i2, i3, i4, 0);
    }

    @Override
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        q(view, view2, i, 0);
    }

    @Override
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        return n(view, view2, i, 0);
    }

    @Override
    public final void onStopNestedScroll(View view) {
        k(0, view);
    }

    public final float p() {
        View m;
        oo9 oo9Var = this.I;
        if (oo9Var != null && this.R != null && oo9Var.getLayoutManager() != null) {
            ap9 layoutManager = this.I.getLayoutManager();
            int b = this.R.b();
            if (b != -1 && (m = layoutManager.m(b)) != null) {
                return (ap9.y(m) + this.I.getTop()) - ((ViewGroup.MarginLayoutParams) ((bp9) m.getLayoutParams())).topMargin;
            }
            return Float.POSITIVE_INFINITY;
        }
        return Float.POSITIVE_INFINITY;
    }

    @Override
    public final void q(View view, View view2, int i, int i2) {
        ai9 ai9Var = this.x;
        if (i2 == 1) {
            ai9Var.c = i;
        } else {
            ai9Var.b = i;
        }
    }

    @Override
    public final void r(android.view.View r12, int r13, int r14, int[] r15, int r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k3b.r(android.view.View, int, int, int[], int):void");
    }

    public final void s() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k3b.s():void");
    }

    public void setCommonInsetsManagedExternally(boolean z) {
        if (this.l0 == z) {
            return;
        }
        this.l0 = z;
        C();
        requestLayout();
    }

    public void setDebugLoggingEnabled(boolean z) {
        this.a = z;
        if (z) {
            this.d = 0L;
            this.e = 0L;
            long uptimeMillis = SystemClock.uptimeMillis();
            this.f = uptimeMillis;
            this.h = uptimeMillis;
            f("DEBUG_ENABLED", null, 0, 0, true);
        }
    }

    public void setGeometry(h3b h3bVar) {
        this.Q = h3bVar;
        requestLayout();
        C();
    }

    public final void t() {
        RecyclerView recyclerView;
        fpe fpeVar = this.L;
        if (fpeVar != null && this.S != null && fpeVar.getCurrentView() != null) {
            recyclerView = this.S.i(this.L.getCurrentView());
        } else {
            recyclerView = null;
        }
        RecyclerView recyclerView2 = recyclerView;
        if (recyclerView2 != this.J) {
            f("ACTIVE_CHANGE", recyclerView2, 0, 0, true);
            RecyclerView recyclerView3 = this.J;
            bk7 bk7Var = this.n0;
            if (recyclerView3 != null) {
                recyclerView3.I0();
                this.J.w0(bk7Var);
            }
            this.J = recyclerView2;
            if (recyclerView2 != null) {
                recyclerView2.l(bk7Var);
            }
        }
    }

    public final int u(RecyclerView recyclerView, int i) {
        int min;
        String str;
        if (recyclerView != null && i != 0) {
            if (recyclerView != this.T) {
                RecyclerView recyclerView2 = this.K;
                int i2 = this.V;
                this.K = recyclerView;
                this.V = 0;
                this.U++;
                try {
                    recyclerView.scrollBy(0, i);
                    int i3 = this.V;
                    if (i > 0) {
                        min = Math.max(0, Math.min(i, i3));
                    } else {
                        min = Math.min(0, Math.max(i, i3));
                    }
                    int i4 = min;
                    if (i3 == 0) {
                        str = "TRANSFER_ZERO";
                    } else {
                        str = "TRANSFER";
                    }
                    f(str, recyclerView, i, i4, false);
                    return i4;
                } finally {
                    this.U--;
                    this.K = recyclerView2;
                    this.V = i2;
                }
            }
            f("TRANSFER_REENTRY", recyclerView, i, 0, true);
            dld.b("Reentrant scrollBy on nested source");
            return 0;
        }
        if (i != 0) {
            f("TRANSFER_NO_TARGET", recyclerView, i, 0, false);
        }
        return 0;
    }

    public final void v(oo9 oo9Var, g3b g3bVar) {
        oo9 oo9Var2 = this.I;
        af6 af6Var = this.w;
        bk7 bk7Var = this.n0;
        if (oo9Var2 != null) {
            oo9Var2.I0();
            this.I.w0(bk7Var);
            af6Var.removeView(this.I);
        }
        this.I = oo9Var;
        this.R = g3bVar;
        af6Var.addView(oo9Var, new FrameLayout.LayoutParams(-1, -1));
        oo9Var.l(bk7Var);
        oo9Var.setNestedScrollingEnabled(true);
        C();
    }

    public final void x(View view, float f) {
        if (view == null) {
            return;
        }
        RecyclerView i = this.S.i(view);
        float f2 = this.b0;
        i.setTranslationY((f + f2) - Math.round(f2));
    }

    public final void y(View view, fpe fpeVar, i3b i3bVar) {
        View view2 = this.M;
        if (view2 != null) {
            removeView(view2);
        }
        this.M = view;
        this.L = fpeVar;
        this.S = i3bVar;
        addView(view, 0, new FrameLayout.LayoutParams(-1, -1));
        C();
    }

    public final void z(View view) {
        View view2 = this.N;
        if (view2 != null) {
            removeView(view2);
        }
        this.N = view;
        addView(view, new FrameLayout.LayoutParams(-1, -2, 48));
        C();
    }
}
