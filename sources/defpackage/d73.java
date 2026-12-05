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
    public hm0 A;
    public boolean D;
    public final c73 a;
    public final WindowManager b;
    public final fu c;
    public final boolean d;
    public float e;
    public float g;
    public float h;
    public float j;
    public boolean k;
    public boolean l;
    public final z63 m;
    public final za9 n;
    public final ArrayList p;
    public l79 q;
    public boolean r;
    public final e s;
    public final hvb t;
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
    public final co C = new co((int[]) null);
    public final HashSet E = new HashSet();
    public final ArrayList F = new ArrayList();
    public int G = 0;

    public d73(int i, e eVar, ArrayList arrayList, HashSet hashSet, za9 za9Var, hvb hvbVar, boolean z) {
        Context context;
        boolean z2;
        boolean z3;
        int i2;
        this.z = i;
        this.p = arrayList;
        this.s = eVar;
        this.t = hvbVar;
        if (eVar != null) {
            context = eVar.getContext();
        } else {
            context = za9Var.getContext();
        }
        Context context2 = context;
        fu fuVar = new fu(this, context2);
        this.c = fuVar;
        fuVar.setOnClickListener(new s91(this, (byte) 24));
        if (i != 2 && i != 4 && i != 5 && !z) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.d = z2;
        c73 c73Var = new c73(this, context2);
        this.a = c73Var;
        boolean z4 = z2;
        int windowType = za9Var.getWindowType();
        if (i != 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        z63 z63Var = new z63(this, eVar, context2, windowType, z3, hvbVar, za9Var, eVar);
        this.m = z63Var;
        z63Var.setOutlineProvider(new a73(this));
        z63Var.setClipToOutline(true);
        boolean z5 = za9Var.h1;
        boolean z6 = za9Var.i1;
        if (z63Var.M1 != z5) {
            z63Var.M1 = z5;
            z63Var.N1 = z6;
            d7a d7aVar = z63Var.i0;
            if (d7aVar != null) {
                d7aVar.invalidate();
            }
            t6a t6aVar = z63Var.j0;
            if (t6aVar != null) {
                t6aVar.invalidate();
            }
        }
        z63Var.setOnLongPressedListener(new qt9(za9Var, (byte) 25));
        int i3 = 16;
        z63Var.setOnRecentClearedListener(new lif((byte) 16));
        z63Var.setRecentReactions(arrayList);
        z63Var.setSelectedReactions(hashSet);
        z63Var.setDrawBackground(false);
        z63Var.r(null);
        c73Var.addView(z63Var, j0f.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        if (i == 5) {
            c73Var.setClipChildren(false);
            c73Var.setClipToPadding(false);
            fuVar.setClipChildren(false);
            fuVar.setClipToPadding(false);
            i3 = 2;
        }
        if (i == 5) {
            i2 = 85;
        } else {
            i2 = 48;
        }
        int i4 = i2;
        float f = i3;
        fuVar.addView(c73Var, j0f.d(-1, -1.0f, i4, f, f, f, 16.0f));
        fuVar.setClipChildren(false);
        if (i == 1 || (za9Var.getDelegate() != null && za9Var.getDelegate().u())) {
            z63Var.setBackgroundDelegate(new e92(this, za9Var, (byte) 15));
        }
        if (z4) {
            ((ViewGroup) za9Var.getParent()).addView(fuVar);
        } else {
            WindowManager.LayoutParams b = b(false);
            WindowManager windowManager = pl.X(context2).getWindowManager();
            this.b = windowManager;
            pl.u3(windowManager, fuVar, b);
            windowManager.addView(fuVar, b);
        }
        this.n = za9Var;
        za9Var.setOnSwitchedToLoopView(new x63(this, (byte) 0));
        za9Var.d1 = true;
        za9Var.invalidate();
        pl.f3(new yw2(this, za9Var, (byte) 21), 50L);
        if (i != 5) {
            rt7.e().k(rt7.l1, 7);
        }
    }

    public static void g(View view, float f) {
        if (view instanceof p7a) {
            ((p7a) view).setAnimatedScale(f);
        } else if (view instanceof y04) {
            view.setScaleX(f);
            view.setScaleY(f);
        }
    }

    public final void a(boolean z) {
        View view;
        if (this.F.isEmpty()) {
            h(false);
            um5.a();
            this.C.e();
            z63 z63Var = this.m;
            z63Var.setEnterAnimationInProgress(false);
            d7a d7aVar = z63Var.i0;
            if (z) {
                z63Var.e0.m(false);
                d7aVar.invalidate();
                d7aVar.l1();
                z63Var.g0.a();
                z63Var.sendAccessibilityEvent(32);
                za9 za9Var = this.n;
                za9Var.setImportantForAccessibility(4);
                int i = 0;
                while (true) {
                    if (i < d7aVar.getChildCount()) {
                        if (d7aVar.getChildAt(i) instanceof p7a) {
                            view = d7aVar.getChildAt(i);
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
                if (za9Var.getPullingLeftProgress() > 0.0f) {
                    za9Var.P0 = false;
                    ValueAnimator valueAnimator = za9Var.z0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    za9Var.C0 = 0.0f;
                    fu fuVar = za9Var.T;
                    if (fuVar != null) {
                        fuVar.invalidate();
                    }
                    za9Var.invalidate();
                } else {
                    za9Var.P0 = true;
                    ValueAnimator valueAnimator2 = za9Var.z0;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    za9Var.C0 = 0.0f;
                    fu fuVar2 = za9Var.T;
                    if (fuVar2 != null) {
                        fuVar2.invalidate();
                    }
                    za9Var.invalidate();
                }
                t6a t6aVar = z63Var.j0;
                for (int i2 = 0; i2 < d7aVar.i3.size(); i2++) {
                    h7a h7aVar = (h7a) d7aVar.i3.get(i2);
                    for (int i3 = 0; i3 < h7aVar.P.size(); i3++) {
                        if (((p7a) h7aVar.P.get(i3)).b) {
                            ((p7a) h7aVar.P.get(i3)).b = false;
                            ((p7a) h7aVar.P.get(i3)).invalidate();
                            h7aVar.k();
                        }
                    }
                }
                d7aVar.invalidate();
                for (int i4 = 0; i4 < t6aVar.i3.size(); i4++) {
                    h7a h7aVar2 = (h7a) t6aVar.i3.get(i4);
                    for (int i5 = 0; i5 < h7aVar2.P.size(); i5++) {
                        if (((p7a) h7aVar2.P.get(i5)).b) {
                            ((p7a) h7aVar2.P.get(i5)).b = false;
                            ((p7a) h7aVar2.P.get(i5)).invalidate();
                            h7aVar2.k();
                        }
                    }
                }
                t6aVar.invalidate();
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
        fu fuVar = this.c;
        int[] iArr = this.B;
        c73 c73Var = this.a;
        RectF rectF = this.f;
        za9 za9Var = this.n;
        rectF.set(za9Var.x);
        this.e = za9Var.E;
        int[] iArr2 = new int[2];
        if (z) {
            za9Var.getLocationOnScreen(iArr);
        }
        fuVar.getLocationOnScreen(iArr2);
        int M = ((iArr[1] - iArr2[1]) - pl.M(44.0f)) - pl.M(52.0f);
        if (z63Var.P0) {
            i = pl.M(26.0f);
        } else {
            i = 0;
        }
        float topOffset = za9Var.getTopOffset() + (M - i);
        if (za9Var.G0) {
            topOffset = (iArr[1] - iArr2[1]) - pl.M(12.0f);
        }
        if (c73Var.getMeasuredHeight() + topOffset > fuVar.getMeasuredHeight() - pl.M(32.0f)) {
            topOffset = (fuVar.getMeasuredHeight() - pl.M(32.0f)) - c73Var.getMeasuredHeight();
        }
        if (topOffset < pl.M(16.0f)) {
            topOffset = pl.M(16.0f);
        }
        float f = 0.0f;
        if (b == 5) {
            topOffset = Math.min(topOffset, 0.0f);
        }
        if (b == 1) {
            r18 = 1;
            c73Var.setTranslationX(((fuVar.getMeasuredWidth() - c73Var.getMeasuredWidth()) / 2.0f) - pl.M(16.0f));
        } else {
            boolean z6 = true;
            if (b != 2 && b != 4) {
                c73Var.setTranslationX((iArr[0] - iArr2[0]) - pl.M(2.0f));
                r18 = z6;
            } else {
                c73Var.setTranslationX((iArr[0] - iArr2[0]) - pl.M(18.0f));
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
        za9Var.setCustomEmojiEnterProgress(this.j);
        if (z) {
            if (tla.o() >= 2 && rc6.e(8200)) {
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
        b14 b14Var = z63Var.e0;
        if (z && this.x) {
            z4 = true;
        } else {
            z4 = false;
        }
        b14Var.m(z4);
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
        valueAnimator.addUpdateListener(new b30((byte) 3, this, z));
        if (!z) {
            i();
        }
        this.y.addListener(new z7((byte) 27, this, z));
        if (b == 4) {
            this.y.setDuration(420L);
            this.y.setInterpolator(j63.h);
        } else {
            boolean z7 = this.x;
            ValueAnimator valueAnimator3 = this.y;
            if (z7) {
                valueAnimator3.setDuration(450L);
                a10.o(0.5f, this.y);
            } else {
                valueAnimator3.setDuration(350L);
                this.y.setInterpolator(j63.f);
            }
        }
        c73Var.invalidate();
        h(true);
        if (!z) {
            za9Var.P0 = true;
            za9Var.invalidate();
            this.y.setStartDelay(30L);
            this.y.start();
        } else {
            za9Var.setCustomEmojiReactionsBackground(false);
            ValueAnimator valueAnimator4 = this.y;
            Objects.requireNonNull(valueAnimator4);
            be2 be2Var = new be2(valueAnimator4, (byte) 24);
            um5.f = this.x;
            um5.e = true;
            um5.g = false;
            if (um5.d) {
                um5.d = false;
            }
            um5.c = be2Var;
        }
        HashSet hashSet = um5.a;
        py2 py2Var = kr5.z().p;
        if (((CountDownLatch) py2Var.c) == null) {
            z5 = true;
            py2Var.c = new CountDownLatch(1);
        } else {
            z5 = true;
        }
        um5.b = z5;
        um5.e = false;
        um5.g = false;
    }

    public final void d() {
        if (!this.r) {
            za9 za9Var = this.n;
            if (za9Var != null) {
                ValueAnimator valueAnimator = za9Var.z0;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                za9Var.C0 = 0.0f;
                fu fuVar = za9Var.T;
                if (fuVar != null) {
                    fuVar.invalidate();
                }
                za9Var.invalidate();
            }
            u31.e();
            this.r = true;
            pl.v1(this.c);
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
            u31.e();
            this.r = true;
            fu fuVar = this.c;
            pl.v1(fuVar);
            fuVar.animate().alpha(0.0f).setDuration(150L).setListener(new b73(this, (byte) 1));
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
            rt7.e().k(rt7.m1, 7);
        }
        pl.e3(new x63(this, (byte) 1));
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
            d7a d7aVar = z63Var.i0;
            d7a d7aVar2 = z63Var.i0;
            if (i < d7aVar.getChildCount()) {
                if (d7aVar2.getChildAt(i) instanceof p7a) {
                    p7a p7aVar = (p7a) d7aVar2.getChildAt(i);
                    if (p7aVar.y != null) {
                        p7aVar.b = false;
                        p7aVar.invalidate();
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
        a7a a7aVar = z63Var.b0;
        float y2 = a7aVar.getY() + y;
        d7a d7aVar = z63Var.i0;
        int y3 = (int) (d7aVar.getY() + y2);
        ArrayList arrayList = null;
        int i = 0;
        boolean z2 = false;
        while (true) {
            int childCount = d7aVar.getChildCount();
            rectF = this.i;
            hashSet = this.E;
            if (i >= childCount) {
                break;
            }
            View childAt = d7aVar.getChildAt(i);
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
        int y4 = (int) (z63Var.e0.getY() + a7aVar.getY() + z63Var.getY());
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
            ofFloat.addUpdateListener(new tk(this, arrayList, (byte) 11));
            this.F.add(ofFloat);
            ofFloat.addListener(new dx(this, ofFloat, z, (byte) 3));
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
        a7a a7aVar = z63Var.b0;
        a7a a7aVar2 = z63Var.b0;
        boolean z = this.x;
        c73 c73Var = this.a;
        if (z) {
            f = 0.0f;
        } else {
            f = c73Var.f;
        }
        a7aVar.setTranslationX(f);
        a7aVar2.setTranslationY(c73Var.h);
        a7aVar2.setPivotX(c73Var.r);
        a7aVar2.setPivotY(c73Var.s);
        a7aVar2.setScaleX(c73Var.n);
        a7aVar2.setScaleY(c73Var.n);
    }
}
