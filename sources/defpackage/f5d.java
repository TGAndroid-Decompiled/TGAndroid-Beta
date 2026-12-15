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
public final class f5d {
    public final b32 a;
    public final ViewGroup b;
    public final View c;
    public final o2d d;
    public final i1d e;
    public final TL_wallet.walletTransaction f;
    public final Runnable g;
    public final d5d h;
    public final o2d i;
    public final v4d j = new v4d();
    public final PathInterpolator k = new PathInterpolator(0.3f, 0.0f, 0.8f, 0.15f);
    public final float l;
    public final AnimatorSet m;
    public final RectF n;
    public final RectF o;
    public rcc p;
    public boolean q;
    public boolean r;
    public boolean s;
    public final long t;
    public final c5d u;

    public f5d(ViewGroup viewGroup, View view, o2d o2dVar, i1d i1dVar, TL_wallet.walletTransaction wallettransaction, Runnable runnable, b32 b32Var) {
        AnimatorSet animatorSet = new AnimatorSet();
        this.m = animatorSet;
        this.o = new RectF();
        this.t = SystemClock.uptimeMillis();
        this.u = new Runnable(this) {
            public final f5d b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                rcc rccVar;
                TL_wallet.walletTransaction wallettransaction2;
                byte b = r2;
                f5d f5dVar = this.b;
                switch (b) {
                    case 0:
                        o2d o2dVar2 = f5dVar.d;
                        ViewGroup viewGroup2 = f5dVar.b;
                        AnimatorSet animatorSet2 = f5dVar.m;
                        o2d o2dVar3 = f5dVar.i;
                        RectF rectF = f5dVar.o;
                        RectF rectF2 = f5dVar.n;
                        if (!f5dVar.s && !f5dVar.r) {
                            f5dVar.e();
                            f5dVar.c(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            i1d i1dVar2 = f5dVar.e;
                            TL_wallet.walletTransaction wallettransaction3 = f5dVar.f;
                            wjc wjcVar = i1dVar2.z0[0];
                            rcc rccVar2 = null;
                            if (wjcVar != null) {
                                int i = 0;
                                while (true) {
                                    if (i < wjcVar.getChildCount()) {
                                        View childAt = wjcVar.getChildAt(i);
                                        if ((childAt instanceof rcc) && (wallettransaction2 = (rccVar = (rcc) childAt).W) != null && pcc.j(wallettransaction2, wallettransaction3)) {
                                            rccVar2 = rccVar;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                            }
                            if (rccVar2 != null && rccVar2.getWidth() > 0) {
                                rcc rccVar3 = f5dVar.p;
                                if (rccVar3 != rccVar2) {
                                    if (rccVar3 != null) {
                                        rccVar3.f(false);
                                    }
                                    f5dVar.p = rccVar2;
                                    rccVar2.f(true);
                                }
                                o2d pendingDiamond = f5dVar.p.getPendingDiamond();
                                if (f5dVar.q && pendingDiamond != null && pendingDiamond.getWidth() > 0 && !f5dVar.p.isLayoutRequested()) {
                                    rectF.set(f5dVar.d(pendingDiamond));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight()) {
                                        f5dVar.r = true;
                                        o2dVar3.c(o2dVar2);
                                        o2dVar3.setAlpha(1.0f);
                                        o2dVar2.setAlpha(0.0f);
                                        f5dVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                }
                            }
                            if (SystemClock.uptimeMillis() - f5dVar.t <= 450 && viewGroup2.isAttachedToWindow()) {
                                f5dVar.h.postOnAnimation(f5dVar.u);
                                return;
                            }
                            f5dVar.r = true;
                            o2dVar3.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    default:
                        f5dVar.q = true;
                        return;
                }
            }
        };
        this.a = b32Var;
        this.b = viewGroup;
        this.c = view;
        this.d = o2dVar;
        this.l = o2dVar.getAlpha();
        this.e = i1dVar;
        this.f = wallettransaction;
        this.g = runnable;
        RectF a = a(o2dVar, viewGroup);
        this.n = a;
        d5d d5dVar = new d5d(this, viewGroup.getContext());
        this.h = d5dVar;
        d5dVar.setClipChildren(false);
        d5dVar.setClipToPadding(false);
        d5dVar.setClickable(true);
        o2d o2dVar2 = new o2d(60, viewGroup.getContext(), true);
        this.i = o2dVar2;
        o2dVar2.setContinuousRotation(540.0f);
        o2dVar2.c(o2dVar);
        o2dVar2.setAlpha(0.0f);
        d5dVar.addView(o2dVar2, h3f.e(60, 60, 51));
        viewGroup.addView(d5dVar, new ViewGroup.LayoutParams(-1, -1));
        c(a.centerX(), a.centerY(), a.width());
        o2dVar2.l(new Runnable(this) {
            public final f5d b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                rcc rccVar;
                TL_wallet.walletTransaction wallettransaction2;
                byte b = r2;
                f5d f5dVar = this.b;
                switch (b) {
                    case 0:
                        o2d o2dVar22 = f5dVar.d;
                        ViewGroup viewGroup2 = f5dVar.b;
                        AnimatorSet animatorSet2 = f5dVar.m;
                        o2d o2dVar3 = f5dVar.i;
                        RectF rectF = f5dVar.o;
                        RectF rectF2 = f5dVar.n;
                        if (!f5dVar.s && !f5dVar.r) {
                            f5dVar.e();
                            f5dVar.c(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            i1d i1dVar2 = f5dVar.e;
                            TL_wallet.walletTransaction wallettransaction3 = f5dVar.f;
                            wjc wjcVar = i1dVar2.z0[0];
                            rcc rccVar2 = null;
                            if (wjcVar != null) {
                                int i = 0;
                                while (true) {
                                    if (i < wjcVar.getChildCount()) {
                                        View childAt = wjcVar.getChildAt(i);
                                        if ((childAt instanceof rcc) && (wallettransaction2 = (rccVar = (rcc) childAt).W) != null && pcc.j(wallettransaction2, wallettransaction3)) {
                                            rccVar2 = rccVar;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                            }
                            if (rccVar2 != null && rccVar2.getWidth() > 0) {
                                rcc rccVar3 = f5dVar.p;
                                if (rccVar3 != rccVar2) {
                                    if (rccVar3 != null) {
                                        rccVar3.f(false);
                                    }
                                    f5dVar.p = rccVar2;
                                    rccVar2.f(true);
                                }
                                o2d pendingDiamond = f5dVar.p.getPendingDiamond();
                                if (f5dVar.q && pendingDiamond != null && pendingDiamond.getWidth() > 0 && !f5dVar.p.isLayoutRequested()) {
                                    rectF.set(f5dVar.d(pendingDiamond));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight()) {
                                        f5dVar.r = true;
                                        o2dVar3.c(o2dVar22);
                                        o2dVar3.setAlpha(1.0f);
                                        o2dVar22.setAlpha(0.0f);
                                        f5dVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                }
                            }
                            if (SystemClock.uptimeMillis() - f5dVar.t <= 450 && viewGroup2.isAttachedToWindow()) {
                                f5dVar.h.postOnAnimation(f5dVar.u);
                                return;
                            }
                            f5dVar.r = true;
                            o2dVar3.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    default:
                        f5dVar.q = true;
                        return;
                }
            }
        });
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(600L);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new f4d(this, (byte) 2));
        animatorSet.playTogether(ofFloat);
        animatorSet.addListener(new e5d(this, b32Var, o2dVar));
        i1dVar.X0();
        i1dVar.g1(false);
        za zaVar = i1dVar.a;
        if (zaVar != null) {
            zaVar.H0();
            i1dVar.a.g3.g1(0, 0);
            wjc wjcVar = i1dVar.z0[0];
            if (wjcVar != null) {
                rjc rjcVar = wjcVar.h3;
                wjcVar.H0();
                rjcVar.O(false);
                for (int i = 0; i < rjcVar.E.size(); i++) {
                    gic G = rjcVar.G(i);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof TL_wallet.walletTransaction) {
                            TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                            int i2 = pcc.b;
                            if ((wallettransaction2 instanceof occ ? ((occ) wallettransaction2).a : wallettransaction2) == wallettransaction || c.A0((TL_wallet.walletTransaction) obj, wallettransaction)) {
                                wjcVar.g3.g1(i, 0);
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
        c5d c5dVar = this.u;
        d5d d5dVar = this.h;
        d5dVar.removeCallbacks(c5dVar);
        o2d o2dVar = this.i;
        o2dVar.l(null);
        rcc rccVar = this.p;
        if (rccVar != null && (wallettransaction = rccVar.W) != null && pcc.j(wallettransaction, this.f)) {
            o2d pendingDiamond = this.p.getPendingDiamond();
            if (pendingDiamond != null) {
                pendingDiamond.c(o2dVar);
            }
            this.p.f(false);
            RectF rectF = this.o;
            if (!rectF.isEmpty()) {
                float centerY = (((rectF.centerY() - (Math.min(this.n.centerY(), rectF.centerY()) - bm.M(150.0f))) * 2.0f) / 0.6f) / bm.p;
                rcc rccVar2 = this.p;
                rccVar2.d();
                mza mzaVar = new mza(new uo4(0.0f));
                rccVar2.M = mzaVar;
                nza nzaVar = new nza(0.0f);
                nzaVar.a(0.65f);
                nzaVar.b(200.0f);
                mzaVar.m = nzaVar;
                rccVar2.M.f(0.001f);
                rccVar2.M.a = Math.max(20.0f, Math.min(36.0f, centerY * 0.04f));
                rccVar2.M.b(new p20(rccVar2, (byte) 18));
                rccVar2.M.h();
            }
        }
        o2dVar.setPaused(true);
        d5dVar.removeView(o2dVar);
        d5dVar.setClickable(false);
        this.d.setAlpha(this.l);
        b32 b32Var = this.a;
        ViewGroup viewGroup = this.b;
        if (b32Var == null) {
            this.c.setTranslationY(0.0f);
        } else {
            b32Var.V0(1.0f);
            if (this.j.d()) {
                i1d i1dVar = this.e;
                if (i1dVar.getParentLayout() != null) {
                    ViewGroup view = i1dVar.getParentLayout().getView();
                    if (view.isAttachedToWindow()) {
                        int[] iArr = new int[2];
                        int[] iArr2 = new int[2];
                        viewGroup.getLocationOnScreen(iArr);
                        view.getLocationOnScreen(iArr2);
                        viewGroup.removeView(d5dVar);
                        d5dVar.setTranslationX(iArr[0] - iArr2[0]);
                        d5dVar.setTranslationY(iArr[1] - iArr2[1]);
                        view.addView(d5dVar, new ViewGroup.LayoutParams(-1, -1));
                        viewGroup = view;
                    }
                }
            }
        }
        this.g.run();
        bm.g3(new xxc(this, viewGroup, (byte) 22), 650L);
    }

    public final void c(float f, float f2, float f3) {
        float M = bm.M(60.0f);
        d5d d5dVar = this.h;
        float f4 = M / 2.0f;
        o2d o2dVar = this.i;
        o2dVar.setTranslationX((f - d5dVar.getLeft()) - f4);
        o2dVar.setTranslationY((f2 - d5dVar.getTop()) - f4);
        float f5 = f3 / M;
        o2dVar.setScaleX(f5);
        o2dVar.setScaleY(f5);
    }

    public final RectF d(o2d o2dVar) {
        b32 b32Var = this.a;
        ViewGroup viewGroup = this.b;
        if (b32Var == null) {
            return a(o2dVar, viewGroup);
        }
        ViewGroup viewGroup2 = (ViewGroup) o2dVar.getRootView();
        RectF a = a(o2dVar, viewGroup2);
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
        b32 b32Var = this.a;
        o2d o2dVar = this.d;
        if (b32Var == null) {
            f(o2dVar, this.c, viewGroup, rectF);
        } else if (o2dVar.isAttachedToWindow() && o2dVar.getRootView() == viewGroup.getRootView()) {
            rectF.set(a(o2dVar, viewGroup));
            rectF.offset(0.0f, -b32Var.E1);
        }
    }
}
