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
public final class v4d {
    public final b32 a;
    public final ViewGroup b;
    public final View c;
    public final f2d d;
    public final z0d e;
    public final TL_wallet.walletTransaction f;
    public final Runnable g;
    public final t4d h;
    public final f2d i;
    public final l4d j = new l4d();
    public final PathInterpolator k = new PathInterpolator(0.3f, 0.0f, 0.8f, 0.15f);
    public final float l;
    public final AnimatorSet m;
    public final RectF n;
    public final RectF o;
    public kcc p;
    public boolean q;
    public boolean r;
    public boolean s;
    public final long t;
    public final s4d u;

    public v4d(ViewGroup viewGroup, View view, f2d f2dVar, z0d z0dVar, TL_wallet.walletTransaction wallettransaction, Runnable runnable, b32 b32Var) {
        AnimatorSet animatorSet = new AnimatorSet();
        this.m = animatorSet;
        this.o = new RectF();
        this.t = SystemClock.uptimeMillis();
        this.u = new Runnable(this) {
            public final v4d b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                kcc kccVar;
                TL_wallet.walletTransaction wallettransaction2;
                byte b = r2;
                v4d v4dVar = this.b;
                switch (b) {
                    case 0:
                        f2d f2dVar2 = v4dVar.d;
                        ViewGroup viewGroup2 = v4dVar.b;
                        AnimatorSet animatorSet2 = v4dVar.m;
                        f2d f2dVar3 = v4dVar.i;
                        RectF rectF = v4dVar.o;
                        RectF rectF2 = v4dVar.n;
                        if (!v4dVar.s && !v4dVar.r) {
                            v4dVar.e();
                            v4dVar.c(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            z0d z0dVar2 = v4dVar.e;
                            TL_wallet.walletTransaction wallettransaction3 = v4dVar.f;
                            pjc pjcVar = z0dVar2.z0[0];
                            kcc kccVar2 = null;
                            if (pjcVar != null) {
                                int i = 0;
                                while (true) {
                                    if (i < pjcVar.getChildCount()) {
                                        View childAt = pjcVar.getChildAt(i);
                                        if ((childAt instanceof kcc) && (wallettransaction2 = (kccVar = (kcc) childAt).W) != null && icc.j(wallettransaction2, wallettransaction3)) {
                                            kccVar2 = kccVar;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                            }
                            if (kccVar2 != null && kccVar2.getWidth() > 0) {
                                kcc kccVar3 = v4dVar.p;
                                if (kccVar3 != kccVar2) {
                                    if (kccVar3 != null) {
                                        kccVar3.f(false);
                                    }
                                    v4dVar.p = kccVar2;
                                    kccVar2.f(true);
                                }
                                f2d pendingDiamond = v4dVar.p.getPendingDiamond();
                                if (v4dVar.q && pendingDiamond != null && pendingDiamond.getWidth() > 0 && !v4dVar.p.isLayoutRequested()) {
                                    rectF.set(v4dVar.d(pendingDiamond));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight()) {
                                        v4dVar.r = true;
                                        f2dVar3.c(f2dVar2);
                                        f2dVar3.setAlpha(1.0f);
                                        f2dVar2.setAlpha(0.0f);
                                        v4dVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                }
                            }
                            if (SystemClock.uptimeMillis() - v4dVar.t <= 450 && viewGroup2.isAttachedToWindow()) {
                                v4dVar.h.postOnAnimation(v4dVar.u);
                                return;
                            }
                            v4dVar.r = true;
                            f2dVar3.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    default:
                        v4dVar.q = true;
                        return;
                }
            }
        };
        this.a = b32Var;
        this.b = viewGroup;
        this.c = view;
        this.d = f2dVar;
        this.l = f2dVar.getAlpha();
        this.e = z0dVar;
        this.f = wallettransaction;
        this.g = runnable;
        RectF a = a(f2dVar, viewGroup);
        this.n = a;
        t4d t4dVar = new t4d(this, viewGroup.getContext());
        this.h = t4dVar;
        t4dVar.setClipChildren(false);
        t4dVar.setClipToPadding(false);
        t4dVar.setClickable(true);
        f2d f2dVar2 = new f2d(60, viewGroup.getContext(), true);
        this.i = f2dVar2;
        f2dVar2.setContinuousRotation(540.0f);
        f2dVar2.c(f2dVar);
        f2dVar2.setAlpha(0.0f);
        t4dVar.addView(f2dVar2, x2f.e(60, 60, 51));
        viewGroup.addView(t4dVar, new ViewGroup.LayoutParams(-1, -1));
        c(a.centerX(), a.centerY(), a.width());
        f2dVar2.l(new Runnable(this) {
            public final v4d b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                kcc kccVar;
                TL_wallet.walletTransaction wallettransaction2;
                byte b = r2;
                v4d v4dVar = this.b;
                switch (b) {
                    case 0:
                        f2d f2dVar22 = v4dVar.d;
                        ViewGroup viewGroup2 = v4dVar.b;
                        AnimatorSet animatorSet2 = v4dVar.m;
                        f2d f2dVar3 = v4dVar.i;
                        RectF rectF = v4dVar.o;
                        RectF rectF2 = v4dVar.n;
                        if (!v4dVar.s && !v4dVar.r) {
                            v4dVar.e();
                            v4dVar.c(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            z0d z0dVar2 = v4dVar.e;
                            TL_wallet.walletTransaction wallettransaction3 = v4dVar.f;
                            pjc pjcVar = z0dVar2.z0[0];
                            kcc kccVar2 = null;
                            if (pjcVar != null) {
                                int i = 0;
                                while (true) {
                                    if (i < pjcVar.getChildCount()) {
                                        View childAt = pjcVar.getChildAt(i);
                                        if ((childAt instanceof kcc) && (wallettransaction2 = (kccVar = (kcc) childAt).W) != null && icc.j(wallettransaction2, wallettransaction3)) {
                                            kccVar2 = kccVar;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                            }
                            if (kccVar2 != null && kccVar2.getWidth() > 0) {
                                kcc kccVar3 = v4dVar.p;
                                if (kccVar3 != kccVar2) {
                                    if (kccVar3 != null) {
                                        kccVar3.f(false);
                                    }
                                    v4dVar.p = kccVar2;
                                    kccVar2.f(true);
                                }
                                f2d pendingDiamond = v4dVar.p.getPendingDiamond();
                                if (v4dVar.q && pendingDiamond != null && pendingDiamond.getWidth() > 0 && !v4dVar.p.isLayoutRequested()) {
                                    rectF.set(v4dVar.d(pendingDiamond));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight()) {
                                        v4dVar.r = true;
                                        f2dVar3.c(f2dVar22);
                                        f2dVar3.setAlpha(1.0f);
                                        f2dVar22.setAlpha(0.0f);
                                        v4dVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                }
                            }
                            if (SystemClock.uptimeMillis() - v4dVar.t <= 450 && viewGroup2.isAttachedToWindow()) {
                                v4dVar.h.postOnAnimation(v4dVar.u);
                                return;
                            }
                            v4dVar.r = true;
                            f2dVar3.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    default:
                        v4dVar.q = true;
                        return;
                }
            }
        });
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(600L);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new v3d(this, (byte) 2));
        animatorSet.playTogether(ofFloat);
        animatorSet.addListener(new u4d(this, b32Var, f2dVar));
        z0dVar.X0();
        z0dVar.g1(false);
        za zaVar = z0dVar.a;
        if (zaVar != null) {
            zaVar.H0();
            z0dVar.a.g3.g1(0, 0);
            pjc pjcVar = z0dVar.z0[0];
            if (pjcVar != null) {
                kjc kjcVar = pjcVar.h3;
                pjcVar.H0();
                kjcVar.O(false);
                for (int i = 0; i < kjcVar.E.size(); i++) {
                    zhc G = kjcVar.G(i);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof TL_wallet.walletTransaction) {
                            TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                            int i2 = icc.b;
                            if ((wallettransaction2 instanceof hcc ? ((hcc) wallettransaction2).a : wallettransaction2) == wallettransaction || c.A0((TL_wallet.walletTransaction) obj, wallettransaction)) {
                                pjcVar.g3.g1(i, 0);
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
        s4d s4dVar = this.u;
        t4d t4dVar = this.h;
        t4dVar.removeCallbacks(s4dVar);
        f2d f2dVar = this.i;
        f2dVar.l(null);
        kcc kccVar = this.p;
        if (kccVar != null && (wallettransaction = kccVar.W) != null && icc.j(wallettransaction, this.f)) {
            f2d pendingDiamond = this.p.getPendingDiamond();
            if (pendingDiamond != null) {
                pendingDiamond.c(f2dVar);
            }
            this.p.f(false);
            RectF rectF = this.o;
            if (!rectF.isEmpty()) {
                float centerY = (((rectF.centerY() - (Math.min(this.n.centerY(), rectF.centerY()) - bm.M(150.0f))) * 2.0f) / 0.6f) / bm.p;
                kcc kccVar2 = this.p;
                kccVar2.d();
                jza jzaVar = new jza(new so4(0.0f));
                kccVar2.M = jzaVar;
                kza kzaVar = new kza(0.0f);
                kzaVar.a(0.65f);
                kzaVar.b(200.0f);
                jzaVar.m = kzaVar;
                kccVar2.M.f(0.001f);
                kccVar2.M.a = Math.max(20.0f, Math.min(36.0f, centerY * 0.04f));
                kccVar2.M.b(new p20(kccVar2, (byte) 18));
                kccVar2.M.h();
            }
        }
        f2dVar.setPaused(true);
        t4dVar.removeView(f2dVar);
        t4dVar.setClickable(false);
        this.d.setAlpha(this.l);
        b32 b32Var = this.a;
        ViewGroup viewGroup = this.b;
        if (b32Var == null) {
            this.c.setTranslationY(0.0f);
        } else {
            b32Var.V0(1.0f);
            if (this.j.d()) {
                z0d z0dVar = this.e;
                if (z0dVar.getParentLayout() != null) {
                    ViewGroup view = z0dVar.getParentLayout().getView();
                    if (view.isAttachedToWindow()) {
                        int[] iArr = new int[2];
                        int[] iArr2 = new int[2];
                        viewGroup.getLocationOnScreen(iArr);
                        view.getLocationOnScreen(iArr2);
                        viewGroup.removeView(t4dVar);
                        t4dVar.setTranslationX(iArr[0] - iArr2[0]);
                        t4dVar.setTranslationY(iArr[1] - iArr2[1]);
                        view.addView(t4dVar, new ViewGroup.LayoutParams(-1, -1));
                        viewGroup = view;
                    }
                }
            }
        }
        this.g.run();
        bm.g3(new qxc(this, viewGroup, (byte) 22), 650L);
    }

    public final void c(float f, float f2, float f3) {
        float M = bm.M(60.0f);
        t4d t4dVar = this.h;
        float f4 = M / 2.0f;
        f2d f2dVar = this.i;
        f2dVar.setTranslationX((f - t4dVar.getLeft()) - f4);
        f2dVar.setTranslationY((f2 - t4dVar.getTop()) - f4);
        float f5 = f3 / M;
        f2dVar.setScaleX(f5);
        f2dVar.setScaleY(f5);
    }

    public final RectF d(f2d f2dVar) {
        b32 b32Var = this.a;
        ViewGroup viewGroup = this.b;
        if (b32Var == null) {
            return a(f2dVar, viewGroup);
        }
        ViewGroup viewGroup2 = (ViewGroup) f2dVar.getRootView();
        RectF a = a(f2dVar, viewGroup2);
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
        f2d f2dVar = this.d;
        if (b32Var == null) {
            f(f2dVar, this.c, viewGroup, rectF);
        } else if (f2dVar.isAttachedToWindow() && f2dVar.getRootView() == viewGroup.getRootView()) {
            rectF.set(a(f2dVar, viewGroup));
            rectF.offset(0.0f, -b32Var.E1);
        }
    }
}
