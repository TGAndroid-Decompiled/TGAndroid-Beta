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
public final class n53 {
    public cn0 A;
    public boolean D;
    public final m53 a;
    public final WindowManager b;
    public final o2a c;
    public final boolean d;
    public float e;
    public float g;
    public float h;
    public float j;
    public boolean k;
    public boolean l;
    public final j53 m;
    public final c99 n;
    public final ArrayList p;
    public nv8 q;
    public boolean r;
    public final e s;
    public final wue t;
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
    public final ep C = new ep((int[]) null);
    public final HashSet E = new HashSet();
    public final ArrayList F = new ArrayList();
    public int G = 0;

    public n53(int i, e eVar, ArrayList arrayList, HashSet hashSet, c99 c99Var, wue wueVar, boolean z) {
        Context context;
        boolean z2;
        boolean z3;
        int i2;
        int i3;
        this.z = i;
        this.p = arrayList;
        this.s = eVar;
        this.t = wueVar;
        if (eVar != null) {
            context = eVar.getContext();
        } else {
            context = c99Var.getContext();
        }
        Context context2 = context;
        o2a o2aVar = new o2a(this, context2);
        this.c = o2aVar;
        o2aVar.setOnClickListener(new d81(this, (byte) 26));
        if (i != 2 && i != 4 && i != 5 && !z) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.d = z2;
        m53 m53Var = new m53(this, context2);
        this.a = m53Var;
        boolean z4 = z2;
        int windowType = c99Var.getWindowType();
        if (i != 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        j53 j53Var = new j53(this, eVar, context2, windowType, z3, wueVar, c99Var, eVar);
        this.m = j53Var;
        j53Var.setOutlineProvider(new k53(this));
        j53Var.setClipToOutline(true);
        boolean z5 = c99Var.k1;
        boolean z6 = c99Var.l1;
        if (j53Var.P1 != z5) {
            j53Var.P1 = z5;
            j53Var.Q1 = z6;
            n4a n4aVar = j53Var.l0;
            if (n4aVar != null) {
                n4aVar.invalidate();
            }
            d4a d4aVar = j53Var.m0;
            if (d4aVar != null) {
                d4aVar.invalidate();
            }
        }
        j53Var.setOnLongPressedListener(new jt2(c99Var, (byte) 28));
        j53Var.setOnRecentClearedListener(new ojh((byte) 17));
        j53Var.setRecentReactions(arrayList);
        j53Var.setSelectedReactions(hashSet);
        j53Var.setDrawBackground(false);
        j53Var.q(null);
        m53Var.addView(j53Var, g2i.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        if (i == 5) {
            m53Var.setClipChildren(false);
            m53Var.setClipToPadding(false);
            o2aVar.setClipChildren(false);
            o2aVar.setClipToPadding(false);
            i2 = 2;
        } else {
            i2 = 16;
        }
        if (i == 5) {
            i3 = 85;
        } else {
            i3 = 48;
        }
        int i4 = i3;
        float f = i2;
        o2aVar.addView(m53Var, g2i.d(-1, -1.0f, i4, f, f, f, 16.0f));
        o2aVar.setClipChildren(false);
        if (i == 1 || (c99Var.getDelegate() != null && c99Var.getDelegate().O1())) {
            j53Var.setBackgroundDelegate(new y72(this, c99Var, (byte) 15));
        }
        if (z4) {
            ((ViewGroup) c99Var.getParent()).addView(o2aVar);
        } else {
            WindowManager.LayoutParams b = b(false);
            WindowManager windowManager = pm.X(context2).getWindowManager();
            this.b = windowManager;
            pm.x3(windowManager, o2aVar, b);
            windowManager.addView(o2aVar, b);
        }
        this.n = c99Var;
        c99Var.setOnSwitchedToLoopView(new h53(this, (byte) 0));
        c99Var.g1 = true;
        c99Var.invalidate();
        pm.i3(new kv2(this, c99Var, (byte) 22), 50L);
        if (i != 5) {
            ws7.e().k(ws7.l1, 7);
        }
    }

    public static void g(View view, float f) {
        if (view instanceof z4a) {
            ((z4a) view).setAnimatedScale(f);
        } else if (view instanceof u04) {
            view.setScaleX(f);
            view.setScaleY(f);
        }
    }

    public final void a(boolean z) {
        View view;
        if (this.F.isEmpty()) {
            h(false);
            cm5.a();
            this.C.e();
            j53 j53Var = this.m;
            j53Var.setEnterAnimationInProgress(false);
            n4a n4aVar = j53Var.l0;
            if (z) {
                j53Var.h0.m(false);
                n4aVar.invalidate();
                n4aVar.n1();
                j53Var.j0.a();
                j53Var.sendAccessibilityEvent(32);
                c99 c99Var = this.n;
                c99Var.setImportantForAccessibility(4);
                int i = 0;
                while (true) {
                    if (i < n4aVar.getChildCount()) {
                        if (n4aVar.getChildAt(i) instanceof z4a) {
                            view = n4aVar.getChildAt(i);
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
                    j53Var.performAccessibilityAction(64, null);
                }
                if (c99Var.getPullingLeftProgress() > 0.0f) {
                    c99Var.S0 = false;
                    ValueAnimator valueAnimator = c99Var.C0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    c99Var.F0 = 0.0f;
                    o2a o2aVar = c99Var.W;
                    if (o2aVar != null) {
                        o2aVar.invalidate();
                    }
                    c99Var.invalidate();
                } else {
                    c99Var.S0 = true;
                    ValueAnimator valueAnimator2 = c99Var.C0;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    c99Var.F0 = 0.0f;
                    o2a o2aVar2 = c99Var.W;
                    if (o2aVar2 != null) {
                        o2aVar2.invalidate();
                    }
                    c99Var.invalidate();
                }
                d4a d4aVar = j53Var.m0;
                for (int i2 = 0; i2 < n4aVar.i3.size(); i2++) {
                    ArrayList arrayList = (ArrayList) n4aVar.i3.valueAt(i2);
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        if (((z4a) arrayList.get(i3)).b) {
                            ((z4a) arrayList.get(i3)).b = false;
                            ((z4a) arrayList.get(i3)).invalidate();
                        }
                    }
                }
                n4aVar.invalidate();
                for (int i4 = 0; i4 < d4aVar.i3.size(); i4++) {
                    ArrayList arrayList2 = (ArrayList) d4aVar.i3.valueAt(i4);
                    for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                        if (((z4a) arrayList2.get(i5)).b) {
                            ((z4a) arrayList2.get(i5)).b = false;
                            ((z4a) arrayList2.get(i5)).invalidate();
                        }
                    }
                }
                d4aVar.invalidate();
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
        j53 j53Var = this.m;
        byte b = this.z;
        o2a o2aVar = this.c;
        int[] iArr = this.B;
        m53 m53Var = this.a;
        RectF rectF = this.f;
        c99 c99Var = this.n;
        rectF.set(c99Var.x);
        this.e = c99Var.H;
        int[] iArr2 = new int[2];
        if (z) {
            c99Var.getLocationOnScreen(iArr);
        }
        o2aVar.getLocationOnScreen(iArr2);
        int M = ((iArr[1] - iArr2[1]) - pm.M(44.0f)) - pm.M(52.0f);
        if (j53Var.S0) {
            i = pm.M(26.0f);
        } else {
            i = 0;
        }
        float topOffset = c99Var.getTopOffset() + (M - i);
        if (c99Var.J0) {
            topOffset = (iArr[1] - iArr2[1]) - pm.M(12.0f);
        }
        if (m53Var.getMeasuredHeight() + topOffset > o2aVar.getMeasuredHeight() - pm.M(32.0f)) {
            topOffset = (o2aVar.getMeasuredHeight() - pm.M(32.0f)) - m53Var.getMeasuredHeight();
        }
        if (topOffset < pm.M(16.0f)) {
            topOffset = pm.M(16.0f);
        }
        float f = 0.0f;
        if (b == 5) {
            topOffset = Math.min(topOffset, 0.0f);
        }
        if (b == 1) {
            r18 = 1;
            m53Var.setTranslationX(((o2aVar.getMeasuredWidth() - m53Var.getMeasuredWidth()) / 2.0f) - pm.M(16.0f));
        } else {
            boolean z6 = true;
            if (b != 2 && b != 4) {
                m53Var.setTranslationX((iArr[0] - iArr2[0]) - pm.M(2.0f));
                r18 = z6;
            } else {
                m53Var.setTranslationX((iArr[0] - iArr2[0]) - pm.M(18.0f));
                r18 = z6;
            }
        }
        if (!z) {
            this.u = m53Var.getTranslationY();
        } else {
            this.u = topOffset;
            m53Var.setTranslationY(topOffset);
        }
        float x = (iArr[0] - iArr2[0]) - m53Var.getX();
        this.g = x;
        float y = (iArr[r18] - iArr2[r18]) - m53Var.getY();
        this.h = y;
        rectF.offset(x, y);
        c99Var.setCustomEmojiEnterProgress(this.j);
        if (z) {
            if (oia.o() >= 2 && a3i.e(8200)) {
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
        j53Var.setEnterAnimationInProgress(z3);
        x04 x04Var = j53Var.h0;
        if (z && this.x) {
            z4 = true;
        } else {
            z4 = false;
        }
        x04Var.m(z4);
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
        valueAnimator.addUpdateListener(new z30(this, z, (byte) 3));
        if (!z) {
            i();
        }
        this.y.addListener(new a8(this, z, (byte) 26));
        if (b == 4) {
            this.y.setDuration(420L);
            this.y.setInterpolator(t43.h);
        } else {
            boolean z7 = this.x;
            ValueAnimator valueAnimator3 = this.y;
            if (z7) {
                valueAnimator3.setDuration(450L);
                c50.p(0.5f, this.y);
            } else {
                valueAnimator3.setDuration(350L);
                this.y.setInterpolator(t43.f);
            }
        }
        m53Var.invalidate();
        h(true);
        if (!z) {
            c99Var.S0 = true;
            c99Var.invalidate();
            this.y.setStartDelay(30L);
            this.y.start();
        } else {
            c99Var.setCustomEmojiReactionsBackground(false);
            ValueAnimator valueAnimator4 = this.y;
            Objects.requireNonNull(valueAnimator4);
            p92 p92Var = new p92(valueAnimator4, (byte) 26);
            cm5.f = this.x;
            cm5.e = true;
            cm5.g = false;
            if (cm5.d) {
                cm5.d = false;
            }
            cm5.c = p92Var;
        }
        HashSet hashSet = cm5.a;
        ax2 ax2Var = sq5.z().p;
        if (((CountDownLatch) ax2Var.c) == null) {
            z5 = true;
            ax2Var.c = new CountDownLatch(1);
        } else {
            z5 = true;
        }
        cm5.b = z5;
        cm5.e = false;
        cm5.g = false;
    }

    public final void d() {
        if (!this.r) {
            c99 c99Var = this.n;
            if (c99Var != null) {
                ValueAnimator valueAnimator = c99Var.C0;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                c99Var.F0 = 0.0f;
                o2a o2aVar = c99Var.W;
                if (o2aVar != null) {
                    o2aVar.invalidate();
                }
                c99Var.invalidate();
            }
            c41.e();
            this.r = true;
            pm.x1(this.c);
            c(false);
            if (this.w) {
                e eVar = this.s;
                if (eVar instanceof wu1) {
                    ((wu1) eVar).ta(true, true);
                }
            }
        }
    }

    public final void e() {
        if (!this.r) {
            c41.e();
            this.r = true;
            o2a o2aVar = this.c;
            pm.x1(o2aVar);
            o2aVar.animate().alpha(0.0f).setDuration(150L).setListener(new l53(this, (byte) 1));
            if (this.w) {
                e eVar = this.s;
                if (eVar instanceof wu1) {
                    ((wu1) eVar).ta(true, true);
                }
            }
        }
    }

    public final void f() {
        if (this.z != 5) {
            ws7.e().k(ws7.m1, 7);
        }
        pm.h3(new h53(this, (byte) 1));
    }

    public final void h(boolean z) {
        int i;
        if (z) {
            i = 2;
        } else {
            i = 0;
        }
        j53 j53Var = this.m;
        j53Var.l0.setLayerType(i, null);
        j53Var.j0.setLayerType(i, null);
        if (this.x) {
            for (int i2 = 0; i2 < Math.min(j53Var.h0.b.getChildCount(), 16); i2++) {
                j53Var.h0.b.getChildAt(i2).setLayerType(i, null);
            }
            return;
        }
        j53Var.i0.setLayerType(i, null);
        j53Var.h0.setLayerType(i, null);
    }

    public final void i() {
        int i = 0;
        while (true) {
            j53 j53Var = this.m;
            n4a n4aVar = j53Var.l0;
            n4a n4aVar2 = j53Var.l0;
            if (i < n4aVar.getChildCount()) {
                if (n4aVar2.getChildAt(i) instanceof z4a) {
                    z4a z4aVar = (z4a) n4aVar2.getChildAt(i);
                    if (z4aVar.x != null) {
                        z4aVar.b = false;
                        z4aVar.invalidate();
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
        j53 j53Var = this.m;
        float y = j53Var.getY();
        k4a k4aVar = j53Var.e0;
        float y2 = k4aVar.getY() + y;
        n4a n4aVar = j53Var.l0;
        int y3 = (int) (n4aVar.getY() + y2);
        ArrayList arrayList = null;
        int i = 0;
        boolean z2 = false;
        while (true) {
            int childCount = n4aVar.getChildCount();
            rectF = this.i;
            hashSet = this.E;
            if (i >= childCount) {
                break;
            }
            View childAt = n4aVar.getChildAt(i);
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
        int y4 = (int) (j53Var.h0.getY() + k4aVar.getY() + j53Var.getY());
        for (int i2 = 0; i2 < j53Var.h0.b.getChildCount(); i2++) {
            View childAt2 = j53Var.h0.b.getChildAt(i2);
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
            j53Var.o0.invalidate();
        }
        if (arrayList != null) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new tl(this, arrayList, (byte) 11));
            this.F.add(ofFloat);
            ofFloat.addListener(new ux(this, ofFloat, z, (byte) 3));
            if (this.z == 4) {
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(t43.h);
            } else {
                ofFloat.setDuration(350L);
                ofFloat.setInterpolator(new OvershootInterpolator(1.0f));
            }
            ofFloat.start();
        }
    }

    public final void k() {
        if (!this.x) {
            j53 j53Var = this.m;
            j53Var.j0.setAlpha(this.j);
            j53Var.l0.setAlpha(this.j);
            j53Var.m0.setAlpha(this.j);
            j53Var.h0.setAlpha(this.j);
            j53Var.i0.setAlpha(this.j);
        }
    }

    public final void l() {
        float f;
        j53 j53Var = this.m;
        k4a k4aVar = j53Var.e0;
        k4a k4aVar2 = j53Var.e0;
        boolean z = this.x;
        m53 m53Var = this.a;
        if (z) {
            f = 0.0f;
        } else {
            f = m53Var.f;
        }
        k4aVar.setTranslationX(f);
        k4aVar2.setTranslationY(m53Var.h);
        k4aVar2.setPivotX(m53Var.r);
        k4aVar2.setPivotY(m53Var.s);
        k4aVar2.setScaleX(m53Var.n);
        k4aVar2.setScaleY(m53Var.n);
    }
}
