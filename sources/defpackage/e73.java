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
public final class e73 {
    public hm0 A;
    public boolean D;
    public final d73 a;
    public final WindowManager b;
    public final fu c;
    public final boolean d;
    public float e;
    public float g;
    public float h;
    public float j;
    public boolean k;
    public boolean l;
    public final a73 m;
    public final s99 n;
    public final ArrayList p;
    public rj8 q;
    public boolean r;
    public final e s;
    public final stb t;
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

    public e73(int i, e eVar, ArrayList arrayList, HashSet hashSet, s99 s99Var, stb stbVar, boolean z) {
        Context context;
        boolean z2;
        boolean z3;
        int i2;
        this.z = i;
        this.p = arrayList;
        this.s = eVar;
        this.t = stbVar;
        if (eVar != null) {
            context = eVar.getContext();
        } else {
            context = s99Var.getContext();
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
        d73 d73Var = new d73(this, context2);
        this.a = d73Var;
        int windowType = s99Var.getWindowType();
        boolean z4 = z2;
        if (i != 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        a73 a73Var = new a73(this, eVar, context2, windowType, z3, stbVar, s99Var, eVar);
        this.m = a73Var;
        a73Var.setOutlineProvider(new b73(this));
        a73Var.setClipToOutline(true);
        boolean z5 = s99Var.h1;
        boolean z6 = s99Var.i1;
        if (a73Var.M1 != z5) {
            a73Var.M1 = z5;
            a73Var.N1 = z6;
            v5a v5aVar = a73Var.i0;
            if (v5aVar != null) {
                v5aVar.invalidate();
            }
            l5a l5aVar = a73Var.j0;
            if (l5aVar != null) {
                l5aVar.invalidate();
            }
        }
        a73Var.setOnLongPressedListener(new ls9(s99Var, (byte) 24));
        int i3 = 16;
        a73Var.setOnRecentClearedListener(new wgf((byte) 16));
        a73Var.setRecentReactions(arrayList);
        a73Var.setSelectedReactions(hashSet);
        a73Var.setDrawBackground(false);
        a73Var.r(null);
        d73Var.addView(a73Var, sye.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        if (i == 5) {
            d73Var.setClipChildren(false);
            d73Var.setClipToPadding(false);
            fuVar.setClipChildren(false);
            fuVar.setClipToPadding(false);
            i3 = 2;
        }
        if (i == 5) {
            i2 = 85;
        } else {
            i2 = 48;
        }
        float f = i3;
        fuVar.addView(d73Var, sye.d(-1, -1.0f, i2, f, f, f, 16.0f));
        fuVar.setClipChildren(false);
        if (i == 1 || (s99Var.getDelegate() != null && s99Var.getDelegate().u())) {
            a73Var.setBackgroundDelegate(new f92(this, s99Var, (byte) 15));
        }
        if (z4) {
            ((ViewGroup) s99Var.getParent()).addView(fuVar);
        } else {
            WindowManager.LayoutParams b = b(false);
            WindowManager windowManager = pl.X(context2).getWindowManager();
            this.b = windowManager;
            pl.u3(windowManager, fuVar, b);
            windowManager.addView(fuVar, b);
        }
        this.n = s99Var;
        s99Var.setOnSwitchedToLoopView(new y63(this, (byte) 0));
        s99Var.d1 = true;
        s99Var.invalidate();
        pl.f3(new zw2(this, s99Var, (byte) 21), 50L);
        if (i != 5) {
            es7.e().k(es7.j1, 7);
        }
    }

    public static void g(View view, float f) {
        if (view instanceof h6a) {
            ((h6a) view).setAnimatedScale(f);
        } else if (view instanceof y04) {
            view.setScaleX(f);
            view.setScaleY(f);
        }
    }

    public final void a(boolean z) {
        View view;
        if (this.F.isEmpty()) {
            h(false);
            nm5.a();
            this.C.e();
            a73 a73Var = this.m;
            a73Var.setEnterAnimationInProgress(false);
            v5a v5aVar = a73Var.i0;
            if (z) {
                a73Var.e0.m(false);
                v5aVar.invalidate();
                v5aVar.m1();
                a73Var.g0.a();
                a73Var.sendAccessibilityEvent(32);
                s99 s99Var = this.n;
                s99Var.setImportantForAccessibility(4);
                int i = 0;
                while (true) {
                    if (i < v5aVar.getChildCount()) {
                        if (v5aVar.getChildAt(i) instanceof h6a) {
                            view = v5aVar.getChildAt(i);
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
                    a73Var.performAccessibilityAction(64, null);
                }
                if (s99Var.getPullingLeftProgress() > 0.0f) {
                    s99Var.P0 = false;
                    ValueAnimator valueAnimator = s99Var.z0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    s99Var.C0 = 0.0f;
                    fu fuVar = s99Var.T;
                    if (fuVar != null) {
                        fuVar.invalidate();
                    }
                    s99Var.invalidate();
                } else {
                    s99Var.P0 = true;
                    ValueAnimator valueAnimator2 = s99Var.z0;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    s99Var.C0 = 0.0f;
                    fu fuVar2 = s99Var.T;
                    if (fuVar2 != null) {
                        fuVar2.invalidate();
                    }
                    s99Var.invalidate();
                }
                l5a l5aVar = a73Var.j0;
                for (int i2 = 0; i2 < v5aVar.i3.size(); i2++) {
                    z5a z5aVar = (z5a) v5aVar.i3.get(i2);
                    for (int i3 = 0; i3 < z5aVar.P.size(); i3++) {
                        if (((h6a) z5aVar.P.get(i3)).b) {
                            ((h6a) z5aVar.P.get(i3)).b = false;
                            ((h6a) z5aVar.P.get(i3)).invalidate();
                            z5aVar.k();
                        }
                    }
                }
                v5aVar.invalidate();
                for (int i4 = 0; i4 < l5aVar.i3.size(); i4++) {
                    z5a z5aVar2 = (z5a) l5aVar.i3.get(i4);
                    for (int i5 = 0; i5 < z5aVar2.P.size(); i5++) {
                        if (((h6a) z5aVar2.P.get(i5)).b) {
                            ((h6a) z5aVar2.P.get(i5)).b = false;
                            ((h6a) z5aVar2.P.get(i5)).invalidate();
                            z5aVar2.k();
                        }
                    }
                }
                l5aVar.invalidate();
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
        a73 a73Var = this.m;
        byte b = this.z;
        fu fuVar = this.c;
        int[] iArr = this.B;
        d73 d73Var = this.a;
        RectF rectF = this.f;
        s99 s99Var = this.n;
        rectF.set(s99Var.x);
        this.e = s99Var.E;
        int[] iArr2 = new int[2];
        if (z) {
            s99Var.getLocationOnScreen(iArr);
        }
        fuVar.getLocationOnScreen(iArr2);
        int M = ((iArr[1] - iArr2[1]) - pl.M(44.0f)) - pl.M(52.0f);
        if (a73Var.P0) {
            i = pl.M(26.0f);
        } else {
            i = 0;
        }
        float topOffset = s99Var.getTopOffset() + (M - i);
        if (s99Var.G0) {
            topOffset = (iArr[1] - iArr2[1]) - pl.M(12.0f);
        }
        if (d73Var.getMeasuredHeight() + topOffset > fuVar.getMeasuredHeight() - pl.M(32.0f)) {
            topOffset = (fuVar.getMeasuredHeight() - pl.M(32.0f)) - d73Var.getMeasuredHeight();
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
            d73Var.setTranslationX(((fuVar.getMeasuredWidth() - d73Var.getMeasuredWidth()) / 2.0f) - pl.M(16.0f));
        } else {
            boolean z6 = true;
            if (b != 2 && b != 4) {
                d73Var.setTranslationX((iArr[0] - iArr2[0]) - pl.M(2.0f));
                r18 = z6;
            } else {
                d73Var.setTranslationX((iArr[0] - iArr2[0]) - pl.M(18.0f));
                r18 = z6;
            }
        }
        if (!z) {
            this.u = d73Var.getTranslationY();
        } else {
            this.u = topOffset;
            d73Var.setTranslationY(topOffset);
        }
        float x = (iArr[0] - iArr2[0]) - d73Var.getX();
        this.g = x;
        float y = (iArr[r18] - iArr2[r18]) - d73Var.getY();
        this.h = y;
        rectF.offset(x, y);
        s99Var.setCustomEmojiEnterProgress(this.j);
        if (z) {
            if (mka.o() >= 2 && hc6.e(8200)) {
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
        a73Var.setEnterAnimationInProgress(z3);
        b14 b14Var = a73Var.e0;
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
        this.y.addListener(new y7((byte) 27, this, z));
        if (b == 4) {
            this.y.setDuration(420L);
            this.y.setInterpolator(k63.h);
        } else {
            boolean z7 = this.x;
            ValueAnimator valueAnimator3 = this.y;
            if (z7) {
                valueAnimator3.setDuration(450L);
                a10.o(0.5f, this.y);
            } else {
                valueAnimator3.setDuration(350L);
                this.y.setInterpolator(k63.f);
            }
        }
        d73Var.invalidate();
        h(true);
        if (!z) {
            s99Var.P0 = true;
            s99Var.invalidate();
            this.y.setStartDelay(30L);
            this.y.start();
        } else {
            s99Var.setCustomEmojiReactionsBackground(false);
            ValueAnimator valueAnimator4 = this.y;
            Objects.requireNonNull(valueAnimator4);
            ce2 ce2Var = new ce2(valueAnimator4, (byte) 24);
            nm5.f = this.x;
            nm5.e = true;
            nm5.g = false;
            if (nm5.d) {
                nm5.d = false;
            }
            nm5.c = ce2Var;
        }
        HashSet hashSet = nm5.a;
        qy2 qy2Var = dr5.z().p;
        if (((CountDownLatch) qy2Var.c) == null) {
            z5 = true;
            qy2Var.c = new CountDownLatch(1);
        } else {
            z5 = true;
        }
        nm5.b = z5;
        nm5.e = false;
        nm5.g = false;
    }

    public final void d() {
        if (!this.r) {
            s99 s99Var = this.n;
            if (s99Var != null) {
                ValueAnimator valueAnimator = s99Var.z0;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                s99Var.C0 = 0.0f;
                fu fuVar = s99Var.T;
                if (fuVar != null) {
                    fuVar.invalidate();
                }
                s99Var.invalidate();
            }
            u31.e();
            this.r = true;
            pl.v1(this.c);
            c(false);
            if (this.w) {
                e eVar = this.s;
                if (eVar instanceof cw1) {
                    ((cw1) eVar).ia(true, true);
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
            fuVar.animate().alpha(0.0f).setDuration(150L).setListener(new c73(this, (byte) 1));
            if (this.w) {
                e eVar = this.s;
                if (eVar instanceof cw1) {
                    ((cw1) eVar).ia(true, true);
                }
            }
        }
    }

    public final void f() {
        if (this.z != 5) {
            es7.e().k(es7.k1, 7);
        }
        pl.e3(new y63(this, (byte) 1));
    }

    public final void h(boolean z) {
        int i;
        if (z) {
            i = 2;
        } else {
            i = 0;
        }
        a73 a73Var = this.m;
        a73Var.i0.setLayerType(i, null);
        a73Var.g0.setLayerType(i, null);
        if (this.x) {
            for (int i2 = 0; i2 < Math.min(a73Var.e0.b.getChildCount(), 16); i2++) {
                a73Var.e0.b.getChildAt(i2).setLayerType(i, null);
            }
            return;
        }
        a73Var.f0.setLayerType(i, null);
        a73Var.e0.setLayerType(i, null);
    }

    public final void i() {
        int i = 0;
        while (true) {
            a73 a73Var = this.m;
            v5a v5aVar = a73Var.i0;
            v5a v5aVar2 = a73Var.i0;
            if (i < v5aVar.getChildCount()) {
                if (v5aVar2.getChildAt(i) instanceof h6a) {
                    h6a h6aVar = (h6a) v5aVar2.getChildAt(i);
                    if (h6aVar.y != null) {
                        h6aVar.b = false;
                        h6aVar.invalidate();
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
        a73 a73Var = this.m;
        float y = a73Var.getY();
        s5a s5aVar = a73Var.b0;
        float y2 = s5aVar.getY() + y;
        v5a v5aVar = a73Var.i0;
        int y3 = (int) (v5aVar.getY() + y2);
        ArrayList arrayList = null;
        int i = 0;
        boolean z2 = false;
        while (true) {
            int childCount = v5aVar.getChildCount();
            rectF = this.i;
            hashSet = this.E;
            if (i >= childCount) {
                break;
            }
            View childAt = v5aVar.getChildAt(i);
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
        int y4 = (int) (a73Var.e0.getY() + s5aVar.getY() + a73Var.getY());
        for (int i2 = 0; i2 < a73Var.e0.b.getChildCount(); i2++) {
            View childAt2 = a73Var.e0.b.getChildAt(i2);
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
            a73Var.l0.invalidate();
        }
        if (arrayList != null) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new tk(this, arrayList, (byte) 11));
            this.F.add(ofFloat);
            ofFloat.addListener(new dx(this, ofFloat, z, (byte) 3));
            if (this.z == 4) {
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(k63.h);
            } else {
                ofFloat.setDuration(350L);
                ofFloat.setInterpolator(new OvershootInterpolator(1.0f));
            }
            ofFloat.start();
        }
    }

    public final void k() {
        if (!this.x) {
            a73 a73Var = this.m;
            a73Var.g0.setAlpha(this.j);
            a73Var.i0.setAlpha(this.j);
            a73Var.j0.setAlpha(this.j);
            a73Var.e0.setAlpha(this.j);
            a73Var.f0.setAlpha(this.j);
        }
    }

    public final void l() {
        float f;
        a73 a73Var = this.m;
        s5a s5aVar = a73Var.b0;
        s5a s5aVar2 = a73Var.b0;
        boolean z = this.x;
        d73 d73Var = this.a;
        if (z) {
            f = 0.0f;
        } else {
            f = d73Var.f;
        }
        s5aVar.setTranslationX(f);
        s5aVar2.setTranslationY(d73Var.h);
        s5aVar2.setPivotX(d73Var.r);
        s5aVar2.setPivotY(d73Var.s);
        s5aVar2.setScaleX(d73Var.n);
        s5aVar2.setScaleY(d73Var.n);
    }
}
