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
public final class b73 {
    public in0 A;
    public boolean D;
    public final a73 a;
    public final WindowManager b;
    public final u6a c;
    public final boolean d;
    public float e;
    public float g;
    public float h;
    public float j;
    public boolean k;
    public boolean l;
    public final x63 m;
    public final vc9 n;
    public final ArrayList p;
    public qy8 q;
    public boolean r;
    public final e s;
    public final wie t;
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

    public b73(int i, e eVar, ArrayList arrayList, HashSet hashSet, vc9 vc9Var, wie wieVar, boolean z) {
        Context context;
        boolean z2;
        boolean z3;
        int i2;
        int i3;
        this.z = i;
        this.p = arrayList;
        this.s = eVar;
        this.t = wieVar;
        if (eVar != null) {
            context = eVar.getContext();
        } else {
            context = vc9Var.getContext();
        }
        Context context2 = context;
        u6a u6aVar = new u6a(this, context2);
        this.c = u6aVar;
        u6aVar.setOnClickListener(new o81(this, (byte) 26));
        if (i != 2 && i != 4 && i != 5 && !z) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.d = z2;
        a73 a73Var = new a73(this, context2);
        this.a = a73Var;
        int windowType = vc9Var.getWindowType();
        boolean z4 = z2;
        if (i != 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        x63 x63Var = new x63(this, eVar, context2, windowType, z3, wieVar, vc9Var, eVar);
        this.m = x63Var;
        x63Var.setOutlineProvider(new y63(this));
        x63Var.setClipToOutline(true);
        boolean z5 = vc9Var.k1;
        boolean z6 = vc9Var.l1;
        if (x63Var.P1 != z5) {
            x63Var.P1 = z5;
            x63Var.Q1 = z6;
            t8a t8aVar = x63Var.l0;
            if (t8aVar != null) {
                t8aVar.invalidate();
            }
            j8a j8aVar = x63Var.m0;
            if (j8aVar != null) {
                j8aVar.invalidate();
            }
        }
        x63Var.setOnLongPressedListener(new pp6(vc9Var, (byte) 26));
        x63Var.setOnRecentClearedListener(new Object());
        x63Var.setRecentReactions(arrayList);
        x63Var.setSelectedReactions(hashSet);
        x63Var.setDrawBackground(false);
        x63Var.q(null);
        a73Var.addView(x63Var, nqh.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        if (i == 5) {
            a73Var.setClipChildren(false);
            a73Var.setClipToPadding(false);
            u6aVar.setClipChildren(false);
            u6aVar.setClipToPadding(false);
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
        u6aVar.addView(a73Var, nqh.d(-1, -1.0f, i3, f, f, f, 16.0f));
        u6aVar.setClipChildren(false);
        if (i == 1 || (vc9Var.getDelegate() != null && vc9Var.getDelegate().n0())) {
            x63Var.setBackgroundDelegate(new e92(this, vc9Var, (byte) 15));
        }
        if (z4) {
            ((ViewGroup) vc9Var.getParent()).addView(u6aVar);
        } else {
            WindowManager.LayoutParams b = b(false);
            WindowManager windowManager = nm.X(context2).getWindowManager();
            this.b = windowManager;
            nm.x3(windowManager, u6aVar, b);
            windowManager.addView(u6aVar, b);
        }
        this.n = vc9Var;
        vc9Var.setOnSwitchedToLoopView(new v63(this, (byte) 0));
        vc9Var.g1 = true;
        vc9Var.invalidate();
        nm.i3(new yw2(this, vc9Var, (byte) 22), 50L);
        if (i != 5) {
            yv7.e().k(yv7.l1, 7);
        }
    }

    public static void g(View view, float f) {
        if (view instanceof f9a) {
            ((f9a) view).setAnimatedScale(f);
        } else if (view instanceof n24) {
            view.setScaleX(f);
            view.setScaleY(f);
        }
    }

    public final void a(boolean z) {
        View view;
        if (this.F.isEmpty()) {
            h(false);
            ep5.a();
            this.C.e();
            x63 x63Var = this.m;
            x63Var.setEnterAnimationInProgress(false);
            t8a t8aVar = x63Var.l0;
            if (z) {
                x63Var.h0.m(false);
                t8aVar.invalidate();
                t8aVar.n1();
                x63Var.j0.a();
                x63Var.sendAccessibilityEvent(32);
                vc9 vc9Var = this.n;
                vc9Var.setImportantForAccessibility(4);
                int i = 0;
                while (true) {
                    if (i < t8aVar.getChildCount()) {
                        if (t8aVar.getChildAt(i) instanceof f9a) {
                            view = t8aVar.getChildAt(i);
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
                    x63Var.performAccessibilityAction(64, null);
                }
                if (vc9Var.getPullingLeftProgress() > 0.0f) {
                    vc9Var.S0 = false;
                    ValueAnimator valueAnimator = vc9Var.C0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    vc9Var.F0 = 0.0f;
                    u6a u6aVar = vc9Var.W;
                    if (u6aVar != null) {
                        u6aVar.invalidate();
                    }
                    vc9Var.invalidate();
                } else {
                    vc9Var.S0 = true;
                    ValueAnimator valueAnimator2 = vc9Var.C0;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    vc9Var.F0 = 0.0f;
                    u6a u6aVar2 = vc9Var.W;
                    if (u6aVar2 != null) {
                        u6aVar2.invalidate();
                    }
                    vc9Var.invalidate();
                }
                j8a j8aVar = x63Var.m0;
                for (int i2 = 0; i2 < t8aVar.i3.size(); i2++) {
                    ArrayList arrayList = (ArrayList) t8aVar.i3.valueAt(i2);
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        if (((f9a) arrayList.get(i3)).b) {
                            ((f9a) arrayList.get(i3)).b = false;
                            ((f9a) arrayList.get(i3)).invalidate();
                        }
                    }
                }
                t8aVar.invalidate();
                for (int i4 = 0; i4 < j8aVar.i3.size(); i4++) {
                    ArrayList arrayList2 = (ArrayList) j8aVar.i3.valueAt(i4);
                    for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                        if (((f9a) arrayList2.get(i5)).b) {
                            ((f9a) arrayList2.get(i5)).b = false;
                            ((f9a) arrayList2.get(i5)).invalidate();
                        }
                    }
                }
                j8aVar.invalidate();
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
        x63 x63Var = this.m;
        byte b = this.z;
        u6a u6aVar = this.c;
        int[] iArr = this.B;
        a73 a73Var = this.a;
        RectF rectF = this.f;
        vc9 vc9Var = this.n;
        rectF.set(vc9Var.x);
        this.e = vc9Var.H;
        int[] iArr2 = new int[2];
        if (z) {
            vc9Var.getLocationOnScreen(iArr);
        }
        u6aVar.getLocationOnScreen(iArr2);
        int M = ((iArr[1] - iArr2[1]) - nm.M(44.0f)) - nm.M(52.0f);
        if (x63Var.S0) {
            i = nm.M(26.0f);
        } else {
            i = 0;
        }
        float topOffset = vc9Var.getTopOffset() + (M - i);
        if (vc9Var.J0) {
            topOffset = (iArr[1] - iArr2[1]) - nm.M(12.0f);
        }
        if (a73Var.getMeasuredHeight() + topOffset > u6aVar.getMeasuredHeight() - nm.M(32.0f)) {
            topOffset = (u6aVar.getMeasuredHeight() - nm.M(32.0f)) - a73Var.getMeasuredHeight();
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
            a73Var.setTranslationX(((u6aVar.getMeasuredWidth() - a73Var.getMeasuredWidth()) / 2.0f) - nm.M(16.0f));
        } else {
            boolean z6 = true;
            if (b != 2 && b != 4) {
                a73Var.setTranslationX((iArr[0] - iArr2[0]) - nm.M(2.0f));
                r18 = z6;
            } else {
                a73Var.setTranslationX((iArr[0] - iArr2[0]) - nm.M(18.0f));
                r18 = z6;
            }
        }
        if (!z) {
            this.u = a73Var.getTranslationY();
        } else {
            this.u = topOffset;
            a73Var.setTranslationY(topOffset);
        }
        float x = (iArr[0] - iArr2[0]) - a73Var.getX();
        this.g = x;
        float y = (iArr[r18] - iArr2[r18]) - a73Var.getY();
        this.h = y;
        rectF.offset(x, y);
        vc9Var.setCustomEmojiEnterProgress(this.j);
        if (z) {
            if (fna.o() >= 2 && crh.e(8200)) {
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
        x63Var.setEnterAnimationInProgress(z3);
        q24 q24Var = x63Var.h0;
        if (z && this.x) {
            z4 = true;
        } else {
            z4 = false;
        }
        q24Var.m(z4);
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
            this.y.setInterpolator(h63.h);
        } else {
            boolean z7 = this.x;
            ValueAnimator valueAnimator3 = this.y;
            if (z7) {
                valueAnimator3.setDuration(450L);
                h50.p(0.5f, this.y);
            } else {
                valueAnimator3.setDuration(350L);
                this.y.setInterpolator(h63.f);
            }
        }
        a73Var.invalidate();
        h(true);
        if (!z) {
            vc9Var.S0 = true;
            vc9Var.invalidate();
            this.y.setStartDelay(30L);
            this.y.start();
        } else {
            vc9Var.setCustomEmojiReactionsBackground(false);
            ValueAnimator valueAnimator4 = this.y;
            Objects.requireNonNull(valueAnimator4);
            va2 va2Var = new va2(valueAnimator4, (byte) 26);
            ep5.f = this.x;
            ep5.e = true;
            ep5.g = false;
            if (ep5.d) {
                ep5.d = false;
            }
            ep5.c = va2Var;
        }
        HashSet hashSet = ep5.a;
        ny2 ny2Var = xt5.z().p;
        if (((CountDownLatch) ny2Var.c) == null) {
            z5 = true;
            ny2Var.c = new CountDownLatch(1);
        } else {
            z5 = true;
        }
        ep5.b = z5;
        ep5.e = false;
        ep5.g = false;
    }

    public final void d() {
        if (!this.r) {
            vc9 vc9Var = this.n;
            if (vc9Var != null) {
                ValueAnimator valueAnimator = vc9Var.C0;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                vc9Var.F0 = 0.0f;
                u6a u6aVar = vc9Var.W;
                if (u6aVar != null) {
                    u6aVar.invalidate();
                }
                vc9Var.invalidate();
            }
            n41.e();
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
            n41.e();
            this.r = true;
            u6a u6aVar = this.c;
            nm.x1(u6aVar);
            u6aVar.animate().alpha(0.0f).setDuration(150L).setListener(new z63(this, (byte) 1));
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
            yv7.e().k(yv7.m1, 7);
        }
        nm.h3(new v63(this, (byte) 1));
    }

    public final void h(boolean z) {
        int i;
        if (z) {
            i = 2;
        } else {
            i = 0;
        }
        x63 x63Var = this.m;
        x63Var.l0.setLayerType(i, null);
        x63Var.j0.setLayerType(i, null);
        if (this.x) {
            for (int i2 = 0; i2 < Math.min(x63Var.h0.b.getChildCount(), 16); i2++) {
                x63Var.h0.b.getChildAt(i2).setLayerType(i, null);
            }
            return;
        }
        x63Var.i0.setLayerType(i, null);
        x63Var.h0.setLayerType(i, null);
    }

    public final void i() {
        int i = 0;
        while (true) {
            x63 x63Var = this.m;
            t8a t8aVar = x63Var.l0;
            t8a t8aVar2 = x63Var.l0;
            if (i < t8aVar.getChildCount()) {
                if (t8aVar2.getChildAt(i) instanceof f9a) {
                    f9a f9aVar = (f9a) t8aVar2.getChildAt(i);
                    if (f9aVar.x != null) {
                        f9aVar.b = false;
                        f9aVar.invalidate();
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
        x63 x63Var = this.m;
        float y = x63Var.getY();
        q8a q8aVar = x63Var.e0;
        float y2 = q8aVar.getY() + y;
        t8a t8aVar = x63Var.l0;
        int y3 = (int) (t8aVar.getY() + y2);
        ArrayList arrayList = null;
        int i = 0;
        boolean z2 = false;
        while (true) {
            int childCount = t8aVar.getChildCount();
            rectF = this.i;
            hashSet = this.E;
            if (i >= childCount) {
                break;
            }
            View childAt = t8aVar.getChildAt(i);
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
        int y4 = (int) (x63Var.h0.getY() + q8aVar.getY() + x63Var.getY());
        for (int i2 = 0; i2 < x63Var.h0.b.getChildCount(); i2++) {
            View childAt2 = x63Var.h0.b.getChildAt(i2);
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
            x63Var.o0.invalidate();
        }
        if (arrayList != null) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new rl(this, arrayList, (byte) 11));
            this.F.add(ofFloat);
            ofFloat.addListener(new yx(this, ofFloat, z, (byte) 3));
            if (this.z == 4) {
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(h63.h);
            } else {
                ofFloat.setDuration(350L);
                ofFloat.setInterpolator(new OvershootInterpolator(1.0f));
            }
            ofFloat.start();
        }
    }

    public final void k() {
        if (!this.x) {
            x63 x63Var = this.m;
            x63Var.j0.setAlpha(this.j);
            x63Var.l0.setAlpha(this.j);
            x63Var.m0.setAlpha(this.j);
            x63Var.h0.setAlpha(this.j);
            x63Var.i0.setAlpha(this.j);
        }
    }

    public final void l() {
        float f;
        x63 x63Var = this.m;
        q8a q8aVar = x63Var.e0;
        q8a q8aVar2 = x63Var.e0;
        boolean z = this.x;
        a73 a73Var = this.a;
        if (z) {
            f = 0.0f;
        } else {
            f = a73Var.f;
        }
        q8aVar.setTranslationX(f);
        q8aVar2.setTranslationY(a73Var.h);
        q8aVar2.setPivotX(a73Var.r);
        q8aVar2.setPivotY(a73Var.s);
        q8aVar2.setScaleX(a73Var.n);
        q8aVar2.setScaleY(a73Var.n);
    }
}
