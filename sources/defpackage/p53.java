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
public final class p53 {
    public jl0 A;
    public boolean D;
    public final o53 a;
    public final WindowManager b;
    public final st c;
    public final boolean d;
    public float e;
    public float g;
    public float h;
    public float j;
    public boolean k;
    public boolean l;
    public final l53 m;
    public final w79 n;
    public final ArrayList p;
    public hk8 q;
    public boolean r;
    public final e s;
    public final trb t;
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
    public final pn C = new pn((int[]) null);
    public final HashSet E = new HashSet();
    public final ArrayList F = new ArrayList();
    public int G = 0;

    public p53(int i, e eVar, ArrayList arrayList, HashSet hashSet, w79 w79Var, trb trbVar, boolean z) {
        Context context;
        boolean z2;
        boolean z3;
        int i2;
        this.z = i;
        this.p = arrayList;
        this.s = eVar;
        this.t = trbVar;
        if (eVar != null) {
            context = eVar.getContext();
        } else {
            context = w79Var.getContext();
        }
        Context context2 = context;
        st stVar = new st(this, context2);
        this.c = stVar;
        stVar.setOnClickListener(new t81(this, (byte) 24));
        if (i != 2 && i != 4 && i != 5 && !z) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.d = z2;
        o53 o53Var = new o53(this, context2);
        this.a = o53Var;
        boolean z4 = z2;
        int windowType = w79Var.getWindowType();
        if (i != 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        l53 l53Var = new l53(this, eVar, context2, windowType, z3, trbVar, w79Var, eVar);
        this.m = l53Var;
        l53Var.setOutlineProvider(new m53(this));
        l53Var.setClipToOutline(true);
        boolean z5 = w79Var.h1;
        boolean z6 = w79Var.i1;
        if (l53Var.M1 != z5) {
            l53Var.M1 = z5;
            l53Var.N1 = z6;
            c4a c4aVar = l53Var.i0;
            if (c4aVar != null) {
                c4aVar.invalidate();
            }
            s3a s3aVar = l53Var.j0;
            if (s3aVar != null) {
                s3aVar.invalidate();
            }
        }
        l53Var.setOnLongPressedListener(new al6(w79Var, (byte) 21));
        int i3 = 16;
        l53Var.setOnRecentClearedListener(new uef((byte) 16));
        l53Var.setRecentReactions(arrayList);
        l53Var.setSelectedReactions(hashSet);
        l53Var.setDrawBackground(false);
        l53Var.r(null);
        o53Var.addView(l53Var, rwe.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        if (i == 5) {
            o53Var.setClipChildren(false);
            o53Var.setClipToPadding(false);
            stVar.setClipChildren(false);
            stVar.setClipToPadding(false);
            i3 = 2;
        }
        if (i == 5) {
            i2 = 85;
        } else {
            i2 = 48;
        }
        int i4 = i2;
        float f = i3;
        stVar.addView(o53Var, rwe.d(-1, -1.0f, i4, f, f, f, 16.0f));
        stVar.setClipChildren(false);
        if (i == 1 || (w79Var.getDelegate() != null && w79Var.getDelegate().q())) {
            l53Var.setBackgroundDelegate(new x72(this, w79Var, (byte) 15));
        }
        if (z4) {
            ((ViewGroup) w79Var.getParent()).addView(stVar);
        } else {
            WindowManager.LayoutParams b = b(false);
            WindowManager windowManager = hl.X(context2).getWindowManager();
            this.b = windowManager;
            hl.t3(windowManager, stVar, b);
            windowManager.addView(stVar, b);
        }
        this.n = w79Var;
        w79Var.setOnSwitchedToLoopView(new j53(this, (byte) 0));
        w79Var.d1 = true;
        w79Var.invalidate();
        hl.e3(new mv2(this, w79Var, (byte) 22), 50L);
        if (i != 5) {
            lq7.e().k(lq7.j1, 7);
        }
    }

    public static void g(View view, float f) {
        if (view instanceof o4a) {
            ((o4a) view).setAnimatedScale(f);
        } else if (view instanceof gz3) {
            view.setScaleX(f);
            view.setScaleY(f);
        }
    }

    public final void a(boolean z) {
        View view;
        if (this.F.isEmpty()) {
            h(false);
            uk5.a();
            this.C.e();
            l53 l53Var = this.m;
            l53Var.setEnterAnimationInProgress(false);
            c4a c4aVar = l53Var.i0;
            if (z) {
                l53Var.e0.m(false);
                c4aVar.invalidate();
                c4aVar.k1();
                l53Var.g0.a();
                l53Var.sendAccessibilityEvent(32);
                w79 w79Var = this.n;
                w79Var.setImportantForAccessibility(4);
                int i = 0;
                while (true) {
                    if (i < c4aVar.getChildCount()) {
                        if (c4aVar.getChildAt(i) instanceof o4a) {
                            view = c4aVar.getChildAt(i);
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
                    l53Var.performAccessibilityAction(64, null);
                }
                if (w79Var.getPullingLeftProgress() > 0.0f) {
                    w79Var.P0 = false;
                    ValueAnimator valueAnimator = w79Var.z0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    w79Var.C0 = 0.0f;
                    st stVar = w79Var.T;
                    if (stVar != null) {
                        stVar.invalidate();
                    }
                    w79Var.invalidate();
                } else {
                    w79Var.P0 = true;
                    ValueAnimator valueAnimator2 = w79Var.z0;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    w79Var.C0 = 0.0f;
                    st stVar2 = w79Var.T;
                    if (stVar2 != null) {
                        stVar2.invalidate();
                    }
                    w79Var.invalidate();
                }
                s3a s3aVar = l53Var.j0;
                for (int i2 = 0; i2 < c4aVar.i3.size(); i2++) {
                    g4a g4aVar = (g4a) c4aVar.i3.get(i2);
                    for (int i3 = 0; i3 < g4aVar.P.size(); i3++) {
                        if (((o4a) g4aVar.P.get(i3)).b) {
                            ((o4a) g4aVar.P.get(i3)).b = false;
                            ((o4a) g4aVar.P.get(i3)).invalidate();
                            g4aVar.k();
                        }
                    }
                }
                c4aVar.invalidate();
                for (int i4 = 0; i4 < s3aVar.i3.size(); i4++) {
                    g4a g4aVar2 = (g4a) s3aVar.i3.get(i4);
                    for (int i5 = 0; i5 < g4aVar2.P.size(); i5++) {
                        if (((o4a) g4aVar2.P.get(i5)).b) {
                            ((o4a) g4aVar2.P.get(i5)).b = false;
                            ((o4a) g4aVar2.P.get(i5)).invalidate();
                            g4aVar2.k();
                        }
                    }
                }
                s3aVar.invalidate();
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
        l53 l53Var = this.m;
        byte b = this.z;
        st stVar = this.c;
        int[] iArr = this.B;
        o53 o53Var = this.a;
        RectF rectF = this.f;
        w79 w79Var = this.n;
        rectF.set(w79Var.x);
        this.e = w79Var.E;
        int[] iArr2 = new int[2];
        if (z) {
            w79Var.getLocationOnScreen(iArr);
        }
        stVar.getLocationOnScreen(iArr2);
        int M = ((iArr[1] - iArr2[1]) - hl.M(44.0f)) - hl.M(52.0f);
        if (l53Var.P0) {
            i = hl.M(26.0f);
        } else {
            i = 0;
        }
        float topOffset = w79Var.getTopOffset() + (M - i);
        if (w79Var.G0) {
            topOffset = (iArr[1] - iArr2[1]) - hl.M(12.0f);
        }
        if (o53Var.getMeasuredHeight() + topOffset > stVar.getMeasuredHeight() - hl.M(32.0f)) {
            topOffset = (stVar.getMeasuredHeight() - hl.M(32.0f)) - o53Var.getMeasuredHeight();
        }
        if (topOffset < hl.M(16.0f)) {
            topOffset = hl.M(16.0f);
        }
        float f = 0.0f;
        if (b == 5) {
            topOffset = Math.min(topOffset, 0.0f);
        }
        if (b == 1) {
            r18 = 1;
            o53Var.setTranslationX(((stVar.getMeasuredWidth() - o53Var.getMeasuredWidth()) / 2.0f) - hl.M(16.0f));
        } else {
            boolean z6 = true;
            if (b != 2 && b != 4) {
                o53Var.setTranslationX((iArr[0] - iArr2[0]) - hl.M(2.0f));
                r18 = z6;
            } else {
                o53Var.setTranslationX((iArr[0] - iArr2[0]) - hl.M(18.0f));
                r18 = z6;
            }
        }
        if (!z) {
            this.u = o53Var.getTranslationY();
        } else {
            this.u = topOffset;
            o53Var.setTranslationY(topOffset);
        }
        float x = (iArr[0] - iArr2[0]) - o53Var.getX();
        this.g = x;
        float y = (iArr[r18] - iArr2[r18]) - o53Var.getY();
        this.h = y;
        rectF.offset(x, y);
        w79Var.setCustomEmojiEnterProgress(this.j);
        if (z) {
            if (qia.o() >= 2 && oa6.e(8200)) {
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
        l53Var.setEnterAnimationInProgress(z3);
        jz3 jz3Var = l53Var.e0;
        if (z && this.x) {
            z4 = true;
        } else {
            z4 = false;
        }
        jz3Var.m(z4);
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
        valueAnimator.addUpdateListener(new d20((byte) 3, this, z));
        if (!z) {
            i();
        }
        this.y.addListener(new y7((byte) 27, this, z));
        if (b == 4) {
            this.y.setDuration(420L);
            this.y.setInterpolator(v43.h);
        } else {
            boolean z7 = this.x;
            ValueAnimator valueAnimator3 = this.y;
            if (z7) {
                valueAnimator3.setDuration(450L);
                b00.o(0.5f, this.y);
            } else {
                valueAnimator3.setDuration(350L);
                this.y.setInterpolator(v43.f);
            }
        }
        o53Var.invalidate();
        h(true);
        if (!z) {
            w79Var.P0 = true;
            w79Var.invalidate();
            this.y.setStartDelay(30L);
            this.y.start();
        } else {
            w79Var.setCustomEmojiReactionsBackground(false);
            ValueAnimator valueAnimator4 = this.y;
            Objects.requireNonNull(valueAnimator4);
            fe2 fe2Var = new fe2(valueAnimator4, (byte) 22);
            uk5.f = this.x;
            uk5.e = true;
            uk5.g = false;
            if (uk5.d) {
                uk5.d = false;
            }
            uk5.c = fe2Var;
        }
        HashSet hashSet = uk5.a;
        dx2 dx2Var = lp5.z().p;
        if (((CountDownLatch) dx2Var.c) == null) {
            z5 = true;
            dx2Var.c = new CountDownLatch(1);
        } else {
            z5 = true;
        }
        uk5.b = z5;
        uk5.e = false;
        uk5.g = false;
    }

    public final void d() {
        if (!this.r) {
            w79 w79Var = this.n;
            if (w79Var != null) {
                ValueAnimator valueAnimator = w79Var.z0;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                w79Var.C0 = 0.0f;
                st stVar = w79Var.T;
                if (stVar != null) {
                    stVar.invalidate();
                }
                w79Var.invalidate();
            }
            w21.e();
            this.r = true;
            hl.u1(this.c);
            c(false);
            if (this.w) {
                e eVar = this.s;
                if (eVar instanceof cv1) {
                    ((cv1) eVar).ha(true, true);
                }
            }
        }
    }

    public final void e() {
        if (!this.r) {
            w21.e();
            this.r = true;
            st stVar = this.c;
            hl.u1(stVar);
            stVar.animate().alpha(0.0f).setDuration(150L).setListener(new n53(this, (byte) 1));
            if (this.w) {
                e eVar = this.s;
                if (eVar instanceof cv1) {
                    ((cv1) eVar).ha(true, true);
                }
            }
        }
    }

    public final void f() {
        if (this.z != 5) {
            lq7.e().k(lq7.k1, 7);
        }
        hl.d3(new j53(this, (byte) 1));
    }

    public final void h(boolean z) {
        int i;
        if (z) {
            i = 2;
        } else {
            i = 0;
        }
        l53 l53Var = this.m;
        l53Var.i0.setLayerType(i, null);
        l53Var.g0.setLayerType(i, null);
        if (this.x) {
            for (int i2 = 0; i2 < Math.min(l53Var.e0.b.getChildCount(), 16); i2++) {
                l53Var.e0.b.getChildAt(i2).setLayerType(i, null);
            }
            return;
        }
        l53Var.f0.setLayerType(i, null);
        l53Var.e0.setLayerType(i, null);
    }

    public final void i() {
        int i = 0;
        while (true) {
            l53 l53Var = this.m;
            c4a c4aVar = l53Var.i0;
            c4a c4aVar2 = l53Var.i0;
            if (i < c4aVar.getChildCount()) {
                if (c4aVar2.getChildAt(i) instanceof o4a) {
                    o4a o4aVar = (o4a) c4aVar2.getChildAt(i);
                    if (o4aVar.y != null) {
                        o4aVar.b = false;
                        o4aVar.invalidate();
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
        l53 l53Var = this.m;
        float y = l53Var.getY();
        z3a z3aVar = l53Var.b0;
        float y2 = z3aVar.getY() + y;
        c4a c4aVar = l53Var.i0;
        int y3 = (int) (c4aVar.getY() + y2);
        ArrayList arrayList = null;
        int i = 0;
        boolean z2 = false;
        while (true) {
            int childCount = c4aVar.getChildCount();
            rectF = this.i;
            hashSet = this.E;
            if (i >= childCount) {
                break;
            }
            View childAt = c4aVar.getChildAt(i);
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
        int y4 = (int) (l53Var.e0.getY() + z3aVar.getY() + l53Var.getY());
        for (int i2 = 0; i2 < l53Var.e0.b.getChildCount(); i2++) {
            View childAt2 = l53Var.e0.b.getChildAt(i2);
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
            l53Var.l0.invalidate();
        }
        if (arrayList != null) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new lk(this, arrayList, (byte) 10));
            this.F.add(ofFloat);
            ofFloat.addListener(new qw(this, ofFloat, z, (byte) 3));
            if (this.z == 4) {
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(v43.h);
            } else {
                ofFloat.setDuration(350L);
                ofFloat.setInterpolator(new OvershootInterpolator(1.0f));
            }
            ofFloat.start();
        }
    }

    public final void k() {
        if (!this.x) {
            l53 l53Var = this.m;
            l53Var.g0.setAlpha(this.j);
            l53Var.i0.setAlpha(this.j);
            l53Var.j0.setAlpha(this.j);
            l53Var.e0.setAlpha(this.j);
            l53Var.f0.setAlpha(this.j);
        }
    }

    public final void l() {
        float f;
        l53 l53Var = this.m;
        z3a z3aVar = l53Var.b0;
        z3a z3aVar2 = l53Var.b0;
        boolean z = this.x;
        o53 o53Var = this.a;
        if (z) {
            f = 0.0f;
        } else {
            f = o53Var.f;
        }
        z3aVar.setTranslationX(f);
        z3aVar2.setTranslationY(o53Var.h);
        z3aVar2.setPivotX(o53Var.r);
        z3aVar2.setPivotY(o53Var.s);
        z3aVar2.setScaleX(o53Var.n);
        z3aVar2.setScaleY(o53Var.n);
    }
}
