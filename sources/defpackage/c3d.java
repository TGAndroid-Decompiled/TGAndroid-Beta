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
public final class c3d {
    public final b32 a;
    public final ViewGroup b;
    public final View c;
    public final m0d d;
    public final hzc e;
    public final TL_wallet.walletTransaction f;
    public final Runnable g;
    public final a3d h;
    public final m0d i;
    public final r2d j = new r2d();
    public final PathInterpolator k = new PathInterpolator(0.3f, 0.0f, 0.8f, 0.15f);
    public final float l;
    public final AnimatorSet m;
    public final RectF n;
    public final RectF o;
    public rac p;
    public boolean q;
    public boolean r;
    public boolean s;
    public final long t;
    public final y2d u;

    public c3d(ViewGroup viewGroup, View view, m0d m0dVar, hzc hzcVar, TL_wallet.walletTransaction wallettransaction, Runnable runnable, b32 b32Var) {
        AnimatorSet animatorSet = new AnimatorSet();
        this.m = animatorSet;
        this.o = new RectF();
        this.t = SystemClock.uptimeMillis();
        this.u = new Runnable(this) {
            public final c3d b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                rac racVar;
                TL_wallet.walletTransaction wallettransaction2;
                byte b = r2;
                c3d c3dVar = this.b;
                switch (b) {
                    case 0:
                        m0d m0dVar2 = c3dVar.d;
                        ViewGroup viewGroup2 = c3dVar.b;
                        AnimatorSet animatorSet2 = c3dVar.m;
                        m0d m0dVar3 = c3dVar.i;
                        RectF rectF = c3dVar.o;
                        RectF rectF2 = c3dVar.n;
                        if (!c3dVar.s && !c3dVar.r) {
                            c3dVar.e();
                            c3dVar.c(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            hzc hzcVar2 = c3dVar.e;
                            TL_wallet.walletTransaction wallettransaction3 = c3dVar.f;
                            whc whcVar = hzcVar2.z0[0];
                            rac racVar2 = null;
                            if (whcVar != null) {
                                int i = 0;
                                while (true) {
                                    if (i < whcVar.getChildCount()) {
                                        View childAt = whcVar.getChildAt(i);
                                        if ((childAt instanceof rac) && (wallettransaction2 = (racVar = (rac) childAt).W) != null && pac.j(wallettransaction2, wallettransaction3)) {
                                            racVar2 = racVar;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                            }
                            if (racVar2 != null && racVar2.getWidth() > 0) {
                                rac racVar3 = c3dVar.p;
                                if (racVar3 != racVar2) {
                                    if (racVar3 != null) {
                                        racVar3.f(false);
                                    }
                                    c3dVar.p = racVar2;
                                    racVar2.f(true);
                                }
                                m0d pendingDiamond = c3dVar.p.getPendingDiamond();
                                if (c3dVar.q && pendingDiamond != null && pendingDiamond.getWidth() > 0 && !c3dVar.p.isLayoutRequested()) {
                                    rectF.set(c3dVar.d(pendingDiamond));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight()) {
                                        c3dVar.r = true;
                                        m0dVar3.c(m0dVar2);
                                        m0dVar3.setAlpha(1.0f);
                                        m0dVar2.setAlpha(0.0f);
                                        c3dVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                }
                            }
                            if (SystemClock.uptimeMillis() - c3dVar.t <= 450 && viewGroup2.isAttachedToWindow()) {
                                c3dVar.h.postOnAnimation(c3dVar.u);
                                return;
                            }
                            c3dVar.r = true;
                            m0dVar3.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    default:
                        c3dVar.q = true;
                        return;
                }
            }
        };
        this.a = b32Var;
        this.b = viewGroup;
        this.c = view;
        this.d = m0dVar;
        this.l = m0dVar.getAlpha();
        this.e = hzcVar;
        this.f = wallettransaction;
        this.g = runnable;
        RectF a = a(m0dVar, viewGroup);
        this.n = a;
        a3d a3dVar = new a3d(this, viewGroup.getContext());
        this.h = a3dVar;
        a3dVar.setClipChildren(false);
        a3dVar.setClipToPadding(false);
        a3dVar.setClickable(true);
        m0d m0dVar2 = new m0d(60, viewGroup.getContext(), true);
        this.i = m0dVar2;
        m0dVar2.setContinuousRotation(540.0f);
        m0dVar2.c(m0dVar);
        m0dVar2.setAlpha(0.0f);
        a3dVar.addView(m0dVar2, b1f.e(60, 60, 51));
        viewGroup.addView(a3dVar, new ViewGroup.LayoutParams(-1, -1));
        c(a.centerX(), a.centerY(), a.width());
        m0dVar2.l(new Runnable(this) {
            public final c3d b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                rac racVar;
                TL_wallet.walletTransaction wallettransaction2;
                byte b = r2;
                c3d c3dVar = this.b;
                switch (b) {
                    case 0:
                        m0d m0dVar22 = c3dVar.d;
                        ViewGroup viewGroup2 = c3dVar.b;
                        AnimatorSet animatorSet2 = c3dVar.m;
                        m0d m0dVar3 = c3dVar.i;
                        RectF rectF = c3dVar.o;
                        RectF rectF2 = c3dVar.n;
                        if (!c3dVar.s && !c3dVar.r) {
                            c3dVar.e();
                            c3dVar.c(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            hzc hzcVar2 = c3dVar.e;
                            TL_wallet.walletTransaction wallettransaction3 = c3dVar.f;
                            whc whcVar = hzcVar2.z0[0];
                            rac racVar2 = null;
                            if (whcVar != null) {
                                int i = 0;
                                while (true) {
                                    if (i < whcVar.getChildCount()) {
                                        View childAt = whcVar.getChildAt(i);
                                        if ((childAt instanceof rac) && (wallettransaction2 = (racVar = (rac) childAt).W) != null && pac.j(wallettransaction2, wallettransaction3)) {
                                            racVar2 = racVar;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                            }
                            if (racVar2 != null && racVar2.getWidth() > 0) {
                                rac racVar3 = c3dVar.p;
                                if (racVar3 != racVar2) {
                                    if (racVar3 != null) {
                                        racVar3.f(false);
                                    }
                                    c3dVar.p = racVar2;
                                    racVar2.f(true);
                                }
                                m0d pendingDiamond = c3dVar.p.getPendingDiamond();
                                if (c3dVar.q && pendingDiamond != null && pendingDiamond.getWidth() > 0 && !c3dVar.p.isLayoutRequested()) {
                                    rectF.set(c3dVar.d(pendingDiamond));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight()) {
                                        c3dVar.r = true;
                                        m0dVar3.c(m0dVar22);
                                        m0dVar3.setAlpha(1.0f);
                                        m0dVar22.setAlpha(0.0f);
                                        c3dVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                }
                            }
                            if (SystemClock.uptimeMillis() - c3dVar.t <= 450 && viewGroup2.isAttachedToWindow()) {
                                c3dVar.h.postOnAnimation(c3dVar.u);
                                return;
                            }
                            c3dVar.r = true;
                            m0dVar3.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    default:
                        c3dVar.q = true;
                        return;
                }
            }
        });
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(600L);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new z2d(this, (byte) 0));
        animatorSet.playTogether(ofFloat);
        animatorSet.addListener(new b3d(this, b32Var, m0dVar));
        hzcVar.X0();
        hzcVar.g1(false);
        ya yaVar = hzcVar.a;
        if (yaVar != null) {
            yaVar.G0();
            hzcVar.a.g3.g1(0, 0);
            whc whcVar = hzcVar.z0[0];
            if (whcVar != null) {
                rhc rhcVar = whcVar.h3;
                whcVar.G0();
                rhcVar.O(false);
                for (int i = 0; i < rhcVar.E.size(); i++) {
                    ggc G = rhcVar.G(i);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof TL_wallet.walletTransaction) {
                            TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                            int i2 = pac.b;
                            if ((wallettransaction2 instanceof oac ? ((oac) wallettransaction2).a : wallettransaction2) == wallettransaction || c.z0((TL_wallet.walletTransaction) obj, wallettransaction)) {
                                whcVar.g3.g1(i, 0);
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
        y2d y2dVar = this.u;
        a3d a3dVar = this.h;
        a3dVar.removeCallbacks(y2dVar);
        m0d m0dVar = this.i;
        m0dVar.l(null);
        rac racVar = this.p;
        if (racVar != null && (wallettransaction = racVar.W) != null && pac.j(wallettransaction, this.f)) {
            m0d pendingDiamond = this.p.getPendingDiamond();
            if (pendingDiamond != null) {
                pendingDiamond.c(m0dVar);
            }
            this.p.f(false);
            RectF rectF = this.o;
            if (!rectF.isEmpty()) {
                float centerY = (((rectF.centerY() - (Math.min(this.n.centerY(), rectF.centerY()) - am.M(150.0f))) * 2.0f) / 0.6f) / am.p;
                rac racVar2 = this.p;
                racVar2.d();
                zxa zxaVar = new zxa(new eo4(0.0f));
                racVar2.M = zxaVar;
                aya ayaVar = new aya(0.0f);
                ayaVar.a(0.65f);
                ayaVar.b(200.0f);
                zxaVar.m = ayaVar;
                racVar2.M.f(0.001f);
                racVar2.M.a = Math.max(20.0f, Math.min(36.0f, centerY * 0.04f));
                racVar2.M.b(new p20(racVar2, (byte) 18));
                racVar2.M.h();
            }
        }
        m0dVar.setPaused(true);
        a3dVar.removeView(m0dVar);
        a3dVar.setClickable(false);
        this.d.setAlpha(this.l);
        b32 b32Var = this.a;
        ViewGroup viewGroup = this.b;
        if (b32Var == null) {
            this.c.setTranslationY(0.0f);
        } else {
            b32Var.V0(1.0f);
            if (this.j.d()) {
                hzc hzcVar = this.e;
                if (hzcVar.getParentLayout() != null) {
                    ViewGroup view = hzcVar.getParentLayout().getView();
                    if (view.isAttachedToWindow()) {
                        int[] iArr = new int[2];
                        int[] iArr2 = new int[2];
                        viewGroup.getLocationOnScreen(iArr);
                        view.getLocationOnScreen(iArr2);
                        viewGroup.removeView(a3dVar);
                        a3dVar.setTranslationX(iArr[0] - iArr2[0]);
                        a3dVar.setTranslationY(iArr[1] - iArr2[1]);
                        view.addView(a3dVar, new ViewGroup.LayoutParams(-1, -1));
                        viewGroup = view;
                    }
                }
            }
        }
        this.g.run();
        am.g3(new xvc(this, viewGroup, (byte) 22), 650L);
    }

    public final void c(float f, float f2, float f3) {
        float M = am.M(60.0f);
        a3d a3dVar = this.h;
        float f4 = M / 2.0f;
        m0d m0dVar = this.i;
        m0dVar.setTranslationX((f - a3dVar.getLeft()) - f4);
        m0dVar.setTranslationY((f2 - a3dVar.getTop()) - f4);
        float f5 = f3 / M;
        m0dVar.setScaleX(f5);
        m0dVar.setScaleY(f5);
    }

    public final RectF d(m0d m0dVar) {
        b32 b32Var = this.a;
        ViewGroup viewGroup = this.b;
        if (b32Var == null) {
            return a(m0dVar, viewGroup);
        }
        ViewGroup viewGroup2 = (ViewGroup) m0dVar.getRootView();
        RectF a = a(m0dVar, viewGroup2);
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
        m0d m0dVar = this.d;
        if (b32Var == null) {
            f(m0dVar, this.c, viewGroup, rectF);
        } else if (m0dVar.isAttachedToWindow() && m0dVar.getRootView() == viewGroup.getRootView()) {
            rectF.set(a(m0dVar, viewGroup));
            rectF.offset(0.0f, -b32Var.E1);
        }
    }
}
