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
public final class c93 {
    public hn0 A;
    public boolean D;
    public final b93 a;
    public final WindowManager b;
    public final gfa c;
    public final boolean d;
    public float e;
    public float g;
    public float h;
    public float j;
    public boolean k;
    public boolean l;
    public final y83 m;
    public final hk9 n;
    public final ArrayList p;
    public bb9 q;
    public boolean r;
    public final e s;
    public final f6c t;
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
    public final ro C = new ro((int[]) null);
    public final HashSet E = new HashSet();
    public final ArrayList F = new ArrayList();
    public int G = 0;

    public c93(int i, e eVar, ArrayList arrayList, HashSet hashSet, hk9 hk9Var, f6c f6cVar, boolean z) {
        Context context;
        boolean z2;
        boolean z3;
        int i2;
        int i3;
        this.z = i;
        this.p = arrayList;
        this.s = eVar;
        this.t = f6cVar;
        if (eVar != null) {
            context = eVar.getContext();
        } else {
            context = hk9Var.getContext();
        }
        Context context2 = context;
        gfa gfaVar = new gfa(this, context2);
        this.c = gfaVar;
        gfaVar.setOnClickListener(new o91(this, (byte) 25));
        if (i != 2 && i != 4 && i != 5 && !z) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.d = z2;
        b93 b93Var = new b93(this, context2);
        this.a = b93Var;
        boolean z4 = z2;
        int windowType = hk9Var.getWindowType();
        if (i != 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        y83 y83Var = new y83(this, eVar, context2, windowType, z3, f6cVar, hk9Var, eVar);
        this.m = y83Var;
        y83Var.setOutlineProvider(new z83(this));
        y83Var.setClipToOutline(true);
        boolean z5 = hk9Var.k1;
        boolean z6 = hk9Var.l1;
        if (y83Var.P1 != z5) {
            y83Var.P1 = z5;
            y83Var.Q1 = z6;
            fha fhaVar = y83Var.l0;
            if (fhaVar != null) {
                fhaVar.invalidate();
            }
            vga vgaVar = y83Var.m0;
            if (vgaVar != null) {
                vgaVar.invalidate();
            }
        }
        y83Var.setOnLongPressedListener(new uu6(hk9Var));
        y83Var.setOnRecentClearedListener(new Object());
        y83Var.setRecentReactions(arrayList);
        y83Var.setSelectedReactions(hashSet);
        y83Var.setDrawBackground(false);
        y83Var.q(null);
        b93Var.addView(y83Var, zdf.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        if (i == 5) {
            b93Var.setClipChildren(false);
            b93Var.setClipToPadding(false);
            gfaVar.setClipChildren(false);
            gfaVar.setClipToPadding(false);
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
        gfaVar.addView(b93Var, zdf.d(-1, -1.0f, i4, f, f, f, 16.0f));
        gfaVar.setClipChildren(false);
        if (i == 1 || (hk9Var.getDelegate() != null && hk9Var.getDelegate().S())) {
            y83Var.setBackgroundDelegate(new oa2(this, hk9Var, (byte) 15));
        }
        if (z4) {
            ((ViewGroup) hk9Var.getParent()).addView(gfaVar);
        } else {
            WindowManager.LayoutParams b = b(false);
            WindowManager windowManager = cm.X(context2).getWindowManager();
            this.b = windowManager;
            cm.v3(windowManager, gfaVar, b);
            windowManager.addView(gfaVar, b);
        }
        this.n = hk9Var;
        hk9Var.setOnSwitchedToLoopView(new w83(this, (byte) 0));
        hk9Var.g1 = true;
        hk9Var.invalidate();
        cm.g3(new xy2(this, hk9Var, (byte) 21), 50L);
        if (i != 5) {
            v18.e().k(v18.l1, 7);
        }
    }

    public static void g(View view, float f) {
        if (view instanceof rha) {
            ((rha) view).setAnimatedScale(f);
        } else if (view instanceof q44) {
            view.setScaleX(f);
            view.setScaleY(f);
        }
    }

    public final void a(boolean z) {
        View view;
        if (this.F.isEmpty()) {
            h(false);
            vt5.a();
            this.C.e();
            y83 y83Var = this.m;
            y83Var.setEnterAnimationInProgress(false);
            fha fhaVar = y83Var.l0;
            if (z) {
                y83Var.h0.m(false);
                fhaVar.invalidate();
                fhaVar.m1();
                y83Var.j0.a();
                y83Var.sendAccessibilityEvent(32);
                hk9 hk9Var = this.n;
                hk9Var.setImportantForAccessibility(4);
                int i = 0;
                while (true) {
                    if (i < fhaVar.getChildCount()) {
                        if (fhaVar.getChildAt(i) instanceof rha) {
                            view = fhaVar.getChildAt(i);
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
                    y83Var.performAccessibilityAction(64, null);
                }
                if (hk9Var.getPullingLeftProgress() > 0.0f) {
                    hk9Var.S0 = false;
                    ValueAnimator valueAnimator = hk9Var.C0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    hk9Var.F0 = 0.0f;
                    gfa gfaVar = hk9Var.W;
                    if (gfaVar != null) {
                        gfaVar.invalidate();
                    }
                    hk9Var.invalidate();
                } else {
                    hk9Var.S0 = true;
                    ValueAnimator valueAnimator2 = hk9Var.C0;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    hk9Var.F0 = 0.0f;
                    gfa gfaVar2 = hk9Var.W;
                    if (gfaVar2 != null) {
                        gfaVar2.invalidate();
                    }
                    hk9Var.invalidate();
                }
                vga vgaVar = y83Var.m0;
                for (int i2 = 0; i2 < fhaVar.j3.size(); i2++) {
                    ArrayList arrayList = (ArrayList) fhaVar.j3.valueAt(i2);
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        if (((rha) arrayList.get(i3)).b) {
                            ((rha) arrayList.get(i3)).b = false;
                            ((rha) arrayList.get(i3)).invalidate();
                        }
                    }
                }
                fhaVar.invalidate();
                for (int i4 = 0; i4 < vgaVar.j3.size(); i4++) {
                    ArrayList arrayList2 = (ArrayList) vgaVar.j3.valueAt(i4);
                    for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                        if (((rha) arrayList2.get(i5)).b) {
                            ((rha) arrayList2.get(i5)).b = false;
                            ((rha) arrayList2.get(i5)).invalidate();
                        }
                    }
                }
                vgaVar.invalidate();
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
        y83 y83Var = this.m;
        byte b = this.z;
        gfa gfaVar = this.c;
        int[] iArr = this.B;
        b93 b93Var = this.a;
        RectF rectF = this.f;
        hk9 hk9Var = this.n;
        rectF.set(hk9Var.x);
        this.e = hk9Var.H;
        int[] iArr2 = new int[2];
        if (z) {
            hk9Var.getLocationOnScreen(iArr);
        }
        gfaVar.getLocationOnScreen(iArr2);
        int M = ((iArr[1] - iArr2[1]) - cm.M(44.0f)) - cm.M(52.0f);
        if (y83Var.S0) {
            i = cm.M(26.0f);
        } else {
            i = 0;
        }
        float topOffset = hk9Var.getTopOffset() + (M - i);
        if (hk9Var.J0) {
            topOffset = (iArr[1] - iArr2[1]) - cm.M(12.0f);
        }
        if (b93Var.getMeasuredHeight() + topOffset > gfaVar.getMeasuredHeight() - cm.M(32.0f)) {
            topOffset = (gfaVar.getMeasuredHeight() - cm.M(32.0f)) - b93Var.getMeasuredHeight();
        }
        if (topOffset < cm.M(16.0f)) {
            topOffset = cm.M(16.0f);
        }
        float f = 0.0f;
        if (b == 5) {
            topOffset = Math.min(topOffset, 0.0f);
        }
        if (b == 1) {
            r18 = 1;
            b93Var.setTranslationX(((gfaVar.getMeasuredWidth() - b93Var.getMeasuredWidth()) / 2.0f) - cm.M(16.0f));
        } else {
            boolean z6 = true;
            if (b != 2 && b != 4) {
                b93Var.setTranslationX((iArr[0] - iArr2[0]) - cm.M(2.0f));
                r18 = z6;
            } else {
                b93Var.setTranslationX((iArr[0] - iArr2[0]) - cm.M(18.0f));
                r18 = z6;
            }
        }
        if (!z) {
            this.u = b93Var.getTranslationY();
        } else {
            this.u = topOffset;
            b93Var.setTranslationY(topOffset);
        }
        float x = (iArr[0] - iArr2[0]) - b93Var.getX();
        this.g = x;
        float y = (iArr[r18] - iArr2[r18]) - b93Var.getY();
        this.h = y;
        rectF.offset(x, y);
        hk9Var.setCustomEmojiEnterProgress(this.j);
        if (z) {
            if (hwa.o() >= 2 && fk6.e(8200)) {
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
        y83Var.setEnterAnimationInProgress(z3);
        t44 t44Var = y83Var.h0;
        if (z && this.x) {
            z4 = true;
        } else {
            z4 = false;
        }
        t44Var.m(z4);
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
        valueAnimator.addUpdateListener(new u30((byte) 3, this, z));
        if (!z) {
            i();
        }
        this.y.addListener(new a8((byte) 26, this, z));
        if (b == 4) {
            this.y.setDuration(420L);
            this.y.setInterpolator(i83.h);
        } else {
            boolean z7 = this.x;
            ValueAnimator valueAnimator3 = this.y;
            if (z7) {
                valueAnimator3.setDuration(450L);
                y40.p(0.5f, this.y);
            } else {
                valueAnimator3.setDuration(350L);
                this.y.setInterpolator(i83.f);
            }
        }
        b93Var.invalidate();
        h(true);
        if (!z) {
            hk9Var.S0 = true;
            hk9Var.invalidate();
            this.y.setStartDelay(30L);
            this.y.start();
        } else {
            hk9Var.setCustomEmojiReactionsBackground(false);
            ValueAnimator valueAnimator4 = this.y;
            Objects.requireNonNull(valueAnimator4);
            og2 og2Var = new og2(valueAnimator4, (byte) 23);
            vt5.f = this.x;
            vt5.e = true;
            vt5.g = false;
            if (vt5.d) {
                vt5.d = false;
            }
            vt5.c = og2Var;
        }
        HashSet hashSet = vt5.a;
        o03 o03Var = py5.z().p;
        if (((CountDownLatch) o03Var.c) == null) {
            z5 = true;
            o03Var.c = new CountDownLatch(1);
        } else {
            z5 = true;
        }
        vt5.b = z5;
        vt5.e = false;
        vt5.g = false;
    }

    public final void d() {
        if (!this.r) {
            hk9 hk9Var = this.n;
            if (hk9Var != null) {
                ValueAnimator valueAnimator = hk9Var.C0;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                hk9Var.F0 = 0.0f;
                gfa gfaVar = hk9Var.W;
                if (gfaVar != null) {
                    gfaVar.invalidate();
                }
                hk9Var.invalidate();
            }
            w41.e();
            this.r = true;
            cm.w1(this.c);
            c(false);
            if (this.w) {
                e eVar = this.s;
                if (eVar instanceof zw1) {
                    ((zw1) eVar).ma(true, true);
                }
            }
        }
    }

    public final void e() {
        if (!this.r) {
            w41.e();
            this.r = true;
            gfa gfaVar = this.c;
            cm.w1(gfaVar);
            gfaVar.animate().alpha(0.0f).setDuration(150L).setListener(new a93(this, (byte) 1));
            if (this.w) {
                e eVar = this.s;
                if (eVar instanceof zw1) {
                    ((zw1) eVar).ma(true, true);
                }
            }
        }
    }

    public final void f() {
        if (this.z != 5) {
            v18.e().k(v18.m1, 7);
        }
        cm.f3(new w83(this, (byte) 1));
    }

    public final void h(boolean z) {
        int i;
        if (z) {
            i = 2;
        } else {
            i = 0;
        }
        y83 y83Var = this.m;
        y83Var.l0.setLayerType(i, null);
        y83Var.j0.setLayerType(i, null);
        if (this.x) {
            for (int i2 = 0; i2 < Math.min(y83Var.h0.b.getChildCount(), 16); i2++) {
                y83Var.h0.b.getChildAt(i2).setLayerType(i, null);
            }
            return;
        }
        y83Var.i0.setLayerType(i, null);
        y83Var.h0.setLayerType(i, null);
    }

    public final void i() {
        int i = 0;
        while (true) {
            y83 y83Var = this.m;
            fha fhaVar = y83Var.l0;
            fha fhaVar2 = y83Var.l0;
            if (i < fhaVar.getChildCount()) {
                if (fhaVar2.getChildAt(i) instanceof rha) {
                    rha rhaVar = (rha) fhaVar2.getChildAt(i);
                    if (rhaVar.x != null) {
                        rhaVar.b = false;
                        rhaVar.invalidate();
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
        y83 y83Var = this.m;
        float y = y83Var.getY();
        cha chaVar = y83Var.e0;
        float y2 = chaVar.getY() + y;
        fha fhaVar = y83Var.l0;
        int y3 = (int) (fhaVar.getY() + y2);
        ArrayList arrayList = null;
        int i = 0;
        boolean z2 = false;
        while (true) {
            int childCount = fhaVar.getChildCount();
            rectF = this.i;
            hashSet = this.E;
            if (i >= childCount) {
                break;
            }
            View childAt = fhaVar.getChildAt(i);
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
        int y4 = (int) (y83Var.h0.getY() + chaVar.getY() + y83Var.getY());
        for (int i2 = 0; i2 < y83Var.h0.b.getChildCount(); i2++) {
            View childAt2 = y83Var.h0.b.getChildAt(i2);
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
            y83Var.o0.invalidate();
        }
        if (arrayList != null) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new gl(this, arrayList, (byte) 11));
            this.F.add(ofFloat);
            ofFloat.addListener(new px(this, ofFloat, z, (byte) 3));
            if (this.z == 4) {
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(i83.h);
            } else {
                ofFloat.setDuration(350L);
                ofFloat.setInterpolator(new OvershootInterpolator(1.0f));
            }
            ofFloat.start();
        }
    }

    public final void k() {
        if (!this.x) {
            y83 y83Var = this.m;
            y83Var.j0.setAlpha(this.j);
            y83Var.l0.setAlpha(this.j);
            y83Var.m0.setAlpha(this.j);
            y83Var.h0.setAlpha(this.j);
            y83Var.i0.setAlpha(this.j);
        }
    }

    public final void l() {
        float f;
        y83 y83Var = this.m;
        cha chaVar = y83Var.e0;
        cha chaVar2 = y83Var.e0;
        boolean z = this.x;
        b93 b93Var = this.a;
        if (z) {
            f = 0.0f;
        } else {
            f = b93Var.f;
        }
        chaVar.setTranslationX(f);
        chaVar2.setTranslationY(b93Var.h);
        chaVar2.setPivotX(b93Var.r);
        chaVar2.setPivotY(b93Var.s);
        chaVar2.setScaleX(b93Var.n);
        chaVar2.setScaleY(b93Var.n);
    }
}
