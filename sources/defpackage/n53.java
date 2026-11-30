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
    public jl0 A;
    public boolean D;
    public final m53 a;
    public final WindowManager b;
    public final st c;
    public final boolean d;
    public float e;
    public float g;
    public float h;
    public float j;
    public boolean k;
    public boolean l;
    public final j53 m;
    public final q69 n;
    public final ArrayList p;
    public om8 q;
    public boolean r;
    public final e s;
    public final kqb t;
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
    public final on C = new on(null);
    public final HashSet E = new HashSet();
    public final ArrayList F = new ArrayList();
    public int G = 0;

    public n53(int i, e eVar, ArrayList arrayList, HashSet hashSet, q69 q69Var, kqb kqbVar, boolean z) {
        Context context;
        boolean z2;
        boolean z3;
        int i2;
        this.z = i;
        this.p = arrayList;
        this.s = eVar;
        this.t = kqbVar;
        if (eVar != null) {
            context = eVar.getContext();
        } else {
            context = q69Var.getContext();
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
        m53 m53Var = new m53(this, context2);
        this.a = m53Var;
        boolean z4 = z2;
        int windowType = q69Var.getWindowType();
        if (i != 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        j53 j53Var = new j53(this, eVar, context2, windowType, z3, kqbVar, q69Var, eVar);
        this.m = j53Var;
        j53Var.setOutlineProvider(new k53(this));
        j53Var.setClipToOutline(true);
        boolean z5 = q69Var.h1;
        boolean z6 = q69Var.i1;
        if (j53Var.M1 != z5) {
            j53Var.M1 = z5;
            j53Var.N1 = z6;
            v2a v2aVar = j53Var.i0;
            if (v2aVar != null) {
                v2aVar.invalidate();
            }
            l2a l2aVar = j53Var.j0;
            if (l2aVar != null) {
                l2aVar.invalidate();
            }
        }
        j53Var.setOnLongPressedListener(new wj6(q69Var, (byte) 22));
        int i3 = 16;
        j53Var.setOnRecentClearedListener(new cdf((byte) 16));
        j53Var.setRecentReactions(arrayList);
        j53Var.setSelectedReactions(hashSet);
        j53Var.setDrawBackground(false);
        j53Var.r(null);
        m53Var.addView(j53Var, que.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        if (i == 5) {
            m53Var.setClipChildren(false);
            m53Var.setClipToPadding(false);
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
        stVar.addView(m53Var, que.d(-1, -1.0f, i4, f, f, f, 16.0f));
        stVar.setClipChildren(false);
        if (i == 1 || (q69Var.getDelegate() != null && q69Var.getDelegate().n())) {
            j53Var.setBackgroundDelegate(new w72(this, q69Var, (byte) 15));
        }
        if (z4) {
            ((ViewGroup) q69Var.getParent()).addView(stVar);
        } else {
            WindowManager.LayoutParams b = b(false);
            WindowManager windowManager = gl.X(context2).getWindowManager();
            this.b = windowManager;
            gl.t3(windowManager, stVar, b);
            windowManager.addView(stVar, b);
        }
        this.n = q69Var;
        q69Var.setOnSwitchedToLoopView(new h53(this, (byte) 0));
        q69Var.d1 = true;
        q69Var.invalidate();
        gl.e3(new kv2(this, q69Var, (byte) 22), 50L);
        if (i != 5) {
            ep7.e().k(ep7.j1, 7);
        }
    }

    public static void g(View view, float f) {
        if (view instanceof h3a) {
            ((h3a) view).setAnimatedScale(f);
        } else if (view instanceof dz3) {
            view.setScaleX(f);
            view.setScaleY(f);
        }
    }

    public final void a(boolean z) {
        View view;
        if (this.F.isEmpty()) {
            h(false);
            qj5.a();
            this.C.e();
            j53 j53Var = this.m;
            j53Var.setEnterAnimationInProgress(false);
            v2a v2aVar = j53Var.i0;
            if (z) {
                j53Var.e0.m(false);
                v2aVar.invalidate();
                v2aVar.k1();
                j53Var.g0.a();
                j53Var.sendAccessibilityEvent(32);
                q69 q69Var = this.n;
                q69Var.setImportantForAccessibility(4);
                int i = 0;
                while (true) {
                    if (i < v2aVar.getChildCount()) {
                        if (v2aVar.getChildAt(i) instanceof h3a) {
                            view = v2aVar.getChildAt(i);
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
                if (q69Var.getPullingLeftProgress() > 0.0f) {
                    q69Var.P0 = false;
                    ValueAnimator valueAnimator = q69Var.z0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    q69Var.C0 = 0.0f;
                    st stVar = q69Var.T;
                    if (stVar != null) {
                        stVar.invalidate();
                    }
                    q69Var.invalidate();
                } else {
                    q69Var.P0 = true;
                    ValueAnimator valueAnimator2 = q69Var.z0;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    q69Var.C0 = 0.0f;
                    st stVar2 = q69Var.T;
                    if (stVar2 != null) {
                        stVar2.invalidate();
                    }
                    q69Var.invalidate();
                }
                l2a l2aVar = j53Var.j0;
                for (int i2 = 0; i2 < v2aVar.i3.size(); i2++) {
                    z2a z2aVar = (z2a) v2aVar.i3.get(i2);
                    for (int i3 = 0; i3 < z2aVar.P.size(); i3++) {
                        if (((h3a) z2aVar.P.get(i3)).b) {
                            ((h3a) z2aVar.P.get(i3)).b = false;
                            ((h3a) z2aVar.P.get(i3)).invalidate();
                            z2aVar.k();
                        }
                    }
                }
                v2aVar.invalidate();
                for (int i4 = 0; i4 < l2aVar.i3.size(); i4++) {
                    z2a z2aVar2 = (z2a) l2aVar.i3.get(i4);
                    for (int i5 = 0; i5 < z2aVar2.P.size(); i5++) {
                        if (((h3a) z2aVar2.P.get(i5)).b) {
                            ((h3a) z2aVar2.P.get(i5)).b = false;
                            ((h3a) z2aVar2.P.get(i5)).invalidate();
                            z2aVar2.k();
                        }
                    }
                }
                l2aVar.invalidate();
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
        st stVar = this.c;
        int[] iArr = this.B;
        m53 m53Var = this.a;
        RectF rectF = this.f;
        q69 q69Var = this.n;
        rectF.set(q69Var.x);
        this.e = q69Var.E;
        int[] iArr2 = new int[2];
        if (z) {
            q69Var.getLocationOnScreen(iArr);
        }
        stVar.getLocationOnScreen(iArr2);
        int M = ((iArr[1] - iArr2[1]) - gl.M(44.0f)) - gl.M(52.0f);
        if (j53Var.P0) {
            i = gl.M(26.0f);
        } else {
            i = 0;
        }
        float topOffset = q69Var.getTopOffset() + (M - i);
        if (q69Var.G0) {
            topOffset = (iArr[1] - iArr2[1]) - gl.M(12.0f);
        }
        if (m53Var.getMeasuredHeight() + topOffset > stVar.getMeasuredHeight() - gl.M(32.0f)) {
            topOffset = (stVar.getMeasuredHeight() - gl.M(32.0f)) - m53Var.getMeasuredHeight();
        }
        if (topOffset < gl.M(16.0f)) {
            topOffset = gl.M(16.0f);
        }
        float f = 0.0f;
        if (b == 5) {
            topOffset = Math.min(topOffset, 0.0f);
        }
        if (b == 1) {
            r18 = 1;
            m53Var.setTranslationX(((stVar.getMeasuredWidth() - m53Var.getMeasuredWidth()) / 2.0f) - gl.M(16.0f));
        } else {
            boolean z6 = true;
            if (b != 2 && b != 4) {
                m53Var.setTranslationX((iArr[0] - iArr2[0]) - gl.M(2.0f));
                r18 = z6;
            } else {
                m53Var.setTranslationX((iArr[0] - iArr2[0]) - gl.M(18.0f));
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
        q69Var.setCustomEmojiEnterProgress(this.j);
        if (z) {
            if (kha.o() >= 2 && l96.e(8200)) {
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
        gz3 gz3Var = j53Var.e0;
        if (z && this.x) {
            z4 = true;
        } else {
            z4 = false;
        }
        gz3Var.m(z4);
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
            this.y.setInterpolator(t43.h);
        } else {
            boolean z7 = this.x;
            ValueAnimator valueAnimator3 = this.y;
            if (z7) {
                valueAnimator3.setDuration(450L);
                b00.o(0.5f, this.y);
            } else {
                valueAnimator3.setDuration(350L);
                this.y.setInterpolator(t43.f);
            }
        }
        m53Var.invalidate();
        h(true);
        if (!z) {
            q69Var.P0 = true;
            q69Var.invalidate();
            this.y.setStartDelay(30L);
            this.y.start();
        } else {
            q69Var.setCustomEmojiReactionsBackground(false);
            ValueAnimator valueAnimator4 = this.y;
            Objects.requireNonNull(valueAnimator4);
            ee2 ee2Var = new ee2(valueAnimator4, (byte) 22);
            qj5.f = this.x;
            qj5.e = true;
            qj5.g = false;
            if (qj5.d) {
                qj5.d = false;
            }
            qj5.c = ee2Var;
        }
        HashSet hashSet = qj5.a;
        bx2 bx2Var = ho5.z().p;
        if (((CountDownLatch) bx2Var.c) == null) {
            z5 = true;
            bx2Var.c = new CountDownLatch(1);
        } else {
            z5 = true;
        }
        qj5.b = z5;
        qj5.e = false;
        qj5.g = false;
    }

    public final void d() {
        if (!this.r) {
            q69 q69Var = this.n;
            if (q69Var != null) {
                ValueAnimator valueAnimator = q69Var.z0;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                q69Var.C0 = 0.0f;
                st stVar = q69Var.T;
                if (stVar != null) {
                    stVar.invalidate();
                }
                q69Var.invalidate();
            }
            w21.e();
            this.r = true;
            gl.u1(this.c);
            c(false);
            if (this.w) {
                e eVar = this.s;
                if (eVar instanceof cv1) {
                    ((cv1) eVar).ia(true, true);
                }
            }
        }
    }

    public final void e() {
        if (!this.r) {
            w21.e();
            this.r = true;
            st stVar = this.c;
            gl.u1(stVar);
            stVar.animate().alpha(0.0f).setDuration(150L).setListener(new l53(this, (byte) 1));
            if (this.w) {
                e eVar = this.s;
                if (eVar instanceof cv1) {
                    ((cv1) eVar).ia(true, true);
                }
            }
        }
    }

    public final void f() {
        if (this.z != 5) {
            ep7.e().k(ep7.k1, 7);
        }
        gl.d3(new h53(this, (byte) 1));
    }

    public final void h(boolean z) {
        int i;
        if (z) {
            i = 2;
        } else {
            i = 0;
        }
        j53 j53Var = this.m;
        j53Var.i0.setLayerType(i, null);
        j53Var.g0.setLayerType(i, null);
        if (this.x) {
            for (int i2 = 0; i2 < Math.min(j53Var.e0.b.getChildCount(), 16); i2++) {
                j53Var.e0.b.getChildAt(i2).setLayerType(i, null);
            }
            return;
        }
        j53Var.f0.setLayerType(i, null);
        j53Var.e0.setLayerType(i, null);
    }

    public final void i() {
        int i = 0;
        while (true) {
            j53 j53Var = this.m;
            v2a v2aVar = j53Var.i0;
            v2a v2aVar2 = j53Var.i0;
            if (i < v2aVar.getChildCount()) {
                if (v2aVar2.getChildAt(i) instanceof h3a) {
                    h3a h3aVar = (h3a) v2aVar2.getChildAt(i);
                    if (h3aVar.y != null) {
                        h3aVar.b = false;
                        h3aVar.invalidate();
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
        s2a s2aVar = j53Var.b0;
        float y2 = s2aVar.getY() + y;
        v2a v2aVar = j53Var.i0;
        int y3 = (int) (v2aVar.getY() + y2);
        ArrayList arrayList = null;
        int i = 0;
        boolean z2 = false;
        while (true) {
            int childCount = v2aVar.getChildCount();
            rectF = this.i;
            hashSet = this.E;
            if (i >= childCount) {
                break;
            }
            View childAt = v2aVar.getChildAt(i);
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
        int y4 = (int) (j53Var.e0.getY() + s2aVar.getY() + j53Var.getY());
        for (int i2 = 0; i2 < j53Var.e0.b.getChildCount(); i2++) {
            View childAt2 = j53Var.e0.b.getChildAt(i2);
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
            j53Var.l0.invalidate();
        }
        if (arrayList != null) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new kk(this, arrayList, (byte) 10));
            this.F.add(ofFloat);
            ofFloat.addListener(new qw(this, ofFloat, z, (byte) 3));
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
            j53Var.g0.setAlpha(this.j);
            j53Var.i0.setAlpha(this.j);
            j53Var.j0.setAlpha(this.j);
            j53Var.e0.setAlpha(this.j);
            j53Var.f0.setAlpha(this.j);
        }
    }

    public final void l() {
        float f;
        j53 j53Var = this.m;
        s2a s2aVar = j53Var.b0;
        s2a s2aVar2 = j53Var.b0;
        boolean z = this.x;
        m53 m53Var = this.a;
        if (z) {
            f = 0.0f;
        } else {
            f = m53Var.f;
        }
        s2aVar.setTranslationX(f);
        s2aVar2.setTranslationY(m53Var.h);
        s2aVar2.setPivotX(m53Var.r);
        s2aVar2.setPivotY(m53Var.s);
        s2aVar2.setScaleX(m53Var.n);
        s2aVar2.setScaleY(m53Var.n);
    }
}
