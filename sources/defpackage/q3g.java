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
public final class q3g {
    public final s12 a;
    public final ViewGroup b;
    public final View c;
    public final b1g d;
    public final wzf e;
    public final TL_wallet.walletTransaction f;
    public final Runnable g;
    public final o3g h;
    public final b1g i;
    public final g3g j = new g3g();
    public final PathInterpolator k = new PathInterpolator(0.3f, 0.0f, 0.8f, 0.15f);
    public final float l;
    public final AnimatorSet m;
    public final RectF n;
    public final RectF o;
    public b9f p;
    public boolean q;
    public boolean r;
    public boolean s;
    public final long t;
    public final n3g u;

    public q3g(ViewGroup viewGroup, View view, b1g b1gVar, wzf wzfVar, TL_wallet.walletTransaction wallettransaction, Runnable runnable, s12 s12Var) {
        AnimatorSet animatorSet = new AnimatorSet();
        this.m = animatorSet;
        this.o = new RectF();
        this.t = SystemClock.uptimeMillis();
        this.u = new Runnable(this) {
            public final q3g b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                b9f b9fVar;
                TL_wallet.walletTransaction wallettransaction2;
                byte b = r2;
                q3g q3gVar = this.b;
                switch (b) {
                    case 0:
                        b1g b1gVar2 = q3gVar.d;
                        ViewGroup viewGroup2 = q3gVar.b;
                        AnimatorSet animatorSet2 = q3gVar.m;
                        b1g b1gVar3 = q3gVar.i;
                        RectF rectF = q3gVar.o;
                        RectF rectF2 = q3gVar.n;
                        if (!q3gVar.s && !q3gVar.r) {
                            q3gVar.e();
                            q3gVar.c(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            wzf wzfVar2 = q3gVar.e;
                            TL_wallet.walletTransaction wallettransaction3 = q3gVar.f;
                            pgf pgfVar = wzfVar2.C0[0];
                            b9f b9fVar2 = null;
                            if (pgfVar != null) {
                                int i = 0;
                                while (true) {
                                    if (i < pgfVar.getChildCount()) {
                                        View childAt = pgfVar.getChildAt(i);
                                        if ((childAt instanceof b9f) && (wallettransaction2 = (b9fVar = (b9f) childAt).c0) != null && z8f.j(wallettransaction2, wallettransaction3)) {
                                            b9fVar2 = b9fVar;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                            }
                            if (b9fVar2 != null && b9fVar2.getWidth() > 0) {
                                b9f b9fVar3 = q3gVar.p;
                                if (b9fVar3 != b9fVar2) {
                                    if (b9fVar3 != null) {
                                        b9fVar3.f(false);
                                    }
                                    q3gVar.p = b9fVar2;
                                    b9fVar2.f(true);
                                }
                                b1g pendingDiamond = q3gVar.p.getPendingDiamond();
                                if (q3gVar.q && pendingDiamond != null && pendingDiamond.getWidth() > 0 && !q3gVar.p.isLayoutRequested()) {
                                    rectF.set(q3gVar.d(pendingDiamond));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight()) {
                                        q3gVar.r = true;
                                        b1gVar3.c(b1gVar2);
                                        b1gVar3.setAlpha(1.0f);
                                        b1gVar2.setAlpha(0.0f);
                                        q3gVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                }
                            }
                            if (SystemClock.uptimeMillis() - q3gVar.t <= 450 && viewGroup2.isAttachedToWindow()) {
                                q3gVar.h.postOnAnimation(q3gVar.u);
                                return;
                            }
                            q3gVar.r = true;
                            b1gVar3.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    default:
                        q3gVar.q = true;
                        return;
                }
            }
        };
        this.a = s12Var;
        this.b = viewGroup;
        this.c = view;
        this.d = b1gVar;
        this.l = b1gVar.getAlpha();
        this.e = wzfVar;
        this.f = wallettransaction;
        this.g = runnable;
        RectF a = a(b1gVar, viewGroup);
        this.n = a;
        o3g o3gVar = new o3g(this, viewGroup.getContext());
        this.h = o3gVar;
        o3gVar.setClipChildren(false);
        o3gVar.setClipToPadding(false);
        o3gVar.setClickable(true);
        b1g b1gVar2 = new b1g(60, viewGroup.getContext(), true);
        this.i = b1gVar2;
        b1gVar2.setContinuousRotation(540.0f);
        b1gVar2.c(b1gVar);
        b1gVar2.setAlpha(0.0f);
        o3gVar.addView(b1gVar2, g2i.e(60, 60, 51));
        viewGroup.addView(o3gVar, new ViewGroup.LayoutParams(-1, -1));
        c(a.centerX(), a.centerY(), a.width());
        b1gVar2.l(new Runnable(this) {
            public final q3g b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                b9f b9fVar;
                TL_wallet.walletTransaction wallettransaction2;
                byte b = r2;
                q3g q3gVar = this.b;
                switch (b) {
                    case 0:
                        b1g b1gVar22 = q3gVar.d;
                        ViewGroup viewGroup2 = q3gVar.b;
                        AnimatorSet animatorSet2 = q3gVar.m;
                        b1g b1gVar3 = q3gVar.i;
                        RectF rectF = q3gVar.o;
                        RectF rectF2 = q3gVar.n;
                        if (!q3gVar.s && !q3gVar.r) {
                            q3gVar.e();
                            q3gVar.c(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            wzf wzfVar2 = q3gVar.e;
                            TL_wallet.walletTransaction wallettransaction3 = q3gVar.f;
                            pgf pgfVar = wzfVar2.C0[0];
                            b9f b9fVar2 = null;
                            if (pgfVar != null) {
                                int i = 0;
                                while (true) {
                                    if (i < pgfVar.getChildCount()) {
                                        View childAt = pgfVar.getChildAt(i);
                                        if ((childAt instanceof b9f) && (wallettransaction2 = (b9fVar = (b9f) childAt).c0) != null && z8f.j(wallettransaction2, wallettransaction3)) {
                                            b9fVar2 = b9fVar;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                            }
                            if (b9fVar2 != null && b9fVar2.getWidth() > 0) {
                                b9f b9fVar3 = q3gVar.p;
                                if (b9fVar3 != b9fVar2) {
                                    if (b9fVar3 != null) {
                                        b9fVar3.f(false);
                                    }
                                    q3gVar.p = b9fVar2;
                                    b9fVar2.f(true);
                                }
                                b1g pendingDiamond = q3gVar.p.getPendingDiamond();
                                if (q3gVar.q && pendingDiamond != null && pendingDiamond.getWidth() > 0 && !q3gVar.p.isLayoutRequested()) {
                                    rectF.set(q3gVar.d(pendingDiamond));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight()) {
                                        q3gVar.r = true;
                                        b1gVar3.c(b1gVar22);
                                        b1gVar3.setAlpha(1.0f);
                                        b1gVar22.setAlpha(0.0f);
                                        q3gVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                }
                            }
                            if (SystemClock.uptimeMillis() - q3gVar.t <= 450 && viewGroup2.isAttachedToWindow()) {
                                q3gVar.h.postOnAnimation(q3gVar.u);
                                return;
                            }
                            q3gVar.r = true;
                            b1gVar3.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    default:
                        q3gVar.q = true;
                        return;
                }
            }
        });
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(600L);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new m1g(this, (byte) 5));
        animatorSet.playTogether(ofFloat);
        animatorSet.addListener(new p3g(this, s12Var, b1gVar));
        wzfVar.h1();
        wzfVar.q1(false);
        za zaVar = wzfVar.a;
        if (zaVar != null) {
            zaVar.I0();
            wzfVar.a.i3.g1(0, 0);
            pgf pgfVar = wzfVar.C0[0];
            if (pgfVar != null) {
                kgf kgfVar = pgfVar.j3;
                pgfVar.I0();
                kgfVar.O(false);
                for (int i = 0; i < kgfVar.H.size(); i++) {
                    aff G = kgfVar.G(i);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof TL_wallet.walletTransaction) {
                            TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                            int i2 = z8f.b;
                            if ((wallettransaction2 instanceof y8f ? ((y8f) wallettransaction2).a : wallettransaction2) == wallettransaction || c.D0((TL_wallet.walletTransaction) obj, wallettransaction)) {
                                pgfVar.i3.g1(i, 0);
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
        n3g n3gVar = this.u;
        o3g o3gVar = this.h;
        o3gVar.removeCallbacks(n3gVar);
        b1g b1gVar = this.i;
        b1gVar.l(null);
        b9f b9fVar = this.p;
        if (b9fVar != null && (wallettransaction = b9fVar.c0) != null && z8f.j(wallettransaction, this.f)) {
            b1g pendingDiamond = this.p.getPendingDiamond();
            if (pendingDiamond != null) {
                pendingDiamond.c(b1gVar);
            }
            this.p.f(false);
            RectF rectF = this.o;
            if (!rectF.isEmpty()) {
                float centerY = (((rectF.centerY() - (Math.min(this.n.centerY(), rectF.centerY()) - pm.M(150.0f))) * 2.0f) / 0.6f) / pm.p;
                b9f b9fVar2 = this.p;
                b9fVar2.d();
                ata ataVar = new ata(new dn4(0.0f));
                b9fVar2.P = ataVar;
                bta btaVar = new bta(0.0f);
                btaVar.a(0.65f);
                btaVar.b(200.0f);
                ataVar.m = btaVar;
                b9fVar2.P.f(0.001f);
                b9fVar2.P.a = Math.max(20.0f, Math.min(36.0f, centerY * 0.04f));
                b9fVar2.P.b(new e30(b9fVar2, (byte) 18));
                b9fVar2.P.h();
            }
        }
        b1gVar.setPaused(true);
        o3gVar.removeView(b1gVar);
        o3gVar.setClickable(false);
        this.d.setAlpha(this.l);
        s12 s12Var = this.a;
        ViewGroup viewGroup = this.b;
        if (s12Var == null) {
            this.c.setTranslationY(0.0f);
        } else {
            s12Var.V0(1.0f);
            if (this.j.d()) {
                wzf wzfVar = this.e;
                if (wzfVar.getParentLayout() != null) {
                    ViewGroup view = wzfVar.getParentLayout().getView();
                    if (view.isAttachedToWindow()) {
                        int[] iArr = new int[2];
                        int[] iArr2 = new int[2];
                        viewGroup.getLocationOnScreen(iArr);
                        view.getLocationOnScreen(iArr2);
                        viewGroup.removeView(o3gVar);
                        o3gVar.setTranslationX(iArr[0] - iArr2[0]);
                        o3gVar.setTranslationY(iArr[1] - iArr2[1]);
                        view.addView(o3gVar, new ViewGroup.LayoutParams(-1, -1));
                        viewGroup = view;
                    }
                }
            }
        }
        this.g.run();
        pm.i3(new psf(this, viewGroup, (byte) 29), 650L);
    }

    public final void c(float f, float f2, float f3) {
        float M = pm.M(60.0f);
        o3g o3gVar = this.h;
        float f4 = M / 2.0f;
        b1g b1gVar = this.i;
        b1gVar.setTranslationX((f - o3gVar.getLeft()) - f4);
        b1gVar.setTranslationY((f2 - o3gVar.getTop()) - f4);
        float f5 = f3 / M;
        b1gVar.setScaleX(f5);
        b1gVar.setScaleY(f5);
    }

    public final RectF d(b1g b1gVar) {
        s12 s12Var = this.a;
        ViewGroup viewGroup = this.b;
        if (s12Var == null) {
            return a(b1gVar, viewGroup);
        }
        ViewGroup viewGroup2 = (ViewGroup) b1gVar.getRootView();
        RectF a = a(b1gVar, viewGroup2);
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
        s12 s12Var = this.a;
        b1g b1gVar = this.d;
        if (s12Var == null) {
            f(b1gVar, this.c, viewGroup, rectF);
        } else if (b1gVar.isAttachedToWindow() && b1gVar.getRootView() == viewGroup.getRootView()) {
            rectF.set(a(b1gVar, viewGroup));
            rectF.offset(0.0f, -s12Var.H1);
        }
    }
}
