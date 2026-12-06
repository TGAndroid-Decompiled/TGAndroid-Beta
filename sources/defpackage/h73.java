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
public final class h73 {
    public lm0 A;
    public boolean D;
    public final g73 a;
    public final WindowManager b;
    public final ku c;
    public final boolean d;
    public float e;
    public float g;
    public float h;
    public float j;
    public boolean k;
    public boolean l;
    public final d73 m;
    public final ib9 n;
    public final ArrayList p;
    public u79 q;
    public boolean r;
    public final e s;
    public final nvb t;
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
    public final io C = new io((int[]) null);
    public final HashSet E = new HashSet();
    public final ArrayList F = new ArrayList();
    public int G = 0;

    public h73(int i, e eVar, ArrayList arrayList, HashSet hashSet, ib9 ib9Var, nvb nvbVar, boolean z) {
        Context context;
        boolean z2;
        boolean z3;
        int i2;
        this.z = i;
        this.p = arrayList;
        this.s = eVar;
        this.t = nvbVar;
        if (eVar != null) {
            context = eVar.getContext();
        } else {
            context = ib9Var.getContext();
        }
        Context context2 = context;
        ku kuVar = new ku(this, context2);
        this.c = kuVar;
        kuVar.setOnClickListener(new x91(this, (byte) 24));
        if (i != 2 && i != 4 && i != 5 && !z) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.d = z2;
        g73 g73Var = new g73(this, context2);
        this.a = g73Var;
        boolean z4 = z2;
        int windowType = ib9Var.getWindowType();
        if (i != 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        d73 d73Var = new d73(this, eVar, context2, windowType, z3, nvbVar, ib9Var, eVar);
        this.m = d73Var;
        d73Var.setOutlineProvider(new e73(this));
        d73Var.setClipToOutline(true);
        boolean z5 = ib9Var.h1;
        boolean z6 = ib9Var.i1;
        if (d73Var.M1 != z5) {
            d73Var.M1 = z5;
            d73Var.N1 = z6;
            o7a o7aVar = d73Var.i0;
            if (o7aVar != null) {
                o7aVar.invalidate();
            }
            e7a e7aVar = d73Var.j0;
            if (e7aVar != null) {
                e7aVar.invalidate();
            }
        }
        d73Var.setOnLongPressedListener(new mhd(ib9Var));
        int i3 = 16;
        d73Var.setOnRecentClearedListener(new rif((byte) 16));
        d73Var.setRecentReactions(arrayList);
        d73Var.setSelectedReactions(hashSet);
        d73Var.setDrawBackground(false);
        d73Var.r(null);
        g73Var.addView(d73Var, n0f.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        if (i == 5) {
            g73Var.setClipChildren(false);
            g73Var.setClipToPadding(false);
            kuVar.setClipChildren(false);
            kuVar.setClipToPadding(false);
            i3 = 2;
        }
        if (i == 5) {
            i2 = 85;
        } else {
            i2 = 48;
        }
        int i4 = i2;
        float f = i3;
        kuVar.addView(g73Var, n0f.d(-1, -1.0f, i4, f, f, f, 16.0f));
        kuVar.setClipChildren(false);
        if (i == 1 || (ib9Var.getDelegate() != null && ib9Var.getDelegate().E())) {
            d73Var.setBackgroundDelegate(new j92(this, ib9Var, (byte) 15));
        }
        if (z4) {
            ((ViewGroup) ib9Var.getParent()).addView(kuVar);
        } else {
            WindowManager.LayoutParams b = b(false);
            WindowManager windowManager = ul.X(context2).getWindowManager();
            this.b = windowManager;
            ul.u3(windowManager, kuVar, b);
            windowManager.addView(kuVar, b);
        }
        this.n = ib9Var;
        ib9Var.setOnSwitchedToLoopView(new b73(this, (byte) 0));
        ib9Var.d1 = true;
        ib9Var.invalidate();
        ul.f3(new dx2(this, ib9Var, (byte) 21), 50L);
        if (i != 5) {
            yt7.e().k(yt7.l1, 7);
        }
    }

    public static void g(View view, float f) {
        if (view instanceof a8a) {
            ((a8a) view).setAnimatedScale(f);
        } else if (view instanceof c14) {
            view.setScaleX(f);
            view.setScaleY(f);
        }
    }

    public final void a(boolean z) {
        View view;
        if (this.F.isEmpty()) {
            h(false);
            an5.a();
            this.C.e();
            d73 d73Var = this.m;
            d73Var.setEnterAnimationInProgress(false);
            o7a o7aVar = d73Var.i0;
            if (z) {
                d73Var.e0.m(false);
                o7aVar.invalidate();
                o7aVar.m1();
                d73Var.g0.a();
                d73Var.sendAccessibilityEvent(32);
                ib9 ib9Var = this.n;
                ib9Var.setImportantForAccessibility(4);
                int i = 0;
                while (true) {
                    if (i < o7aVar.getChildCount()) {
                        if (o7aVar.getChildAt(i) instanceof a8a) {
                            view = o7aVar.getChildAt(i);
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
                    d73Var.performAccessibilityAction(64, null);
                }
                if (ib9Var.getPullingLeftProgress() > 0.0f) {
                    ib9Var.P0 = false;
                    ValueAnimator valueAnimator = ib9Var.z0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ib9Var.C0 = 0.0f;
                    ku kuVar = ib9Var.T;
                    if (kuVar != null) {
                        kuVar.invalidate();
                    }
                    ib9Var.invalidate();
                } else {
                    ib9Var.P0 = true;
                    ValueAnimator valueAnimator2 = ib9Var.z0;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    ib9Var.C0 = 0.0f;
                    ku kuVar2 = ib9Var.T;
                    if (kuVar2 != null) {
                        kuVar2.invalidate();
                    }
                    ib9Var.invalidate();
                }
                e7a e7aVar = d73Var.j0;
                for (int i2 = 0; i2 < o7aVar.j3.size(); i2++) {
                    s7a s7aVar = (s7a) o7aVar.j3.get(i2);
                    for (int i3 = 0; i3 < s7aVar.P.size(); i3++) {
                        if (((a8a) s7aVar.P.get(i3)).b) {
                            ((a8a) s7aVar.P.get(i3)).b = false;
                            ((a8a) s7aVar.P.get(i3)).invalidate();
                            s7aVar.k();
                        }
                    }
                }
                o7aVar.invalidate();
                for (int i4 = 0; i4 < e7aVar.j3.size(); i4++) {
                    s7a s7aVar2 = (s7a) e7aVar.j3.get(i4);
                    for (int i5 = 0; i5 < s7aVar2.P.size(); i5++) {
                        if (((a8a) s7aVar2.P.get(i5)).b) {
                            ((a8a) s7aVar2.P.get(i5)).b = false;
                            ((a8a) s7aVar2.P.get(i5)).invalidate();
                            s7aVar2.k();
                        }
                    }
                }
                e7aVar.invalidate();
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
        d73 d73Var = this.m;
        byte b = this.z;
        ku kuVar = this.c;
        int[] iArr = this.B;
        g73 g73Var = this.a;
        RectF rectF = this.f;
        ib9 ib9Var = this.n;
        rectF.set(ib9Var.x);
        this.e = ib9Var.E;
        int[] iArr2 = new int[2];
        if (z) {
            ib9Var.getLocationOnScreen(iArr);
        }
        kuVar.getLocationOnScreen(iArr2);
        int M = ((iArr[1] - iArr2[1]) - ul.M(44.0f)) - ul.M(52.0f);
        if (d73Var.P0) {
            i = ul.M(26.0f);
        } else {
            i = 0;
        }
        float topOffset = ib9Var.getTopOffset() + (M - i);
        if (ib9Var.G0) {
            topOffset = (iArr[1] - iArr2[1]) - ul.M(12.0f);
        }
        if (g73Var.getMeasuredHeight() + topOffset > kuVar.getMeasuredHeight() - ul.M(32.0f)) {
            topOffset = (kuVar.getMeasuredHeight() - ul.M(32.0f)) - g73Var.getMeasuredHeight();
        }
        if (topOffset < ul.M(16.0f)) {
            topOffset = ul.M(16.0f);
        }
        float f = 0.0f;
        if (b == 5) {
            topOffset = Math.min(topOffset, 0.0f);
        }
        if (b == 1) {
            r18 = 1;
            g73Var.setTranslationX(((kuVar.getMeasuredWidth() - g73Var.getMeasuredWidth()) / 2.0f) - ul.M(16.0f));
        } else {
            boolean z6 = true;
            if (b != 2 && b != 4) {
                g73Var.setTranslationX((iArr[0] - iArr2[0]) - ul.M(2.0f));
                r18 = z6;
            } else {
                g73Var.setTranslationX((iArr[0] - iArr2[0]) - ul.M(18.0f));
                r18 = z6;
            }
        }
        if (!z) {
            this.u = g73Var.getTranslationY();
        } else {
            this.u = topOffset;
            g73Var.setTranslationY(topOffset);
        }
        float x = (iArr[0] - iArr2[0]) - g73Var.getX();
        this.g = x;
        float y = (iArr[r18] - iArr2[r18]) - g73Var.getY();
        this.h = y;
        rectF.offset(x, y);
        ib9Var.setCustomEmojiEnterProgress(this.j);
        if (z) {
            if (fma.o() >= 2 && wc6.e(8200)) {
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
        d73Var.setEnterAnimationInProgress(z3);
        f14 f14Var = d73Var.e0;
        if (z && this.x) {
            z4 = true;
        } else {
            z4 = false;
        }
        f14Var.m(z4);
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
        valueAnimator.addUpdateListener(new g30((byte) 3, this, z));
        if (!z) {
            i();
        }
        this.y.addListener(new a8((byte) 27, this, z));
        if (b == 4) {
            this.y.setDuration(420L);
            this.y.setInterpolator(n63.h);
        } else {
            boolean z7 = this.x;
            ValueAnimator valueAnimator3 = this.y;
            if (z7) {
                valueAnimator3.setDuration(450L);
                f10.o(0.5f, this.y);
            } else {
                valueAnimator3.setDuration(350L);
                this.y.setInterpolator(n63.f);
            }
        }
        g73Var.invalidate();
        h(true);
        if (!z) {
            ib9Var.P0 = true;
            ib9Var.invalidate();
            this.y.setStartDelay(30L);
            this.y.start();
        } else {
            ib9Var.setCustomEmojiReactionsBackground(false);
            ValueAnimator valueAnimator4 = this.y;
            Objects.requireNonNull(valueAnimator4);
            ge2 ge2Var = new ge2(valueAnimator4, (byte) 24);
            an5.f = this.x;
            an5.e = true;
            an5.g = false;
            if (an5.d) {
                an5.d = false;
            }
            an5.c = ge2Var;
        }
        HashSet hashSet = an5.a;
        uy2 uy2Var = rr5.z().p;
        if (((CountDownLatch) uy2Var.c) == null) {
            z5 = true;
            uy2Var.c = new CountDownLatch(1);
        } else {
            z5 = true;
        }
        an5.b = z5;
        an5.e = false;
        an5.g = false;
    }

    public final void d() {
        if (!this.r) {
            ib9 ib9Var = this.n;
            if (ib9Var != null) {
                ValueAnimator valueAnimator = ib9Var.z0;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ib9Var.C0 = 0.0f;
                ku kuVar = ib9Var.T;
                if (kuVar != null) {
                    kuVar.invalidate();
                }
                ib9Var.invalidate();
            }
            z31.e();
            this.r = true;
            ul.v1(this.c);
            c(false);
            if (this.w) {
                e eVar = this.s;
                if (eVar instanceof gw1) {
                    ((gw1) eVar).ia(true, true);
                }
            }
        }
    }

    public final void e() {
        if (!this.r) {
            z31.e();
            this.r = true;
            ku kuVar = this.c;
            ul.v1(kuVar);
            kuVar.animate().alpha(0.0f).setDuration(150L).setListener(new f73(this, (byte) 1));
            if (this.w) {
                e eVar = this.s;
                if (eVar instanceof gw1) {
                    ((gw1) eVar).ia(true, true);
                }
            }
        }
    }

    public final void f() {
        if (this.z != 5) {
            yt7.e().k(yt7.m1, 7);
        }
        ul.e3(new b73(this, (byte) 1));
    }

    public final void h(boolean z) {
        int i;
        if (z) {
            i = 2;
        } else {
            i = 0;
        }
        d73 d73Var = this.m;
        d73Var.i0.setLayerType(i, null);
        d73Var.g0.setLayerType(i, null);
        if (this.x) {
            for (int i2 = 0; i2 < Math.min(d73Var.e0.b.getChildCount(), 16); i2++) {
                d73Var.e0.b.getChildAt(i2).setLayerType(i, null);
            }
            return;
        }
        d73Var.f0.setLayerType(i, null);
        d73Var.e0.setLayerType(i, null);
    }

    public final void i() {
        int i = 0;
        while (true) {
            d73 d73Var = this.m;
            o7a o7aVar = d73Var.i0;
            o7a o7aVar2 = d73Var.i0;
            if (i < o7aVar.getChildCount()) {
                if (o7aVar2.getChildAt(i) instanceof a8a) {
                    a8a a8aVar = (a8a) o7aVar2.getChildAt(i);
                    if (a8aVar.y != null) {
                        a8aVar.b = false;
                        a8aVar.invalidate();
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
        d73 d73Var = this.m;
        float y = d73Var.getY();
        l7a l7aVar = d73Var.b0;
        float y2 = l7aVar.getY() + y;
        o7a o7aVar = d73Var.i0;
        int y3 = (int) (o7aVar.getY() + y2);
        ArrayList arrayList = null;
        int i = 0;
        boolean z2 = false;
        while (true) {
            int childCount = o7aVar.getChildCount();
            rectF = this.i;
            hashSet = this.E;
            if (i >= childCount) {
                break;
            }
            View childAt = o7aVar.getChildAt(i);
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
        int y4 = (int) (d73Var.e0.getY() + l7aVar.getY() + d73Var.getY());
        for (int i2 = 0; i2 < d73Var.e0.b.getChildCount(); i2++) {
            View childAt2 = d73Var.e0.b.getChildAt(i2);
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
            d73Var.l0.invalidate();
        }
        if (arrayList != null) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new zk(this, arrayList, (byte) 11));
            this.F.add(ofFloat);
            ofFloat.addListener(new ix(this, ofFloat, z, (byte) 3));
            if (this.z == 4) {
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(n63.h);
            } else {
                ofFloat.setDuration(350L);
                ofFloat.setInterpolator(new OvershootInterpolator(1.0f));
            }
            ofFloat.start();
        }
    }

    public final void k() {
        if (!this.x) {
            d73 d73Var = this.m;
            d73Var.g0.setAlpha(this.j);
            d73Var.i0.setAlpha(this.j);
            d73Var.j0.setAlpha(this.j);
            d73Var.e0.setAlpha(this.j);
            d73Var.f0.setAlpha(this.j);
        }
    }

    public final void l() {
        float f;
        d73 d73Var = this.m;
        l7a l7aVar = d73Var.b0;
        l7a l7aVar2 = d73Var.b0;
        boolean z = this.x;
        g73 g73Var = this.a;
        if (z) {
            f = 0.0f;
        } else {
            f = g73Var.f;
        }
        l7aVar.setTranslationX(f);
        l7aVar2.setTranslationY(g73Var.h);
        l7aVar2.setPivotX(g73Var.r);
        l7aVar2.setPivotY(g73Var.s);
        l7aVar2.setScaleX(g73Var.n);
        l7aVar2.setScaleY(g73Var.n);
    }
}
