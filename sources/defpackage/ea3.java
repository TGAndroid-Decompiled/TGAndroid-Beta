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
public final class ea3 {
    public ho0 A;
    public boolean D;
    public final da3 a;
    public final WindowManager b;
    public final xfa c;
    public final boolean d;
    public float e;
    public float g;
    public float h;
    public float j;
    public boolean k;
    public boolean l;
    public final aa3 m;
    public final bl9 n;
    public final ArrayList p;
    public s69 q;
    public boolean r;
    public final e s;
    public final z6c t;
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
    public final rp C = new rp((int[]) null);
    public final HashSet E = new HashSet();
    public final ArrayList F = new ArrayList();
    public int G = 0;

    public ea3(int i, e eVar, ArrayList arrayList, HashSet hashSet, bl9 bl9Var, z6c z6cVar, boolean z) {
        Context context;
        boolean z2;
        boolean z3;
        int i2;
        int i3;
        this.z = i;
        this.p = arrayList;
        this.s = eVar;
        this.t = z6cVar;
        if (eVar != null) {
            context = eVar.getContext();
        } else {
            context = bl9Var.getContext();
        }
        Context context2 = context;
        xfa xfaVar = new xfa(this, context2);
        this.c = xfaVar;
        xfaVar.setOnClickListener(new x91(this, (byte) 26));
        if (i != 2 && i != 4 && i != 5 && !z) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.d = z2;
        da3 da3Var = new da3(this, context2);
        this.a = da3Var;
        boolean z4 = z2;
        int windowType = bl9Var.getWindowType();
        if (i != 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        aa3 aa3Var = new aa3(this, eVar, context2, windowType, z3, z6cVar, bl9Var, eVar);
        this.m = aa3Var;
        aa3Var.setOutlineProvider(new ba3(this));
        aa3Var.setClipToOutline(true);
        boolean z5 = bl9Var.k1;
        boolean z6 = bl9Var.l1;
        if (aa3Var.P1 != z5) {
            aa3Var.P1 = z5;
            aa3Var.Q1 = z6;
            uha uhaVar = aa3Var.l0;
            if (uhaVar != null) {
                uhaVar.invalidate();
            }
            kha khaVar = aa3Var.m0;
            if (khaVar != null) {
                khaVar.invalidate();
            }
        }
        aa3Var.setOnLongPressedListener(new bw6(bl9Var));
        aa3Var.setOnRecentClearedListener(new Object());
        aa3Var.setRecentReactions(arrayList);
        aa3Var.setSelectedReactions(hashSet);
        aa3Var.setDrawBackground(false);
        aa3Var.q(null);
        da3Var.addView(aa3Var, eff.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        if (i == 5) {
            da3Var.setClipChildren(false);
            da3Var.setClipToPadding(false);
            xfaVar.setClipChildren(false);
            xfaVar.setClipToPadding(false);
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
        xfaVar.addView(da3Var, eff.d(-1, -1.0f, i4, f, f, f, 16.0f));
        xfaVar.setClipChildren(false);
        if (i == 1 || (bl9Var.getDelegate() != null && bl9Var.getDelegate().Q())) {
            aa3Var.setBackgroundDelegate(new jb2(this, bl9Var, (byte) 15));
        }
        if (z4) {
            ((ViewGroup) bl9Var.getParent()).addView(xfaVar);
        } else {
            WindowManager.LayoutParams b = b(false);
            WindowManager windowManager = cn.X(context2).getWindowManager();
            this.b = windowManager;
            cn.w3(windowManager, xfaVar, b);
            windowManager.addView(xfaVar, b);
        }
        this.n = bl9Var;
        bl9Var.setOnSwitchedToLoopView(new y93(this, (byte) 0));
        bl9Var.g1 = true;
        bl9Var.invalidate();
        cn.h3(new yz2(this, bl9Var, (byte) 22), 50L);
        if (i != 5) {
            v28.e().k(v28.l1, 7);
        }
    }

    public static void g(View view, float f) {
        if (view instanceof gia) {
            ((gia) view).setAnimatedScale(f);
        } else if (view instanceof v54) {
            view.setScaleX(f);
            view.setScaleY(f);
        }
    }

    public final void a(boolean z) {
        View view;
        if (this.F.isEmpty()) {
            h(false);
            yu5.a();
            this.C.e();
            aa3 aa3Var = this.m;
            aa3Var.setEnterAnimationInProgress(false);
            uha uhaVar = aa3Var.l0;
            if (z) {
                aa3Var.h0.m(false);
                uhaVar.invalidate();
                uhaVar.n1();
                aa3Var.j0.a();
                aa3Var.sendAccessibilityEvent(32);
                bl9 bl9Var = this.n;
                bl9Var.setImportantForAccessibility(4);
                int i = 0;
                while (true) {
                    if (i < uhaVar.getChildCount()) {
                        if (uhaVar.getChildAt(i) instanceof gia) {
                            view = uhaVar.getChildAt(i);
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
                    aa3Var.performAccessibilityAction(64, null);
                }
                if (bl9Var.getPullingLeftProgress() > 0.0f) {
                    bl9Var.S0 = false;
                    ValueAnimator valueAnimator = bl9Var.C0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    bl9Var.F0 = 0.0f;
                    xfa xfaVar = bl9Var.W;
                    if (xfaVar != null) {
                        xfaVar.invalidate();
                    }
                    bl9Var.invalidate();
                } else {
                    bl9Var.S0 = true;
                    ValueAnimator valueAnimator2 = bl9Var.C0;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    bl9Var.F0 = 0.0f;
                    xfa xfaVar2 = bl9Var.W;
                    if (xfaVar2 != null) {
                        xfaVar2.invalidate();
                    }
                    bl9Var.invalidate();
                }
                kha khaVar = aa3Var.m0;
                for (int i2 = 0; i2 < uhaVar.i3.size(); i2++) {
                    ArrayList arrayList = (ArrayList) uhaVar.i3.valueAt(i2);
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        if (((gia) arrayList.get(i3)).b) {
                            ((gia) arrayList.get(i3)).b = false;
                            ((gia) arrayList.get(i3)).invalidate();
                        }
                    }
                }
                uhaVar.invalidate();
                for (int i4 = 0; i4 < khaVar.i3.size(); i4++) {
                    ArrayList arrayList2 = (ArrayList) khaVar.i3.valueAt(i4);
                    for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                        if (((gia) arrayList2.get(i5)).b) {
                            ((gia) arrayList2.get(i5)).b = false;
                            ((gia) arrayList2.get(i5)).invalidate();
                        }
                    }
                }
                khaVar.invalidate();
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
        aa3 aa3Var = this.m;
        byte b = this.z;
        xfa xfaVar = this.c;
        int[] iArr = this.B;
        da3 da3Var = this.a;
        RectF rectF = this.f;
        bl9 bl9Var = this.n;
        rectF.set(bl9Var.x);
        this.e = bl9Var.H;
        int[] iArr2 = new int[2];
        if (z) {
            bl9Var.getLocationOnScreen(iArr);
        }
        xfaVar.getLocationOnScreen(iArr2);
        int M = ((iArr[1] - iArr2[1]) - cn.M(44.0f)) - cn.M(52.0f);
        if (aa3Var.S0) {
            i = cn.M(26.0f);
        } else {
            i = 0;
        }
        float topOffset = bl9Var.getTopOffset() + (M - i);
        if (bl9Var.J0) {
            topOffset = (iArr[1] - iArr2[1]) - cn.M(12.0f);
        }
        if (da3Var.getMeasuredHeight() + topOffset > xfaVar.getMeasuredHeight() - cn.M(32.0f)) {
            topOffset = (xfaVar.getMeasuredHeight() - cn.M(32.0f)) - da3Var.getMeasuredHeight();
        }
        if (topOffset < cn.M(16.0f)) {
            topOffset = cn.M(16.0f);
        }
        float f = 0.0f;
        if (b == 5) {
            topOffset = Math.min(topOffset, 0.0f);
        }
        if (b == 1) {
            r18 = 1;
            da3Var.setTranslationX(((xfaVar.getMeasuredWidth() - da3Var.getMeasuredWidth()) / 2.0f) - cn.M(16.0f));
        } else {
            boolean z6 = true;
            if (b != 2 && b != 4) {
                da3Var.setTranslationX((iArr[0] - iArr2[0]) - cn.M(2.0f));
                r18 = z6;
            } else {
                da3Var.setTranslationX((iArr[0] - iArr2[0]) - cn.M(18.0f));
                r18 = z6;
            }
        }
        if (!z) {
            this.u = da3Var.getTranslationY();
        } else {
            this.u = topOffset;
            da3Var.setTranslationY(topOffset);
        }
        float x = (iArr[0] - iArr2[0]) - da3Var.getX();
        this.g = x;
        float y = (iArr[r18] - iArr2[r18]) - da3Var.getY();
        this.h = y;
        rectF.offset(x, y);
        bl9Var.setCustomEmojiEnterProgress(this.j);
        if (z) {
            if (xwa.o() >= 2 && ml6.e(8200)) {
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
        aa3Var.setEnterAnimationInProgress(z3);
        y54 y54Var = aa3Var.h0;
        if (z && this.x) {
            z4 = true;
        } else {
            z4 = false;
        }
        y54Var.m(z4);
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
        valueAnimator.addUpdateListener(new v40((byte) 3, this, z));
        if (!z) {
            i();
        }
        this.y.addListener(new a8((byte) 26, this, z));
        if (b == 4) {
            this.y.setDuration(420L);
            this.y.setInterpolator(k93.h);
        } else {
            boolean z7 = this.x;
            ValueAnimator valueAnimator3 = this.y;
            if (z7) {
                valueAnimator3.setDuration(450L);
                y50.p(0.5f, this.y);
            } else {
                valueAnimator3.setDuration(350L);
                this.y.setInterpolator(k93.f);
            }
        }
        da3Var.invalidate();
        h(true);
        if (!z) {
            bl9Var.S0 = true;
            bl9Var.invalidate();
            this.y.setStartDelay(30L);
            this.y.start();
        } else {
            bl9Var.setCustomEmojiReactionsBackground(false);
            ValueAnimator valueAnimator4 = this.y;
            Objects.requireNonNull(valueAnimator4);
            dd2 dd2Var = new dd2(valueAnimator4, (byte) 26);
            yu5.f = this.x;
            yu5.e = true;
            yu5.g = false;
            if (yu5.d) {
                yu5.d = false;
            }
            yu5.c = dd2Var;
        }
        HashSet hashSet = yu5.a;
        o13 o13Var = sz5.z().p;
        if (((CountDownLatch) o13Var.c) == null) {
            z5 = true;
            o13Var.c = new CountDownLatch(1);
        } else {
            z5 = true;
        }
        yu5.b = z5;
        yu5.e = false;
        yu5.g = false;
    }

    public final void d() {
        if (!this.r) {
            bl9 bl9Var = this.n;
            if (bl9Var != null) {
                ValueAnimator valueAnimator = bl9Var.C0;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                bl9Var.F0 = 0.0f;
                xfa xfaVar = bl9Var.W;
                if (xfaVar != null) {
                    xfaVar.invalidate();
                }
                bl9Var.invalidate();
            }
            u51.e();
            this.r = true;
            cn.x1(this.c);
            c(false);
            if (this.w) {
                e eVar = this.s;
                if (eVar instanceof wx1) {
                    ((wx1) eVar).qa(true, true);
                }
            }
        }
    }

    public final void e() {
        if (!this.r) {
            u51.e();
            this.r = true;
            xfa xfaVar = this.c;
            cn.x1(xfaVar);
            xfaVar.animate().alpha(0.0f).setDuration(150L).setListener(new ca3(this, (byte) 1));
            if (this.w) {
                e eVar = this.s;
                if (eVar instanceof wx1) {
                    ((wx1) eVar).qa(true, true);
                }
            }
        }
    }

    public final void f() {
        if (this.z != 5) {
            v28.e().k(v28.m1, 7);
        }
        cn.g3(new y93(this, (byte) 1));
    }

    public final void h(boolean z) {
        int i;
        if (z) {
            i = 2;
        } else {
            i = 0;
        }
        aa3 aa3Var = this.m;
        aa3Var.l0.setLayerType(i, null);
        aa3Var.j0.setLayerType(i, null);
        if (this.x) {
            for (int i2 = 0; i2 < Math.min(aa3Var.h0.b.getChildCount(), 16); i2++) {
                aa3Var.h0.b.getChildAt(i2).setLayerType(i, null);
            }
            return;
        }
        aa3Var.i0.setLayerType(i, null);
        aa3Var.h0.setLayerType(i, null);
    }

    public final void i() {
        int i = 0;
        while (true) {
            aa3 aa3Var = this.m;
            uha uhaVar = aa3Var.l0;
            uha uhaVar2 = aa3Var.l0;
            if (i < uhaVar.getChildCount()) {
                if (uhaVar2.getChildAt(i) instanceof gia) {
                    gia giaVar = (gia) uhaVar2.getChildAt(i);
                    if (giaVar.x != null) {
                        giaVar.b = false;
                        giaVar.invalidate();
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
        aa3 aa3Var = this.m;
        float y = aa3Var.getY();
        rha rhaVar = aa3Var.e0;
        float y2 = rhaVar.getY() + y;
        uha uhaVar = aa3Var.l0;
        int y3 = (int) (uhaVar.getY() + y2);
        ArrayList arrayList = null;
        int i = 0;
        boolean z2 = false;
        while (true) {
            int childCount = uhaVar.getChildCount();
            rectF = this.i;
            hashSet = this.E;
            if (i >= childCount) {
                break;
            }
            View childAt = uhaVar.getChildAt(i);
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
        int y4 = (int) (aa3Var.h0.getY() + rhaVar.getY() + aa3Var.getY());
        for (int i2 = 0; i2 < aa3Var.h0.b.getChildCount(); i2++) {
            View childAt2 = aa3Var.h0.b.getChildAt(i2);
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
            aa3Var.o0.invalidate();
        }
        if (arrayList != null) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new gm(this, arrayList, (byte) 11));
            this.F.add(ofFloat);
            ofFloat.addListener(new qy(this, ofFloat, z, (byte) 3));
            if (this.z == 4) {
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(k93.h);
            } else {
                ofFloat.setDuration(350L);
                ofFloat.setInterpolator(new OvershootInterpolator(1.0f));
            }
            ofFloat.start();
        }
    }

    public final void k() {
        if (!this.x) {
            aa3 aa3Var = this.m;
            aa3Var.j0.setAlpha(this.j);
            aa3Var.l0.setAlpha(this.j);
            aa3Var.m0.setAlpha(this.j);
            aa3Var.h0.setAlpha(this.j);
            aa3Var.i0.setAlpha(this.j);
        }
    }

    public final void l() {
        float f;
        aa3 aa3Var = this.m;
        rha rhaVar = aa3Var.e0;
        rha rhaVar2 = aa3Var.e0;
        boolean z = this.x;
        da3 da3Var = this.a;
        if (z) {
            f = 0.0f;
        } else {
            f = da3Var.f;
        }
        rhaVar.setTranslationX(f);
        rhaVar2.setTranslationY(da3Var.h);
        rhaVar2.setPivotX(da3Var.r);
        rhaVar2.setPivotY(da3Var.s);
        rhaVar2.setScaleX(da3Var.n);
        rhaVar2.setScaleY(da3Var.n);
    }
}
