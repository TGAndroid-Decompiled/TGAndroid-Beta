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
public final class d73 {
    public gm0 A;
    public boolean D;
    public final c73 a;
    public final WindowManager b;
    public final eu c;
    public final boolean d;
    public float e;
    public float g;
    public float h;
    public float j;
    public boolean k;
    public boolean l;
    public final z63 m;
    public final q99 n;
    public final ArrayList p;
    public qj8 q;
    public boolean r;
    public final e s;
    public final rtb t;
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
    public final bo C = new bo((int[]) null);
    public final HashSet E = new HashSet();
    public final ArrayList F = new ArrayList();
    public int G = 0;

    public d73(int i, e eVar, ArrayList arrayList, HashSet hashSet, q99 q99Var, rtb rtbVar, boolean z) {
        Context context;
        boolean z2;
        boolean z3;
        int i2;
        this.z = i;
        this.p = arrayList;
        this.s = eVar;
        this.t = rtbVar;
        if (eVar != null) {
            context = eVar.getContext();
        } else {
            context = q99Var.getContext();
        }
        Context context2 = context;
        eu euVar = new eu(this, context2);
        this.c = euVar;
        euVar.setOnClickListener(new r91(this, (byte) 24));
        if (i != 2 && i != 4 && i != 5 && !z) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.d = z2;
        c73 c73Var = new c73(this, context2);
        this.a = c73Var;
        int windowType = q99Var.getWindowType();
        boolean z4 = z2;
        if (i != 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        z63 z63Var = new z63(this, eVar, context2, windowType, z3, rtbVar, q99Var, eVar);
        this.m = z63Var;
        z63Var.setOutlineProvider(new a73(this));
        z63Var.setClipToOutline(true);
        boolean z5 = q99Var.h1;
        boolean z6 = q99Var.i1;
        if (z63Var.M1 != z5) {
            z63Var.M1 = z5;
            z63Var.N1 = z6;
            u5a u5aVar = z63Var.i0;
            if (u5aVar != null) {
                u5aVar.invalidate();
            }
            k5a k5aVar = z63Var.j0;
            if (k5aVar != null) {
                k5aVar.invalidate();
            }
        }
        z63Var.setOnLongPressedListener(new ks9(q99Var, (byte) 24));
        int i3 = 16;
        z63Var.setOnRecentClearedListener(new wgf((byte) 16));
        z63Var.setRecentReactions(arrayList);
        z63Var.setSelectedReactions(hashSet);
        z63Var.setDrawBackground(false);
        z63Var.r(null);
        c73Var.addView(z63Var, sye.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        if (i == 5) {
            c73Var.setClipChildren(false);
            c73Var.setClipToPadding(false);
            euVar.setClipChildren(false);
            euVar.setClipToPadding(false);
            i3 = 2;
        }
        if (i == 5) {
            i2 = 85;
        } else {
            i2 = 48;
        }
        float f = i3;
        euVar.addView(c73Var, sye.d(-1, -1.0f, i2, f, f, f, 16.0f));
        euVar.setClipChildren(false);
        if (i == 1 || (q99Var.getDelegate() != null && q99Var.getDelegate().u())) {
            z63Var.setBackgroundDelegate(new e92(this, q99Var, (byte) 15));
        }
        if (z4) {
            ((ViewGroup) q99Var.getParent()).addView(euVar);
        } else {
            WindowManager.LayoutParams b = b(false);
            WindowManager windowManager = ol.X(context2).getWindowManager();
            this.b = windowManager;
            ol.t3(windowManager, euVar, b);
            windowManager.addView(euVar, b);
        }
        this.n = q99Var;
        q99Var.setOnSwitchedToLoopView(new x63(this, (byte) 0));
        q99Var.d1 = true;
        q99Var.invalidate();
        ol.e3(new yw2(this, q99Var, (byte) 21), 50L);
        if (i != 5) {
            ds7.e().k(ds7.j1, 7);
        }
    }

    public static void g(View view, float f) {
        if (view instanceof g6a) {
            ((g6a) view).setAnimatedScale(f);
        } else if (view instanceof x04) {
            view.setScaleX(f);
            view.setScaleY(f);
        }
    }

    public final void a(boolean z) {
        View view;
        if (this.F.isEmpty()) {
            h(false);
            lm5.a();
            this.C.e();
            z63 z63Var = this.m;
            z63Var.setEnterAnimationInProgress(false);
            u5a u5aVar = z63Var.i0;
            if (z) {
                z63Var.e0.m(false);
                u5aVar.invalidate();
                u5aVar.m1();
                z63Var.g0.a();
                z63Var.sendAccessibilityEvent(32);
                q99 q99Var = this.n;
                q99Var.setImportantForAccessibility(4);
                int i = 0;
                while (true) {
                    if (i < u5aVar.getChildCount()) {
                        if (u5aVar.getChildAt(i) instanceof g6a) {
                            view = u5aVar.getChildAt(i);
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
                    z63Var.performAccessibilityAction(64, null);
                }
                if (q99Var.getPullingLeftProgress() > 0.0f) {
                    q99Var.P0 = false;
                    ValueAnimator valueAnimator = q99Var.z0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    q99Var.C0 = 0.0f;
                    eu euVar = q99Var.T;
                    if (euVar != null) {
                        euVar.invalidate();
                    }
                    q99Var.invalidate();
                } else {
                    q99Var.P0 = true;
                    ValueAnimator valueAnimator2 = q99Var.z0;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    q99Var.C0 = 0.0f;
                    eu euVar2 = q99Var.T;
                    if (euVar2 != null) {
                        euVar2.invalidate();
                    }
                    q99Var.invalidate();
                }
                k5a k5aVar = z63Var.j0;
                for (int i2 = 0; i2 < u5aVar.i3.size(); i2++) {
                    y5a y5aVar = (y5a) u5aVar.i3.get(i2);
                    for (int i3 = 0; i3 < y5aVar.P.size(); i3++) {
                        if (((g6a) y5aVar.P.get(i3)).b) {
                            ((g6a) y5aVar.P.get(i3)).b = false;
                            ((g6a) y5aVar.P.get(i3)).invalidate();
                            y5aVar.k();
                        }
                    }
                }
                u5aVar.invalidate();
                for (int i4 = 0; i4 < k5aVar.i3.size(); i4++) {
                    y5a y5aVar2 = (y5a) k5aVar.i3.get(i4);
                    for (int i5 = 0; i5 < y5aVar2.P.size(); i5++) {
                        if (((g6a) y5aVar2.P.get(i5)).b) {
                            ((g6a) y5aVar2.P.get(i5)).b = false;
                            ((g6a) y5aVar2.P.get(i5)).invalidate();
                            y5aVar2.k();
                        }
                    }
                }
                k5aVar.invalidate();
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
        z63 z63Var = this.m;
        byte b = this.z;
        eu euVar = this.c;
        int[] iArr = this.B;
        c73 c73Var = this.a;
        RectF rectF = this.f;
        q99 q99Var = this.n;
        rectF.set(q99Var.x);
        this.e = q99Var.E;
        int[] iArr2 = new int[2];
        if (z) {
            q99Var.getLocationOnScreen(iArr);
        }
        euVar.getLocationOnScreen(iArr2);
        int M = ((iArr[1] - iArr2[1]) - ol.M(44.0f)) - ol.M(52.0f);
        if (z63Var.P0) {
            i = ol.M(26.0f);
        } else {
            i = 0;
        }
        float topOffset = q99Var.getTopOffset() + (M - i);
        if (q99Var.G0) {
            topOffset = (iArr[1] - iArr2[1]) - ol.M(12.0f);
        }
        if (c73Var.getMeasuredHeight() + topOffset > euVar.getMeasuredHeight() - ol.M(32.0f)) {
            topOffset = (euVar.getMeasuredHeight() - ol.M(32.0f)) - c73Var.getMeasuredHeight();
        }
        if (topOffset < ol.M(16.0f)) {
            topOffset = ol.M(16.0f);
        }
        float f = 0.0f;
        if (b == 5) {
            topOffset = Math.min(topOffset, 0.0f);
        }
        if (b == 1) {
            r18 = 1;
            c73Var.setTranslationX(((euVar.getMeasuredWidth() - c73Var.getMeasuredWidth()) / 2.0f) - ol.M(16.0f));
        } else {
            boolean z6 = true;
            if (b != 2 && b != 4) {
                c73Var.setTranslationX((iArr[0] - iArr2[0]) - ol.M(2.0f));
                r18 = z6;
            } else {
                c73Var.setTranslationX((iArr[0] - iArr2[0]) - ol.M(18.0f));
                r18 = z6;
            }
        }
        if (!z) {
            this.u = c73Var.getTranslationY();
        } else {
            this.u = topOffset;
            c73Var.setTranslationY(topOffset);
        }
        float x = (iArr[0] - iArr2[0]) - c73Var.getX();
        this.g = x;
        float y = (iArr[r18] - iArr2[r18]) - c73Var.getY();
        this.h = y;
        rectF.offset(x, y);
        q99Var.setCustomEmojiEnterProgress(this.j);
        if (z) {
            if (lka.o() >= 2 && fc6.e(8200)) {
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
        z63Var.setEnterAnimationInProgress(z3);
        a14 a14Var = z63Var.e0;
        if (z && this.x) {
            z4 = true;
        } else {
            z4 = false;
        }
        a14Var.m(z4);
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
        valueAnimator.addUpdateListener(new a30((byte) 3, this, z));
        if (!z) {
            i();
        }
        this.y.addListener(new y7((byte) 27, this, z));
        if (b == 4) {
            this.y.setDuration(420L);
            this.y.setInterpolator(j63.h);
        } else {
            boolean z7 = this.x;
            ValueAnimator valueAnimator3 = this.y;
            if (z7) {
                valueAnimator3.setDuration(450L);
                z00.o(0.5f, this.y);
            } else {
                valueAnimator3.setDuration(350L);
                this.y.setInterpolator(j63.f);
            }
        }
        c73Var.invalidate();
        h(true);
        if (!z) {
            q99Var.P0 = true;
            q99Var.invalidate();
            this.y.setStartDelay(30L);
            this.y.start();
        } else {
            q99Var.setCustomEmojiReactionsBackground(false);
            ValueAnimator valueAnimator4 = this.y;
            Objects.requireNonNull(valueAnimator4);
            be2 be2Var = new be2(valueAnimator4, (byte) 24);
            lm5.f = this.x;
            lm5.e = true;
            lm5.g = false;
            if (lm5.d) {
                lm5.d = false;
            }
            lm5.c = be2Var;
        }
        HashSet hashSet = lm5.a;
        py2 py2Var = br5.z().p;
        if (((CountDownLatch) py2Var.c) == null) {
            z5 = true;
            py2Var.c = new CountDownLatch(1);
        } else {
            z5 = true;
        }
        lm5.b = z5;
        lm5.e = false;
        lm5.g = false;
    }

    public final void d() {
        if (!this.r) {
            q99 q99Var = this.n;
            if (q99Var != null) {
                ValueAnimator valueAnimator = q99Var.z0;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                q99Var.C0 = 0.0f;
                eu euVar = q99Var.T;
                if (euVar != null) {
                    euVar.invalidate();
                }
                q99Var.invalidate();
            }
            t31.e();
            this.r = true;
            ol.u1(this.c);
            c(false);
            if (this.w) {
                e eVar = this.s;
                if (eVar instanceof bw1) {
                    ((bw1) eVar).ia(true, true);
                }
            }
        }
    }

    public final void e() {
        if (!this.r) {
            t31.e();
            this.r = true;
            eu euVar = this.c;
            ol.u1(euVar);
            euVar.animate().alpha(0.0f).setDuration(150L).setListener(new b73(this, (byte) 1));
            if (this.w) {
                e eVar = this.s;
                if (eVar instanceof bw1) {
                    ((bw1) eVar).ia(true, true);
                }
            }
        }
    }

    public final void f() {
        if (this.z != 5) {
            ds7.e().k(ds7.k1, 7);
        }
        ol.d3(new x63(this, (byte) 1));
    }

    public final void h(boolean z) {
        int i;
        if (z) {
            i = 2;
        } else {
            i = 0;
        }
        z63 z63Var = this.m;
        z63Var.i0.setLayerType(i, null);
        z63Var.g0.setLayerType(i, null);
        if (this.x) {
            for (int i2 = 0; i2 < Math.min(z63Var.e0.b.getChildCount(), 16); i2++) {
                z63Var.e0.b.getChildAt(i2).setLayerType(i, null);
            }
            return;
        }
        z63Var.f0.setLayerType(i, null);
        z63Var.e0.setLayerType(i, null);
    }

    public final void i() {
        int i = 0;
        while (true) {
            z63 z63Var = this.m;
            u5a u5aVar = z63Var.i0;
            u5a u5aVar2 = z63Var.i0;
            if (i < u5aVar.getChildCount()) {
                if (u5aVar2.getChildAt(i) instanceof g6a) {
                    g6a g6aVar = (g6a) u5aVar2.getChildAt(i);
                    if (g6aVar.y != null) {
                        g6aVar.b = false;
                        g6aVar.invalidate();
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
        z63 z63Var = this.m;
        float y = z63Var.getY();
        r5a r5aVar = z63Var.b0;
        float y2 = r5aVar.getY() + y;
        u5a u5aVar = z63Var.i0;
        int y3 = (int) (u5aVar.getY() + y2);
        ArrayList arrayList = null;
        int i = 0;
        boolean z2 = false;
        while (true) {
            int childCount = u5aVar.getChildCount();
            rectF = this.i;
            hashSet = this.E;
            if (i >= childCount) {
                break;
            }
            View childAt = u5aVar.getChildAt(i);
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
        int y4 = (int) (z63Var.e0.getY() + r5aVar.getY() + z63Var.getY());
        for (int i2 = 0; i2 < z63Var.e0.b.getChildCount(); i2++) {
            View childAt2 = z63Var.e0.b.getChildAt(i2);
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
            z63Var.l0.invalidate();
        }
        if (arrayList != null) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new sk(this, arrayList, (byte) 11));
            this.F.add(ofFloat);
            ofFloat.addListener(new cx(this, ofFloat, z, (byte) 3));
            if (this.z == 4) {
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(j63.h);
            } else {
                ofFloat.setDuration(350L);
                ofFloat.setInterpolator(new OvershootInterpolator(1.0f));
            }
            ofFloat.start();
        }
    }

    public final void k() {
        if (!this.x) {
            z63 z63Var = this.m;
            z63Var.g0.setAlpha(this.j);
            z63Var.i0.setAlpha(this.j);
            z63Var.j0.setAlpha(this.j);
            z63Var.e0.setAlpha(this.j);
            z63Var.f0.setAlpha(this.j);
        }
    }

    public final void l() {
        float f;
        z63 z63Var = this.m;
        r5a r5aVar = z63Var.b0;
        r5a r5aVar2 = z63Var.b0;
        boolean z = this.x;
        c73 c73Var = this.a;
        if (z) {
            f = 0.0f;
        } else {
            f = c73Var.f;
        }
        r5aVar.setTranslationX(f);
        r5aVar2.setTranslationY(c73Var.h);
        r5aVar2.setPivotX(c73Var.r);
        r5aVar2.setPivotY(c73Var.s);
        r5aVar2.setScaleX(c73Var.n);
        r5aVar2.setScaleY(c73Var.n);
    }
}
