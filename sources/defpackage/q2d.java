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
public final class q2d {
    public final b32 a;
    public final ViewGroup b;
    public final View c;
    public final c0d d;
    public final wyc e;
    public final TL_wallet.walletTransaction f;
    public final Runnable g;
    public final o2d h;
    public final c0d i;
    public final g2d j = new g2d();
    public final PathInterpolator k = new PathInterpolator(0.3f, 0.0f, 0.8f, 0.15f);
    public final float l;
    public final AnimatorSet m;
    public final RectF n;
    public final RectF o;
    public dac p;
    public boolean q;
    public boolean r;
    public boolean s;
    public final long t;
    public final n2d u;

    public q2d(ViewGroup viewGroup, View view, c0d c0dVar, wyc wycVar, TL_wallet.walletTransaction wallettransaction, Runnable runnable, b32 b32Var) {
        AnimatorSet animatorSet = new AnimatorSet();
        this.m = animatorSet;
        this.o = new RectF();
        this.t = SystemClock.uptimeMillis();
        this.u = new Runnable(this) {
            public final q2d b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                dac dacVar;
                TL_wallet.walletTransaction wallettransaction2;
                byte b = r2;
                q2d q2dVar = this.b;
                switch (b) {
                    case 0:
                        c0d c0dVar2 = q2dVar.d;
                        ViewGroup viewGroup2 = q2dVar.b;
                        AnimatorSet animatorSet2 = q2dVar.m;
                        c0d c0dVar3 = q2dVar.i;
                        RectF rectF = q2dVar.o;
                        RectF rectF2 = q2dVar.n;
                        if (!q2dVar.s && !q2dVar.r) {
                            q2dVar.e();
                            q2dVar.c(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            wyc wycVar2 = q2dVar.e;
                            TL_wallet.walletTransaction wallettransaction3 = q2dVar.f;
                            mhc mhcVar = wycVar2.z0[0];
                            dac dacVar2 = null;
                            if (mhcVar != null) {
                                int i = 0;
                                while (true) {
                                    if (i < mhcVar.getChildCount()) {
                                        View childAt = mhcVar.getChildAt(i);
                                        if ((childAt instanceof dac) && (wallettransaction2 = (dacVar = (dac) childAt).W) != null && bac.j(wallettransaction2, wallettransaction3)) {
                                            dacVar2 = dacVar;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                            }
                            if (dacVar2 != null && dacVar2.getWidth() > 0) {
                                dac dacVar3 = q2dVar.p;
                                if (dacVar3 != dacVar2) {
                                    if (dacVar3 != null) {
                                        dacVar3.f(false);
                                    }
                                    q2dVar.p = dacVar2;
                                    dacVar2.f(true);
                                }
                                c0d pendingDiamond = q2dVar.p.getPendingDiamond();
                                if (q2dVar.q && pendingDiamond != null && pendingDiamond.getWidth() > 0 && !q2dVar.p.isLayoutRequested()) {
                                    rectF.set(q2dVar.d(pendingDiamond));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight()) {
                                        q2dVar.r = true;
                                        c0dVar3.c(c0dVar2);
                                        c0dVar3.setAlpha(1.0f);
                                        c0dVar2.setAlpha(0.0f);
                                        q2dVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                }
                            }
                            if (SystemClock.uptimeMillis() - q2dVar.t <= 450 && viewGroup2.isAttachedToWindow()) {
                                q2dVar.h.postOnAnimation(q2dVar.u);
                                return;
                            }
                            q2dVar.r = true;
                            c0dVar3.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    default:
                        q2dVar.q = true;
                        return;
                }
            }
        };
        this.a = b32Var;
        this.b = viewGroup;
        this.c = view;
        this.d = c0dVar;
        this.l = c0dVar.getAlpha();
        this.e = wycVar;
        this.f = wallettransaction;
        this.g = runnable;
        RectF a = a(c0dVar, viewGroup);
        this.n = a;
        o2d o2dVar = new o2d(this, viewGroup.getContext());
        this.h = o2dVar;
        o2dVar.setClipChildren(false);
        o2dVar.setClipToPadding(false);
        o2dVar.setClickable(true);
        c0d c0dVar2 = new c0d(60, viewGroup.getContext(), true);
        this.i = c0dVar2;
        c0dVar2.setContinuousRotation(540.0f);
        c0dVar2.c(c0dVar);
        c0dVar2.setAlpha(0.0f);
        o2dVar.addView(c0dVar2, n0f.e(60, 60, 51));
        viewGroup.addView(o2dVar, new ViewGroup.LayoutParams(-1, -1));
        c(a.centerX(), a.centerY(), a.width());
        c0dVar2.l(new Runnable(this) {
            public final q2d b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                dac dacVar;
                TL_wallet.walletTransaction wallettransaction2;
                byte b = r2;
                q2d q2dVar = this.b;
                switch (b) {
                    case 0:
                        c0d c0dVar22 = q2dVar.d;
                        ViewGroup viewGroup2 = q2dVar.b;
                        AnimatorSet animatorSet2 = q2dVar.m;
                        c0d c0dVar3 = q2dVar.i;
                        RectF rectF = q2dVar.o;
                        RectF rectF2 = q2dVar.n;
                        if (!q2dVar.s && !q2dVar.r) {
                            q2dVar.e();
                            q2dVar.c(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            wyc wycVar2 = q2dVar.e;
                            TL_wallet.walletTransaction wallettransaction3 = q2dVar.f;
                            mhc mhcVar = wycVar2.z0[0];
                            dac dacVar2 = null;
                            if (mhcVar != null) {
                                int i = 0;
                                while (true) {
                                    if (i < mhcVar.getChildCount()) {
                                        View childAt = mhcVar.getChildAt(i);
                                        if ((childAt instanceof dac) && (wallettransaction2 = (dacVar = (dac) childAt).W) != null && bac.j(wallettransaction2, wallettransaction3)) {
                                            dacVar2 = dacVar;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                            }
                            if (dacVar2 != null && dacVar2.getWidth() > 0) {
                                dac dacVar3 = q2dVar.p;
                                if (dacVar3 != dacVar2) {
                                    if (dacVar3 != null) {
                                        dacVar3.f(false);
                                    }
                                    q2dVar.p = dacVar2;
                                    dacVar2.f(true);
                                }
                                c0d pendingDiamond = q2dVar.p.getPendingDiamond();
                                if (q2dVar.q && pendingDiamond != null && pendingDiamond.getWidth() > 0 && !q2dVar.p.isLayoutRequested()) {
                                    rectF.set(q2dVar.d(pendingDiamond));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight()) {
                                        q2dVar.r = true;
                                        c0dVar3.c(c0dVar22);
                                        c0dVar3.setAlpha(1.0f);
                                        c0dVar22.setAlpha(0.0f);
                                        q2dVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                }
                            }
                            if (SystemClock.uptimeMillis() - q2dVar.t <= 450 && viewGroup2.isAttachedToWindow()) {
                                q2dVar.h.postOnAnimation(q2dVar.u);
                                return;
                            }
                            q2dVar.r = true;
                            c0dVar3.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    default:
                        q2dVar.q = true;
                        return;
                }
            }
        });
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(600L);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new dxb(this, (byte) 27));
        animatorSet.playTogether(ofFloat);
        animatorSet.addListener(new p2d(this, b32Var, c0dVar));
        wycVar.W0();
        wycVar.f1(false);
        ya yaVar = wycVar.a;
        if (yaVar != null) {
            yaVar.G0();
            wycVar.a.g3.g1(0, 0);
            mhc mhcVar = wycVar.z0[0];
            if (mhcVar != null) {
                hhc hhcVar = mhcVar.h3;
                mhcVar.G0();
                hhcVar.O(false);
                for (int i = 0; i < hhcVar.E.size(); i++) {
                    yfc G = hhcVar.G(i);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof TL_wallet.walletTransaction) {
                            TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                            int i2 = bac.b;
                            if ((wallettransaction2 instanceof aac ? ((aac) wallettransaction2).a : wallettransaction2) == wallettransaction || c.z0((TL_wallet.walletTransaction) obj, wallettransaction)) {
                                mhcVar.g3.g1(i, 0);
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
        n2d n2dVar = this.u;
        o2d o2dVar = this.h;
        o2dVar.removeCallbacks(n2dVar);
        c0d c0dVar = this.i;
        c0dVar.l(null);
        dac dacVar = this.p;
        if (dacVar != null && (wallettransaction = dacVar.W) != null && bac.j(wallettransaction, this.f)) {
            c0d pendingDiamond = this.p.getPendingDiamond();
            if (pendingDiamond != null) {
                pendingDiamond.c(c0dVar);
            }
            this.p.f(false);
            RectF rectF = this.o;
            if (!rectF.isEmpty()) {
                float centerY = (((rectF.centerY() - (Math.min(this.n.centerY(), rectF.centerY()) - ul.M(150.0f))) * 2.0f) / 0.6f) / ul.p;
                dac dacVar2 = this.p;
                dacVar2.d();
                jxa jxaVar = new jxa(new ao4(0.0f));
                dacVar2.M = jxaVar;
                kxa kxaVar = new kxa(0.0f);
                kxaVar.a(0.65f);
                kxaVar.b(200.0f);
                jxaVar.m = kxaVar;
                dacVar2.M.f(0.001f);
                dacVar2.M.a = Math.max(20.0f, Math.min(36.0f, centerY * 0.04f));
                dacVar2.M.b(new l20(dacVar2, (byte) 18));
                dacVar2.M.h();
            }
        }
        c0dVar.setPaused(true);
        o2dVar.removeView(c0dVar);
        o2dVar.setClickable(false);
        this.d.setAlpha(this.l);
        b32 b32Var = this.a;
        ViewGroup viewGroup = this.b;
        if (b32Var == null) {
            this.c.setTranslationY(0.0f);
        } else {
            b32Var.V0(1.0f);
            if (this.j.d()) {
                wyc wycVar = this.e;
                if (wycVar.getParentLayout() != null) {
                    ViewGroup view = wycVar.getParentLayout().getView();
                    if (view.isAttachedToWindow()) {
                        int[] iArr = new int[2];
                        int[] iArr2 = new int[2];
                        viewGroup.getLocationOnScreen(iArr);
                        view.getLocationOnScreen(iArr2);
                        viewGroup.removeView(o2dVar);
                        o2dVar.setTranslationX(iArr[0] - iArr2[0]);
                        o2dVar.setTranslationY(iArr[1] - iArr2[1]);
                        view.addView(o2dVar, new ViewGroup.LayoutParams(-1, -1));
                        viewGroup = view;
                    }
                }
            }
        }
        this.g.run();
        ul.f3(new pxc(this, viewGroup, (byte) 12), 650L);
    }

    public final void c(float f, float f2, float f3) {
        float M = ul.M(60.0f);
        o2d o2dVar = this.h;
        float f4 = M / 2.0f;
        c0d c0dVar = this.i;
        c0dVar.setTranslationX((f - o2dVar.getLeft()) - f4);
        c0dVar.setTranslationY((f2 - o2dVar.getTop()) - f4);
        float f5 = f3 / M;
        c0dVar.setScaleX(f5);
        c0dVar.setScaleY(f5);
    }

    public final RectF d(c0d c0dVar) {
        b32 b32Var = this.a;
        ViewGroup viewGroup = this.b;
        if (b32Var == null) {
            return a(c0dVar, viewGroup);
        }
        ViewGroup viewGroup2 = (ViewGroup) c0dVar.getRootView();
        RectF a = a(c0dVar, viewGroup2);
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
        c0d c0dVar = this.d;
        if (b32Var == null) {
            f(c0dVar, this.c, viewGroup, rectF);
        } else if (c0dVar.isAttachedToWindow() && c0dVar.getRootView() == viewGroup.getRootView()) {
            rectF.set(a(c0dVar, viewGroup));
            rectF.offset(0.0f, -b32Var.E1);
        }
    }
}
