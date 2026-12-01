package defpackage;

import android.animation.TimeAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.OvershootInterpolator;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
import org.telegram.ui.ActionBar.e;
public final class k63 {
    public ul0 A;
    public boolean D;
    public final j63 a;
    public final WindowManager b;
    public final rt c;
    public final boolean d;
    public float e;
    public float g;
    public float h;
    public float j;
    public boolean k;
    public boolean l;
    public final g63 m;
    public final y89 n;
    public final ArrayList p;
    public dl8 q;
    public boolean r;
    public final e s;
    public final ysb t;
    public float u;
    public float v;
    public boolean w;
    public boolean x;
    public ValueAnimator y;
    public final byte z;
    public final RectF f = new RectF();
    public final RectF i = new RectF();
    private final Path o = new Path();
    public final int[] B = new int[2];
    public final on C = new on((int[]) null);
    public final HashSet E = new HashSet();
    public final ArrayList F = new ArrayList();
    public int G = 0;

    public k63(int i, e eVar, ArrayList arrayList, HashSet hashSet, y89 y89Var, ysb ysbVar, boolean z) {
        Context context;
        boolean z2;
        boolean z3;
        int i2;
        this.z = i;
        this.p = arrayList;
        this.s = eVar;
        this.t = ysbVar;
        if (eVar != null) {
            context = eVar.getContext();
        } else {
            context = y89Var.getContext();
        }
        Context context2 = context;
        rt rtVar = new rt(this, context2);
        this.c = rtVar;
        rtVar.setOnClickListener(new f91(this, (byte) 24));
        if (i != 2 && i != 4 && i != 5 && !z) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.d = z2;
        j63 j63Var = new j63(this, context2);
        this.a = j63Var;
        boolean z4 = z2;
        int windowType = y89Var.getWindowType();
        if (i != 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        g63 g63Var = new g63(this, eVar, context2, windowType, z3, ysbVar, y89Var, eVar);
        this.m = g63Var;
        g63Var.setOutlineProvider(new h63(this));
        g63Var.setClipToOutline(true);
        boolean z5 = y89Var.h1;
        boolean z6 = y89Var.i1;
        if (g63Var.M1 != z5) {
            g63Var.M1 = z5;
            g63Var.N1 = z6;
            e5a e5aVar = g63Var.i0;
            if (e5aVar != null) {
                e5aVar.invalidate();
            }
            u4a u4aVar = g63Var.j0;
            if (u4aVar != null) {
                u4aVar.invalidate();
            }
        }
        g63Var.setOnLongPressedListener(new tr9(y89Var, (byte) 25));
        int i3 = 16;
        g63Var.setOnRecentClearedListener(new wff((byte) 16));
        g63Var.setRecentReactions(arrayList);
        g63Var.setSelectedReactions(hashSet);
        g63Var.setDrawBackground(false);
        g63Var.r(null);
        j63Var.addView(g63Var, uxe.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        if (i == 5) {
            j63Var.setClipChildren(false);
            j63Var.setClipToPadding(false);
            rtVar.setClipChildren(false);
            rtVar.setClipToPadding(false);
            i3 = 2;
        }
        if (i == 5) {
            i2 = 85;
        } else {
            i2 = 48;
        }
        int i4 = i2;
        float f = i3;
        rtVar.addView(j63Var, uxe.d(-1, -1.0f, i4, f, f, f, 16.0f));
        rtVar.setClipChildren(false);
        if (i == 1 || (y89Var.getDelegate() != null && y89Var.getDelegate().t())) {
            g63Var.setBackgroundDelegate(new r82(this, y89Var, (byte) 15));
        }
        if (z4) {
            ((ViewGroup) y89Var.getParent()).addView(rtVar);
        } else {
            WindowManager.LayoutParams b = b(false);
            WindowManager windowManager = gl.X(context2).getWindowManager();
            this.b = windowManager;
            gl.t3(windowManager, rtVar, b);
            windowManager.addView(rtVar, b);
        }
        this.n = y89Var;
        y89Var.setOnSwitchedToLoopView(new e63(this, (byte) 0));
        y89Var.d1 = true;
        y89Var.invalidate();
        gl.e3(new fw2(this, y89Var, (byte) 21), 50L);
        if (i != 5) {
            nr7.e().k(nr7.j1, 7);
        }
    }

    public static void g(View view, float f) {
        if (view instanceof q5a) {
            ((q5a) view).setAnimatedScale(f);
        } else if (view instanceof d04) {
            view.setScaleX(f);
            view.setScaleY(f);
        }
    }

    public final void a(boolean z) {
        View view;
        if (this.F.isEmpty()) {
            h(false);
            sl5.a();
            this.C.e();
            g63 g63Var = this.m;
            g63Var.setEnterAnimationInProgress(false);
            e5a e5aVar = g63Var.i0;
            if (z) {
                g63Var.e0.m(false);
                e5aVar.invalidate();
                e5aVar.l1();
                g63Var.g0.a();
                g63Var.sendAccessibilityEvent(32);
                y89 y89Var = this.n;
                y89Var.setImportantForAccessibility(4);
                int i = 0;
                while (true) {
                    if (i < e5aVar.getChildCount()) {
                        if (e5aVar.getChildAt(i) instanceof q5a) {
                            view = e5aVar.getChildAt(i);
                            break;
                        }
                        i++;
                    } else {
                        view = null;
                        break;
                    }
                }
                if (view != null) {
                    view.performAccessibilityAction(64, null);
                } else {
                    g63Var.performAccessibilityAction(64, null);
                }
                if (y89Var.getPullingLeftProgress() > 0.0f) {
                    y89Var.P0 = false;
                    ValueAnimator valueAnimator = y89Var.z0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    y89Var.C0 = 0.0f;
                    rt rtVar = y89Var.T;
                    if (rtVar != null) {
                        rtVar.invalidate();
                    }
                    y89Var.invalidate();
                } else {
                    y89Var.P0 = true;
                    ValueAnimator valueAnimator2 = y89Var.z0;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    y89Var.C0 = 0.0f;
                    rt rtVar2 = y89Var.T;
                    if (rtVar2 != null) {
                        rtVar2.invalidate();
                    }
                    y89Var.invalidate();
                }
                u4a u4aVar = g63Var.j0;
                for (int i2 = 0; i2 < e5aVar.i3.size(); i2++) {
                    i5a i5aVar = (i5a) e5aVar.i3.get(i2);
                    for (int i3 = 0; i3 < i5aVar.P.size(); i3++) {
                        if (((q5a) i5aVar.P.get(i3)).b) {
                            ((q5a) i5aVar.P.get(i3)).b = false;
                            ((q5a) i5aVar.P.get(i3)).invalidate();
                            i5aVar.k();
                        }
                    }
                }
                e5aVar.invalidate();
                for (int i4 = 0; i4 < u4aVar.i3.size(); i4++) {
                    i5a i5aVar2 = (i5a) u4aVar.i3.get(i4);
                    for (int i5 = 0; i5 < i5aVar2.P.size(); i5++) {
                        if (((q5a) i5aVar2.P.get(i5)).b) {
                            ((q5a) i5aVar2.P.get(i5)).b = false;
                            ((q5a) i5aVar2.P.get(i5)).invalidate();
                            i5aVar2.k();
                        }
                    }
                }
                u4aVar.invalidate();
                i();
                this.a.invalidate();
            }
        }
    }

    public final WindowManager.LayoutParams b(boolean z) {
        int i;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.height = -1;
        layoutParams.width = -1;
        byte b = this.z;
        if (b != 0 && b != 3) {
            i = 99;
        } else {
            i = 1000;
        }
        layoutParams.type = i;
        layoutParams.softInputMode = 16;
        if (z) {
            layoutParams.flags = 65792;
        } else {
            layoutParams.flags = 65800;
        }
        layoutParams.format = -3;
        return layoutParams;
    }

    public final void c(boolean z) {
        int i;
        ?? r18;
        boolean z2;
        boolean z3;
        boolean z4;
        ValueAnimator valueAnimator;
        boolean z5;
        g63 g63Var = this.m;
        byte b = this.z;
        rt rtVar = this.c;
        int[] iArr = this.B;
        j63 j63Var = this.a;
        RectF rectF = this.f;
        y89 y89Var = this.n;
        rectF.set(y89Var.x);
        this.e = y89Var.E;
        int[] iArr2 = new int[2];
        if (z) {
            y89Var.getLocationOnScreen(iArr);
        }
        rtVar.getLocationOnScreen(iArr2);
        int M = ((iArr[1] - iArr2[1]) - gl.M(44.0f)) - gl.M(52.0f);
        if (g63Var.P0) {
            i = gl.M(26.0f);
        } else {
            i = 0;
        }
        float topOffset = y89Var.getTopOffset() + (M - i);
        if (y89Var.G0) {
            topOffset = (iArr[1] - iArr2[1]) - gl.M(12.0f);
        }
        if (j63Var.getMeasuredHeight() + topOffset > rtVar.getMeasuredHeight() - gl.M(32.0f)) {
            topOffset = (rtVar.getMeasuredHeight() - gl.M(32.0f)) - j63Var.getMeasuredHeight();
        }
        if (topOffset < gl.M(16.0f)) {
            topOffset = gl.M(16.0f);
        }
        float f = 0.0f;
        if (b == 5) {
            topOffset = Math.min(topOffset, 0.0f);
        }
        if (b == 1) {
            r18 = 1;
            j63Var.setTranslationX(((rtVar.getMeasuredWidth() - j63Var.getMeasuredWidth()) / 2.0f) - gl.M(16.0f));
        } else {
            boolean z6 = true;
            if (b != 2 && b != 4) {
                j63Var.setTranslationX((iArr[0] - iArr2[0]) - gl.M(2.0f));
                r18 = z6;
            } else {
                j63Var.setTranslationX((iArr[0] - iArr2[0]) - gl.M(18.0f));
                r18 = z6;
            }
        }
        if (!z) {
            this.u = j63Var.getTranslationY();
        } else {
            this.u = topOffset;
            j63Var.setTranslationY(topOffset);
        }
        float x = (iArr[0] - iArr2[0]) - j63Var.getX();
        this.g = x;
        float y = (iArr[r18] - iArr2[r18]) - j63Var.getY();
        this.h = y;
        rectF.offset(x, y);
        y89Var.setCustomEmojiEnterProgress(this.j);
        if (z) {
            if (vja.o() >= 2 && mb6.e(8200)) {
                z2 = r18;
            } else {
                z2 = false;
            }
            this.x = z2;
            this.k = false;
        } else {
            this.x = false;
            z2 = false;
        }
        if (z2) {
            z3 = r18;
            j(z3, 0.0f);
        } else {
            z3 = r18;
        }
        k();
        g63Var.setEnterAnimationInProgress(z3);
        g04 g04Var = g63Var.e0;
        if (z && this.x) {
            z4 = true;
        } else {
            z4 = false;
        }
        g04Var.m(z4);
        this.C.d();
        ValueAnimator valueAnimator2 = this.y;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.D = true;
        float f2 = this.j;
        if (b == 4) {
            if (z) {
                f = 1.0f;
            }
            valueAnimator = ValueAnimator.ofFloat(f2, f);
        } else {
            if (z) {
                f = 1.0f;
            }
            float[] fArr = {f2, f};
            ?? timeAnimator = new TimeAnimator();
            timeAnimator.a = 0;
            timeAnimator.b = 0;
            timeAnimator.setFloatValues(fArr);
            valueAnimator = timeAnimator;
        }
        this.y = valueAnimator;
        valueAnimator.addUpdateListener(new n20((byte) 3, this, z));
        if (!z) {
            i();
        }
        this.y.addListener(new y7((byte) 27, this, z));
        if (b == 4) {
            this.y.setDuration(420L);
            this.y.setInterpolator(q53.h);
        } else {
            boolean z7 = this.x;
            ValueAnimator valueAnimator3 = this.y;
            if (z7) {
                valueAnimator3.setDuration(450L);
                m00.o(0.5f, this.y);
            } else {
                valueAnimator3.setDuration(350L);
                this.y.setInterpolator(q53.f);
            }
        }
        j63Var.invalidate();
        h(true);
        if (!z) {
            y89Var.P0 = true;
            y89Var.invalidate();
            this.y.setStartDelay(30L);
            this.y.start();
        } else {
            y89Var.setCustomEmojiReactionsBackground(false);
            ValueAnimator valueAnimator4 = this.y;
            Objects.requireNonNull(valueAnimator4);
            od2 od2Var = new od2(valueAnimator4, (byte) 24);
            sl5.f = this.x;
            sl5.e = true;
            sl5.g = false;
            if (sl5.d) {
                sl5.d = false;
            }
            sl5.c = od2Var;
        }
        HashSet hashSet = sl5.a;
        wx2 wx2Var = iq5.z().p;
        if (((CountDownLatch) wx2Var.c) == null) {
            z5 = true;
            wx2Var.c = new CountDownLatch(1);
        } else {
            z5 = true;
        }
        sl5.b = z5;
        sl5.e = false;
        sl5.g = false;
    }

    public final void d() {
        if (!this.r) {
            y89 y89Var = this.n;
            if (y89Var != null) {
                ValueAnimator valueAnimator = y89Var.z0;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                y89Var.C0 = 0.0f;
                rt rtVar = y89Var.T;
                if (rtVar != null) {
                    rtVar.invalidate();
                }
                y89Var.invalidate();
            }
            h31.e();
            this.r = true;
            gl.u1(this.c);
            c(false);
            if (this.w) {
                e eVar = this.s;
                if (eVar instanceof ov1) {
                    ((ov1) eVar).ha(true, true);
                }
            }
        }
    }

    public final void e() {
        if (!this.r) {
            h31.e();
            this.r = true;
            rt rtVar = this.c;
            gl.u1(rtVar);
            rtVar.animate().alpha(0.0f).setDuration(150L).setListener(new i63(this, (byte) 1));
            if (this.w) {
                e eVar = this.s;
                if (eVar instanceof ov1) {
                    ((ov1) eVar).ha(true, true);
                }
            }
        }
    }

    public final void f() {
        if (this.z != 5) {
            nr7.e().k(nr7.k1, 7);
        }
        gl.d3(new e63(this, (byte) 1));
    }

    public final void h(boolean z) {
        int i;
        if (z) {
            i = 2;
        } else {
            i = 0;
        }
        g63 g63Var = this.m;
        g63Var.i0.setLayerType(i, null);
        g63Var.g0.setLayerType(i, null);
        if (this.x) {
            for (int i2 = 0; i2 < Math.min(g63Var.e0.b.getChildCount(), 16); i2++) {
                g63Var.e0.b.getChildAt(i2).setLayerType(i, null);
            }
            return;
        }
        g63Var.f0.setLayerType(i, null);
        g63Var.e0.setLayerType(i, null);
    }

    public final void i() {
        int i = 0;
        while (true) {
            g63 g63Var = this.m;
            e5a e5aVar = g63Var.i0;
            e5a e5aVar2 = g63Var.i0;
            if (i < e5aVar.getChildCount()) {
                if (e5aVar2.getChildAt(i) instanceof q5a) {
                    q5a q5aVar = (q5a) e5aVar2.getChildAt(i);
                    if (q5aVar.y != null) {
                        q5aVar.b = false;
                        q5aVar.invalidate();
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final void j(boolean z, float f) {
        RectF rectF;
        HashSet hashSet;
        g63 g63Var = this.m;
        float y = g63Var.getY();
        b5a b5aVar = g63Var.b0;
        float y2 = b5aVar.getY() + y;
        e5a e5aVar = g63Var.i0;
        int y3 = (int) (e5aVar.getY() + y2);
        ArrayList arrayList = null;
        int i = 0;
        boolean z2 = false;
        while (true) {
            int childCount = e5aVar.getChildCount();
            rectF = this.i;
            hashSet = this.E;
            if (i >= childCount) {
                break;
            }
            View childAt = e5aVar.getChildAt(i);
            if (!hashSet.contains(childAt)) {
                float measuredHeight = (childAt.getMeasuredHeight() / 2.0f) + childAt.getTop() + y3;
                if (measuredHeight < rectF.bottom && measuredHeight > rectF.top && f != 0.0f) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(childAt);
                    hashSet.add(childAt);
                } else {
                    g(childAt, 0.0f);
                    z2 = true;
                }
            }
            i++;
        }
        int y4 = (int) (g63Var.e0.getY() + b5aVar.getY() + g63Var.getY());
        for (int i2 = 0; i2 < g63Var.e0.b.getChildCount(); i2++) {
            View childAt2 = g63Var.e0.b.getChildAt(i2);
            if (!hashSet.contains(childAt2)) {
                float measuredHeight2 = (childAt2.getMeasuredHeight() / 2.0f) + childAt2.getTop() + y4;
                if (measuredHeight2 < rectF.bottom && measuredHeight2 > rectF.top && f != 0.0f) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(childAt2);
                    hashSet.add(childAt2);
                } else {
                    g(childAt2, 0.0f);
                    z2 = true;
                }
            }
        }
        if (z2) {
            g63Var.l0.invalidate();
        }
        if (arrayList != null) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new kk(this, arrayList, (byte) 11));
            this.F.add(ofFloat);
            ofFloat.addListener(new pw(this, ofFloat, z, (byte) 3));
            if (this.z == 4) {
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(q53.h);
            } else {
                ofFloat.setDuration(350L);
                ofFloat.setInterpolator(new OvershootInterpolator(1.0f));
            }
            ofFloat.start();
        }
    }

    public final void k() {
        if (!this.x) {
            g63 g63Var = this.m;
            g63Var.g0.setAlpha(this.j);
            g63Var.i0.setAlpha(this.j);
            g63Var.j0.setAlpha(this.j);
            g63Var.e0.setAlpha(this.j);
            g63Var.f0.setAlpha(this.j);
        }
    }

    public final void l() {
        float f;
        g63 g63Var = this.m;
        b5a b5aVar = g63Var.b0;
        b5a b5aVar2 = g63Var.b0;
        boolean z = this.x;
        j63 j63Var = this.a;
        if (z) {
            f = 0.0f;
        } else {
            f = j63Var.f;
        }
        b5aVar.setTranslationX(f);
        b5aVar2.setTranslationY(j63Var.h);
        b5aVar2.setPivotX(j63Var.r);
        b5aVar2.setPivotY(j63Var.s);
        b5aVar2.setScaleX(j63Var.n);
        b5aVar2.setScaleY(j63Var.n);
    }
}
