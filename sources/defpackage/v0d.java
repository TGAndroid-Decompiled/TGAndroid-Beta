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
public final class v0d {
    public final w22 a;
    public final ViewGroup b;
    public final View c;
    public final eyc d;
    public final xwc e;
    public final TL_wallet.walletTransaction f;
    public final Runnable g;
    public final t0d h;
    public final eyc i;
    public final l0d j = new l0d();
    public final PathInterpolator k = new PathInterpolator(0.3f, 0.0f, 0.8f, 0.15f);
    public final float l;
    public final AnimatorSet m;
    public final RectF n;
    public final RectF o;
    public i8c p;
    public boolean q;
    public boolean r;
    public boolean s;
    public final long t;
    public final s0d u;

    public v0d(ViewGroup viewGroup, View view, eyc eycVar, xwc xwcVar, TL_wallet.walletTransaction wallettransaction, Runnable runnable, w22 w22Var) {
        AnimatorSet animatorSet = new AnimatorSet();
        this.m = animatorSet;
        this.o = new RectF();
        this.t = SystemClock.uptimeMillis();
        this.u = new Runnable(this) {
            public final v0d b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                i8c i8cVar;
                TL_wallet.walletTransaction wallettransaction2;
                byte b = r2;
                v0d v0dVar = this.b;
                switch (b) {
                    case 0:
                        eyc eycVar2 = v0dVar.d;
                        ViewGroup viewGroup2 = v0dVar.b;
                        AnimatorSet animatorSet2 = v0dVar.m;
                        eyc eycVar3 = v0dVar.i;
                        RectF rectF = v0dVar.o;
                        RectF rectF2 = v0dVar.n;
                        if (!v0dVar.s && !v0dVar.r) {
                            v0dVar.e();
                            v0dVar.c(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            xwc xwcVar2 = v0dVar.e;
                            TL_wallet.walletTransaction wallettransaction3 = v0dVar.f;
                            pfc pfcVar = xwcVar2.z0[0];
                            i8c i8cVar2 = null;
                            if (pfcVar != null) {
                                int i = 0;
                                while (true) {
                                    if (i < pfcVar.getChildCount()) {
                                        View childAt = pfcVar.getChildAt(i);
                                        if ((childAt instanceof i8c) && (wallettransaction2 = (i8cVar = (i8c) childAt).W) != null && g8c.j(wallettransaction2, wallettransaction3)) {
                                            i8cVar2 = i8cVar;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                            }
                            if (i8cVar2 != null && i8cVar2.getWidth() > 0) {
                                i8c i8cVar3 = v0dVar.p;
                                if (i8cVar3 != i8cVar2) {
                                    if (i8cVar3 != null) {
                                        i8cVar3.f(false);
                                    }
                                    v0dVar.p = i8cVar2;
                                    i8cVar2.f(true);
                                }
                                eyc pendingDiamond = v0dVar.p.getPendingDiamond();
                                if (v0dVar.q && pendingDiamond != null && pendingDiamond.getWidth() > 0 && !v0dVar.p.isLayoutRequested()) {
                                    rectF.set(v0dVar.d(pendingDiamond));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight()) {
                                        v0dVar.r = true;
                                        eycVar3.c(eycVar2);
                                        eycVar3.setAlpha(1.0f);
                                        eycVar2.setAlpha(0.0f);
                                        v0dVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                }
                            }
                            if (SystemClock.uptimeMillis() - v0dVar.t <= 450 && viewGroup2.isAttachedToWindow()) {
                                v0dVar.h.postOnAnimation(v0dVar.u);
                                return;
                            }
                            v0dVar.r = true;
                            eycVar3.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    default:
                        v0dVar.q = true;
                        return;
                }
            }
        };
        this.a = w22Var;
        this.b = viewGroup;
        this.c = view;
        this.d = eycVar;
        this.l = eycVar.getAlpha();
        this.e = xwcVar;
        this.f = wallettransaction;
        this.g = runnable;
        RectF a = a(eycVar, viewGroup);
        this.n = a;
        t0d t0dVar = new t0d(this, viewGroup.getContext());
        this.h = t0dVar;
        t0dVar.setClipChildren(false);
        t0dVar.setClipToPadding(false);
        t0dVar.setClickable(true);
        eyc eycVar2 = new eyc(60, viewGroup.getContext(), true);
        this.i = eycVar2;
        eycVar2.setContinuousRotation(540.0f);
        eycVar2.c(eycVar);
        eycVar2.setAlpha(0.0f);
        t0dVar.addView(eycVar2, sye.e(60, 60, 51));
        viewGroup.addView(t0dVar, new ViewGroup.LayoutParams(-1, -1));
        c(a.centerX(), a.centerY(), a.width());
        eycVar2.l(new Runnable(this) {
            public final v0d b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                i8c i8cVar;
                TL_wallet.walletTransaction wallettransaction2;
                byte b = r2;
                v0d v0dVar = this.b;
                switch (b) {
                    case 0:
                        eyc eycVar22 = v0dVar.d;
                        ViewGroup viewGroup2 = v0dVar.b;
                        AnimatorSet animatorSet2 = v0dVar.m;
                        eyc eycVar3 = v0dVar.i;
                        RectF rectF = v0dVar.o;
                        RectF rectF2 = v0dVar.n;
                        if (!v0dVar.s && !v0dVar.r) {
                            v0dVar.e();
                            v0dVar.c(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            xwc xwcVar2 = v0dVar.e;
                            TL_wallet.walletTransaction wallettransaction3 = v0dVar.f;
                            pfc pfcVar = xwcVar2.z0[0];
                            i8c i8cVar2 = null;
                            if (pfcVar != null) {
                                int i = 0;
                                while (true) {
                                    if (i < pfcVar.getChildCount()) {
                                        View childAt = pfcVar.getChildAt(i);
                                        if ((childAt instanceof i8c) && (wallettransaction2 = (i8cVar = (i8c) childAt).W) != null && g8c.j(wallettransaction2, wallettransaction3)) {
                                            i8cVar2 = i8cVar;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                            }
                            if (i8cVar2 != null && i8cVar2.getWidth() > 0) {
                                i8c i8cVar3 = v0dVar.p;
                                if (i8cVar3 != i8cVar2) {
                                    if (i8cVar3 != null) {
                                        i8cVar3.f(false);
                                    }
                                    v0dVar.p = i8cVar2;
                                    i8cVar2.f(true);
                                }
                                eyc pendingDiamond = v0dVar.p.getPendingDiamond();
                                if (v0dVar.q && pendingDiamond != null && pendingDiamond.getWidth() > 0 && !v0dVar.p.isLayoutRequested()) {
                                    rectF.set(v0dVar.d(pendingDiamond));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight()) {
                                        v0dVar.r = true;
                                        eycVar3.c(eycVar22);
                                        eycVar3.setAlpha(1.0f);
                                        eycVar22.setAlpha(0.0f);
                                        v0dVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                }
                            }
                            if (SystemClock.uptimeMillis() - v0dVar.t <= 450 && viewGroup2.isAttachedToWindow()) {
                                v0dVar.h.postOnAnimation(v0dVar.u);
                                return;
                            }
                            v0dVar.r = true;
                            eycVar3.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    default:
                        v0dVar.q = true;
                        return;
                }
            }
        });
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(600L);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new s2c(this, (byte) 23));
        animatorSet.playTogether(ofFloat);
        animatorSet.addListener(new u0d(this, w22Var, eycVar));
        xwcVar.W0();
        xwcVar.f1(false);
        wa waVar = xwcVar.a;
        if (waVar != null) {
            waVar.G0();
            xwcVar.a.f3.g1(0, 0);
            pfc pfcVar = xwcVar.z0[0];
            if (pfcVar != null) {
                kfc kfcVar = pfcVar.g3;
                pfcVar.G0();
                kfcVar.O(false);
                for (int i = 0; i < kfcVar.E.size(); i++) {
                    bec G = kfcVar.G(i);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof TL_wallet.walletTransaction) {
                            TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                            int i2 = g8c.b;
                            if ((wallettransaction2 instanceof f8c ? ((f8c) wallettransaction2).a : wallettransaction2) == wallettransaction || c.z0((TL_wallet.walletTransaction) obj, wallettransaction)) {
                                pfcVar.f3.g1(i, 0);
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
        s0d s0dVar = this.u;
        t0d t0dVar = this.h;
        t0dVar.removeCallbacks(s0dVar);
        eyc eycVar = this.i;
        eycVar.l(null);
        i8c i8cVar = this.p;
        if (i8cVar != null && (wallettransaction = i8cVar.W) != null && g8c.j(wallettransaction, this.f)) {
            eyc pendingDiamond = this.p.getPendingDiamond();
            if (pendingDiamond != null) {
                pendingDiamond.c(eycVar);
            }
            this.p.f(false);
            RectF rectF = this.o;
            if (!rectF.isEmpty()) {
                float centerY = (((rectF.centerY() - (Math.min(this.n.centerY(), rectF.centerY()) - ol.M(150.0f))) * 2.0f) / 0.6f) / ol.p;
                i8c i8cVar2 = this.p;
                i8cVar2.d();
                mva mvaVar = new mva(new on4(0.0f));
                i8cVar2.M = mvaVar;
                nva nvaVar = new nva(0.0f);
                nvaVar.a(0.65f);
                nvaVar.b(200.0f);
                mvaVar.m = nvaVar;
                i8cVar2.M.f(0.001f);
                i8cVar2.M.a = Math.max(20.0f, Math.min(36.0f, centerY * 0.04f));
                i8cVar2.M.b(new f20(i8cVar2, (byte) 18));
                i8cVar2.M.h();
            }
        }
        eycVar.setPaused(true);
        t0dVar.removeView(eycVar);
        t0dVar.setClickable(false);
        this.d.setAlpha(this.l);
        w22 w22Var = this.a;
        ViewGroup viewGroup = this.b;
        if (w22Var == null) {
            this.c.setTranslationY(0.0f);
        } else {
            w22Var.V0(1.0f);
            if (this.j.d()) {
                xwc xwcVar = this.e;
                if (xwcVar.getParentLayout() != null) {
                    ViewGroup view = xwcVar.getParentLayout().getView();
                    if (view.isAttachedToWindow()) {
                        int[] iArr = new int[2];
                        int[] iArr2 = new int[2];
                        viewGroup.getLocationOnScreen(iArr);
                        view.getLocationOnScreen(iArr2);
                        viewGroup.removeView(t0dVar);
                        t0dVar.setTranslationX(iArr[0] - iArr2[0]);
                        t0dVar.setTranslationY(iArr[1] - iArr2[1]);
                        view.addView(t0dVar, new ViewGroup.LayoutParams(-1, -1));
                        viewGroup = view;
                    }
                }
            }
        }
        this.g.run();
        ol.e3(new pzc(this, viewGroup, (byte) 1), 650L);
    }

    public final void c(float f, float f2, float f3) {
        float M = ol.M(60.0f);
        t0d t0dVar = this.h;
        float f4 = M / 2.0f;
        eyc eycVar = this.i;
        eycVar.setTranslationX((f - t0dVar.getLeft()) - f4);
        eycVar.setTranslationY((f2 - t0dVar.getTop()) - f4);
        float f5 = f3 / M;
        eycVar.setScaleX(f5);
        eycVar.setScaleY(f5);
    }

    public final RectF d(eyc eycVar) {
        w22 w22Var = this.a;
        ViewGroup viewGroup = this.b;
        if (w22Var == null) {
            return a(eycVar, viewGroup);
        }
        ViewGroup viewGroup2 = (ViewGroup) eycVar.getRootView();
        RectF a = a(eycVar, viewGroup2);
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
        w22 w22Var = this.a;
        eyc eycVar = this.d;
        if (w22Var == null) {
            f(eycVar, this.c, viewGroup, rectF);
        } else if (eycVar.isAttachedToWindow() && eycVar.getRootView() == viewGroup.getRootView()) {
            rectF.set(a(eycVar, viewGroup));
            rectF.offset(0.0f, -w22Var.E1);
        }
    }
}
