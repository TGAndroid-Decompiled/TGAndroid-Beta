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
public final class n73 {
    public qm0 A;
    public boolean D;
    public final m73 a;
    public final WindowManager b;
    public final pu c;
    public final boolean d;
    public float e;
    public float g;
    public float h;
    public float j;
    public boolean k;
    public boolean l;
    public final j73 m;
    public final nc9 n;
    public final ArrayList p;
    public o39 q;
    public boolean r;
    public final e s;
    public final iwb t;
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
    public final po C = new po((int[]) null);
    public final HashSet E = new HashSet();
    public final ArrayList F = new ArrayList();
    public int G = 0;

    public n73(int i, e eVar, ArrayList arrayList, HashSet hashSet, nc9 nc9Var, iwb iwbVar, boolean z) {
        Context context;
        boolean z2;
        boolean z3;
        int i2;
        this.z = i;
        this.p = arrayList;
        this.s = eVar;
        this.t = iwbVar;
        if (eVar != null) {
            context = eVar.getContext();
        } else {
            context = nc9Var.getContext();
        }
        Context context2 = context;
        pu puVar = new pu(this, context2);
        this.c = puVar;
        puVar.setOnClickListener(new u81(this, (byte) 25));
        if (i != 2 && i != 4 && i != 5 && !z) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.d = z2;
        m73 m73Var = new m73(this, context2);
        this.a = m73Var;
        int windowType = nc9Var.getWindowType();
        boolean z4 = z2;
        if (i != 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        j73 j73Var = new j73(this, eVar, context2, windowType, z3, iwbVar, nc9Var, eVar);
        this.m = j73Var;
        j73Var.setOutlineProvider(new k73(this));
        j73Var.setClipToOutline(true);
        boolean z5 = nc9Var.h1;
        boolean z6 = nc9Var.i1;
        if (j73Var.M1 != z5) {
            j73Var.M1 = z5;
            j73Var.N1 = z6;
            i8a i8aVar = j73Var.i0;
            if (i8aVar != null) {
                i8aVar.invalidate();
            }
            y7a y7aVar = j73Var.j0;
            if (y7aVar != null) {
                y7aVar.invalidate();
            }
        }
        j73Var.setOnLongPressedListener(new fid(nc9Var, (byte) 25));
        int i3 = 16;
        j73Var.setOnRecentClearedListener(new kjf((byte) 16));
        j73Var.setRecentReactions(arrayList);
        j73Var.setSelectedReactions(hashSet);
        j73Var.setDrawBackground(false);
        j73Var.r(null);
        m73Var.addView(j73Var, k1f.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        if (i == 5) {
            m73Var.setClipChildren(false);
            m73Var.setClipToPadding(false);
            puVar.setClipChildren(false);
            puVar.setClipToPadding(false);
            i3 = 2;
        }
        if (i == 5) {
            i2 = 85;
        } else {
            i2 = 48;
        }
        float f = i3;
        puVar.addView(m73Var, k1f.d(-1, -1.0f, i2, f, f, f, 16.0f));
        puVar.setClipChildren(false);
        if (i == 1 || (nc9Var.getDelegate() != null && nc9Var.getDelegate().t())) {
            j73Var.setBackgroundDelegate(new n92(this, nc9Var, (byte) 15));
        }
        if (z4) {
            ((ViewGroup) nc9Var.getParent()).addView(puVar);
        } else {
            WindowManager.LayoutParams b = b(false);
            WindowManager windowManager = bm.X(context2).getWindowManager();
            this.b = windowManager;
            bm.v3(windowManager, puVar, b);
            windowManager.addView(puVar, b);
        }
        this.n = nc9Var;
        nc9Var.setOnSwitchedToLoopView(new h73(this, (byte) 0));
        nc9Var.d1 = true;
        nc9Var.invalidate();
        bm.g3(new ix2(this, nc9Var, (byte) 22), 50L);
        if (i != 5) {
            dv7.e().k(dv7.l1, 7);
        }
    }

    public static void g(View view, float f) {
        if (view instanceof u8a) {
            ((u8a) view).setAnimatedScale(f);
        } else if (view instanceof h14) {
            view.setScaleX(f);
            view.setScaleY(f);
        }
    }

    public final void a(boolean z) {
        View view;
        if (this.F.isEmpty()) {
            h(false);
            eo5.a();
            this.C.e();
            j73 j73Var = this.m;
            j73Var.setEnterAnimationInProgress(false);
            i8a i8aVar = j73Var.i0;
            if (z) {
                j73Var.e0.m(false);
                i8aVar.invalidate();
                i8aVar.m1();
                j73Var.g0.a();
                j73Var.sendAccessibilityEvent(32);
                nc9 nc9Var = this.n;
                nc9Var.setImportantForAccessibility(4);
                int i = 0;
                while (true) {
                    if (i < i8aVar.getChildCount()) {
                        if (i8aVar.getChildAt(i) instanceof u8a) {
                            view = i8aVar.getChildAt(i);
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
                    j73Var.performAccessibilityAction(64, null);
                }
                if (nc9Var.getPullingLeftProgress() > 0.0f) {
                    nc9Var.P0 = false;
                    ValueAnimator valueAnimator = nc9Var.z0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    nc9Var.C0 = 0.0f;
                    pu puVar = nc9Var.T;
                    if (puVar != null) {
                        puVar.invalidate();
                    }
                    nc9Var.invalidate();
                } else {
                    nc9Var.P0 = true;
                    ValueAnimator valueAnimator2 = nc9Var.z0;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    nc9Var.C0 = 0.0f;
                    pu puVar2 = nc9Var.T;
                    if (puVar2 != null) {
                        puVar2.invalidate();
                    }
                    nc9Var.invalidate();
                }
                y7a y7aVar = j73Var.j0;
                for (int i2 = 0; i2 < i8aVar.j3.size(); i2++) {
                    m8a m8aVar = (m8a) i8aVar.j3.get(i2);
                    for (int i3 = 0; i3 < m8aVar.P.size(); i3++) {
                        if (((u8a) m8aVar.P.get(i3)).b) {
                            ((u8a) m8aVar.P.get(i3)).b = false;
                            ((u8a) m8aVar.P.get(i3)).invalidate();
                            m8aVar.k();
                        }
                    }
                }
                i8aVar.invalidate();
                for (int i4 = 0; i4 < y7aVar.j3.size(); i4++) {
                    m8a m8aVar2 = (m8a) y7aVar.j3.get(i4);
                    for (int i5 = 0; i5 < m8aVar2.P.size(); i5++) {
                        if (((u8a) m8aVar2.P.get(i5)).b) {
                            ((u8a) m8aVar2.P.get(i5)).b = false;
                            ((u8a) m8aVar2.P.get(i5)).invalidate();
                            m8aVar2.k();
                        }
                    }
                }
                y7aVar.invalidate();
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
        j73 j73Var = this.m;
        byte b = this.z;
        pu puVar = this.c;
        int[] iArr = this.B;
        m73 m73Var = this.a;
        RectF rectF = this.f;
        nc9 nc9Var = this.n;
        rectF.set(nc9Var.x);
        this.e = nc9Var.E;
        int[] iArr2 = new int[2];
        if (z) {
            nc9Var.getLocationOnScreen(iArr);
        }
        puVar.getLocationOnScreen(iArr2);
        int M = ((iArr[1] - iArr2[1]) - bm.M(44.0f)) - bm.M(52.0f);
        if (j73Var.P0) {
            i = bm.M(26.0f);
        } else {
            i = 0;
        }
        float topOffset = nc9Var.getTopOffset() + (M - i);
        if (nc9Var.G0) {
            topOffset = (iArr[1] - iArr2[1]) - bm.M(12.0f);
        }
        if (m73Var.getMeasuredHeight() + topOffset > puVar.getMeasuredHeight() - bm.M(32.0f)) {
            topOffset = (puVar.getMeasuredHeight() - bm.M(32.0f)) - m73Var.getMeasuredHeight();
        }
        if (topOffset < bm.M(16.0f)) {
            topOffset = bm.M(16.0f);
        }
        float f = 0.0f;
        if (b == 5) {
            topOffset = Math.min(topOffset, 0.0f);
        }
        if (b == 1) {
            r18 = 1;
            m73Var.setTranslationX(((puVar.getMeasuredWidth() - m73Var.getMeasuredWidth()) / 2.0f) - bm.M(16.0f));
        } else {
            boolean z6 = true;
            if (b != 2 && b != 4) {
                m73Var.setTranslationX((iArr[0] - iArr2[0]) - bm.M(2.0f));
                r18 = z6;
            } else {
                m73Var.setTranslationX((iArr[0] - iArr2[0]) - bm.M(18.0f));
                r18 = z6;
            }
        }
        if (!z) {
            this.u = m73Var.getTranslationY();
        } else {
            this.u = topOffset;
            m73Var.setTranslationY(topOffset);
        }
        float x = (iArr[0] - iArr2[0]) - m73Var.getX();
        this.g = x;
        float y = (iArr[r18] - iArr2[r18]) - m73Var.getY();
        this.h = y;
        rectF.offset(x, y);
        nc9Var.setCustomEmojiEnterProgress(this.j);
        if (z) {
            if (bna.o() >= 2 && be6.e(8200)) {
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
        j73Var.setEnterAnimationInProgress(z3);
        k14 k14Var = j73Var.e0;
        if (z && this.x) {
            z4 = true;
        } else {
            z4 = false;
        }
        k14Var.m(z4);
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
        valueAnimator.addUpdateListener(new l30((byte) 3, this, z));
        if (!z) {
            i();
        }
        this.y.addListener(new a8((byte) 27, this, z));
        if (b == 4) {
            this.y.setDuration(420L);
            this.y.setInterpolator(t63.h);
        } else {
            boolean z7 = this.x;
            ValueAnimator valueAnimator3 = this.y;
            if (z7) {
                valueAnimator3.setDuration(450L);
                k10.o(0.5f, this.y);
            } else {
                valueAnimator3.setDuration(350L);
                this.y.setInterpolator(t63.f);
            }
        }
        m73Var.invalidate();
        h(true);
        if (!z) {
            nc9Var.P0 = true;
            nc9Var.invalidate();
            this.y.setStartDelay(30L);
            this.y.start();
        } else {
            nc9Var.setCustomEmojiReactionsBackground(false);
            ValueAnimator valueAnimator4 = this.y;
            Objects.requireNonNull(valueAnimator4);
            ab2 ab2Var = new ab2(valueAnimator4, (byte) 26);
            eo5.f = this.x;
            eo5.e = true;
            eo5.g = false;
            if (eo5.d) {
                eo5.d = false;
            }
            eo5.c = ab2Var;
        }
        HashSet hashSet = eo5.a;
        zy2 zy2Var = vs5.z().p;
        if (((CountDownLatch) zy2Var.c) == null) {
            z5 = true;
            zy2Var.c = new CountDownLatch(1);
        } else {
            z5 = true;
        }
        eo5.b = z5;
        eo5.e = false;
        eo5.g = false;
    }

    public final void d() {
        if (!this.r) {
            nc9 nc9Var = this.n;
            if (nc9Var != null) {
                ValueAnimator valueAnimator = nc9Var.z0;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                nc9Var.C0 = 0.0f;
                pu puVar = nc9Var.T;
                if (puVar != null) {
                    puVar.invalidate();
                }
                nc9Var.invalidate();
            }
            e41.e();
            this.r = true;
            bm.w1(this.c);
            c(false);
            if (this.w) {
                e eVar = this.s;
                if (eVar instanceof kw1) {
                    ((kw1) eVar).ia(true, true);
                }
            }
        }
    }

    public final void e() {
        if (!this.r) {
            e41.e();
            this.r = true;
            pu puVar = this.c;
            bm.w1(puVar);
            puVar.animate().alpha(0.0f).setDuration(150L).setListener(new l73(this, (byte) 1));
            if (this.w) {
                e eVar = this.s;
                if (eVar instanceof kw1) {
                    ((kw1) eVar).ia(true, true);
                }
            }
        }
    }

    public final void f() {
        if (this.z != 5) {
            dv7.e().k(dv7.m1, 7);
        }
        bm.f3(new h73(this, (byte) 1));
    }

    public final void h(boolean z) {
        int i;
        if (z) {
            i = 2;
        } else {
            i = 0;
        }
        j73 j73Var = this.m;
        j73Var.i0.setLayerType(i, null);
        j73Var.g0.setLayerType(i, null);
        if (this.x) {
            for (int i2 = 0; i2 < Math.min(j73Var.e0.b.getChildCount(), 16); i2++) {
                j73Var.e0.b.getChildAt(i2).setLayerType(i, null);
            }
            return;
        }
        j73Var.f0.setLayerType(i, null);
        j73Var.e0.setLayerType(i, null);
    }

    public final void i() {
        int i = 0;
        while (true) {
            j73 j73Var = this.m;
            i8a i8aVar = j73Var.i0;
            i8a i8aVar2 = j73Var.i0;
            if (i < i8aVar.getChildCount()) {
                if (i8aVar2.getChildAt(i) instanceof u8a) {
                    u8a u8aVar = (u8a) i8aVar2.getChildAt(i);
                    if (u8aVar.y != null) {
                        u8aVar.b = false;
                        u8aVar.invalidate();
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
        j73 j73Var = this.m;
        float y = j73Var.getY();
        f8a f8aVar = j73Var.b0;
        float y2 = f8aVar.getY() + y;
        i8a i8aVar = j73Var.i0;
        int y3 = (int) (i8aVar.getY() + y2);
        ArrayList arrayList = null;
        int i = 0;
        boolean z2 = false;
        while (true) {
            int childCount = i8aVar.getChildCount();
            rectF = this.i;
            hashSet = this.E;
            if (i >= childCount) {
                break;
            }
            View childAt = i8aVar.getChildAt(i);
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
        int y4 = (int) (j73Var.e0.getY() + f8aVar.getY() + j73Var.getY());
        for (int i2 = 0; i2 < j73Var.e0.b.getChildCount(); i2++) {
            View childAt2 = j73Var.e0.b.getChildAt(i2);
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
            j73Var.l0.invalidate();
        }
        if (arrayList != null) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new fl(this, arrayList, (byte) 11));
            this.F.add(ofFloat);
            ofFloat.addListener(new nx(this, ofFloat, z, (byte) 3));
            if (this.z == 4) {
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(t63.h);
            } else {
                ofFloat.setDuration(350L);
                ofFloat.setInterpolator(new OvershootInterpolator(1.0f));
            }
            ofFloat.start();
        }
    }

    public final void k() {
        if (!this.x) {
            j73 j73Var = this.m;
            j73Var.g0.setAlpha(this.j);
            j73Var.i0.setAlpha(this.j);
            j73Var.j0.setAlpha(this.j);
            j73Var.e0.setAlpha(this.j);
            j73Var.f0.setAlpha(this.j);
        }
    }

    public final void l() {
        float f;
        j73 j73Var = this.m;
        f8a f8aVar = j73Var.b0;
        f8a f8aVar2 = j73Var.b0;
        boolean z = this.x;
        m73 m73Var = this.a;
        if (z) {
            f = 0.0f;
        } else {
            f = m73Var.f;
        }
        f8aVar.setTranslationX(f);
        f8aVar2.setTranslationY(m73Var.h);
        f8aVar2.setPivotX(m73Var.r);
        f8aVar2.setPivotY(m73Var.s);
        f8aVar2.setScaleX(m73Var.n);
        f8aVar2.setScaleY(m73Var.n);
    }
}
