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
public final class q8d {
    public final u22 a;
    public final ViewGroup b;
    public final View c;
    public final y5d d;
    public final s4d e;
    public final TL_wallet.walletTransaction f;
    public final Runnable g;
    public final o8d h;
    public final y5d i;
    public final g8d j = new g8d();
    public final PathInterpolator k = new PathInterpolator(0.3f, 0.0f, 0.8f, 0.15f);
    public final float l;
    public final AnimatorSet m;
    public final RectF n;
    public final RectF o;
    public jfc p;
    public boolean q;
    public boolean r;
    public boolean s;
    public final long t;
    public final n8d u;

    public q8d(ViewGroup viewGroup, View view, y5d y5dVar, s4d s4dVar, TL_wallet.walletTransaction wallettransaction, Runnable runnable, u22 u22Var) {
        AnimatorSet animatorSet = new AnimatorSet();
        this.m = animatorSet;
        this.o = new RectF();
        this.t = SystemClock.uptimeMillis();
        this.u = new Runnable(this) {
            public final q8d b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                jfc jfcVar;
                TL_wallet.walletTransaction wallettransaction2;
                byte b = r2;
                q8d q8dVar = this.b;
                switch (b) {
                    case 0:
                        y5d y5dVar2 = q8dVar.d;
                        ViewGroup viewGroup2 = q8dVar.b;
                        AnimatorSet animatorSet2 = q8dVar.m;
                        y5d y5dVar3 = q8dVar.i;
                        RectF rectF = q8dVar.o;
                        RectF rectF2 = q8dVar.n;
                        if (!q8dVar.s && !q8dVar.r) {
                            q8dVar.e();
                            q8dVar.c(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            s4d s4dVar2 = q8dVar.e;
                            TL_wallet.walletTransaction wallettransaction3 = q8dVar.f;
                            pmc pmcVar = s4dVar2.z0[0];
                            jfc jfcVar2 = null;
                            if (pmcVar != null) {
                                int i = 0;
                                while (true) {
                                    if (i < pmcVar.getChildCount()) {
                                        View childAt = pmcVar.getChildAt(i);
                                        if ((childAt instanceof jfc) && (wallettransaction2 = (jfcVar = (jfc) childAt).W) != null && hfc.j(wallettransaction2, wallettransaction3)) {
                                            jfcVar2 = jfcVar;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                            }
                            if (jfcVar2 != null && jfcVar2.getWidth() > 0) {
                                jfc jfcVar3 = q8dVar.p;
                                if (jfcVar3 != jfcVar2) {
                                    if (jfcVar3 != null) {
                                        jfcVar3.f(false);
                                    }
                                    q8dVar.p = jfcVar2;
                                    jfcVar2.f(true);
                                }
                                y5d pendingDiamond = q8dVar.p.getPendingDiamond();
                                if (q8dVar.q && pendingDiamond != null && pendingDiamond.getWidth() > 0 && !q8dVar.p.isLayoutRequested()) {
                                    rectF.set(q8dVar.d(pendingDiamond));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight()) {
                                        q8dVar.r = true;
                                        y5dVar3.c(y5dVar2);
                                        y5dVar3.setAlpha(1.0f);
                                        y5dVar2.setAlpha(0.0f);
                                        q8dVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                }
                            }
                            if (SystemClock.uptimeMillis() - q8dVar.t <= 450 && viewGroup2.isAttachedToWindow()) {
                                q8dVar.h.postOnAnimation(q8dVar.u);
                                return;
                            }
                            q8dVar.r = true;
                            y5dVar3.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    default:
                        q8dVar.q = true;
                        return;
                }
            }
        };
        this.a = u22Var;
        this.b = viewGroup;
        this.c = view;
        this.d = y5dVar;
        this.l = y5dVar.getAlpha();
        this.e = s4dVar;
        this.f = wallettransaction;
        this.g = runnable;
        RectF a = a(y5dVar, viewGroup);
        this.n = a;
        o8d o8dVar = new o8d(this, viewGroup.getContext());
        this.h = o8dVar;
        o8dVar.setClipChildren(false);
        o8dVar.setClipToPadding(false);
        o8dVar.setClickable(true);
        y5d y5dVar2 = new y5d(60, viewGroup.getContext(), true);
        this.i = y5dVar2;
        y5dVar2.setContinuousRotation(540.0f);
        y5dVar2.c(y5dVar);
        y5dVar2.setAlpha(0.0f);
        o8dVar.addView(y5dVar2, n6f.e(60, 60, 51));
        viewGroup.addView(o8dVar, new ViewGroup.LayoutParams(-1, -1));
        c(a.centerX(), a.centerY(), a.width());
        y5dVar2.l(new Runnable(this) {
            public final q8d b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                jfc jfcVar;
                TL_wallet.walletTransaction wallettransaction2;
                byte b = r2;
                q8d q8dVar = this.b;
                switch (b) {
                    case 0:
                        y5d y5dVar22 = q8dVar.d;
                        ViewGroup viewGroup2 = q8dVar.b;
                        AnimatorSet animatorSet2 = q8dVar.m;
                        y5d y5dVar3 = q8dVar.i;
                        RectF rectF = q8dVar.o;
                        RectF rectF2 = q8dVar.n;
                        if (!q8dVar.s && !q8dVar.r) {
                            q8dVar.e();
                            q8dVar.c(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            s4d s4dVar2 = q8dVar.e;
                            TL_wallet.walletTransaction wallettransaction3 = q8dVar.f;
                            pmc pmcVar = s4dVar2.z0[0];
                            jfc jfcVar2 = null;
                            if (pmcVar != null) {
                                int i = 0;
                                while (true) {
                                    if (i < pmcVar.getChildCount()) {
                                        View childAt = pmcVar.getChildAt(i);
                                        if ((childAt instanceof jfc) && (wallettransaction2 = (jfcVar = (jfc) childAt).W) != null && hfc.j(wallettransaction2, wallettransaction3)) {
                                            jfcVar2 = jfcVar;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                            }
                            if (jfcVar2 != null && jfcVar2.getWidth() > 0) {
                                jfc jfcVar3 = q8dVar.p;
                                if (jfcVar3 != jfcVar2) {
                                    if (jfcVar3 != null) {
                                        jfcVar3.f(false);
                                    }
                                    q8dVar.p = jfcVar2;
                                    jfcVar2.f(true);
                                }
                                y5d pendingDiamond = q8dVar.p.getPendingDiamond();
                                if (q8dVar.q && pendingDiamond != null && pendingDiamond.getWidth() > 0 && !q8dVar.p.isLayoutRequested()) {
                                    rectF.set(q8dVar.d(pendingDiamond));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight()) {
                                        q8dVar.r = true;
                                        y5dVar3.c(y5dVar22);
                                        y5dVar3.setAlpha(1.0f);
                                        y5dVar22.setAlpha(0.0f);
                                        q8dVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                }
                            }
                            if (SystemClock.uptimeMillis() - q8dVar.t <= 450 && viewGroup2.isAttachedToWindow()) {
                                q8dVar.h.postOnAnimation(q8dVar.u);
                                return;
                            }
                            q8dVar.r = true;
                            y5dVar3.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    default:
                        q8dVar.q = true;
                        return;
                }
            }
        });
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(600L);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new p7d(this, (byte) 2));
        animatorSet.playTogether(ofFloat);
        animatorSet.addListener(new p8d(this, u22Var, y5dVar));
        s4dVar.X0();
        s4dVar.g1(false);
        za zaVar = s4dVar.a;
        if (zaVar != null) {
            zaVar.I0();
            s4dVar.a.f3.g1(0, 0);
            pmc pmcVar = s4dVar.z0[0];
            if (pmcVar != null) {
                jmc jmcVar = pmcVar.g3;
                pmcVar.I0();
                jmcVar.O(false);
                for (int i = 0; i < jmcVar.E.size(); i++) {
                    ykc G = jmcVar.G(i);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof TL_wallet.walletTransaction) {
                            TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                            int i2 = hfc.b;
                            if ((wallettransaction2 instanceof gfc ? ((gfc) wallettransaction2).a : wallettransaction2) == wallettransaction || c.D0((TL_wallet.walletTransaction) obj, wallettransaction)) {
                                pmcVar.f3.g1(i, 0);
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
        n8d n8dVar = this.u;
        o8d o8dVar = this.h;
        o8dVar.removeCallbacks(n8dVar);
        y5d y5dVar = this.i;
        y5dVar.l(null);
        jfc jfcVar = this.p;
        if (jfcVar != null && (wallettransaction = jfcVar.W) != null && hfc.j(wallettransaction, this.f)) {
            y5d pendingDiamond = this.p.getPendingDiamond();
            if (pendingDiamond != null) {
                pendingDiamond.c(y5dVar);
            }
            this.p.f(false);
            RectF rectF = this.o;
            if (!rectF.isEmpty()) {
                float centerY = (((rectF.centerY() - (Math.min(this.n.centerY(), rectF.centerY()) - bm.M(150.0f))) * 2.0f) / 0.6f) / bm.p;
                jfc jfcVar2 = this.p;
                jfcVar2.d();
                l1b l1bVar = new l1b(new to4(0.0f));
                jfcVar2.M = l1bVar;
                m1b m1bVar = new m1b(0.0f);
                m1bVar.a(0.65f);
                m1bVar.b(200.0f);
                l1bVar.m = m1bVar;
                jfcVar2.M.f(0.001f);
                jfcVar2.M.a = Math.max(20.0f, Math.min(36.0f, centerY * 0.04f));
                jfcVar2.M.b(new p20(jfcVar2, (byte) 18));
                jfcVar2.M.h();
            }
        }
        y5dVar.setPaused(true);
        o8dVar.removeView(y5dVar);
        o8dVar.setClickable(false);
        this.d.setAlpha(this.l);
        u22 u22Var = this.a;
        ViewGroup viewGroup = this.b;
        if (u22Var == null) {
            this.c.setTranslationY(0.0f);
        } else {
            u22Var.V0(1.0f);
            if (this.j.d()) {
                s4d s4dVar = this.e;
                if (s4dVar.getParentLayout() != null) {
                    ViewGroup view = s4dVar.getParentLayout().getView();
                    if (view.isAttachedToWindow()) {
                        int[] iArr = new int[2];
                        int[] iArr2 = new int[2];
                        viewGroup.getLocationOnScreen(iArr);
                        view.getLocationOnScreen(iArr2);
                        viewGroup.removeView(o8dVar);
                        o8dVar.setTranslationX(iArr[0] - iArr2[0]);
                        o8dVar.setTranslationY(iArr[1] - iArr2[1]);
                        view.addView(o8dVar, new ViewGroup.LayoutParams(-1, -1));
                        viewGroup = view;
                    }
                }
            }
        }
        this.g.run();
        bm.h3(new c5d(this, viewGroup, (byte) 9), 650L);
    }

    public final void c(float f, float f2, float f3) {
        float M = bm.M(60.0f);
        o8d o8dVar = this.h;
        float f4 = M / 2.0f;
        y5d y5dVar = this.i;
        y5dVar.setTranslationX((f - o8dVar.getLeft()) - f4);
        y5dVar.setTranslationY((f2 - o8dVar.getTop()) - f4);
        float f5 = f3 / M;
        y5dVar.setScaleX(f5);
        y5dVar.setScaleY(f5);
    }

    public final RectF d(y5d y5dVar) {
        u22 u22Var = this.a;
        ViewGroup viewGroup = this.b;
        if (u22Var == null) {
            return a(y5dVar, viewGroup);
        }
        ViewGroup viewGroup2 = (ViewGroup) y5dVar.getRootView();
        RectF a = a(y5dVar, viewGroup2);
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
        u22 u22Var = this.a;
        y5d y5dVar = this.d;
        if (u22Var == null) {
            f(y5dVar, this.c, viewGroup, rectF);
        } else if (y5dVar.isAttachedToWindow() && y5dVar.getRootView() == viewGroup.getRootView()) {
            rectF.set(a(y5dVar, viewGroup));
            rectF.offset(0.0f, -u22Var.E1);
        }
    }
}
