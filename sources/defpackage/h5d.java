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
public final class h5d {
    public final b32 a;
    public final ViewGroup b;
    public final View c;
    public final q2d d;
    public final k1d e;
    public final TL_wallet.walletTransaction f;
    public final Runnable g;
    public final f5d h;
    public final q2d i;
    public final x4d j = new x4d();
    public final PathInterpolator k = new PathInterpolator(0.3f, 0.0f, 0.8f, 0.15f);
    public final float l;
    public final AnimatorSet m;
    public final RectF n;
    public final RectF o;
    public tcc p;
    public boolean q;
    public boolean r;
    public boolean s;
    public final long t;
    public final e5d u;

    public h5d(ViewGroup viewGroup, View view, q2d q2dVar, k1d k1dVar, TL_wallet.walletTransaction wallettransaction, Runnable runnable, b32 b32Var) {
        AnimatorSet animatorSet = new AnimatorSet();
        this.m = animatorSet;
        this.o = new RectF();
        this.t = SystemClock.uptimeMillis();
        this.u = new Runnable(this) {
            public final h5d b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                tcc tccVar;
                TL_wallet.walletTransaction wallettransaction2;
                byte b = r2;
                h5d h5dVar = this.b;
                switch (b) {
                    case 0:
                        q2d q2dVar2 = h5dVar.d;
                        ViewGroup viewGroup2 = h5dVar.b;
                        AnimatorSet animatorSet2 = h5dVar.m;
                        q2d q2dVar3 = h5dVar.i;
                        RectF rectF = h5dVar.o;
                        RectF rectF2 = h5dVar.n;
                        if (!h5dVar.s && !h5dVar.r) {
                            h5dVar.e();
                            h5dVar.c(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            k1d k1dVar2 = h5dVar.e;
                            TL_wallet.walletTransaction wallettransaction3 = h5dVar.f;
                            yjc yjcVar = k1dVar2.z0[0];
                            tcc tccVar2 = null;
                            if (yjcVar != null) {
                                int i = 0;
                                while (true) {
                                    if (i < yjcVar.getChildCount()) {
                                        View childAt = yjcVar.getChildAt(i);
                                        if ((childAt instanceof tcc) && (wallettransaction2 = (tccVar = (tcc) childAt).W) != null && rcc.j(wallettransaction2, wallettransaction3)) {
                                            tccVar2 = tccVar;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                            }
                            if (tccVar2 != null && tccVar2.getWidth() > 0) {
                                tcc tccVar3 = h5dVar.p;
                                if (tccVar3 != tccVar2) {
                                    if (tccVar3 != null) {
                                        tccVar3.f(false);
                                    }
                                    h5dVar.p = tccVar2;
                                    tccVar2.f(true);
                                }
                                q2d pendingDiamond = h5dVar.p.getPendingDiamond();
                                if (h5dVar.q && pendingDiamond != null && pendingDiamond.getWidth() > 0 && !h5dVar.p.isLayoutRequested()) {
                                    rectF.set(h5dVar.d(pendingDiamond));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight()) {
                                        h5dVar.r = true;
                                        q2dVar3.c(q2dVar2);
                                        q2dVar3.setAlpha(1.0f);
                                        q2dVar2.setAlpha(0.0f);
                                        h5dVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                }
                            }
                            if (SystemClock.uptimeMillis() - h5dVar.t <= 450 && viewGroup2.isAttachedToWindow()) {
                                h5dVar.h.postOnAnimation(h5dVar.u);
                                return;
                            }
                            h5dVar.r = true;
                            q2dVar3.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    default:
                        h5dVar.q = true;
                        return;
                }
            }
        };
        this.a = b32Var;
        this.b = viewGroup;
        this.c = view;
        this.d = q2dVar;
        this.l = q2dVar.getAlpha();
        this.e = k1dVar;
        this.f = wallettransaction;
        this.g = runnable;
        RectF a = a(q2dVar, viewGroup);
        this.n = a;
        f5d f5dVar = new f5d(this, viewGroup.getContext());
        this.h = f5dVar;
        f5dVar.setClipChildren(false);
        f5dVar.setClipToPadding(false);
        f5dVar.setClickable(true);
        q2d q2dVar2 = new q2d(60, viewGroup.getContext(), true);
        this.i = q2dVar2;
        q2dVar2.setContinuousRotation(540.0f);
        q2dVar2.c(q2dVar);
        q2dVar2.setAlpha(0.0f);
        f5dVar.addView(q2dVar2, j3f.e(60, 60, 51));
        viewGroup.addView(f5dVar, new ViewGroup.LayoutParams(-1, -1));
        c(a.centerX(), a.centerY(), a.width());
        q2dVar2.l(new Runnable(this) {
            public final h5d b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                tcc tccVar;
                TL_wallet.walletTransaction wallettransaction2;
                byte b = r2;
                h5d h5dVar = this.b;
                switch (b) {
                    case 0:
                        q2d q2dVar22 = h5dVar.d;
                        ViewGroup viewGroup2 = h5dVar.b;
                        AnimatorSet animatorSet2 = h5dVar.m;
                        q2d q2dVar3 = h5dVar.i;
                        RectF rectF = h5dVar.o;
                        RectF rectF2 = h5dVar.n;
                        if (!h5dVar.s && !h5dVar.r) {
                            h5dVar.e();
                            h5dVar.c(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            k1d k1dVar2 = h5dVar.e;
                            TL_wallet.walletTransaction wallettransaction3 = h5dVar.f;
                            yjc yjcVar = k1dVar2.z0[0];
                            tcc tccVar2 = null;
                            if (yjcVar != null) {
                                int i = 0;
                                while (true) {
                                    if (i < yjcVar.getChildCount()) {
                                        View childAt = yjcVar.getChildAt(i);
                                        if ((childAt instanceof tcc) && (wallettransaction2 = (tccVar = (tcc) childAt).W) != null && rcc.j(wallettransaction2, wallettransaction3)) {
                                            tccVar2 = tccVar;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                            }
                            if (tccVar2 != null && tccVar2.getWidth() > 0) {
                                tcc tccVar3 = h5dVar.p;
                                if (tccVar3 != tccVar2) {
                                    if (tccVar3 != null) {
                                        tccVar3.f(false);
                                    }
                                    h5dVar.p = tccVar2;
                                    tccVar2.f(true);
                                }
                                q2d pendingDiamond = h5dVar.p.getPendingDiamond();
                                if (h5dVar.q && pendingDiamond != null && pendingDiamond.getWidth() > 0 && !h5dVar.p.isLayoutRequested()) {
                                    rectF.set(h5dVar.d(pendingDiamond));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight()) {
                                        h5dVar.r = true;
                                        q2dVar3.c(q2dVar22);
                                        q2dVar3.setAlpha(1.0f);
                                        q2dVar22.setAlpha(0.0f);
                                        h5dVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                }
                            }
                            if (SystemClock.uptimeMillis() - h5dVar.t <= 450 && viewGroup2.isAttachedToWindow()) {
                                h5dVar.h.postOnAnimation(h5dVar.u);
                                return;
                            }
                            h5dVar.r = true;
                            q2dVar3.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    default:
                        h5dVar.q = true;
                        return;
                }
            }
        });
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(600L);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new h4d(this, (byte) 2));
        animatorSet.playTogether(ofFloat);
        animatorSet.addListener(new g5d(this, b32Var, q2dVar));
        k1dVar.X0();
        k1dVar.g1(false);
        za zaVar = k1dVar.a;
        if (zaVar != null) {
            zaVar.H0();
            k1dVar.a.g3.g1(0, 0);
            yjc yjcVar = k1dVar.z0[0];
            if (yjcVar != null) {
                tjc tjcVar = yjcVar.h3;
                yjcVar.H0();
                tjcVar.O(false);
                for (int i = 0; i < tjcVar.E.size(); i++) {
                    iic G = tjcVar.G(i);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof TL_wallet.walletTransaction) {
                            TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                            int i2 = rcc.b;
                            if ((wallettransaction2 instanceof qcc ? ((qcc) wallettransaction2).a : wallettransaction2) == wallettransaction || c.A0((TL_wallet.walletTransaction) obj, wallettransaction)) {
                                yjcVar.g3.g1(i, 0);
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
        e5d e5dVar = this.u;
        f5d f5dVar = this.h;
        f5dVar.removeCallbacks(e5dVar);
        q2d q2dVar = this.i;
        q2dVar.l(null);
        tcc tccVar = this.p;
        if (tccVar != null && (wallettransaction = tccVar.W) != null && rcc.j(wallettransaction, this.f)) {
            q2d pendingDiamond = this.p.getPendingDiamond();
            if (pendingDiamond != null) {
                pendingDiamond.c(q2dVar);
            }
            this.p.f(false);
            RectF rectF = this.o;
            if (!rectF.isEmpty()) {
                float centerY = (((rectF.centerY() - (Math.min(this.n.centerY(), rectF.centerY()) - bm.M(150.0f))) * 2.0f) / 0.6f) / bm.p;
                tcc tccVar2 = this.p;
                tccVar2.d();
                nza nzaVar = new nza(new vo4(0.0f));
                tccVar2.M = nzaVar;
                oza ozaVar = new oza(0.0f);
                ozaVar.a(0.65f);
                ozaVar.b(200.0f);
                nzaVar.m = ozaVar;
                tccVar2.M.f(0.001f);
                tccVar2.M.a = Math.max(20.0f, Math.min(36.0f, centerY * 0.04f));
                tccVar2.M.b(new p20(tccVar2, (byte) 18));
                tccVar2.M.h();
            }
        }
        q2dVar.setPaused(true);
        f5dVar.removeView(q2dVar);
        f5dVar.setClickable(false);
        this.d.setAlpha(this.l);
        b32 b32Var = this.a;
        ViewGroup viewGroup = this.b;
        if (b32Var == null) {
            this.c.setTranslationY(0.0f);
        } else {
            b32Var.V0(1.0f);
            if (this.j.d()) {
                k1d k1dVar = this.e;
                if (k1dVar.getParentLayout() != null) {
                    ViewGroup view = k1dVar.getParentLayout().getView();
                    if (view.isAttachedToWindow()) {
                        int[] iArr = new int[2];
                        int[] iArr2 = new int[2];
                        viewGroup.getLocationOnScreen(iArr);
                        view.getLocationOnScreen(iArr2);
                        viewGroup.removeView(f5dVar);
                        f5dVar.setTranslationX(iArr[0] - iArr2[0]);
                        f5dVar.setTranslationY(iArr[1] - iArr2[1]);
                        view.addView(f5dVar, new ViewGroup.LayoutParams(-1, -1));
                        viewGroup = view;
                    }
                }
            }
        }
        this.g.run();
        bm.g3(new iwc(this, viewGroup, (byte) 23), 650L);
    }

    public final void c(float f, float f2, float f3) {
        float M = bm.M(60.0f);
        f5d f5dVar = this.h;
        float f4 = M / 2.0f;
        q2d q2dVar = this.i;
        q2dVar.setTranslationX((f - f5dVar.getLeft()) - f4);
        q2dVar.setTranslationY((f2 - f5dVar.getTop()) - f4);
        float f5 = f3 / M;
        q2dVar.setScaleX(f5);
        q2dVar.setScaleY(f5);
    }

    public final RectF d(q2d q2dVar) {
        b32 b32Var = this.a;
        ViewGroup viewGroup = this.b;
        if (b32Var == null) {
            return a(q2dVar, viewGroup);
        }
        ViewGroup viewGroup2 = (ViewGroup) q2dVar.getRootView();
        RectF a = a(q2dVar, viewGroup2);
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
        q2d q2dVar = this.d;
        if (b32Var == null) {
            f(q2dVar, this.c, viewGroup, rectF);
        } else if (q2dVar.isAttachedToWindow() && q2dVar.getRootView() == viewGroup.getRootView()) {
            rectF.set(a(q2dVar, viewGroup));
            rectF.offset(0.0f, -b32Var.E1);
        }
    }
}
