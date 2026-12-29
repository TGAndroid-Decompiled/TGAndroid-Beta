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
public final class c73 {
    public in0 A;
    public boolean D;
    public final b73 a;
    public final WindowManager b;
    public final p8a c;
    public final boolean d;
    public float e;
    public float g;
    public float h;
    public float j;
    public boolean k;
    public boolean l;
    public final y63 m;
    public final ne9 n;
    public final ArrayList p;
    public gz8 q;
    public boolean r;
    public final e s;
    public final ule t;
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
    public final cp C = new cp((int[]) null);
    public final HashSet E = new HashSet();
    public final ArrayList F = new ArrayList();
    public int G = 0;

    public c73(int i, e eVar, ArrayList arrayList, HashSet hashSet, ne9 ne9Var, ule uleVar, boolean z) {
        Context context;
        boolean z2;
        boolean z3;
        int i2;
        int i3;
        this.z = i;
        this.p = arrayList;
        this.s = eVar;
        this.t = uleVar;
        if (eVar != null) {
            context = eVar.getContext();
        } else {
            context = ne9Var.getContext();
        }
        Context context2 = context;
        p8a p8aVar = new p8a(this, context2);
        this.c = p8aVar;
        p8aVar.setOnClickListener(new p81(this, (byte) 26));
        if (i != 2 && i != 4 && i != 5 && !z) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.d = z2;
        b73 b73Var = new b73(this, context2);
        this.a = b73Var;
        int windowType = ne9Var.getWindowType();
        boolean z4 = z2;
        if (i != 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        y63 y63Var = new y63(this, eVar, context2, windowType, z3, uleVar, ne9Var, eVar);
        this.m = y63Var;
        y63Var.setOutlineProvider(new z63(this));
        y63Var.setClipToOutline(true);
        boolean z5 = ne9Var.k1;
        boolean z6 = ne9Var.l1;
        if (y63Var.P1 != z5) {
            y63Var.P1 = z5;
            y63Var.Q1 = z6;
            oaa oaaVar = y63Var.l0;
            if (oaaVar != null) {
                oaaVar.invalidate();
            }
            eaa eaaVar = y63Var.m0;
            if (eaaVar != null) {
                eaaVar.invalidate();
            }
        }
        y63Var.setOnLongPressedListener(new kq6(ne9Var, (byte) 26));
        y63Var.setOnRecentClearedListener(new Object());
        y63Var.setRecentReactions(arrayList);
        y63Var.setSelectedReactions(hashSet);
        y63Var.setDrawBackground(false);
        y63Var.q(null);
        b73Var.addView(y63Var, euh.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        if (i == 5) {
            b73Var.setClipChildren(false);
            b73Var.setClipToPadding(false);
            p8aVar.setClipChildren(false);
            p8aVar.setClipToPadding(false);
            i2 = 2;
        } else {
            i2 = 16;
        }
        if (i == 5) {
            i3 = 85;
        } else {
            i3 = 48;
        }
        float f = i2;
        p8aVar.addView(b73Var, euh.d(-1, -1.0f, i3, f, f, f, 16.0f));
        p8aVar.setClipChildren(false);
        if (i == 1 || (ne9Var.getDelegate() != null && ne9Var.getDelegate().n0())) {
            y63Var.setBackgroundDelegate(new f92(this, ne9Var, (byte) 15));
        }
        if (z4) {
            ((ViewGroup) ne9Var.getParent()).addView(p8aVar);
        } else {
            WindowManager.LayoutParams b = b(false);
            WindowManager windowManager = nm.X(context2).getWindowManager();
            this.b = windowManager;
            nm.x3(windowManager, p8aVar, b);
            windowManager.addView(p8aVar, b);
        }
        this.n = ne9Var;
        ne9Var.setOnSwitchedToLoopView(new w63(this, (byte) 0));
        ne9Var.g1 = true;
        ne9Var.invalidate();
        nm.i3(new zw2(this, ne9Var, (byte) 22), 50L);
        if (i != 5) {
            ex7.e().k(ex7.l1, 7);
        }
    }

    public static void g(View view, float f) {
        if (view instanceof aba) {
            ((aba) view).setAnimatedScale(f);
        } else if (view instanceof o24) {
            view.setScaleX(f);
            view.setScaleY(f);
        }
    }

    public final void a(boolean z) {
        View view;
        if (this.F.isEmpty()) {
            h(false);
            gp5.a();
            this.C.e();
            y63 y63Var = this.m;
            y63Var.setEnterAnimationInProgress(false);
            oaa oaaVar = y63Var.l0;
            if (z) {
                y63Var.h0.m(false);
                oaaVar.invalidate();
                oaaVar.n1();
                y63Var.j0.a();
                y63Var.sendAccessibilityEvent(32);
                ne9 ne9Var = this.n;
                ne9Var.setImportantForAccessibility(4);
                int i = 0;
                while (true) {
                    if (i < oaaVar.getChildCount()) {
                        if (oaaVar.getChildAt(i) instanceof aba) {
                            view = oaaVar.getChildAt(i);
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
                    y63Var.performAccessibilityAction(64, null);
                }
                if (ne9Var.getPullingLeftProgress() > 0.0f) {
                    ne9Var.S0 = false;
                    ValueAnimator valueAnimator = ne9Var.C0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ne9Var.F0 = 0.0f;
                    p8a p8aVar = ne9Var.W;
                    if (p8aVar != null) {
                        p8aVar.invalidate();
                    }
                    ne9Var.invalidate();
                } else {
                    ne9Var.S0 = true;
                    ValueAnimator valueAnimator2 = ne9Var.C0;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    ne9Var.F0 = 0.0f;
                    p8a p8aVar2 = ne9Var.W;
                    if (p8aVar2 != null) {
                        p8aVar2.invalidate();
                    }
                    ne9Var.invalidate();
                }
                eaa eaaVar = y63Var.m0;
                for (int i2 = 0; i2 < oaaVar.i3.size(); i2++) {
                    ArrayList arrayList = (ArrayList) oaaVar.i3.valueAt(i2);
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        if (((aba) arrayList.get(i3)).b) {
                            ((aba) arrayList.get(i3)).b = false;
                            ((aba) arrayList.get(i3)).invalidate();
                        }
                    }
                }
                oaaVar.invalidate();
                for (int i4 = 0; i4 < eaaVar.i3.size(); i4++) {
                    ArrayList arrayList2 = (ArrayList) eaaVar.i3.valueAt(i4);
                    for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                        if (((aba) arrayList2.get(i5)).b) {
                            ((aba) arrayList2.get(i5)).b = false;
                            ((aba) arrayList2.get(i5)).invalidate();
                        }
                    }
                }
                eaaVar.invalidate();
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
        y63 y63Var = this.m;
        byte b = this.z;
        p8a p8aVar = this.c;
        int[] iArr = this.B;
        b73 b73Var = this.a;
        RectF rectF = this.f;
        ne9 ne9Var = this.n;
        rectF.set(ne9Var.x);
        this.e = ne9Var.H;
        int[] iArr2 = new int[2];
        if (z) {
            ne9Var.getLocationOnScreen(iArr);
        }
        p8aVar.getLocationOnScreen(iArr2);
        int M = ((iArr[1] - iArr2[1]) - nm.M(44.0f)) - nm.M(52.0f);
        if (y63Var.S0) {
            i = nm.M(26.0f);
        } else {
            i = 0;
        }
        float topOffset = ne9Var.getTopOffset() + (M - i);
        if (ne9Var.J0) {
            topOffset = (iArr[1] - iArr2[1]) - nm.M(12.0f);
        }
        if (b73Var.getMeasuredHeight() + topOffset > p8aVar.getMeasuredHeight() - nm.M(32.0f)) {
            topOffset = (p8aVar.getMeasuredHeight() - nm.M(32.0f)) - b73Var.getMeasuredHeight();
        }
        if (topOffset < nm.M(16.0f)) {
            topOffset = nm.M(16.0f);
        }
        float f = 0.0f;
        if (b == 5) {
            topOffset = Math.min(topOffset, 0.0f);
        }
        if (b == 1) {
            r18 = 1;
            b73Var.setTranslationX(((p8aVar.getMeasuredWidth() - b73Var.getMeasuredWidth()) / 2.0f) - nm.M(16.0f));
        } else {
            boolean z6 = true;
            if (b != 2 && b != 4) {
                b73Var.setTranslationX((iArr[0] - iArr2[0]) - nm.M(2.0f));
                r18 = z6;
            } else {
                b73Var.setTranslationX((iArr[0] - iArr2[0]) - nm.M(18.0f));
                r18 = z6;
            }
        }
        if (!z) {
            this.u = b73Var.getTranslationY();
        } else {
            this.u = topOffset;
            b73Var.setTranslationY(topOffset);
        }
        float x = (iArr[0] - iArr2[0]) - b73Var.getX();
        this.g = x;
        float y = (iArr[r18] - iArr2[r18]) - b73Var.getY();
        this.h = y;
        rectF.offset(x, y);
        ne9Var.setCustomEmojiEnterProgress(this.j);
        if (z) {
            if (apa.o() >= 2 && tuh.e(8200)) {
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
        y63Var.setEnterAnimationInProgress(z3);
        r24 r24Var = y63Var.h0;
        if (z && this.x) {
            z4 = true;
        } else {
            z4 = false;
        }
        r24Var.m(z4);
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
        valueAnimator.addUpdateListener(new e40(this, z, (byte) 3));
        if (!z) {
            i();
        }
        this.y.addListener(new y7(this, z, (byte) 26));
        if (b == 4) {
            this.y.setDuration(420L);
            this.y.setInterpolator(i63.h);
        } else {
            boolean z7 = this.x;
            ValueAnimator valueAnimator3 = this.y;
            if (z7) {
                valueAnimator3.setDuration(450L);
                h50.p(0.5f, this.y);
            } else {
                valueAnimator3.setDuration(350L);
                this.y.setInterpolator(i63.f);
            }
        }
        b73Var.invalidate();
        h(true);
        if (!z) {
            ne9Var.S0 = true;
            ne9Var.invalidate();
            this.y.setStartDelay(30L);
            this.y.start();
        } else {
            ne9Var.setCustomEmojiReactionsBackground(false);
            ValueAnimator valueAnimator4 = this.y;
            Objects.requireNonNull(valueAnimator4);
            wa2 wa2Var = new wa2(valueAnimator4, (byte) 26);
            gp5.f = this.x;
            gp5.e = true;
            gp5.g = false;
            if (gp5.d) {
                gp5.d = false;
            }
            gp5.c = wa2Var;
        }
        HashSet hashSet = gp5.a;
        py2 py2Var = zt5.z().p;
        if (((CountDownLatch) py2Var.c) == null) {
            z5 = true;
            py2Var.c = new CountDownLatch(1);
        } else {
            z5 = true;
        }
        gp5.b = z5;
        gp5.e = false;
        gp5.g = false;
    }

    public final void d() {
        if (!this.r) {
            ne9 ne9Var = this.n;
            if (ne9Var != null) {
                ValueAnimator valueAnimator = ne9Var.C0;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ne9Var.F0 = 0.0f;
                p8a p8aVar = ne9Var.W;
                if (p8aVar != null) {
                    p8aVar.invalidate();
                }
                ne9Var.invalidate();
            }
            o41.e();
            this.r = true;
            nm.x1(this.c);
            c(false);
            if (this.w) {
                e eVar = this.s;
                if (eVar instanceof yv1) {
                    ((yv1) eVar).ta(true, true);
                }
            }
        }
    }

    public final void e() {
        if (!this.r) {
            o41.e();
            this.r = true;
            p8a p8aVar = this.c;
            nm.x1(p8aVar);
            p8aVar.animate().alpha(0.0f).setDuration(150L).setListener(new a73(this, (byte) 1));
            if (this.w) {
                e eVar = this.s;
                if (eVar instanceof yv1) {
                    ((yv1) eVar).ta(true, true);
                }
            }
        }
    }

    public final void f() {
        if (this.z != 5) {
            ex7.e().k(ex7.m1, 7);
        }
        nm.h3(new w63(this, (byte) 1));
    }

    public final void h(boolean z) {
        int i;
        if (z) {
            i = 2;
        } else {
            i = 0;
        }
        y63 y63Var = this.m;
        y63Var.l0.setLayerType(i, null);
        y63Var.j0.setLayerType(i, null);
        if (this.x) {
            for (int i2 = 0; i2 < Math.min(y63Var.h0.b.getChildCount(), 16); i2++) {
                y63Var.h0.b.getChildAt(i2).setLayerType(i, null);
            }
            return;
        }
        y63Var.i0.setLayerType(i, null);
        y63Var.h0.setLayerType(i, null);
    }

    public final void i() {
        int i = 0;
        while (true) {
            y63 y63Var = this.m;
            oaa oaaVar = y63Var.l0;
            oaa oaaVar2 = y63Var.l0;
            if (i < oaaVar.getChildCount()) {
                if (oaaVar2.getChildAt(i) instanceof aba) {
                    aba abaVar = (aba) oaaVar2.getChildAt(i);
                    if (abaVar.x != null) {
                        abaVar.b = false;
                        abaVar.invalidate();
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
        y63 y63Var = this.m;
        float y = y63Var.getY();
        laa laaVar = y63Var.e0;
        float y2 = laaVar.getY() + y;
        oaa oaaVar = y63Var.l0;
        int y3 = (int) (oaaVar.getY() + y2);
        ArrayList arrayList = null;
        int i = 0;
        boolean z2 = false;
        while (true) {
            int childCount = oaaVar.getChildCount();
            rectF = this.i;
            hashSet = this.E;
            if (i >= childCount) {
                break;
            }
            View childAt = oaaVar.getChildAt(i);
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
        int y4 = (int) (y63Var.h0.getY() + laaVar.getY() + y63Var.getY());
        for (int i2 = 0; i2 < y63Var.h0.b.getChildCount(); i2++) {
            View childAt2 = y63Var.h0.b.getChildAt(i2);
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
            y63Var.o0.invalidate();
        }
        if (arrayList != null) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new rl(this, arrayList, (byte) 11));
            this.F.add(ofFloat);
            ofFloat.addListener(new yx(this, ofFloat, z, (byte) 3));
            if (this.z == 4) {
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(i63.h);
            } else {
                ofFloat.setDuration(350L);
                ofFloat.setInterpolator(new OvershootInterpolator(1.0f));
            }
            ofFloat.start();
        }
    }

    public final void k() {
        if (!this.x) {
            y63 y63Var = this.m;
            y63Var.j0.setAlpha(this.j);
            y63Var.l0.setAlpha(this.j);
            y63Var.m0.setAlpha(this.j);
            y63Var.h0.setAlpha(this.j);
            y63Var.i0.setAlpha(this.j);
        }
    }

    public final void l() {
        float f;
        y63 y63Var = this.m;
        laa laaVar = y63Var.e0;
        laa laaVar2 = y63Var.e0;
        boolean z = this.x;
        b73 b73Var = this.a;
        if (z) {
            f = 0.0f;
        } else {
            f = b73Var.f;
        }
        laaVar.setTranslationX(f);
        laaVar2.setTranslationY(b73Var.h);
        laaVar2.setPivotX(b73Var.r);
        laaVar2.setPivotY(b73Var.s);
        laaVar2.setScaleX(b73Var.n);
        laaVar2.setScaleY(b73Var.n);
    }
}
