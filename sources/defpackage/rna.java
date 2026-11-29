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
import java.util.ArrayList;
public class rna extends FrameLayout implements hn7 {
    public final x99 E;
    public u99 F;
    public RecyclerView G;
    public RecyclerView H;
    public xlc I;
    public View J;
    public View K;
    public View L;
    public View M;
    public ona N;
    public nna O;
    public pna P;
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
    public final ha9 j0;
    public final ur7 k0;
    public final dc l0;
    public int n;
    public int r;
    public final RectF s;
    public final a46 w;
    public final b39 x;
    public final int[] y;

    public rna(Context context) {
        super(context);
        this.s = new RectF();
        this.x = new b39((byte) 3);
        this.y = new int[2];
        this.E = new Object();
        this.j0 = new ha9(this, (byte) 11);
        this.k0 = new ur7(this, (byte) 23);
        this.l0 = new dc(this, (byte) 7);
        setClipChildren(false);
        setClipToPadding(false);
        a46 a46Var = new a46(this, context);
        this.w = a46Var;
        addView(a46Var, new FrameLayout.LayoutParams(-1, -1));
    }

    public static String h(View view) {
        int b;
        if (view == null) {
            return "null";
        }
        String str = view.getClass().getSimpleName() + "@" + Integer.toHexString(System.identityHashCode(view)) + "(x=" + view.getTranslationX() + ",y=" + view.getTranslationY() + ",w=" + view.getWidth() + ",visibility=" + view.getVisibility() + ",attached=" + view.isAttachedToWindow() + ",top=" + view.getTop() + ",height=" + view.getHeight() + ",layoutRequested=" + view.isLayoutRequested();
        if (view instanceof RecyclerView) {
            RecyclerView recyclerView = (RecyclerView) view;
            StringBuilder l = b10.l(str, ",scrollState=");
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
        ia9 layoutManager = recyclerView.getLayoutManager();
        if (layoutManager == null || !recyclerView.canScrollVertically(-1)) {
            return 0.0f;
        }
        View m = layoutManager.m(0);
        if (m == null) {
            return Float.POSITIVE_INFINITY;
        }
        return Math.max(0.0f, (recyclerView.getPaddingTop() - ia9.y(m)) + ((ViewGroup.MarginLayoutParams) ((ja9) m.getLayoutParams())).topMargin);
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
        this.N.t(z);
    }

    public static void w(RecyclerView recyclerView, int i, int i2) {
        View view;
        int i3;
        if (recyclerView.getPaddingTop() != i || recyclerView.getPaddingBottom() != i2) {
            ia9 layoutManager = recyclerView.getLayoutManager();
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
                int b = ((ja9) view.getLayoutParams()).b();
                int y = (ia9.y(view) - recyclerView.getPaddingTop()) - ((ViewGroup.MarginLayoutParams) ((ja9) view.getLayoutParams())).topMargin;
                i3 = b;
                i4 = y;
            }
            recyclerView.setPadding(recyclerView.getPaddingLeft(), i, recyclerView.getPaddingRight(), i2);
            if (i3 != -1 && (layoutManager instanceof v66)) {
                ((v66) layoutManager).g1(i3, i4);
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
        u99 u99Var = this.F;
        if (u99Var != null) {
            u99Var.E0();
        }
        xlc xlcVar = this.I;
        if (xlcVar != null && this.P != null) {
            for (View view : xlcVar.getViewPages()) {
                if (view != null) {
                    this.P.k(view).E0();
                }
            }
        }
    }

    public final void C() {
        View[] viewPages;
        float g;
        View view;
        x99 x99Var = this.E;
        if (!this.d0 && this.N != null) {
            boolean z = true;
            this.d0 = true;
            try {
                float f = this.b0;
                D();
                u99 u99Var = this.F;
                if (u99Var != null && !this.i0) {
                    setBleed(u99Var);
                    u99 u99Var2 = this.F;
                    int i = this.T;
                    this.N.getClass();
                    w(u99Var2, i, this.U);
                }
                xlc xlcVar = this.I;
                if (xlcVar != null && this.P != null && this.K != null) {
                    for (View view2 : xlcVar.getViewPages()) {
                        if (view2 != null && view2.getParent() == this.I) {
                            b(this.P.k(view2));
                        }
                    }
                    t();
                    float p = p();
                    boolean isInfinite = Float.isInfinite(p);
                    a46 a46Var = this.w;
                    float f2 = 0.0f;
                    if (isInfinite) {
                        this.b0 = Float.POSITIVE_INFINITY;
                        this.J.setVisibility(4);
                        this.K.setVisibility(4);
                        u99 u99Var3 = this.F;
                        if (u99Var3 != null) {
                            u99Var3.setTranslationY(0.0f);
                        }
                        setTabsPinned(false);
                        if (f != this.b0) {
                            a46Var.invalidate();
                        }
                    } else {
                        float f3 = this.V;
                        if (p > f3 + 0.5f) {
                            f3 = p;
                        }
                        this.a0 = f3;
                        this.J.setVisibility(0);
                        this.K.setVisibility(0);
                        if (this.e0) {
                            this.b0 = x99Var.b();
                            this.c0 = Math.max(x99Var.d, x99Var.b());
                            View view3 = this.L;
                            float max = Math.max(0.0f, x99Var.a - x99Var.d);
                            if (!x99Var.f) {
                                f2 = x99Var.b() - x99Var.b;
                            }
                            x(view3, max + f2);
                            x(this.M, Math.max(x99Var.d, x99Var.b()) - x99Var.d);
                        } else {
                            RecyclerView recyclerView = this.G;
                            if (recyclerView == null) {
                                g = 0.0f;
                            } else {
                                g = this.P.g(recyclerView);
                            }
                            float max2 = this.a0 - Math.max(0.0f, Math.min(g, Math.max(0.0f, this.V - this.W)));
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
                        if (f != this.b0) {
                            a46Var.invalidate();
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
        ona onaVar = this.N;
        if (onaVar == null) {
            return;
        }
        float c0 = onaVar.c0();
        this.N.getClass();
        if (!Float.isNaN(c0) && !Float.isInfinite(c0) && c0 >= 0.0f) {
            if (this.g0 && (c0 != this.V || 0.0f != this.W)) {
                float p = p();
                if (!Float.isInfinite(p)) {
                    float f = this.V;
                    if (p > 0.5f + f && p >= c0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z && c0 != f) {
                        this.h0 = true;
                    }
                    if (this.e0) {
                        x99 x99Var = this.E;
                        float f2 = x99Var.e;
                        if (z) {
                            p = c0;
                        }
                        pna pnaVar = this.P;
                        x99Var.a(p, pnaVar.g(pnaVar.k(this.L)), c0, 0.0f);
                        x99Var.e = Math.max(0.0f, Math.min(1.0f, f2));
                        this.w.invalidate();
                    }
                }
            }
            this.V = c0;
            this.W = 0.0f;
            this.g0 = true;
            return;
        }
        no5.i("Require finite 0 <= commonHiddenTop <= tabsPinnedTop");
    }

    public final void a() {
        nna nnaVar;
        f("ALIGN_BOUNDARY", this.F, 0, 0, true);
        if (this.F != null && (nnaVar = this.O) != null && this.N != null) {
            int b = nnaVar.b();
            ia9 layoutManager = this.F.getLayoutManager();
            if (b != -1 && (layoutManager instanceof v66)) {
                D();
                ((v66) layoutManager).g1(b, (Math.round(this.V) - this.F.getTop()) - this.F.getPaddingTop());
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
            w(recyclerView, Math.max(0, i) + Math.round(this.V) + this.T, this.N.h0() + this.U);
            if (!recyclerView.isNestedScrollingEnabled()) {
                recyclerView.setNestedScrollingEnabled(true);
            }
        }
    }

    public final boolean c() {
        xlc xlcVar = this.I;
        if (xlcVar != null && xlcVar.getCurrentView() != null && !Float.isInfinite(p()) && this.c0 < getHeight()) {
            return true;
        }
        return false;
    }

    public final void d(android.graphics.Canvas r6, android.graphics.RectF r7, defpackage.qna r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rna.d(android.graphics.Canvas, android.graphics.RectF, qna):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        rna rnaVar;
        String str;
        if (motionEvent.getActionMasked() == 0) {
            if (this.a) {
                this.n++;
                this.e = 0L;
                rnaVar = this;
                rnaVar.f("TOUCH_DOWN", null, 0, 0, true);
            } else {
                rnaVar = this;
            }
            rnaVar.B();
        } else {
            rnaVar = this;
            if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
                if (motionEvent.getActionMasked() == 1) {
                    str = "TOUCH_UP";
                } else {
                    str = "TOUCH_CANCEL";
                }
                rnaVar.f(str, null, 0, 0, true);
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
        ia9 layoutManager;
        int top;
        int height;
        float f;
        pna pnaVar;
        if (this.a) {
            long uptimeMillis = SystemClock.uptimeMillis();
            if (!z) {
                if (uptimeMillis - this.d < 250) {
                    return;
                }
                this.d = uptimeMillis;
            }
            xlc xlcVar = this.I;
            int i3 = 0;
            View view4 = null;
            if (xlcVar == null) {
                view2 = null;
            } else {
                view2 = xlcVar.getViewPages()[0];
            }
            xlc xlcVar2 = this.I;
            if (xlcVar2 == null) {
                view3 = null;
            } else {
                view3 = xlcVar2.getViewPages()[1];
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
            nna nnaVar = this.O;
            int i4 = -1;
            if (nnaVar == null) {
                b = -1;
            } else {
                b = nnaVar.b();
            }
            u99 u99Var = this.F;
            if (u99Var == null) {
                layoutManager = null;
            } else {
                layoutManager = u99Var.getLayoutManager();
            }
            if (layoutManager != null && b != -1) {
                view4 = layoutManager.m(b);
            }
            StringBuilder m = mk9.m(b, " row=", " anchor=");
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
                i3 = ia9.y(view4);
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
            if (recyclerView != null && (pnaVar = this.P) != null) {
                f = pnaVar.g(recyclerView);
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
        rna rnaVar;
        if (this.a) {
            rnaVar = this;
            rnaVar.f("TRANSITION_END_".concat(str), null, 0, 0, true);
        } else {
            rnaVar = this;
        }
        rnaVar.e0 = false;
        rnaVar.M = null;
        rnaVar.L = null;
        rnaVar.w.invalidate();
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
        b39 b39Var = this.x;
        if (i == 1) {
            b39Var.c = 0;
        } else {
            b39Var.b = 0;
        }
    }

    @Override
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        u99 u99Var;
        boolean z;
        if (this.R == 0 && (view == (u99Var = this.F) || view == this.G)) {
            if (this.e0) {
                e("POST_BLOCKED", view, i4, i5);
                iArr[1] = iArr[1] + i4;
                return;
            }
            this.Q = view;
            try {
                ha9 ha9Var = this.j0;
                int i6 = 0;
                if (view == u99Var) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && i2 > 0 && i4 > 0) {
                    rna rnaVar = (rna) ha9Var.b;
                    nna nnaVar = rnaVar.O;
                    if (nnaVar != null && nnaVar.b() != -1) {
                        i6 = rnaVar.u(rnaVar.G, i4);
                    }
                } else if (!z && i4 < 0) {
                    rna rnaVar2 = (rna) ha9Var.b;
                    i6 = rnaVar2.u(rnaVar2.F, i4);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rna.o(float, float):boolean");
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
        u99 u99Var = this.F;
        if (u99Var != null && this.O != null && u99Var.getLayoutManager() != null) {
            ia9 layoutManager = this.F.getLayoutManager();
            int b = this.O.b();
            if (b != -1 && (m = layoutManager.m(b)) != null) {
                return (ia9.y(m) + this.F.getTop()) - ((ViewGroup.MarginLayoutParams) ((ja9) m.getLayoutParams())).topMargin;
            }
            return Float.POSITIVE_INFINITY;
        }
        return Float.POSITIVE_INFINITY;
    }

    @Override
    public final void q(View view, View view2, int i, int i2) {
        b39 b39Var = this.x;
        if (i2 == 1) {
            b39Var.c = i;
        } else {
            b39Var.b = i;
        }
    }

    @Override
    public final void r(android.view.View r12, int r13, int r14, int[] r15, int r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rna.r(android.view.View, int, int, int[], int):void");
    }

    public final void s() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rna.s():void");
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

    public void setGeometry(ona onaVar) {
        this.N = onaVar;
        requestLayout();
        C();
    }

    public final void t() {
        RecyclerView recyclerView;
        xlc xlcVar = this.I;
        if (xlcVar != null && this.P != null && xlcVar.getCurrentView() != null) {
            recyclerView = this.P.k(this.I.getCurrentView());
        } else {
            recyclerView = null;
        }
        RecyclerView recyclerView2 = recyclerView;
        if (recyclerView2 != this.G) {
            f("ACTIVE_CHANGE", recyclerView2, 0, 0, true);
            RecyclerView recyclerView3 = this.G;
            ur7 ur7Var = this.k0;
            if (recyclerView3 != null) {
                recyclerView3.E0();
                ArrayList arrayList = this.G.x0;
                if (arrayList != null) {
                    arrayList.remove(ur7Var);
                }
            }
            this.G = recyclerView2;
            if (recyclerView2 != null) {
                recyclerView2.j(ur7Var);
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
            okb.g("Reentrant scrollBy on nested source");
            return 0;
        }
        if (i != 0) {
            f("TRANSFER_NO_TARGET", recyclerView, i, 0, false);
        }
        return 0;
    }

    public final void v(u99 u99Var, nna nnaVar) {
        u99 u99Var2 = this.F;
        a46 a46Var = this.w;
        ur7 ur7Var = this.k0;
        if (u99Var2 != null) {
            u99Var2.E0();
            ArrayList arrayList = this.F.x0;
            if (arrayList != null) {
                arrayList.remove(ur7Var);
            }
            a46Var.removeView(this.F);
        }
        this.F = u99Var;
        this.O = nnaVar;
        a46Var.addView(u99Var, new FrameLayout.LayoutParams(-1, -1));
        u99Var.j(ur7Var);
        u99Var.setNestedScrollingEnabled(true);
        C();
    }

    public final void x(View view, float f) {
        if (view == null) {
            return;
        }
        RecyclerView k = this.P.k(view);
        float f2 = this.V;
        k.setTranslationY((f + f2) - Math.round(f2));
    }

    public final void y(View view, xlc xlcVar, pna pnaVar) {
        View view2 = this.J;
        if (view2 != null) {
            removeView(view2);
        }
        this.J = view;
        this.I = xlcVar;
        this.P = pnaVar;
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
