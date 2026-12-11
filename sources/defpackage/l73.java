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
public final class l73 {
    public rm0 A;
    public boolean D;
    public final k73 a;
    public final WindowManager b;
    public final f6a c;
    public final boolean d;
    public float e;
    public float g;
    public float h;
    public float j;
    public boolean k;
    public boolean l;
    public final h73 m;
    public final ec9 n;
    public final ArrayList p;
    public b59 q;
    public boolean r;
    public final e s;
    public final ewb t;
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

    public l73(int i, e eVar, ArrayList arrayList, HashSet hashSet, ec9 ec9Var, ewb ewbVar, boolean z) {
        Context context;
        boolean z2;
        boolean z3;
        int i2;
        this.z = i;
        this.p = arrayList;
        this.s = eVar;
        this.t = ewbVar;
        if (eVar != null) {
            context = eVar.getContext();
        } else {
            context = ec9Var.getContext();
        }
        Context context2 = context;
        f6a f6aVar = new f6a(this, context2);
        this.c = f6aVar;
        f6aVar.setOnClickListener(new u81(this, (byte) 25));
        if (i != 2 && i != 4 && i != 5 && !z) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.d = z2;
        k73 k73Var = new k73(this, context2);
        this.a = k73Var;
        boolean z4 = z2;
        int windowType = ec9Var.getWindowType();
        if (i != 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        h73 h73Var = new h73(this, eVar, context2, windowType, z3, ewbVar, ec9Var, eVar);
        this.m = h73Var;
        h73Var.setOutlineProvider(new i73(this));
        h73Var.setClipToOutline(true);
        boolean z5 = ec9Var.h1;
        boolean z6 = ec9Var.i1;
        if (h73Var.M1 != z5) {
            h73Var.M1 = z5;
            h73Var.N1 = z6;
            b8a b8aVar = h73Var.i0;
            if (b8aVar != null) {
                b8aVar.invalidate();
            }
            r7a r7aVar = h73Var.j0;
            if (r7aVar != null) {
                r7aVar.invalidate();
            }
        }
        h73Var.setOnLongPressedListener(new ou9(ec9Var, (byte) 27));
        int i3 = 16;
        h73Var.setOnRecentClearedListener(new cjf((byte) 16));
        h73Var.setRecentReactions(arrayList);
        h73Var.setSelectedReactions(hashSet);
        h73Var.setDrawBackground(false);
        h73Var.r(null);
        k73Var.addView(h73Var, b1f.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        if (i == 5) {
            k73Var.setClipChildren(false);
            k73Var.setClipToPadding(false);
            f6aVar.setClipChildren(false);
            f6aVar.setClipToPadding(false);
            i3 = 2;
        }
        if (i == 5) {
            i2 = 85;
        } else {
            i2 = 48;
        }
        int i4 = i2;
        float f = i3;
        f6aVar.addView(k73Var, b1f.d(-1, -1.0f, i4, f, f, f, 16.0f));
        f6aVar.setClipChildren(false);
        if (i == 1 || (ec9Var.getDelegate() != null && ec9Var.getDelegate().y())) {
            h73Var.setBackgroundDelegate(new l92(this, ec9Var, (byte) 15));
        }
        if (z4) {
            ((ViewGroup) ec9Var.getParent()).addView(f6aVar);
        } else {
            WindowManager.LayoutParams b = b(false);
            WindowManager windowManager = am.X(context2).getWindowManager();
            this.b = windowManager;
            am.v3(windowManager, f6aVar, b);
            windowManager.addView(f6aVar, b);
        }
        this.n = ec9Var;
        ec9Var.setOnSwitchedToLoopView(new f73(this, (byte) 0));
        ec9Var.d1 = true;
        ec9Var.invalidate();
        am.g3(new gx2(this, ec9Var, (byte) 22), 50L);
        if (i != 5) {
            ru7.e().k(ru7.l1, 7);
        }
    }

    public static void g(View view, float f) {
        if (view instanceof n8a) {
            ((n8a) view).setAnimatedScale(f);
        } else if (view instanceof f14) {
            view.setScaleX(f);
            view.setScaleY(f);
        }
    }

    public final void a(boolean z) {
        View view;
        if (this.F.isEmpty()) {
            h(false);
            do5.a();
            this.C.e();
            h73 h73Var = this.m;
            h73Var.setEnterAnimationInProgress(false);
            b8a b8aVar = h73Var.i0;
            if (z) {
                h73Var.e0.m(false);
                b8aVar.invalidate();
                b8aVar.m1();
                h73Var.g0.a();
                h73Var.sendAccessibilityEvent(32);
                ec9 ec9Var = this.n;
                ec9Var.setImportantForAccessibility(4);
                int i = 0;
                while (true) {
                    if (i < b8aVar.getChildCount()) {
                        if (b8aVar.getChildAt(i) instanceof n8a) {
                            view = b8aVar.getChildAt(i);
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
                    h73Var.performAccessibilityAction(64, null);
                }
                if (ec9Var.getPullingLeftProgress() > 0.0f) {
                    ec9Var.P0 = false;
                    ValueAnimator valueAnimator = ec9Var.z0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ec9Var.C0 = 0.0f;
                    f6a f6aVar = ec9Var.T;
                    if (f6aVar != null) {
                        f6aVar.invalidate();
                    }
                    ec9Var.invalidate();
                } else {
                    ec9Var.P0 = true;
                    ValueAnimator valueAnimator2 = ec9Var.z0;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    ec9Var.C0 = 0.0f;
                    f6a f6aVar2 = ec9Var.T;
                    if (f6aVar2 != null) {
                        f6aVar2.invalidate();
                    }
                    ec9Var.invalidate();
                }
                r7a r7aVar = h73Var.j0;
                for (int i2 = 0; i2 < b8aVar.j3.size(); i2++) {
                    f8a f8aVar = (f8a) b8aVar.j3.get(i2);
                    for (int i3 = 0; i3 < f8aVar.P.size(); i3++) {
                        if (((n8a) f8aVar.P.get(i3)).b) {
                            ((n8a) f8aVar.P.get(i3)).b = false;
                            ((n8a) f8aVar.P.get(i3)).invalidate();
                            f8aVar.k();
                        }
                    }
                }
                b8aVar.invalidate();
                for (int i4 = 0; i4 < r7aVar.j3.size(); i4++) {
                    f8a f8aVar2 = (f8a) r7aVar.j3.get(i4);
                    for (int i5 = 0; i5 < f8aVar2.P.size(); i5++) {
                        if (((n8a) f8aVar2.P.get(i5)).b) {
                            ((n8a) f8aVar2.P.get(i5)).b = false;
                            ((n8a) f8aVar2.P.get(i5)).invalidate();
                            f8aVar2.k();
                        }
                    }
                }
                r7aVar.invalidate();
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
        h73 h73Var = this.m;
        byte b = this.z;
        f6a f6aVar = this.c;
        int[] iArr = this.B;
        k73 k73Var = this.a;
        RectF rectF = this.f;
        ec9 ec9Var = this.n;
        rectF.set(ec9Var.x);
        this.e = ec9Var.E;
        int[] iArr2 = new int[2];
        if (z) {
            ec9Var.getLocationOnScreen(iArr);
        }
        f6aVar.getLocationOnScreen(iArr2);
        int M = ((iArr[1] - iArr2[1]) - am.M(44.0f)) - am.M(52.0f);
        if (h73Var.P0) {
            i = am.M(26.0f);
        } else {
            i = 0;
        }
        float topOffset = ec9Var.getTopOffset() + (M - i);
        if (ec9Var.G0) {
            topOffset = (iArr[1] - iArr2[1]) - am.M(12.0f);
        }
        if (k73Var.getMeasuredHeight() + topOffset > f6aVar.getMeasuredHeight() - am.M(32.0f)) {
            topOffset = (f6aVar.getMeasuredHeight() - am.M(32.0f)) - k73Var.getMeasuredHeight();
        }
        if (topOffset < am.M(16.0f)) {
            topOffset = am.M(16.0f);
        }
        float f = 0.0f;
        if (b == 5) {
            topOffset = Math.min(topOffset, 0.0f);
        }
        if (b == 1) {
            r18 = 1;
            k73Var.setTranslationX(((f6aVar.getMeasuredWidth() - k73Var.getMeasuredWidth()) / 2.0f) - am.M(16.0f));
        } else {
            boolean z6 = true;
            if (b != 2 && b != 4) {
                k73Var.setTranslationX((iArr[0] - iArr2[0]) - am.M(2.0f));
                r18 = z6;
            } else {
                k73Var.setTranslationX((iArr[0] - iArr2[0]) - am.M(18.0f));
                r18 = z6;
            }
        }
        if (!z) {
            this.u = k73Var.getTranslationY();
        } else {
            this.u = topOffset;
            k73Var.setTranslationY(topOffset);
        }
        float x = (iArr[0] - iArr2[0]) - k73Var.getX();
        this.g = x;
        float y = (iArr[r18] - iArr2[r18]) - k73Var.getY();
        this.h = y;
        rectF.offset(x, y);
        ec9Var.setCustomEmojiEnterProgress(this.j);
        if (z) {
            if (uma.o() >= 2 && ae6.e(8200)) {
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
        h73Var.setEnterAnimationInProgress(z3);
        i14 i14Var = h73Var.e0;
        if (z && this.x) {
            z4 = true;
        } else {
            z4 = false;
        }
        i14Var.m(z4);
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
        valueAnimator.addUpdateListener(new k30((byte) 3, this, z));
        if (!z) {
            i();
        }
        this.y.addListener(new a8((byte) 27, this, z));
        if (b == 4) {
            this.y.setDuration(420L);
            this.y.setInterpolator(r63.h);
        } else {
            boolean z7 = this.x;
            ValueAnimator valueAnimator3 = this.y;
            if (z7) {
                valueAnimator3.setDuration(450L);
                j10.o(0.5f, this.y);
            } else {
                valueAnimator3.setDuration(350L);
                this.y.setInterpolator(r63.f);
            }
        }
        k73Var.invalidate();
        h(true);
        if (!z) {
            ec9Var.P0 = true;
            ec9Var.invalidate();
            this.y.setStartDelay(30L);
            this.y.start();
        } else {
            ec9Var.setCustomEmojiReactionsBackground(false);
            ValueAnimator valueAnimator4 = this.y;
            Objects.requireNonNull(valueAnimator4);
            je2 je2Var = new je2(valueAnimator4, (byte) 24);
            do5.f = this.x;
            do5.e = true;
            do5.g = false;
            if (do5.d) {
                do5.d = false;
            }
            do5.c = je2Var;
        }
        HashSet hashSet = do5.a;
        wy2 wy2Var = us5.z().p;
        if (((CountDownLatch) wy2Var.c) == null) {
            z5 = true;
            wy2Var.c = new CountDownLatch(1);
        } else {
            z5 = true;
        }
        do5.b = z5;
        do5.e = false;
        do5.g = false;
    }

    public final void d() {
        if (!this.r) {
            ec9 ec9Var = this.n;
            if (ec9Var != null) {
                ValueAnimator valueAnimator = ec9Var.z0;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ec9Var.C0 = 0.0f;
                f6a f6aVar = ec9Var.T;
                if (f6aVar != null) {
                    f6aVar.invalidate();
                }
                ec9Var.invalidate();
            }
            e41.e();
            this.r = true;
            am.w1(this.c);
            c(false);
            if (this.w) {
                e eVar = this.s;
                if (eVar instanceof hw1) {
                    ((hw1) eVar).ja(true, true);
                }
            }
        }
    }

    public final void e() {
        if (!this.r) {
            e41.e();
            this.r = true;
            f6a f6aVar = this.c;
            am.w1(f6aVar);
            f6aVar.animate().alpha(0.0f).setDuration(150L).setListener(new j73(this, (byte) 1));
            if (this.w) {
                e eVar = this.s;
                if (eVar instanceof hw1) {
                    ((hw1) eVar).ja(true, true);
                }
            }
        }
    }

    public final void f() {
        if (this.z != 5) {
            ru7.e().k(ru7.m1, 7);
        }
        am.f3(new f73(this, (byte) 1));
    }

    public final void h(boolean z) {
        int i;
        if (z) {
            i = 2;
        } else {
            i = 0;
        }
        h73 h73Var = this.m;
        h73Var.i0.setLayerType(i, null);
        h73Var.g0.setLayerType(i, null);
        if (this.x) {
            for (int i2 = 0; i2 < Math.min(h73Var.e0.b.getChildCount(), 16); i2++) {
                h73Var.e0.b.getChildAt(i2).setLayerType(i, null);
            }
            return;
        }
        h73Var.f0.setLayerType(i, null);
        h73Var.e0.setLayerType(i, null);
    }

    public final void i() {
        int i = 0;
        while (true) {
            h73 h73Var = this.m;
            b8a b8aVar = h73Var.i0;
            b8a b8aVar2 = h73Var.i0;
            if (i < b8aVar.getChildCount()) {
                if (b8aVar2.getChildAt(i) instanceof n8a) {
                    n8a n8aVar = (n8a) b8aVar2.getChildAt(i);
                    if (n8aVar.y != null) {
                        n8aVar.b = false;
                        n8aVar.invalidate();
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
        h73 h73Var = this.m;
        float y = h73Var.getY();
        y7a y7aVar = h73Var.b0;
        float y2 = y7aVar.getY() + y;
        b8a b8aVar = h73Var.i0;
        int y3 = (int) (b8aVar.getY() + y2);
        ArrayList arrayList = null;
        int i = 0;
        boolean z2 = false;
        while (true) {
            int childCount = b8aVar.getChildCount();
            rectF = this.i;
            hashSet = this.E;
            if (i >= childCount) {
                break;
            }
            View childAt = b8aVar.getChildAt(i);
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
        int y4 = (int) (h73Var.e0.getY() + y7aVar.getY() + h73Var.getY());
        for (int i2 = 0; i2 < h73Var.e0.b.getChildCount(); i2++) {
            View childAt2 = h73Var.e0.b.getChildAt(i2);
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
            h73Var.l0.invalidate();
        }
        if (arrayList != null) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new el(this, arrayList, (byte) 11));
            this.F.add(ofFloat);
            ofFloat.addListener(new mx(this, ofFloat, z, (byte) 3));
            if (this.z == 4) {
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(r63.h);
            } else {
                ofFloat.setDuration(350L);
                ofFloat.setInterpolator(new OvershootInterpolator(1.0f));
            }
            ofFloat.start();
        }
    }

    public final void k() {
        if (!this.x) {
            h73 h73Var = this.m;
            h73Var.g0.setAlpha(this.j);
            h73Var.i0.setAlpha(this.j);
            h73Var.j0.setAlpha(this.j);
            h73Var.e0.setAlpha(this.j);
            h73Var.f0.setAlpha(this.j);
        }
    }

    public final void l() {
        float f;
        h73 h73Var = this.m;
        y7a y7aVar = h73Var.b0;
        y7a y7aVar2 = h73Var.b0;
        boolean z = this.x;
        k73 k73Var = this.a;
        if (z) {
            f = 0.0f;
        } else {
            f = k73Var.f;
        }
        y7aVar.setTranslationX(f);
        y7aVar2.setTranslationY(k73Var.h);
        y7aVar2.setPivotX(k73Var.r);
        y7aVar2.setPivotY(k73Var.s);
        y7aVar2.setScaleX(k73Var.n);
        y7aVar2.setScaleY(k73Var.n);
    }
}
