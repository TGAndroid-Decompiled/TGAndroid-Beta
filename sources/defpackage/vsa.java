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
public class vsa extends FrameLayout implements qq7 {
    public final wm7 E;
    public ye9 F;
    public RecyclerView G;
    public RecyclerView H;
    public crc I;
    public View J;
    public View K;
    public View L;
    public View M;
    public ssa N;
    public rsa O;
    public tsa P;
    public View Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public float V;
    public float W;
    public boolean a;
    public float a0;
    public int b;
    public float b0;
    public int c;
    public float c0;
    public long d;
    public boolean d0;
    public long e;
    public boolean e0;
    public long f;
    public boolean f0;
    public boolean g0;
    public long h;
    public boolean h0;
    public boolean i0;
    public final tf8 j0;
    public final ao7 k0;
    public final md l0;
    public int n;
    public int r;
    public final RectF s;
    public final u76 w;
    public final k89 x;
    public final int[] y;

    public vsa(Context context) {
        super(context);
        this.s = new RectF();
        this.x = new k89((byte) 3);
        this.y = new int[2];
        this.E = new Object();
        this.j0 = new tf8(this, (byte) 21);
        this.k0 = new ao7(this, (byte) 26);
        this.l0 = new md(this, (byte) 8);
        setClipChildren(false);
        setClipToPadding(false);
        u76 u76Var = new u76(this, context);
        this.w = u76Var;
        addView(u76Var, new FrameLayout.LayoutParams(-1, -1));
    }

    public static String h(View view) {
        int b;
        if (view == null) {
            return "null";
        }
        String str = view.getClass().getSimpleName() + "@" + Integer.toHexString(System.identityHashCode(view)) + "(x=" + view.getTranslationX() + ",y=" + view.getTranslationY() + ",w=" + view.getWidth() + ",visibility=" + view.getVisibility() + ",attached=" + view.isAttachedToWindow() + ",top=" + view.getTop() + ",height=" + view.getHeight() + ",layoutRequested=" + view.isLayoutRequested();
        if (view instanceof RecyclerView) {
            RecyclerView recyclerView = (RecyclerView) view;
            StringBuilder l = j10.l(str, ",scrollState=");
            l.append(recyclerView.getScrollState());
            l.append(",up=");
            l.append(recyclerView.canScrollVertically(-1));
            l.append(",down=");
            l.append(recyclerView.canScrollVertically(1));
            l.append(",layout=");
            l.append(recyclerView.e0());
            l.append(",pendingUpdates=");
            l.append(recyclerView.b0());
            l.append(",animating=");
            l.append(recyclerView.d0());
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
        kf9 layoutManager = recyclerView.getLayoutManager();
        if (layoutManager == null || !recyclerView.canScrollVertically(-1)) {
            return 0.0f;
        }
        View m = layoutManager.m(0);
        if (m == null) {
            return Float.POSITIVE_INFINITY;
        }
        return Math.max(0.0f, (recyclerView.getPaddingTop() - kf9.y(m)) + ((ViewGroup.MarginLayoutParams) ((lf9) m.getLayoutParams())).topMargin);
    }

    private void setBleed(RecyclerView recyclerView) {
        ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            int i = marginLayoutParams.topMargin;
            int i2 = this.T;
            if (i == (-i2) && marginLayoutParams.bottomMargin == (-this.U)) {
                return;
            }
            marginLayoutParams.topMargin = -i2;
            marginLayoutParams.bottomMargin = -this.U;
            recyclerView.setLayoutParams(marginLayoutParams);
        }
    }

    private void setTabsPinned(boolean z) {
        String str;
        if (this.f0 == z) {
            return;
        }
        this.f0 = z;
        if (z) {
            str = "TABS_PINNED";
        } else {
            str = "TABS_UNPINNED";
        }
        f(str, this.F, 0, 0, true);
        this.N.v(z);
    }

    public static void w(RecyclerView recyclerView, int i, int i2) {
        View view;
        int i3;
        if (recyclerView.getPaddingTop() != i || recyclerView.getPaddingBottom() != i2) {
            kf9 layoutManager = recyclerView.getLayoutManager();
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
                int b = ((lf9) view.getLayoutParams()).b();
                int y = (kf9.y(view) - recyclerView.getPaddingTop()) - ((ViewGroup.MarginLayoutParams) ((lf9) view.getLayoutParams())).topMargin;
                i3 = b;
                i4 = y;
            }
            recyclerView.setPadding(recyclerView.getPaddingLeft(), i, recyclerView.getPaddingRight(), i2);
            if (i3 != -1 && (layoutManager instanceof pa6)) {
                ((pa6) layoutManager).g1(i3, i4);
            }
        }
    }

    public final void A(int i, int i2) {
        this.T = Math.max(0, i);
        this.U = Math.max(0, i2);
        requestLayout();
        C();
    }

    public final void B() {
        View[] viewPages;
        f("STOP_SCROLLING", null, 0, 0, true);
        ye9 ye9Var = this.F;
        if (ye9Var != null) {
            ye9Var.G0();
        }
        crc crcVar = this.I;
        if (crcVar != null && this.P != null) {
            for (View view : crcVar.getViewPages()) {
                if (view != null) {
                    this.P.j(view).G0();
                }
            }
        }
    }

    public final void C() {
        View[] viewPages;
        float f;
        View view;
        wm7 wm7Var = this.E;
        if (!this.d0 && this.N != null) {
            boolean z = true;
            this.d0 = true;
            try {
                float f2 = this.b0;
                D();
                ye9 ye9Var = this.F;
                if (ye9Var != null && !this.i0) {
                    setBleed(ye9Var);
                    ye9 ye9Var2 = this.F;
                    int i = this.T;
                    this.N.getClass();
                    w(ye9Var2, i, this.U);
                }
                crc crcVar = this.I;
                if (crcVar != null && this.P != null && this.K != null) {
                    for (View view2 : crcVar.getViewPages()) {
                        if (view2 != null && view2.getParent() == this.I) {
                            b(this.P.j(view2));
                        }
                    }
                    t();
                    float p = p();
                    boolean isInfinite = Float.isInfinite(p);
                    u76 u76Var = this.w;
                    float f3 = 0.0f;
                    if (isInfinite) {
                        this.b0 = Float.POSITIVE_INFINITY;
                        this.J.setVisibility(4);
                        this.K.setVisibility(4);
                        ye9 ye9Var3 = this.F;
                        if (ye9Var3 != null) {
                            ye9Var3.setTranslationY(0.0f);
                        }
                        setTabsPinned(false);
                        if (f2 != this.b0) {
                            u76Var.invalidate();
                        }
                    } else {
                        float f4 = this.V;
                        if (p > f4 + 0.5f) {
                            f4 = p;
                        }
                        this.a0 = f4;
                        this.J.setVisibility(0);
                        this.K.setVisibility(0);
                        if (this.e0) {
                            this.b0 = wm7Var.b();
                            this.c0 = Math.max(wm7Var.d, wm7Var.b());
                            View view3 = this.L;
                            float max = Math.max(0.0f, wm7Var.a - wm7Var.d);
                            if (!wm7Var.f) {
                                f3 = wm7Var.b() - wm7Var.b;
                            }
                            x(view3, max + f3);
                            x(this.M, Math.max(wm7Var.d, wm7Var.b()) - wm7Var.d);
                        } else {
                            RecyclerView recyclerView = this.G;
                            if (recyclerView == null) {
                                f = 0.0f;
                            } else {
                                f = this.P.f(recyclerView);
                            }
                            float max2 = this.a0 - Math.max(0.0f, Math.min(f, Math.max(0.0f, this.V - this.W)));
                            this.b0 = max2;
                            this.c0 = Math.max(this.V, max2);
                            x(this.I.getCurrentView(), Math.max(0.0f, this.a0 - this.V));
                        }
                        this.F.setTranslationY(this.b0 - p);
                        this.K.setTranslationY(this.c0 - view.getTop());
                        if (this.c0 > this.V + 0.5f) {
                            z = false;
                        }
                        setTabsPinned(z);
                        this.N.getClass();
                        if (f2 != this.b0) {
                            u76Var.invalidate();
                        }
                    }
                }
            } finally {
                this.d0 = false;
            }
        }
    }

    public final void D() {
        boolean z;
        ssa ssaVar = this.N;
        if (ssaVar == null) {
            return;
        }
        float k0 = ssaVar.k0();
        this.N.getClass();
        if (!Float.isNaN(k0) && !Float.isInfinite(k0) && k0 >= 0.0f) {
            if (this.g0 && (k0 != this.V || 0.0f != this.W)) {
                float p = p();
                if (!Float.isInfinite(p)) {
                    float f = this.V;
                    if (p > 0.5f + f && p >= k0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z && k0 != f) {
                        this.h0 = true;
                    }
                    if (this.e0) {
                        wm7 wm7Var = this.E;
                        float f2 = wm7Var.e;
                        if (z) {
                            p = k0;
                        }
                        tsa tsaVar = this.P;
                        wm7Var.a(p, tsaVar.f(tsaVar.j(this.L)), k0, 0.0f);
                        wm7Var.e = Math.max(0.0f, Math.min(1.0f, f2));
                        this.w.invalidate();
                    }
                }
            }
            this.V = k0;
            this.W = 0.0f;
            this.g0 = true;
            return;
        }
        ih6.i("Require finite 0 <= commonHiddenTop <= tabsPinnedTop");
    }

    public final void a() {
        rsa rsaVar;
        f("ALIGN_BOUNDARY", this.F, 0, 0, true);
        if (this.F != null && (rsaVar = this.O) != null && this.N != null) {
            int b = rsaVar.b();
            kf9 layoutManager = this.F.getLayoutManager();
            if (b != -1 && (layoutManager instanceof pa6)) {
                D();
                ((pa6) layoutManager).g1(b, (Math.round(this.V) - this.F.getTop()) - this.F.getPaddingTop());
                this.h0 = true;
                requestLayout();
            }
        }
    }

    public final void b(RecyclerView recyclerView) {
        int i;
        if (this.N != null && recyclerView != null) {
            D();
            View view = this.K;
            if (view == null) {
                i = 0;
            } else {
                int height = view.getHeight();
                View view2 = this.K;
                if (height > 0) {
                    i = view2.getHeight();
                } else {
                    i = view2.getLayoutParams().height;
                }
            }
            setBleed(recyclerView);
            w(recyclerView, Math.max(0, i) + Math.round(this.V) + this.T, this.N.n0() + this.U);
            if (!recyclerView.isNestedScrollingEnabled()) {
                recyclerView.setNestedScrollingEnabled(true);
            }
        }
    }

    public final boolean c() {
        crc crcVar = this.I;
        if (crcVar != null && crcVar.getCurrentView() != null && !Float.isInfinite(p()) && this.c0 < getHeight()) {
            return true;
        }
        return false;
    }

    public final void d(android.graphics.Canvas r6, android.graphics.RectF r7, defpackage.usa r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vsa.d(android.graphics.Canvas, android.graphics.RectF, usa):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        vsa vsaVar;
        String str;
        if (motionEvent.getActionMasked() == 0) {
            if (this.a) {
                this.n++;
                this.e = 0L;
                vsaVar = this;
                vsaVar.f("TOUCH_DOWN", null, 0, 0, true);
            } else {
                vsaVar = this;
            }
            vsaVar.B();
        } else {
            vsaVar = this;
            if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
                if (motionEvent.getActionMasked() == 1) {
                    str = "TOUCH_UP";
                } else {
                    str = "TOUCH_CANCEL";
                }
                vsaVar.f(str, null, 0, 0, true);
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
        kf9 layoutManager;
        int top;
        int height;
        float f;
        tsa tsaVar;
        if (this.a) {
            long uptimeMillis = SystemClock.uptimeMillis();
            if (!z) {
                if (uptimeMillis - this.d < 250) {
                    return;
                }
                this.d = uptimeMillis;
            }
            crc crcVar = this.I;
            int i3 = 0;
            View view4 = null;
            if (crcVar == null) {
                view2 = null;
            } else {
                view2 = crcVar.getViewPages()[0];
            }
            crc crcVar2 = this.I;
            if (crcVar2 == null) {
                view3 = null;
            } else {
                view3 = crcVar2.getViewPages()[1];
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
            sb.append(this.e0);
            sb.append(" progress=");
            sb.append(this.E.e);
            sb.append(" ageMs=");
            long j2 = 0;
            if (this.e0) {
                j = uptimeMillis - this.f;
            } else {
                j = 0;
            }
            sb.append(j);
            sb.append(" unchangedMs=");
            if (this.e0) {
                j2 = uptimeMillis - this.h;
            }
            sb.append(j2);
            sb.append(" depth=");
            sb.append(this.R);
            sb.append(" updating=");
            sb.append(this.d0);
            sb.append(" callback=");
            sb.append(h(this.Q));
            sb.append(" common=");
            sb.append(h(this.F));
            sb.append(" active=");
            sb.append(h(this.G));
            sb.append(" current=");
            sb.append(h(view2));
            sb.append(" other=");
            sb.append(h(view3));
            sb.append(" source=");
            sb.append(h(this.L));
            sb.append(" incoming=");
            sb.append(h(this.M));
            sb.append(" boundary=");
            sb.append(p());
            sb.append(" pin=");
            sb.append(this.V);
            sb.append(" tail=");
            sb.append(this.b0);
            sb.append(" alignPending=");
            sb.append(this.h0);
            rsa rsaVar = this.O;
            int i4 = -1;
            if (rsaVar == null) {
                b = -1;
            } else {
                b = rsaVar.b();
            }
            ye9 ye9Var = this.F;
            if (ye9Var == null) {
                layoutManager = null;
            } else {
                layoutManager = ye9Var.getLayoutManager();
            }
            if (layoutManager != null && b != -1) {
                view4 = layoutManager.m(b);
            }
            StringBuilder m = gp9.m(b, " row=", " anchor=");
            m.append(h(view4));
            m.append(" anchorTop=");
            if (view4 == null) {
                top = 0;
            } else {
                top = view4.getTop();
            }
            m.append(top);
            m.append(" anchorHeight=");
            if (view4 == null) {
                height = 0;
            } else {
                height = view4.getHeight();
            }
            m.append(height);
            m.append(" decoratedTop=");
            if (view4 != null) {
                layoutManager.getClass();
                i3 = kf9.y(view4);
            }
            m.append(i3);
            m.append(" adapterPosition=");
            if (view4 != null) {
                this.F.getClass();
                i4 = RecyclerView.S(view4);
            }
            m.append(i4);
            m.append(" pageOffset=");
            RecyclerView recyclerView = this.G;
            if (recyclerView != null && (tsaVar = this.P) != null) {
                f = tsaVar.f(recyclerView);
            } else {
                f = 0.0f;
            }
            m.append(f);
            m.append(" tabsTop=");
            m.append(this.c0);
            m.append(" draw=");
            m.append(this.c);
            sb.append(m.toString());
            Log.d("SiblingScroll", sb.toString());
        }
    }

    public final void g(String str) {
        f(str, this.I, 0, 0, true);
    }

    public int getBottomBleed() {
        return this.U;
    }

    @Override
    public int getNestedScrollAxes() {
        return this.x.b();
    }

    public float getTabsTop() {
        return this.c0;
    }

    public int getTopBleed() {
        return this.T;
    }

    public final void i(String str) {
        vsa vsaVar;
        if (this.a) {
            vsaVar = this;
            vsaVar.f("TRANSITION_END_".concat(str), null, 0, 0, true);
        } else {
            vsaVar = this;
        }
        vsaVar.e0 = false;
        vsaVar.M = null;
        vsaVar.L = null;
        vsaVar.w.invalidate();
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
        k89 k89Var = this.x;
        if (i == 1) {
            k89Var.c = 0;
        } else {
            k89Var.b = 0;
        }
    }

    @Override
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        ye9 ye9Var;
        boolean z;
        if (this.R == 0 && (view == (ye9Var = this.F) || view == this.G)) {
            if (this.e0) {
                e("POST_BLOCKED", view, i4, i5);
                iArr[1] = iArr[1] + i4;
                return;
            }
            this.Q = view;
            try {
                tf8 tf8Var = this.j0;
                int i6 = 0;
                if (view == ye9Var) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && i2 > 0 && i4 > 0) {
                    vsa vsaVar = (vsa) tf8Var.b;
                    rsa rsaVar = vsaVar.O;
                    if (rsaVar != null && rsaVar.b() != -1) {
                        i6 = vsaVar.u(vsaVar.G, i4);
                    }
                } else if (!z && i4 < 0) {
                    vsa vsaVar2 = (vsa) tf8Var.b;
                    i6 = vsaVar2.u(vsaVar2.F, i4);
                }
                iArr[1] = iArr[1] + i6;
                f("POST", view, i4, i6, false);
                return;
            } finally {
                this.Q = null;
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
        if (this.R == 0 && z && (view2 == this.F || view2 == this.G)) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vsa.o(float, float):boolean");
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnPreDrawListener(this.l0);
    }

    @Override
    public void onDetachedFromWindow() {
        B();
        getViewTreeObserver().removeOnPreDrawListener(this.l0);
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
        ye9 ye9Var = this.F;
        if (ye9Var != null && this.O != null && ye9Var.getLayoutManager() != null) {
            kf9 layoutManager = this.F.getLayoutManager();
            int b = this.O.b();
            if (b != -1 && (m = layoutManager.m(b)) != null) {
                return (kf9.y(m) + this.F.getTop()) - ((ViewGroup.MarginLayoutParams) ((lf9) m.getLayoutParams())).topMargin;
            }
            return Float.POSITIVE_INFINITY;
        }
        return Float.POSITIVE_INFINITY;
    }

    @Override
    public final void q(View view, View view2, int i, int i2) {
        k89 k89Var = this.x;
        if (i2 == 1) {
            k89Var.c = i;
        } else {
            k89Var.b = i;
        }
    }

    @Override
    public final void r(android.view.View r12, int r13, int r14, int[] r15, int r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vsa.r(android.view.View, int, int, int[], int):void");
    }

    public final void s() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vsa.s():void");
    }

    public void setCommonInsetsManagedExternally(boolean z) {
        if (this.i0 == z) {
            return;
        }
        this.i0 = z;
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

    public void setGeometry(ssa ssaVar) {
        this.N = ssaVar;
        requestLayout();
        C();
    }

    public final void t() {
        RecyclerView recyclerView;
        crc crcVar = this.I;
        if (crcVar != null && this.P != null && crcVar.getCurrentView() != null) {
            recyclerView = this.P.j(this.I.getCurrentView());
        } else {
            recyclerView = null;
        }
        RecyclerView recyclerView2 = recyclerView;
        if (recyclerView2 != this.G) {
            f("ACTIVE_CHANGE", recyclerView2, 0, 0, true);
            RecyclerView recyclerView3 = this.G;
            ao7 ao7Var = this.k0;
            if (recyclerView3 != null) {
                recyclerView3.G0();
                this.G.u0(ao7Var);
            }
            this.G = recyclerView2;
            if (recyclerView2 != null) {
                recyclerView2.j(ao7Var);
            }
        }
    }

    public final int u(RecyclerView recyclerView, int i) {
        int min;
        String str;
        if (recyclerView != null && i != 0) {
            if (recyclerView != this.Q) {
                RecyclerView recyclerView2 = this.H;
                int i2 = this.S;
                this.H = recyclerView;
                this.S = 0;
                this.R++;
                try {
                    recyclerView.scrollBy(0, i);
                    int i3 = this.S;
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
                    this.R--;
                    this.H = recyclerView2;
                    this.S = i2;
                }
            }
            f("TRANSFER_REENTRY", recyclerView, i, 0, true);
            xpb.d("Reentrant scrollBy on nested source");
            return 0;
        }
        if (i != 0) {
            f("TRANSFER_NO_TARGET", recyclerView, i, 0, false);
        }
        return 0;
    }

    public final void v(ye9 ye9Var, rsa rsaVar) {
        ye9 ye9Var2 = this.F;
        u76 u76Var = this.w;
        ao7 ao7Var = this.k0;
        if (ye9Var2 != null) {
            ye9Var2.G0();
            this.F.u0(ao7Var);
            u76Var.removeView(this.F);
        }
        this.F = ye9Var;
        this.O = rsaVar;
        u76Var.addView(ye9Var, new FrameLayout.LayoutParams(-1, -1));
        ye9Var.j(ao7Var);
        ye9Var.setNestedScrollingEnabled(true);
        C();
    }

    public final void x(View view, float f) {
        if (view == null) {
            return;
        }
        RecyclerView j = this.P.j(view);
        float f2 = this.V;
        j.setTranslationY((f + f2) - Math.round(f2));
    }

    public final void y(View view, crc crcVar, tsa tsaVar) {
        View view2 = this.J;
        if (view2 != null) {
            removeView(view2);
        }
        this.J = view;
        this.I = crcVar;
        this.P = tsaVar;
        addView(view, 0, new FrameLayout.LayoutParams(-1, -1));
        C();
    }

    public final void z(View view) {
        View view2 = this.K;
        if (view2 != null) {
            removeView(view2);
        }
        this.K = view;
        addView(view, new FrameLayout.LayoutParams(-1, -2, 48));
        C();
    }
}
