package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class o1f {
    public final t42 a;
    public final ViewGroup b;
    public final View c;
    public final vye d;
    public final pxe e;
    public final TL_wallet.walletTransaction f;
    public final Runnable g;
    public final m1f h;
    public final vye i;
    public final e1f j = new e1f();
    public final PathInterpolator k = new PathInterpolator(0.3f, 0.0f, 0.8f, 0.15f);
    public final float l;
    public final AnimatorSet m;
    public final RectF n;
    public final RectF o;
    public m6e p;
    public boolean q;
    public boolean r;
    public boolean s;
    public final long t;
    public final l1f u;

    public o1f(ViewGroup viewGroup, View view, vye vyeVar, pxe pxeVar, TL_wallet.walletTransaction wallettransaction, Runnable runnable, t42 t42Var) {
        AnimatorSet animatorSet = new AnimatorSet();
        this.m = animatorSet;
        this.o = new RectF();
        this.t = SystemClock.uptimeMillis();
        this.u = new Runnable(this) {
            public final o1f b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                m6e m6eVar;
                TL_wallet.walletTransaction wallettransaction2;
                byte b = r2;
                o1f o1fVar = this.b;
                switch (b) {
                    case 0:
                        vye vyeVar2 = o1fVar.d;
                        ViewGroup viewGroup2 = o1fVar.b;
                        AnimatorSet animatorSet2 = o1fVar.m;
                        vye vyeVar3 = o1fVar.i;
                        RectF rectF = o1fVar.o;
                        RectF rectF2 = o1fVar.n;
                        if (!o1fVar.s && !o1fVar.r) {
                            o1fVar.e();
                            o1fVar.c(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            pxe pxeVar2 = o1fVar.e;
                            TL_wallet.walletTransaction wallettransaction3 = o1fVar.f;
                            cee ceeVar = pxeVar2.C0[0];
                            m6e m6eVar2 = null;
                            if (ceeVar != null) {
                                int i = 0;
                                while (true) {
                                    if (i < ceeVar.getChildCount()) {
                                        View childAt = ceeVar.getChildAt(i);
                                        if ((childAt instanceof m6e) && (wallettransaction2 = (m6eVar = (m6e) childAt).c0) != null && k6e.j(wallettransaction2, wallettransaction3)) {
                                            m6eVar2 = m6eVar;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                            }
                            if (m6eVar2 != null && m6eVar2.getWidth() > 0) {
                                m6e m6eVar3 = o1fVar.p;
                                if (m6eVar3 != m6eVar2) {
                                    if (m6eVar3 != null) {
                                        m6eVar3.f(false);
                                    }
                                    o1fVar.p = m6eVar2;
                                    m6eVar2.f(true);
                                }
                                vye pendingDiamond = o1fVar.p.getPendingDiamond();
                                if (o1fVar.q && pendingDiamond != null && pendingDiamond.getWidth() > 0 && !o1fVar.p.isLayoutRequested()) {
                                    rectF.set(o1fVar.d(pendingDiamond));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight()) {
                                        o1fVar.r = true;
                                        vyeVar3.c(vyeVar2);
                                        vyeVar3.setAlpha(1.0f);
                                        vyeVar2.setAlpha(0.0f);
                                        o1fVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                }
                            }
                            if (SystemClock.uptimeMillis() - o1fVar.t <= 450 && viewGroup2.isAttachedToWindow()) {
                                o1fVar.h.postOnAnimation(o1fVar.u);
                                return;
                            }
                            o1fVar.r = true;
                            vyeVar3.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    default:
                        o1fVar.q = true;
                        return;
                }
            }
        };
        this.a = t42Var;
        this.b = viewGroup;
        this.c = view;
        this.d = vyeVar;
        this.l = vyeVar.getAlpha();
        this.e = pxeVar;
        this.f = wallettransaction;
        this.g = runnable;
        RectF a = a(vyeVar, viewGroup);
        this.n = a;
        m1f m1fVar = new m1f(this, viewGroup.getContext());
        this.h = m1fVar;
        m1fVar.setClipChildren(false);
        m1fVar.setClipToPadding(false);
        m1fVar.setClickable(true);
        vye vyeVar2 = new vye(60, viewGroup.getContext(), true);
        this.i = vyeVar2;
        vyeVar2.setContinuousRotation(540.0f);
        vyeVar2.c(vyeVar);
        vyeVar2.setAlpha(0.0f);
        m1fVar.addView(vyeVar2, tzg.e(60, 60, 51));
        viewGroup.addView(m1fVar, new ViewGroup.LayoutParams(-1, -1));
        c(a.centerX(), a.centerY(), a.width());
        vyeVar2.l(new Runnable(this) {
            public final o1f b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                m6e m6eVar;
                TL_wallet.walletTransaction wallettransaction2;
                byte b = r2;
                o1f o1fVar = this.b;
                switch (b) {
                    case 0:
                        vye vyeVar22 = o1fVar.d;
                        ViewGroup viewGroup2 = o1fVar.b;
                        AnimatorSet animatorSet2 = o1fVar.m;
                        vye vyeVar3 = o1fVar.i;
                        RectF rectF = o1fVar.o;
                        RectF rectF2 = o1fVar.n;
                        if (!o1fVar.s && !o1fVar.r) {
                            o1fVar.e();
                            o1fVar.c(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            pxe pxeVar2 = o1fVar.e;
                            TL_wallet.walletTransaction wallettransaction3 = o1fVar.f;
                            cee ceeVar = pxeVar2.C0[0];
                            m6e m6eVar2 = null;
                            if (ceeVar != null) {
                                int i = 0;
                                while (true) {
                                    if (i < ceeVar.getChildCount()) {
                                        View childAt = ceeVar.getChildAt(i);
                                        if ((childAt instanceof m6e) && (wallettransaction2 = (m6eVar = (m6e) childAt).c0) != null && k6e.j(wallettransaction2, wallettransaction3)) {
                                            m6eVar2 = m6eVar;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                            }
                            if (m6eVar2 != null && m6eVar2.getWidth() > 0) {
                                m6e m6eVar3 = o1fVar.p;
                                if (m6eVar3 != m6eVar2) {
                                    if (m6eVar3 != null) {
                                        m6eVar3.f(false);
                                    }
                                    o1fVar.p = m6eVar2;
                                    m6eVar2.f(true);
                                }
                                vye pendingDiamond = o1fVar.p.getPendingDiamond();
                                if (o1fVar.q && pendingDiamond != null && pendingDiamond.getWidth() > 0 && !o1fVar.p.isLayoutRequested()) {
                                    rectF.set(o1fVar.d(pendingDiamond));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight()) {
                                        o1fVar.r = true;
                                        vyeVar3.c(vyeVar22);
                                        vyeVar3.setAlpha(1.0f);
                                        vyeVar22.setAlpha(0.0f);
                                        o1fVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                }
                            }
                            if (SystemClock.uptimeMillis() - o1fVar.t <= 450 && viewGroup2.isAttachedToWindow()) {
                                o1fVar.h.postOnAnimation(o1fVar.u);
                                return;
                            }
                            o1fVar.r = true;
                            vyeVar3.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    default:
                        o1fVar.q = true;
                        return;
                }
            }
        });
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(600L);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new gze(this, (byte) 5));
        animatorSet.playTogether(ofFloat);
        animatorSet.addListener(new n1f(this, t42Var, vyeVar));
        pxeVar.h1();
        pxeVar.q1(false);
        za zaVar = pxeVar.a;
        if (zaVar != null) {
            zaVar.I0();
            pxeVar.a.i3.g1(0, 0);
            cee ceeVar = pxeVar.C0[0];
            if (ceeVar != null) {
                wde wdeVar = ceeVar.j3;
                ceeVar.I0();
                wdeVar.O(false);
                for (int i = 0; i < wdeVar.H.size(); i++) {
                    lce G = wdeVar.G(i);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof TL_wallet.walletTransaction) {
                            TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                            int i2 = k6e.b;
                            if ((wallettransaction2 instanceof j6e ? ((j6e) wallettransaction2).a : wallettransaction2) == wallettransaction || c.D0((TL_wallet.walletTransaction) obj, wallettransaction)) {
                                ceeVar.i3.g1(i, 0);
                                break;
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
        }
        this.h.post(this.u);
    }

    public static RectF a(View view, ViewGroup viewGroup) {
        RectF rectF = new RectF(0.0f, 0.0f, view.getWidth(), view.getHeight());
        while (view != viewGroup) {
            view.getMatrix().mapRect(rectF);
            rectF.offset(view.getLeft(), view.getTop());
            ViewParent parent = view.getParent();
            if (!(parent instanceof View)) {
                break;
            }
            view = (View) parent;
            rectF.offset(-view.getScrollX(), -view.getScrollY());
        }
        return rectF;
    }

    public static void f(View view, View view2, ViewGroup viewGroup, RectF rectF) {
        if (view.isAttachedToWindow() && view.getWidth() > 0 && view.getHeight() > 0) {
            RectF rectF2 = new RectF(0.0f, 0.0f, view.getWidth(), view.getHeight());
            while (view != viewGroup) {
                view.getMatrix().mapRect(rectF2);
                if (view == view2) {
                    rectF2.offset(0.0f, -view2.getTranslationY());
                }
                rectF2.offset(view.getLeft(), view.getTop());
                ViewParent parent = view.getParent();
                if (parent instanceof View) {
                    view = (View) parent;
                    rectF2.offset(-view.getScrollX(), -view.getScrollY());
                } else {
                    return;
                }
            }
            rectF.set(rectF2);
        }
    }

    public final void b() {
        TL_wallet.walletTransaction wallettransaction;
        if (this.s) {
            return;
        }
        this.s = true;
        l1f l1fVar = this.u;
        m1f m1fVar = this.h;
        m1fVar.removeCallbacks(l1fVar);
        vye vyeVar = this.i;
        vyeVar.l(null);
        m6e m6eVar = this.p;
        if (m6eVar != null && (wallettransaction = m6eVar.c0) != null && k6e.j(wallettransaction, this.f)) {
            vye pendingDiamond = this.p.getPendingDiamond();
            if (pendingDiamond != null) {
                pendingDiamond.c(vyeVar);
            }
            this.p.f(false);
            RectF rectF = this.o;
            if (!rectF.isEmpty()) {
                float centerY = (((rectF.centerY() - (Math.min(this.n.centerY(), rectF.centerY()) - an.M(150.0f))) * 2.0f) / 0.6f) / an.p;
                m6e m6eVar2 = this.p;
                m6eVar2.d();
                z8b z8bVar = new z8b(new mt4(0.0f));
                m6eVar2.P = z8bVar;
                a9b a9bVar = new a9b(0.0f);
                a9bVar.a(0.65f);
                a9bVar.b(200.0f);
                z8bVar.m = a9bVar;
                m6eVar2.P.f(0.001f);
                m6eVar2.P.a = Math.max(20.0f, Math.min(36.0f, centerY * 0.04f));
                m6eVar2.P.b(new y30(m6eVar2, (byte) 18));
                m6eVar2.P.h();
            }
        }
        vyeVar.setPaused(true);
        m1fVar.removeView(vyeVar);
        m1fVar.setClickable(false);
        this.d.setAlpha(this.l);
        t42 t42Var = this.a;
        ViewGroup viewGroup = this.b;
        if (t42Var == null) {
            this.c.setTranslationY(0.0f);
        } else {
            t42Var.V0(1.0f);
            if (this.j.d()) {
                pxe pxeVar = this.e;
                if (pxeVar.getParentLayout() != null) {
                    ViewGroup view = pxeVar.getParentLayout().getView();
                    if (view.isAttachedToWindow()) {
                        int[] iArr = new int[2];
                        int[] iArr2 = new int[2];
                        viewGroup.getLocationOnScreen(iArr);
                        view.getLocationOnScreen(iArr2);
                        viewGroup.removeView(m1fVar);
                        m1fVar.setTranslationX(iArr[0] - iArr2[0]);
                        m1fVar.setTranslationY(iArr[1] - iArr2[1]);
                        view.addView(m1fVar, new ViewGroup.LayoutParams(-1, -1));
                        viewGroup = view;
                    }
                }
            }
        }
        this.g.run();
        an.i3(new lse(this, viewGroup, (byte) 25), 650L);
    }

    public final void c(float f, float f2, float f3) {
        float M = an.M(60.0f);
        m1f m1fVar = this.h;
        float f4 = M / 2.0f;
        vye vyeVar = this.i;
        vyeVar.setTranslationX((f - m1fVar.getLeft()) - f4);
        vyeVar.setTranslationY((f2 - m1fVar.getTop()) - f4);
        float f5 = f3 / M;
        vyeVar.setScaleX(f5);
        vyeVar.setScaleY(f5);
    }

    public final RectF d(vye vyeVar) {
        t42 t42Var = this.a;
        ViewGroup viewGroup = this.b;
        if (t42Var == null) {
            return a(vyeVar, viewGroup);
        }
        ViewGroup viewGroup2 = (ViewGroup) vyeVar.getRootView();
        RectF a = a(vyeVar, viewGroup2);
        int[] iArr = new int[2];
        viewGroup2.getLocationOnScreen(iArr);
        a.offset(iArr[0], iArr[1]);
        viewGroup.getLocationOnScreen(iArr);
        a.offset(-iArr[0], -iArr[1]);
        return a;
    }

    public final void e() {
        RectF rectF = this.n;
        ViewGroup viewGroup = this.b;
        t42 t42Var = this.a;
        vye vyeVar = this.d;
        if (t42Var == null) {
            f(vyeVar, this.c, viewGroup, rectF);
        } else if (vyeVar.isAttachedToWindow() && vyeVar.getRootView() == viewGroup.getRootView()) {
            rectF.set(a(vyeVar, viewGroup));
            rectF.offset(0.0f, -t42Var.H1);
        }
    }
}
