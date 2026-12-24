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
public final class gid {
    public final a52 a;
    public final ViewGroup b;
    public final View c;
    public final ofd d;
    public final ied e;
    public final TL_wallet.walletTransaction f;
    public final Runnable g;
    public final eid h;
    public final ofd i;
    public final vhd j = new vhd();
    public final PathInterpolator k = new PathInterpolator(0.3f, 0.0f, 0.8f, 0.15f);
    public final float l;
    public final AnimatorSet m;
    public final RectF n;
    public final RectF o;
    public inc p;
    public boolean q;
    public boolean r;
    public boolean s;
    public final long t;
    public final did u;

    public gid(ViewGroup viewGroup, View view, ofd ofdVar, ied iedVar, TL_wallet.walletTransaction wallettransaction, Runnable runnable, a52 a52Var) {
        AnimatorSet animatorSet = new AnimatorSet();
        this.m = animatorSet;
        this.o = new RectF();
        this.t = SystemClock.uptimeMillis();
        this.u = new Runnable(this) {
            public final gid b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                inc incVar;
                TL_wallet.walletTransaction wallettransaction2;
                byte b = r2;
                gid gidVar = this.b;
                switch (b) {
                    case 0:
                        ofd ofdVar2 = gidVar.d;
                        ViewGroup viewGroup2 = gidVar.b;
                        AnimatorSet animatorSet2 = gidVar.m;
                        ofd ofdVar3 = gidVar.i;
                        RectF rectF = gidVar.o;
                        RectF rectF2 = gidVar.n;
                        if (!gidVar.s && !gidVar.r) {
                            gidVar.e();
                            gidVar.c(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            ied iedVar2 = gidVar.e;
                            TL_wallet.walletTransaction wallettransaction3 = gidVar.f;
                            yuc yucVar = iedVar2.C0[0];
                            inc incVar2 = null;
                            if (yucVar != null) {
                                int i = 0;
                                while (true) {
                                    if (i < yucVar.getChildCount()) {
                                        View childAt = yucVar.getChildAt(i);
                                        if ((childAt instanceof inc) && (wallettransaction2 = (incVar = (inc) childAt).c0) != null && gnc.j(wallettransaction2, wallettransaction3)) {
                                            incVar2 = incVar;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                            }
                            if (incVar2 != null && incVar2.getWidth() > 0) {
                                inc incVar3 = gidVar.p;
                                if (incVar3 != incVar2) {
                                    if (incVar3 != null) {
                                        incVar3.f(false);
                                    }
                                    gidVar.p = incVar2;
                                    incVar2.f(true);
                                }
                                ofd pendingDiamond = gidVar.p.getPendingDiamond();
                                if (gidVar.q && pendingDiamond != null && pendingDiamond.getWidth() > 0 && !gidVar.p.isLayoutRequested()) {
                                    rectF.set(gidVar.d(pendingDiamond));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight()) {
                                        gidVar.r = true;
                                        ofdVar3.c(ofdVar2);
                                        ofdVar3.setAlpha(1.0f);
                                        ofdVar2.setAlpha(0.0f);
                                        gidVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                }
                            }
                            if (SystemClock.uptimeMillis() - gidVar.t <= 450 && viewGroup2.isAttachedToWindow()) {
                                gidVar.h.postOnAnimation(gidVar.u);
                                return;
                            }
                            gidVar.r = true;
                            ofdVar3.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    default:
                        gidVar.q = true;
                        return;
                }
            }
        };
        this.a = a52Var;
        this.b = viewGroup;
        this.c = view;
        this.d = ofdVar;
        this.l = ofdVar.getAlpha();
        this.e = iedVar;
        this.f = wallettransaction;
        this.g = runnable;
        RectF a = a(ofdVar, viewGroup);
        this.n = a;
        eid eidVar = new eid(this, viewGroup.getContext());
        this.h = eidVar;
        eidVar.setClipChildren(false);
        eidVar.setClipToPadding(false);
        eidVar.setClickable(true);
        ofd ofdVar2 = new ofd(60, viewGroup.getContext(), true);
        this.i = ofdVar2;
        ofdVar2.setContinuousRotation(540.0f);
        ofdVar2.c(ofdVar);
        ofdVar2.setAlpha(0.0f);
        eidVar.addView(ofdVar2, mgf.e(60, 60, 51));
        viewGroup.addView(eidVar, new ViewGroup.LayoutParams(-1, -1));
        c(a.centerX(), a.centerY(), a.width());
        ofdVar2.l(new Runnable(this) {
            public final gid b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                inc incVar;
                TL_wallet.walletTransaction wallettransaction2;
                byte b = r2;
                gid gidVar = this.b;
                switch (b) {
                    case 0:
                        ofd ofdVar22 = gidVar.d;
                        ViewGroup viewGroup2 = gidVar.b;
                        AnimatorSet animatorSet2 = gidVar.m;
                        ofd ofdVar3 = gidVar.i;
                        RectF rectF = gidVar.o;
                        RectF rectF2 = gidVar.n;
                        if (!gidVar.s && !gidVar.r) {
                            gidVar.e();
                            gidVar.c(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            ied iedVar2 = gidVar.e;
                            TL_wallet.walletTransaction wallettransaction3 = gidVar.f;
                            yuc yucVar = iedVar2.C0[0];
                            inc incVar2 = null;
                            if (yucVar != null) {
                                int i = 0;
                                while (true) {
                                    if (i < yucVar.getChildCount()) {
                                        View childAt = yucVar.getChildAt(i);
                                        if ((childAt instanceof inc) && (wallettransaction2 = (incVar = (inc) childAt).c0) != null && gnc.j(wallettransaction2, wallettransaction3)) {
                                            incVar2 = incVar;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                            }
                            if (incVar2 != null && incVar2.getWidth() > 0) {
                                inc incVar3 = gidVar.p;
                                if (incVar3 != incVar2) {
                                    if (incVar3 != null) {
                                        incVar3.f(false);
                                    }
                                    gidVar.p = incVar2;
                                    incVar2.f(true);
                                }
                                ofd pendingDiamond = gidVar.p.getPendingDiamond();
                                if (gidVar.q && pendingDiamond != null && pendingDiamond.getWidth() > 0 && !gidVar.p.isLayoutRequested()) {
                                    rectF.set(gidVar.d(pendingDiamond));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight()) {
                                        gidVar.r = true;
                                        ofdVar3.c(ofdVar22);
                                        ofdVar3.setAlpha(1.0f);
                                        ofdVar22.setAlpha(0.0f);
                                        gidVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                }
                            }
                            if (SystemClock.uptimeMillis() - gidVar.t <= 450 && viewGroup2.isAttachedToWindow()) {
                                gidVar.h.postOnAnimation(gidVar.u);
                                return;
                            }
                            gidVar.r = true;
                            ofdVar3.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    default:
                        gidVar.q = true;
                        return;
                }
            }
        });
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(600L);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new zgd(this, (byte) 4));
        animatorSet.playTogether(ofFloat);
        animatorSet.addListener(new fid(this, a52Var, ofdVar));
        iedVar.e1();
        iedVar.n1(false);
        za zaVar = iedVar.a;
        if (zaVar != null) {
            zaVar.I0();
            iedVar.a.i3.g1(0, 0);
            yuc yucVar = iedVar.C0[0];
            if (yucVar != null) {
                suc sucVar = yucVar.j3;
                yucVar.I0();
                sucVar.O(false);
                for (int i = 0; i < sucVar.H.size(); i++) {
                    htc G = sucVar.G(i);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof TL_wallet.walletTransaction) {
                            TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                            int i2 = gnc.b;
                            if ((wallettransaction2 instanceof fnc ? ((fnc) wallettransaction2).a : wallettransaction2) == wallettransaction || c.D0((TL_wallet.walletTransaction) obj, wallettransaction)) {
                                yucVar.i3.g1(i, 0);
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
        did didVar = this.u;
        eid eidVar = this.h;
        eidVar.removeCallbacks(didVar);
        ofd ofdVar = this.i;
        ofdVar.l(null);
        inc incVar = this.p;
        if (incVar != null && (wallettransaction = incVar.c0) != null && gnc.j(wallettransaction, this.f)) {
            ofd pendingDiamond = this.p.getPendingDiamond();
            if (pendingDiamond != null) {
                pendingDiamond.c(ofdVar);
            }
            this.p.f(false);
            RectF rectF = this.o;
            if (!rectF.isEmpty()) {
                float centerY = (((rectF.centerY() - (Math.min(this.n.centerY(), rectF.centerY()) - cn.M(150.0f))) * 2.0f) / 0.6f) / cn.p;
                inc incVar2 = this.p;
                incVar2.d();
                g9b g9bVar = new g9b(new tt4(0.0f));
                incVar2.P = g9bVar;
                h9b h9bVar = new h9b(0.0f);
                h9bVar.a(0.65f);
                h9bVar.b(200.0f);
                g9bVar.m = h9bVar;
                incVar2.P.f(0.001f);
                incVar2.P.a = Math.max(20.0f, Math.min(36.0f, centerY * 0.04f));
                incVar2.P.b(new a40(incVar2, (byte) 18));
                incVar2.P.h();
            }
        }
        ofdVar.setPaused(true);
        eidVar.removeView(ofdVar);
        eidVar.setClickable(false);
        this.d.setAlpha(this.l);
        a52 a52Var = this.a;
        ViewGroup viewGroup = this.b;
        if (a52Var == null) {
            this.c.setTranslationY(0.0f);
        } else {
            a52Var.V0(1.0f);
            if (this.j.d()) {
                ied iedVar = this.e;
                if (iedVar.getParentLayout() != null) {
                    ViewGroup view = iedVar.getParentLayout().getView();
                    if (view.isAttachedToWindow()) {
                        int[] iArr = new int[2];
                        int[] iArr2 = new int[2];
                        viewGroup.getLocationOnScreen(iArr);
                        view.getLocationOnScreen(iArr2);
                        viewGroup.removeView(eidVar);
                        eidVar.setTranslationX(iArr[0] - iArr2[0]);
                        eidVar.setTranslationY(iArr[1] - iArr2[1]);
                        view.addView(eidVar, new ViewGroup.LayoutParams(-1, -1));
                        viewGroup = view;
                    }
                }
            }
        }
        this.g.run();
        cn.h3(new a9d(this, viewGroup, (byte) 25), 650L);
    }

    public final void c(float f, float f2, float f3) {
        float M = cn.M(60.0f);
        eid eidVar = this.h;
        float f4 = M / 2.0f;
        ofd ofdVar = this.i;
        ofdVar.setTranslationX((f - eidVar.getLeft()) - f4);
        ofdVar.setTranslationY((f2 - eidVar.getTop()) - f4);
        float f5 = f3 / M;
        ofdVar.setScaleX(f5);
        ofdVar.setScaleY(f5);
    }

    public final RectF d(ofd ofdVar) {
        a52 a52Var = this.a;
        ViewGroup viewGroup = this.b;
        if (a52Var == null) {
            return a(ofdVar, viewGroup);
        }
        ViewGroup viewGroup2 = (ViewGroup) ofdVar.getRootView();
        RectF a = a(ofdVar, viewGroup2);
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
        a52 a52Var = this.a;
        ofd ofdVar = this.d;
        if (a52Var == null) {
            f(ofdVar, this.c, viewGroup, rectF);
        } else if (ofdVar.isAttachedToWindow() && ofdVar.getRootView() == viewGroup.getRootView()) {
            rectF.set(a(ofdVar, viewGroup));
            rectF.offset(0.0f, -a52Var.H1);
        }
    }
}
