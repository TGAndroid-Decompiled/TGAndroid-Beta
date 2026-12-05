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
public final class j2d {
    public final w22 a;
    public final ViewGroup b;
    public final View c;
    public final vzc d;
    public final pyc e;
    public final TL_wallet.walletTransaction f;
    public final Runnable g;
    public final h2d h;
    public final vzc i;
    public final z1d j = new z1d();
    public final PathInterpolator k = new PathInterpolator(0.3f, 0.0f, 0.8f, 0.15f);
    public final float l;
    public final AnimatorSet m;
    public final RectF n;
    public final RectF o;
    public x9c p;
    public boolean q;
    public boolean r;
    public boolean s;
    public final long t;
    public final g2d u;

    public j2d(ViewGroup viewGroup, View view, vzc vzcVar, pyc pycVar, TL_wallet.walletTransaction wallettransaction, Runnable runnable, w22 w22Var) {
        AnimatorSet animatorSet = new AnimatorSet();
        this.m = animatorSet;
        this.o = new RectF();
        this.t = SystemClock.uptimeMillis();
        this.u = new Runnable(this) {
            public final j2d b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                x9c x9cVar;
                TL_wallet.walletTransaction wallettransaction2;
                byte b = r2;
                j2d j2dVar = this.b;
                switch (b) {
                    case 0:
                        vzc vzcVar2 = j2dVar.d;
                        ViewGroup viewGroup2 = j2dVar.b;
                        AnimatorSet animatorSet2 = j2dVar.m;
                        vzc vzcVar3 = j2dVar.i;
                        RectF rectF = j2dVar.o;
                        RectF rectF2 = j2dVar.n;
                        if (!j2dVar.s && !j2dVar.r) {
                            j2dVar.e();
                            j2dVar.c(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            pyc pycVar2 = j2dVar.e;
                            TL_wallet.walletTransaction wallettransaction3 = j2dVar.f;
                            fhc fhcVar = pycVar2.z0[0];
                            x9c x9cVar2 = null;
                            if (fhcVar != null) {
                                int i = 0;
                                while (true) {
                                    if (i < fhcVar.getChildCount()) {
                                        View childAt = fhcVar.getChildAt(i);
                                        if ((childAt instanceof x9c) && (wallettransaction2 = (x9cVar = (x9c) childAt).W) != null && v9c.j(wallettransaction2, wallettransaction3)) {
                                            x9cVar2 = x9cVar;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                            }
                            if (x9cVar2 != null && x9cVar2.getWidth() > 0) {
                                x9c x9cVar3 = j2dVar.p;
                                if (x9cVar3 != x9cVar2) {
                                    if (x9cVar3 != null) {
                                        x9cVar3.f(false);
                                    }
                                    j2dVar.p = x9cVar2;
                                    x9cVar2.f(true);
                                }
                                vzc pendingDiamond = j2dVar.p.getPendingDiamond();
                                if (j2dVar.q && pendingDiamond != null && pendingDiamond.getWidth() > 0 && !j2dVar.p.isLayoutRequested()) {
                                    rectF.set(j2dVar.d(pendingDiamond));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight()) {
                                        j2dVar.r = true;
                                        vzcVar3.c(vzcVar2);
                                        vzcVar3.setAlpha(1.0f);
                                        vzcVar2.setAlpha(0.0f);
                                        j2dVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                }
                            }
                            if (SystemClock.uptimeMillis() - j2dVar.t <= 450 && viewGroup2.isAttachedToWindow()) {
                                j2dVar.h.postOnAnimation(j2dVar.u);
                                return;
                            }
                            j2dVar.r = true;
                            vzcVar3.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    default:
                        j2dVar.q = true;
                        return;
                }
            }
        };
        this.a = w22Var;
        this.b = viewGroup;
        this.c = view;
        this.d = vzcVar;
        this.l = vzcVar.getAlpha();
        this.e = pycVar;
        this.f = wallettransaction;
        this.g = runnable;
        RectF a = a(vzcVar, viewGroup);
        this.n = a;
        h2d h2dVar = new h2d(this, viewGroup.getContext());
        this.h = h2dVar;
        h2dVar.setClipChildren(false);
        h2dVar.setClipToPadding(false);
        h2dVar.setClickable(true);
        vzc vzcVar2 = new vzc(60, viewGroup.getContext(), true);
        this.i = vzcVar2;
        vzcVar2.setContinuousRotation(540.0f);
        vzcVar2.c(vzcVar);
        vzcVar2.setAlpha(0.0f);
        h2dVar.addView(vzcVar2, j0f.e(60, 60, 51));
        viewGroup.addView(h2dVar, new ViewGroup.LayoutParams(-1, -1));
        c(a.centerX(), a.centerY(), a.width());
        vzcVar2.l(new Runnable(this) {
            public final j2d b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                x9c x9cVar;
                TL_wallet.walletTransaction wallettransaction2;
                byte b = r2;
                j2d j2dVar = this.b;
                switch (b) {
                    case 0:
                        vzc vzcVar22 = j2dVar.d;
                        ViewGroup viewGroup2 = j2dVar.b;
                        AnimatorSet animatorSet2 = j2dVar.m;
                        vzc vzcVar3 = j2dVar.i;
                        RectF rectF = j2dVar.o;
                        RectF rectF2 = j2dVar.n;
                        if (!j2dVar.s && !j2dVar.r) {
                            j2dVar.e();
                            j2dVar.c(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            pyc pycVar2 = j2dVar.e;
                            TL_wallet.walletTransaction wallettransaction3 = j2dVar.f;
                            fhc fhcVar = pycVar2.z0[0];
                            x9c x9cVar2 = null;
                            if (fhcVar != null) {
                                int i = 0;
                                while (true) {
                                    if (i < fhcVar.getChildCount()) {
                                        View childAt = fhcVar.getChildAt(i);
                                        if ((childAt instanceof x9c) && (wallettransaction2 = (x9cVar = (x9c) childAt).W) != null && v9c.j(wallettransaction2, wallettransaction3)) {
                                            x9cVar2 = x9cVar;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                            }
                            if (x9cVar2 != null && x9cVar2.getWidth() > 0) {
                                x9c x9cVar3 = j2dVar.p;
                                if (x9cVar3 != x9cVar2) {
                                    if (x9cVar3 != null) {
                                        x9cVar3.f(false);
                                    }
                                    j2dVar.p = x9cVar2;
                                    x9cVar2.f(true);
                                }
                                vzc pendingDiamond = j2dVar.p.getPendingDiamond();
                                if (j2dVar.q && pendingDiamond != null && pendingDiamond.getWidth() > 0 && !j2dVar.p.isLayoutRequested()) {
                                    rectF.set(j2dVar.d(pendingDiamond));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight()) {
                                        j2dVar.r = true;
                                        vzcVar3.c(vzcVar22);
                                        vzcVar3.setAlpha(1.0f);
                                        vzcVar22.setAlpha(0.0f);
                                        j2dVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                }
                            }
                            if (SystemClock.uptimeMillis() - j2dVar.t <= 450 && viewGroup2.isAttachedToWindow()) {
                                j2dVar.h.postOnAnimation(j2dVar.u);
                                return;
                            }
                            j2dVar.r = true;
                            vzcVar3.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    default:
                        j2dVar.q = true;
                        return;
                }
            }
        });
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(600L);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new wwb(this, (byte) 27));
        animatorSet.playTogether(ofFloat);
        animatorSet.addListener(new i2d(this, w22Var, vzcVar));
        pycVar.W0();
        pycVar.f1(false);
        wa waVar = pycVar.a;
        if (waVar != null) {
            waVar.G0();
            pycVar.a.f3.g1(0, 0);
            fhc fhcVar = pycVar.z0[0];
            if (fhcVar != null) {
                ahc ahcVar = fhcVar.g3;
                fhcVar.G0();
                ahcVar.O(false);
                for (int i = 0; i < ahcVar.E.size(); i++) {
                    rfc G = ahcVar.G(i);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof TL_wallet.walletTransaction) {
                            TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                            int i2 = v9c.b;
                            if ((wallettransaction2 instanceof u9c ? ((u9c) wallettransaction2).a : wallettransaction2) == wallettransaction || c.z0((TL_wallet.walletTransaction) obj, wallettransaction)) {
                                fhcVar.f3.g1(i, 0);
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
        g2d g2dVar = this.u;
        h2d h2dVar = this.h;
        h2dVar.removeCallbacks(g2dVar);
        vzc vzcVar = this.i;
        vzcVar.l(null);
        x9c x9cVar = this.p;
        if (x9cVar != null && (wallettransaction = x9cVar.W) != null && v9c.j(wallettransaction, this.f)) {
            vzc pendingDiamond = this.p.getPendingDiamond();
            if (pendingDiamond != null) {
                pendingDiamond.c(vzcVar);
            }
            this.p.f(false);
            RectF rectF = this.o;
            if (!rectF.isEmpty()) {
                float centerY = (((rectF.centerY() - (Math.min(this.n.centerY(), rectF.centerY()) - pl.M(150.0f))) * 2.0f) / 0.6f) / pl.p;
                x9c x9cVar2 = this.p;
                x9cVar2.d();
                axa axaVar = new axa(new zn4(0.0f));
                x9cVar2.M = axaVar;
                bxa bxaVar = new bxa(0.0f);
                bxaVar.a(0.65f);
                bxaVar.b(200.0f);
                axaVar.m = bxaVar;
                x9cVar2.M.f(0.001f);
                x9cVar2.M.a = Math.max(20.0f, Math.min(36.0f, centerY * 0.04f));
                x9cVar2.M.b(new g20(x9cVar2, (byte) 18));
                x9cVar2.M.h();
            }
        }
        vzcVar.setPaused(true);
        h2dVar.removeView(vzcVar);
        h2dVar.setClickable(false);
        this.d.setAlpha(this.l);
        w22 w22Var = this.a;
        ViewGroup viewGroup = this.b;
        if (w22Var == null) {
            this.c.setTranslationY(0.0f);
        } else {
            w22Var.V0(1.0f);
            if (this.j.d()) {
                pyc pycVar = this.e;
                if (pycVar.getParentLayout() != null) {
                    ViewGroup view = pycVar.getParentLayout().getView();
                    if (view.isAttachedToWindow()) {
                        int[] iArr = new int[2];
                        int[] iArr2 = new int[2];
                        viewGroup.getLocationOnScreen(iArr);
                        view.getLocationOnScreen(iArr2);
                        viewGroup.removeView(h2dVar);
                        h2dVar.setTranslationX(iArr[0] - iArr2[0]);
                        h2dVar.setTranslationY(iArr[1] - iArr2[1]);
                        view.addView(h2dVar, new ViewGroup.LayoutParams(-1, -1));
                        viewGroup = view;
                    }
                }
            }
        }
        this.g.run();
        pl.f3(new ixc(this, viewGroup, (byte) 12), 650L);
    }

    public final void c(float f, float f2, float f3) {
        float M = pl.M(60.0f);
        h2d h2dVar = this.h;
        float f4 = M / 2.0f;
        vzc vzcVar = this.i;
        vzcVar.setTranslationX((f - h2dVar.getLeft()) - f4);
        vzcVar.setTranslationY((f2 - h2dVar.getTop()) - f4);
        float f5 = f3 / M;
        vzcVar.setScaleX(f5);
        vzcVar.setScaleY(f5);
    }

    public final RectF d(vzc vzcVar) {
        w22 w22Var = this.a;
        ViewGroup viewGroup = this.b;
        if (w22Var == null) {
            return a(vzcVar, viewGroup);
        }
        ViewGroup viewGroup2 = (ViewGroup) vzcVar.getRootView();
        RectF a = a(vzcVar, viewGroup2);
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
        vzc vzcVar = this.d;
        if (w22Var == null) {
            f(vzcVar, this.c, viewGroup, rectF);
        } else if (vzcVar.isAttachedToWindow() && vzcVar.getRootView() == viewGroup.getRootView()) {
            rectF.set(a(vzcVar, viewGroup));
            rectF.offset(0.0f, -w22Var.E1);
        }
    }
}
