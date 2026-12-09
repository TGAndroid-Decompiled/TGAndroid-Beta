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
public final class m3d {
    public final f32 a;
    public final ViewGroup b;
    public final View c;
    public final v0d d;
    public final ozc e;
    public final TL_wallet.walletTransaction f;
    public final Runnable g;
    public final k3d h;
    public final v0d i;
    public final c3d j = new c3d();
    public final PathInterpolator k = new PathInterpolator(0.3f, 0.0f, 0.8f, 0.15f);
    public final float l;
    public final AnimatorSet m;
    public final RectF n;
    public final RectF o;
    public xac p;
    public boolean q;
    public boolean r;
    public boolean s;
    public final long t;
    public final j3d u;

    public m3d(ViewGroup viewGroup, View view, v0d v0dVar, ozc ozcVar, TL_wallet.walletTransaction wallettransaction, Runnable runnable, f32 f32Var) {
        AnimatorSet animatorSet = new AnimatorSet();
        this.m = animatorSet;
        this.o = new RectF();
        this.t = SystemClock.uptimeMillis();
        this.u = new Runnable(this) {
            public final m3d b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                xac xacVar;
                TL_wallet.walletTransaction wallettransaction2;
                byte b = r2;
                m3d m3dVar = this.b;
                switch (b) {
                    case 0:
                        v0d v0dVar2 = m3dVar.d;
                        ViewGroup viewGroup2 = m3dVar.b;
                        AnimatorSet animatorSet2 = m3dVar.m;
                        v0d v0dVar3 = m3dVar.i;
                        RectF rectF = m3dVar.o;
                        RectF rectF2 = m3dVar.n;
                        if (!m3dVar.s && !m3dVar.r) {
                            m3dVar.e();
                            m3dVar.c(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            ozc ozcVar2 = m3dVar.e;
                            TL_wallet.walletTransaction wallettransaction3 = m3dVar.f;
                            gic gicVar = ozcVar2.z0[0];
                            xac xacVar2 = null;
                            if (gicVar != null) {
                                int i = 0;
                                while (true) {
                                    if (i < gicVar.getChildCount()) {
                                        View childAt = gicVar.getChildAt(i);
                                        if ((childAt instanceof xac) && (wallettransaction2 = (xacVar = (xac) childAt).W) != null && vac.j(wallettransaction2, wallettransaction3)) {
                                            xacVar2 = xacVar;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                            }
                            if (xacVar2 != null && xacVar2.getWidth() > 0) {
                                xac xacVar3 = m3dVar.p;
                                if (xacVar3 != xacVar2) {
                                    if (xacVar3 != null) {
                                        xacVar3.f(false);
                                    }
                                    m3dVar.p = xacVar2;
                                    xacVar2.f(true);
                                }
                                v0d pendingDiamond = m3dVar.p.getPendingDiamond();
                                if (m3dVar.q && pendingDiamond != null && pendingDiamond.getWidth() > 0 && !m3dVar.p.isLayoutRequested()) {
                                    rectF.set(m3dVar.d(pendingDiamond));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight()) {
                                        m3dVar.r = true;
                                        v0dVar3.c(v0dVar2);
                                        v0dVar3.setAlpha(1.0f);
                                        v0dVar2.setAlpha(0.0f);
                                        m3dVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                }
                            }
                            if (SystemClock.uptimeMillis() - m3dVar.t <= 450 && viewGroup2.isAttachedToWindow()) {
                                m3dVar.h.postOnAnimation(m3dVar.u);
                                return;
                            }
                            m3dVar.r = true;
                            v0dVar3.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    default:
                        m3dVar.q = true;
                        return;
                }
            }
        };
        this.a = f32Var;
        this.b = viewGroup;
        this.c = view;
        this.d = v0dVar;
        this.l = v0dVar.getAlpha();
        this.e = ozcVar;
        this.f = wallettransaction;
        this.g = runnable;
        RectF a = a(v0dVar, viewGroup);
        this.n = a;
        k3d k3dVar = new k3d(this, viewGroup.getContext());
        this.h = k3dVar;
        k3dVar.setClipChildren(false);
        k3dVar.setClipToPadding(false);
        k3dVar.setClickable(true);
        v0d v0dVar2 = new v0d(60, viewGroup.getContext(), true);
        this.i = v0dVar2;
        v0dVar2.setContinuousRotation(540.0f);
        v0dVar2.c(v0dVar);
        v0dVar2.setAlpha(0.0f);
        k3dVar.addView(v0dVar2, k1f.e(60, 60, 51));
        viewGroup.addView(k3dVar, new ViewGroup.LayoutParams(-1, -1));
        c(a.centerX(), a.centerY(), a.width());
        v0dVar2.l(new Runnable(this) {
            public final m3d b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                xac xacVar;
                TL_wallet.walletTransaction wallettransaction2;
                byte b = r2;
                m3d m3dVar = this.b;
                switch (b) {
                    case 0:
                        v0d v0dVar22 = m3dVar.d;
                        ViewGroup viewGroup2 = m3dVar.b;
                        AnimatorSet animatorSet2 = m3dVar.m;
                        v0d v0dVar3 = m3dVar.i;
                        RectF rectF = m3dVar.o;
                        RectF rectF2 = m3dVar.n;
                        if (!m3dVar.s && !m3dVar.r) {
                            m3dVar.e();
                            m3dVar.c(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            ozc ozcVar2 = m3dVar.e;
                            TL_wallet.walletTransaction wallettransaction3 = m3dVar.f;
                            gic gicVar = ozcVar2.z0[0];
                            xac xacVar2 = null;
                            if (gicVar != null) {
                                int i = 0;
                                while (true) {
                                    if (i < gicVar.getChildCount()) {
                                        View childAt = gicVar.getChildAt(i);
                                        if ((childAt instanceof xac) && (wallettransaction2 = (xacVar = (xac) childAt).W) != null && vac.j(wallettransaction2, wallettransaction3)) {
                                            xacVar2 = xacVar;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                            }
                            if (xacVar2 != null && xacVar2.getWidth() > 0) {
                                xac xacVar3 = m3dVar.p;
                                if (xacVar3 != xacVar2) {
                                    if (xacVar3 != null) {
                                        xacVar3.f(false);
                                    }
                                    m3dVar.p = xacVar2;
                                    xacVar2.f(true);
                                }
                                v0d pendingDiamond = m3dVar.p.getPendingDiamond();
                                if (m3dVar.q && pendingDiamond != null && pendingDiamond.getWidth() > 0 && !m3dVar.p.isLayoutRequested()) {
                                    rectF.set(m3dVar.d(pendingDiamond));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight()) {
                                        m3dVar.r = true;
                                        v0dVar3.c(v0dVar22);
                                        v0dVar3.setAlpha(1.0f);
                                        v0dVar22.setAlpha(0.0f);
                                        m3dVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                }
                            }
                            if (SystemClock.uptimeMillis() - m3dVar.t <= 450 && viewGroup2.isAttachedToWindow()) {
                                m3dVar.h.postOnAnimation(m3dVar.u);
                                return;
                            }
                            m3dVar.r = true;
                            v0dVar3.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    default:
                        m3dVar.q = true;
                        return;
                }
            }
        });
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(600L);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new u2d(this, (byte) 1));
        animatorSet.playTogether(ofFloat);
        animatorSet.addListener(new l3d(this, f32Var, v0dVar));
        ozcVar.W0();
        ozcVar.f1(false);
        za zaVar = ozcVar.a;
        if (zaVar != null) {
            zaVar.G0();
            ozcVar.a.g3.g1(0, 0);
            gic gicVar = ozcVar.z0[0];
            if (gicVar != null) {
                bic bicVar = gicVar.h3;
                gicVar.G0();
                bicVar.O(false);
                for (int i = 0; i < bicVar.E.size(); i++) {
                    sgc G = bicVar.G(i);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof TL_wallet.walletTransaction) {
                            TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                            int i2 = vac.b;
                            if ((wallettransaction2 instanceof uac ? ((uac) wallettransaction2).a : wallettransaction2) == wallettransaction || c.z0((TL_wallet.walletTransaction) obj, wallettransaction)) {
                                gicVar.g3.g1(i, 0);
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
        j3d j3dVar = this.u;
        k3d k3dVar = this.h;
        k3dVar.removeCallbacks(j3dVar);
        v0d v0dVar = this.i;
        v0dVar.l(null);
        xac xacVar = this.p;
        if (xacVar != null && (wallettransaction = xacVar.W) != null && vac.j(wallettransaction, this.f)) {
            v0d pendingDiamond = this.p.getPendingDiamond();
            if (pendingDiamond != null) {
                pendingDiamond.c(v0dVar);
            }
            this.p.f(false);
            RectF rectF = this.o;
            if (!rectF.isEmpty()) {
                float centerY = (((rectF.centerY() - (Math.min(this.n.centerY(), rectF.centerY()) - bm.M(150.0f))) * 2.0f) / 0.6f) / bm.p;
                xac xacVar2 = this.p;
                xacVar2.d();
                fya fyaVar = new fya(new fo4(0.0f));
                xacVar2.M = fyaVar;
                gya gyaVar = new gya(0.0f);
                gyaVar.a(0.65f);
                gyaVar.b(200.0f);
                fyaVar.m = gyaVar;
                xacVar2.M.f(0.001f);
                xacVar2.M.a = Math.max(20.0f, Math.min(36.0f, centerY * 0.04f));
                xacVar2.M.b(new q20(xacVar2, (byte) 18));
                xacVar2.M.h();
            }
        }
        v0dVar.setPaused(true);
        k3dVar.removeView(v0dVar);
        k3dVar.setClickable(false);
        this.d.setAlpha(this.l);
        f32 f32Var = this.a;
        ViewGroup viewGroup = this.b;
        if (f32Var == null) {
            this.c.setTranslationY(0.0f);
        } else {
            f32Var.V0(1.0f);
            if (this.j.d()) {
                ozc ozcVar = this.e;
                if (ozcVar.getParentLayout() != null) {
                    ViewGroup view = ozcVar.getParentLayout().getView();
                    if (view.isAttachedToWindow()) {
                        int[] iArr = new int[2];
                        int[] iArr2 = new int[2];
                        viewGroup.getLocationOnScreen(iArr);
                        view.getLocationOnScreen(iArr2);
                        viewGroup.removeView(k3dVar);
                        k3dVar.setTranslationX(iArr[0] - iArr2[0]);
                        k3dVar.setTranslationY(iArr[1] - iArr2[1]);
                        view.addView(k3dVar, new ViewGroup.LayoutParams(-1, -1));
                        viewGroup = view;
                    }
                }
            }
        }
        this.g.run();
        bm.g3(new gwc(this, viewGroup, (byte) 22), 650L);
    }

    public final void c(float f, float f2, float f3) {
        float M = bm.M(60.0f);
        k3d k3dVar = this.h;
        float f4 = M / 2.0f;
        v0d v0dVar = this.i;
        v0dVar.setTranslationX((f - k3dVar.getLeft()) - f4);
        v0dVar.setTranslationY((f2 - k3dVar.getTop()) - f4);
        float f5 = f3 / M;
        v0dVar.setScaleX(f5);
        v0dVar.setScaleY(f5);
    }

    public final RectF d(v0d v0dVar) {
        f32 f32Var = this.a;
        ViewGroup viewGroup = this.b;
        if (f32Var == null) {
            return a(v0dVar, viewGroup);
        }
        ViewGroup viewGroup2 = (ViewGroup) v0dVar.getRootView();
        RectF a = a(v0dVar, viewGroup2);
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
        f32 f32Var = this.a;
        v0d v0dVar = this.d;
        if (f32Var == null) {
            f(v0dVar, this.c, viewGroup, rectF);
        } else if (v0dVar.isAttachedToWindow() && v0dVar.getRootView() == viewGroup.getRootView()) {
            rectF.set(a(v0dVar, viewGroup));
            rectF.offset(0.0f, -f32Var.E1);
        }
    }
}
