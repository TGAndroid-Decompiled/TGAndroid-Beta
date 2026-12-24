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
public final class u73 {
    public qm0 A;
    public boolean D;
    public final t73 a;
    public final WindowManager b;
    public final k9a c;
    public final boolean d;
    public float e;
    public float g;
    public float h;
    public float j;
    public boolean k;
    public boolean l;
    public final q73 m;
    public final hf9 n;
    public final ArrayList p;
    public j69 q;
    public boolean r;
    public final e s;
    public final k0c t;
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
    public final qo C = new qo((int[]) null);
    public final HashSet E = new HashSet();
    public final ArrayList F = new ArrayList();
    public int G = 0;

    public u73(int i, e eVar, ArrayList arrayList, HashSet hashSet, hf9 hf9Var, k0c k0cVar, boolean z) {
        Context context;
        boolean z2;
        boolean z3;
        int i2;
        this.z = i;
        this.p = arrayList;
        this.s = eVar;
        this.t = k0cVar;
        if (eVar != null) {
            context = eVar.getContext();
        } else {
            context = hf9Var.getContext();
        }
        Context context2 = context;
        k9a k9aVar = new k9a(this, context2);
        this.c = k9aVar;
        k9aVar.setOnClickListener(new u81(this, (byte) 25));
        if (i != 2 && i != 4 && i != 5 && !z) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.d = z2;
        t73 t73Var = new t73(this, context2);
        this.a = t73Var;
        boolean z4 = z2;
        int windowType = hf9Var.getWindowType();
        if (i != 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        q73 q73Var = new q73(this, eVar, context2, windowType, z3, k0cVar, hf9Var, eVar);
        this.m = q73Var;
        q73Var.setOutlineProvider(new r73(this));
        q73Var.setClipToOutline(true);
        boolean z5 = hf9Var.h1;
        boolean z6 = hf9Var.i1;
        if (q73Var.M1 != z5) {
            q73Var.M1 = z5;
            q73Var.N1 = z6;
            gba gbaVar = q73Var.i0;
            if (gbaVar != null) {
                gbaVar.invalidate();
            }
            waa waaVar = q73Var.j0;
            if (waaVar != null) {
                waaVar.invalidate();
            }
        }
        q73Var.setOnLongPressedListener(new cq6(hf9Var, (byte) 20));
        int i3 = 16;
        q73Var.setOnRecentClearedListener(new qof((byte) 16));
        q73Var.setRecentReactions(arrayList);
        q73Var.setSelectedReactions(hashSet);
        q73Var.setDrawBackground(false);
        q73Var.q(null);
        t73Var.addView(q73Var, n6f.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        if (i == 5) {
            t73Var.setClipChildren(false);
            t73Var.setClipToPadding(false);
            k9aVar.setClipChildren(false);
            k9aVar.setClipToPadding(false);
            i3 = 2;
        }
        if (i == 5) {
            i2 = 85;
        } else {
            i2 = 48;
        }
        int i4 = i2;
        float f = i3;
        k9aVar.addView(t73Var, n6f.d(-1, -1.0f, i4, f, f, f, 16.0f));
        k9aVar.setClipChildren(false);
        if (i == 1 || (hf9Var.getDelegate() != null && hf9Var.getDelegate().B())) {
            q73Var.setBackgroundDelegate(new g92(this, hf9Var, (byte) 15));
        }
        if (z4) {
            ((ViewGroup) hf9Var.getParent()).addView(k9aVar);
        } else {
            WindowManager.LayoutParams b = b(false);
            WindowManager windowManager = bm.X(context2).getWindowManager();
            this.b = windowManager;
            bm.w3(windowManager, k9aVar, b);
            windowManager.addView(k9aVar, b);
        }
        this.n = hf9Var;
        hf9Var.setOnSwitchedToLoopView(new o73(this, (byte) 0));
        hf9Var.d1 = true;
        hf9Var.invalidate();
        bm.h3(new qy2(this, hf9Var, (byte) 20), 50L);
        if (i != 5) {
            xw7.e().k(xw7.l1, 7);
        }
    }

    public static void g(View view, float f) {
        if (view instanceof sba) {
            ((sba) view).setAnimatedScale(f);
        } else if (view instanceof u14) {
            view.setScaleX(f);
            view.setScaleY(f);
        }
    }

    public final void a(boolean z) {
        View view;
        if (this.F.isEmpty()) {
            h(false);
            op5.a();
            this.C.e();
            q73 q73Var = this.m;
            q73Var.setEnterAnimationInProgress(false);
            gba gbaVar = q73Var.i0;
            if (z) {
                q73Var.e0.m(false);
                gbaVar.invalidate();
                gbaVar.n1();
                q73Var.g0.a();
                q73Var.sendAccessibilityEvent(32);
                hf9 hf9Var = this.n;
                hf9Var.setImportantForAccessibility(4);
                int i = 0;
                while (true) {
                    if (i < gbaVar.getChildCount()) {
                        if (gbaVar.getChildAt(i) instanceof sba) {
                            view = gbaVar.getChildAt(i);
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
                    q73Var.performAccessibilityAction(64, null);
                }
                if (hf9Var.getPullingLeftProgress() > 0.0f) {
                    hf9Var.P0 = false;
                    ValueAnimator valueAnimator = hf9Var.z0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    hf9Var.C0 = 0.0f;
                    k9a k9aVar = hf9Var.T;
                    if (k9aVar != null) {
                        k9aVar.invalidate();
                    }
                    hf9Var.invalidate();
                } else {
                    hf9Var.P0 = true;
                    ValueAnimator valueAnimator2 = hf9Var.z0;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    hf9Var.C0 = 0.0f;
                    k9a k9aVar2 = hf9Var.T;
                    if (k9aVar2 != null) {
                        k9aVar2.invalidate();
                    }
                    hf9Var.invalidate();
                }
                waa waaVar = q73Var.j0;
                for (int i2 = 0; i2 < gbaVar.f3.size(); i2++) {
                    ArrayList arrayList = (ArrayList) gbaVar.f3.valueAt(i2);
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        if (((sba) arrayList.get(i3)).b) {
                            ((sba) arrayList.get(i3)).b = false;
                            ((sba) arrayList.get(i3)).invalidate();
                        }
                    }
                }
                gbaVar.invalidate();
                for (int i4 = 0; i4 < waaVar.f3.size(); i4++) {
                    ArrayList arrayList2 = (ArrayList) waaVar.f3.valueAt(i4);
                    for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                        if (((sba) arrayList2.get(i5)).b) {
                            ((sba) arrayList2.get(i5)).b = false;
                            ((sba) arrayList2.get(i5)).invalidate();
                        }
                    }
                }
                waaVar.invalidate();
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
        q73 q73Var = this.m;
        byte b = this.z;
        k9a k9aVar = this.c;
        int[] iArr = this.B;
        t73 t73Var = this.a;
        RectF rectF = this.f;
        hf9 hf9Var = this.n;
        rectF.set(hf9Var.x);
        this.e = hf9Var.E;
        int[] iArr2 = new int[2];
        if (z) {
            hf9Var.getLocationOnScreen(iArr);
        }
        k9aVar.getLocationOnScreen(iArr2);
        int M = ((iArr[1] - iArr2[1]) - bm.M(44.0f)) - bm.M(52.0f);
        if (q73Var.P0) {
            i = bm.M(26.0f);
        } else {
            i = 0;
        }
        float topOffset = hf9Var.getTopOffset() + (M - i);
        if (hf9Var.G0) {
            topOffset = (iArr[1] - iArr2[1]) - bm.M(12.0f);
        }
        if (t73Var.getMeasuredHeight() + topOffset > k9aVar.getMeasuredHeight() - bm.M(32.0f)) {
            topOffset = (k9aVar.getMeasuredHeight() - bm.M(32.0f)) - t73Var.getMeasuredHeight();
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
            t73Var.setTranslationX(((k9aVar.getMeasuredWidth() - t73Var.getMeasuredWidth()) / 2.0f) - bm.M(16.0f));
        } else {
            boolean z6 = true;
            if (b != 2 && b != 4) {
                t73Var.setTranslationX((iArr[0] - iArr2[0]) - bm.M(2.0f));
                r18 = z6;
            } else {
                t73Var.setTranslationX((iArr[0] - iArr2[0]) - bm.M(18.0f));
                r18 = z6;
            }
        }
        if (!z) {
            this.u = t73Var.getTranslationY();
        } else {
            this.u = topOffset;
            t73Var.setTranslationY(topOffset);
        }
        float x = (iArr[0] - iArr2[0]) - t73Var.getX();
        this.g = x;
        float y = (iArr[r18] - iArr2[r18]) - t73Var.getY();
        this.h = y;
        rectF.offset(x, y);
        hf9Var.setCustomEmojiEnterProgress(this.j);
        if (z) {
            if (hqa.o() >= 2 && nf6.e(8200)) {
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
        q73Var.setEnterAnimationInProgress(z3);
        x14 x14Var = q73Var.e0;
        if (z && this.x) {
            z4 = true;
        } else {
            z4 = false;
        }
        x14Var.m(z4);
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
        this.y.addListener(new a8((byte) 26, this, z));
        if (b == 4) {
            this.y.setDuration(420L);
            this.y.setInterpolator(a73.h);
        } else {
            boolean z7 = this.x;
            ValueAnimator valueAnimator3 = this.y;
            if (z7) {
                valueAnimator3.setDuration(450L);
                o40.p(0.5f, this.y);
            } else {
                valueAnimator3.setDuration(350L);
                this.y.setInterpolator(a73.f);
            }
        }
        t73Var.invalidate();
        h(true);
        if (!z) {
            hf9Var.P0 = true;
            hf9Var.invalidate();
            this.y.setStartDelay(30L);
            this.y.start();
        } else {
            hf9Var.setCustomEmojiReactionsBackground(false);
            ValueAnimator valueAnimator4 = this.y;
            Objects.requireNonNull(valueAnimator4);
            pe2 pe2Var = new pe2(valueAnimator4, (byte) 24);
            op5.f = this.x;
            op5.e = true;
            op5.g = false;
            if (op5.d) {
                op5.d = false;
            }
            op5.c = pe2Var;
        }
        HashSet hashSet = op5.a;
        gz2 gz2Var = fu5.z().p;
        if (((CountDownLatch) gz2Var.c) == null) {
            z5 = true;
            gz2Var.c = new CountDownLatch(1);
        } else {
            z5 = true;
        }
        op5.b = z5;
        op5.e = false;
        op5.g = false;
    }

    public final void d() {
        if (!this.r) {
            hf9 hf9Var = this.n;
            if (hf9Var != null) {
                ValueAnimator valueAnimator = hf9Var.z0;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                hf9Var.C0 = 0.0f;
                k9a k9aVar = hf9Var.T;
                if (k9aVar != null) {
                    k9aVar.invalidate();
                }
                hf9Var.invalidate();
            }
            b41.e();
            this.r = true;
            bm.x1(this.c);
            c(false);
            if (this.w) {
                e eVar = this.s;
                if (eVar instanceof zv1) {
                    ((zv1) eVar).ha(true, true);
                }
            }
        }
    }

    public final void e() {
        if (!this.r) {
            b41.e();
            this.r = true;
            k9a k9aVar = this.c;
            bm.x1(k9aVar);
            k9aVar.animate().alpha(0.0f).setDuration(150L).setListener(new s73(this, (byte) 1));
            if (this.w) {
                e eVar = this.s;
                if (eVar instanceof zv1) {
                    ((zv1) eVar).ha(true, true);
                }
            }
        }
    }

    public final void f() {
        if (this.z != 5) {
            xw7.e().k(xw7.m1, 7);
        }
        bm.g3(new o73(this, (byte) 1));
    }

    public final void h(boolean z) {
        int i;
        if (z) {
            i = 2;
        } else {
            i = 0;
        }
        q73 q73Var = this.m;
        q73Var.i0.setLayerType(i, null);
        q73Var.g0.setLayerType(i, null);
        if (this.x) {
            for (int i2 = 0; i2 < Math.min(q73Var.e0.b.getChildCount(), 16); i2++) {
                q73Var.e0.b.getChildAt(i2).setLayerType(i, null);
            }
            return;
        }
        q73Var.f0.setLayerType(i, null);
        q73Var.e0.setLayerType(i, null);
    }

    public final void i() {
        int i = 0;
        while (true) {
            q73 q73Var = this.m;
            gba gbaVar = q73Var.i0;
            gba gbaVar2 = q73Var.i0;
            if (i < gbaVar.getChildCount()) {
                if (gbaVar2.getChildAt(i) instanceof sba) {
                    sba sbaVar = (sba) gbaVar2.getChildAt(i);
                    if (sbaVar.x != null) {
                        sbaVar.b = false;
                        sbaVar.invalidate();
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
        q73 q73Var = this.m;
        float y = q73Var.getY();
        dba dbaVar = q73Var.b0;
        float y2 = dbaVar.getY() + y;
        gba gbaVar = q73Var.i0;
        int y3 = (int) (gbaVar.getY() + y2);
        ArrayList arrayList = null;
        int i = 0;
        boolean z2 = false;
        while (true) {
            int childCount = gbaVar.getChildCount();
            rectF = this.i;
            hashSet = this.E;
            if (i >= childCount) {
                break;
            }
            View childAt = gbaVar.getChildAt(i);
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
        int y4 = (int) (q73Var.e0.getY() + dbaVar.getY() + q73Var.getY());
        for (int i2 = 0; i2 < q73Var.e0.b.getChildCount(); i2++) {
            View childAt2 = q73Var.e0.b.getChildAt(i2);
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
            q73Var.l0.invalidate();
        }
        if (arrayList != null) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new fl(this, arrayList, (byte) 11));
            this.F.add(ofFloat);
            ofFloat.addListener(new nx(this, ofFloat, z, (byte) 3));
            if (this.z == 4) {
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(a73.h);
            } else {
                ofFloat.setDuration(350L);
                ofFloat.setInterpolator(new OvershootInterpolator(1.0f));
            }
            ofFloat.start();
        }
    }

    public final void k() {
        if (!this.x) {
            q73 q73Var = this.m;
            q73Var.g0.setAlpha(this.j);
            q73Var.i0.setAlpha(this.j);
            q73Var.j0.setAlpha(this.j);
            q73Var.e0.setAlpha(this.j);
            q73Var.f0.setAlpha(this.j);
        }
    }

    public final void l() {
        float f;
        q73 q73Var = this.m;
        dba dbaVar = q73Var.b0;
        dba dbaVar2 = q73Var.b0;
        boolean z = this.x;
        t73 t73Var = this.a;
        if (z) {
            f = 0.0f;
        } else {
            f = t73Var.f;
        }
        dbaVar.setTranslationX(f);
        dbaVar2.setTranslationY(t73Var.h);
        dbaVar2.setPivotX(t73Var.r);
        dbaVar2.setPivotY(t73Var.s);
        dbaVar2.setScaleX(t73Var.n);
        dbaVar2.setScaleY(t73Var.n);
    }
}
