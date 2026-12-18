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
public final class rfd {
    public final d42 a;
    public final ViewGroup b;
    public final View c;
    public final add d;
    public final vbd e;
    public final TL_wallet.walletTransaction f;
    public final Runnable g;
    public final pfd h;
    public final add i;
    public final hfd j = new hfd();
    public final PathInterpolator k = new PathInterpolator(0.3f, 0.0f, 0.8f, 0.15f);
    public final float l;
    public final AnimatorSet m;
    public final RectF n;
    public final RectF o;
    public elc p;
    public boolean q;
    public boolean r;
    public boolean s;
    public final long t;
    public final ofd u;

    public rfd(ViewGroup viewGroup, View view, add addVar, vbd vbdVar, TL_wallet.walletTransaction wallettransaction, Runnable runnable, d42 d42Var) {
        AnimatorSet animatorSet = new AnimatorSet();
        this.m = animatorSet;
        this.o = new RectF();
        this.t = SystemClock.uptimeMillis();
        this.u = new Runnable(this) {
            public final rfd b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                elc elcVar;
                TL_wallet.walletTransaction wallettransaction2;
                byte b = r2;
                rfd rfdVar = this.b;
                switch (b) {
                    case 0:
                        add addVar2 = rfdVar.d;
                        ViewGroup viewGroup2 = rfdVar.b;
                        AnimatorSet animatorSet2 = rfdVar.m;
                        add addVar3 = rfdVar.i;
                        RectF rectF = rfdVar.o;
                        RectF rectF2 = rfdVar.n;
                        if (!rfdVar.s && !rfdVar.r) {
                            rfdVar.e();
                            rfdVar.c(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            vbd vbdVar2 = rfdVar.e;
                            TL_wallet.walletTransaction wallettransaction3 = rfdVar.f;
                            qsc qscVar = vbdVar2.C0[0];
                            elc elcVar2 = null;
                            if (qscVar != null) {
                                int i = 0;
                                while (true) {
                                    if (i < qscVar.getChildCount()) {
                                        View childAt = qscVar.getChildAt(i);
                                        if ((childAt instanceof elc) && (wallettransaction2 = (elcVar = (elc) childAt).c0) != null && clc.j(wallettransaction2, wallettransaction3)) {
                                            elcVar2 = elcVar;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                            }
                            if (elcVar2 != null && elcVar2.getWidth() > 0) {
                                elc elcVar3 = rfdVar.p;
                                if (elcVar3 != elcVar2) {
                                    if (elcVar3 != null) {
                                        elcVar3.f(false);
                                    }
                                    rfdVar.p = elcVar2;
                                    elcVar2.f(true);
                                }
                                add pendingDiamond = rfdVar.p.getPendingDiamond();
                                if (rfdVar.q && pendingDiamond != null && pendingDiamond.getWidth() > 0 && !rfdVar.p.isLayoutRequested()) {
                                    rectF.set(rfdVar.d(pendingDiamond));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight()) {
                                        rfdVar.r = true;
                                        addVar3.c(addVar2);
                                        addVar3.setAlpha(1.0f);
                                        addVar2.setAlpha(0.0f);
                                        rfdVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                }
                            }
                            if (SystemClock.uptimeMillis() - rfdVar.t <= 450 && viewGroup2.isAttachedToWindow()) {
                                rfdVar.h.postOnAnimation(rfdVar.u);
                                return;
                            }
                            rfdVar.r = true;
                            addVar3.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    default:
                        rfdVar.q = true;
                        return;
                }
            }
        };
        this.a = d42Var;
        this.b = viewGroup;
        this.c = view;
        this.d = addVar;
        this.l = addVar.getAlpha();
        this.e = vbdVar;
        this.f = wallettransaction;
        this.g = runnable;
        RectF a = a(addVar, viewGroup);
        this.n = a;
        pfd pfdVar = new pfd(this, viewGroup.getContext());
        this.h = pfdVar;
        pfdVar.setClipChildren(false);
        pfdVar.setClipToPadding(false);
        pfdVar.setClickable(true);
        add addVar2 = new add(60, viewGroup.getContext(), true);
        this.i = addVar2;
        addVar2.setContinuousRotation(540.0f);
        addVar2.c(addVar);
        addVar2.setAlpha(0.0f);
        pfdVar.addView(addVar2, zdf.e(60, 60, 51));
        viewGroup.addView(pfdVar, new ViewGroup.LayoutParams(-1, -1));
        c(a.centerX(), a.centerY(), a.width());
        addVar2.l(new Runnable(this) {
            public final rfd b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                elc elcVar;
                TL_wallet.walletTransaction wallettransaction2;
                byte b = r2;
                rfd rfdVar = this.b;
                switch (b) {
                    case 0:
                        add addVar22 = rfdVar.d;
                        ViewGroup viewGroup2 = rfdVar.b;
                        AnimatorSet animatorSet2 = rfdVar.m;
                        add addVar3 = rfdVar.i;
                        RectF rectF = rfdVar.o;
                        RectF rectF2 = rfdVar.n;
                        if (!rfdVar.s && !rfdVar.r) {
                            rfdVar.e();
                            rfdVar.c(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            vbd vbdVar2 = rfdVar.e;
                            TL_wallet.walletTransaction wallettransaction3 = rfdVar.f;
                            qsc qscVar = vbdVar2.C0[0];
                            elc elcVar2 = null;
                            if (qscVar != null) {
                                int i = 0;
                                while (true) {
                                    if (i < qscVar.getChildCount()) {
                                        View childAt = qscVar.getChildAt(i);
                                        if ((childAt instanceof elc) && (wallettransaction2 = (elcVar = (elc) childAt).c0) != null && clc.j(wallettransaction2, wallettransaction3)) {
                                            elcVar2 = elcVar;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                            }
                            if (elcVar2 != null && elcVar2.getWidth() > 0) {
                                elc elcVar3 = rfdVar.p;
                                if (elcVar3 != elcVar2) {
                                    if (elcVar3 != null) {
                                        elcVar3.f(false);
                                    }
                                    rfdVar.p = elcVar2;
                                    elcVar2.f(true);
                                }
                                add pendingDiamond = rfdVar.p.getPendingDiamond();
                                if (rfdVar.q && pendingDiamond != null && pendingDiamond.getWidth() > 0 && !rfdVar.p.isLayoutRequested()) {
                                    rectF.set(rfdVar.d(pendingDiamond));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight()) {
                                        rfdVar.r = true;
                                        addVar3.c(addVar22);
                                        addVar3.setAlpha(1.0f);
                                        addVar22.setAlpha(0.0f);
                                        rfdVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                }
                            }
                            if (SystemClock.uptimeMillis() - rfdVar.t <= 450 && viewGroup2.isAttachedToWindow()) {
                                rfdVar.h.postOnAnimation(rfdVar.u);
                                return;
                            }
                            rfdVar.r = true;
                            addVar3.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    default:
                        rfdVar.q = true;
                        return;
                }
            }
        });
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(600L);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new oed(this, (byte) 3));
        animatorSet.playTogether(ofFloat);
        animatorSet.addListener(new qfd(this, d42Var, addVar));
        vbdVar.e1();
        vbdVar.n1(false);
        za zaVar = vbdVar.a;
        if (zaVar != null) {
            zaVar.I0();
            vbdVar.a.j3.g1(0, 0);
            qsc qscVar = vbdVar.C0[0];
            if (qscVar != null) {
                ksc kscVar = qscVar.k3;
                qscVar.I0();
                kscVar.O(false);
                for (int i = 0; i < kscVar.H.size(); i++) {
                    zqc G = kscVar.G(i);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof TL_wallet.walletTransaction) {
                            TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                            int i2 = clc.b;
                            if ((wallettransaction2 instanceof blc ? ((blc) wallettransaction2).a : wallettransaction2) == wallettransaction || c.A0((TL_wallet.walletTransaction) obj, wallettransaction)) {
                                qscVar.j3.g1(i, 0);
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
        ofd ofdVar = this.u;
        pfd pfdVar = this.h;
        pfdVar.removeCallbacks(ofdVar);
        add addVar = this.i;
        addVar.l(null);
        elc elcVar = this.p;
        if (elcVar != null && (wallettransaction = elcVar.c0) != null && clc.j(wallettransaction, this.f)) {
            add pendingDiamond = this.p.getPendingDiamond();
            if (pendingDiamond != null) {
                pendingDiamond.c(addVar);
            }
            this.p.f(false);
            RectF rectF = this.o;
            if (!rectF.isEmpty()) {
                float centerY = (((rectF.centerY() - (Math.min(this.n.centerY(), rectF.centerY()) - cm.M(150.0f))) * 2.0f) / 0.6f) / cm.p;
                elc elcVar2 = this.p;
                elcVar2.d();
                j7b j7bVar = new j7b(new ns4(0.0f));
                elcVar2.P = j7bVar;
                k7b k7bVar = new k7b(0.0f);
                k7bVar.a(0.65f);
                k7bVar.b(200.0f);
                j7bVar.m = k7bVar;
                elcVar2.P.f(0.001f);
                elcVar2.P.a = Math.max(20.0f, Math.min(36.0f, centerY * 0.04f));
                elcVar2.P.b(new z20(elcVar2, (byte) 18));
                elcVar2.P.h();
            }
        }
        addVar.setPaused(true);
        pfdVar.removeView(addVar);
        pfdVar.setClickable(false);
        this.d.setAlpha(this.l);
        d42 d42Var = this.a;
        ViewGroup viewGroup = this.b;
        if (d42Var == null) {
            this.c.setTranslationY(0.0f);
        } else {
            d42Var.V0(1.0f);
            if (this.j.d()) {
                vbd vbdVar = this.e;
                if (vbdVar.getParentLayout() != null) {
                    ViewGroup view = vbdVar.getParentLayout().getView();
                    if (view.isAttachedToWindow()) {
                        int[] iArr = new int[2];
                        int[] iArr2 = new int[2];
                        viewGroup.getLocationOnScreen(iArr);
                        view.getLocationOnScreen(iArr2);
                        viewGroup.removeView(pfdVar);
                        pfdVar.setTranslationX(iArr[0] - iArr2[0]);
                        pfdVar.setTranslationY(iArr[1] - iArr2[1]);
                        view.addView(pfdVar, new ViewGroup.LayoutParams(-1, -1));
                        viewGroup = view;
                    }
                }
            }
        }
        this.g.run();
        cm.g3(new mad(this, viewGroup, (byte) 14), 650L);
    }

    public final void c(float f, float f2, float f3) {
        float M = cm.M(60.0f);
        pfd pfdVar = this.h;
        float f4 = M / 2.0f;
        add addVar = this.i;
        addVar.setTranslationX((f - pfdVar.getLeft()) - f4);
        addVar.setTranslationY((f2 - pfdVar.getTop()) - f4);
        float f5 = f3 / M;
        addVar.setScaleX(f5);
        addVar.setScaleY(f5);
    }

    public final RectF d(add addVar) {
        d42 d42Var = this.a;
        ViewGroup viewGroup = this.b;
        if (d42Var == null) {
            return a(addVar, viewGroup);
        }
        ViewGroup viewGroup2 = (ViewGroup) addVar.getRootView();
        RectF a = a(addVar, viewGroup2);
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
        d42 d42Var = this.a;
        add addVar = this.d;
        if (d42Var == null) {
            f(addVar, this.c, viewGroup, rectF);
        } else if (addVar.isAttachedToWindow() && addVar.getRootView() == viewGroup.getRootView()) {
            rectF.set(a(addVar, viewGroup));
            rectF.offset(0.0f, -d42Var.H1);
        }
    }
}
