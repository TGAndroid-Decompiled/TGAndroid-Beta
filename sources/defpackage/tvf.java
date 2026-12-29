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
public final class tvf {
    public final w22 a;
    public final ViewGroup b;
    public final View c;
    public final btf d;
    public final wrf e;
    public final TL_wallet.walletTransaction f;
    public final Runnable g;
    public final rvf h;
    public final btf i;
    public final ivf j = new ivf();
    public final PathInterpolator k = new PathInterpolator(0.3f, 0.0f, 0.8f, 0.15f);
    public final float l;
    public final AnimatorSet m;
    public final RectF n;
    public final RectF o;
    public r0f p;
    public boolean q;
    public boolean r;
    public boolean s;
    public final long t;
    public final qvf u;

    public tvf(ViewGroup viewGroup, View view, btf btfVar, wrf wrfVar, TL_wallet.walletTransaction wallettransaction, Runnable runnable, w22 w22Var) {
        AnimatorSet animatorSet = new AnimatorSet();
        this.m = animatorSet;
        this.o = new RectF();
        this.t = SystemClock.uptimeMillis();
        this.u = new Runnable(this) {
            public final tvf b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                r0f r0fVar;
                TL_wallet.walletTransaction wallettransaction2;
                byte b = r2;
                tvf tvfVar = this.b;
                switch (b) {
                    case 0:
                        btf btfVar2 = tvfVar.d;
                        ViewGroup viewGroup2 = tvfVar.b;
                        AnimatorSet animatorSet2 = tvfVar.m;
                        btf btfVar3 = tvfVar.i;
                        RectF rectF = tvfVar.o;
                        RectF rectF2 = tvfVar.n;
                        if (!tvfVar.s && !tvfVar.r) {
                            tvfVar.e();
                            tvfVar.c(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            wrf wrfVar2 = tvfVar.e;
                            TL_wallet.walletTransaction wallettransaction3 = tvfVar.f;
                            l8f l8fVar = wrfVar2.C0[0];
                            r0f r0fVar2 = null;
                            if (l8fVar != null) {
                                int i = 0;
                                while (true) {
                                    if (i < l8fVar.getChildCount()) {
                                        View childAt = l8fVar.getChildAt(i);
                                        if ((childAt instanceof r0f) && (wallettransaction2 = (r0fVar = (r0f) childAt).c0) != null && p0f.j(wallettransaction2, wallettransaction3)) {
                                            r0fVar2 = r0fVar;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                            }
                            if (r0fVar2 != null && r0fVar2.getWidth() > 0) {
                                r0f r0fVar3 = tvfVar.p;
                                if (r0fVar3 != r0fVar2) {
                                    if (r0fVar3 != null) {
                                        r0fVar3.f(false);
                                    }
                                    tvfVar.p = r0fVar2;
                                    r0fVar2.f(true);
                                }
                                btf pendingDiamond = tvfVar.p.getPendingDiamond();
                                if (tvfVar.q && pendingDiamond != null && pendingDiamond.getWidth() > 0 && !tvfVar.p.isLayoutRequested()) {
                                    rectF.set(tvfVar.d(pendingDiamond));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight()) {
                                        tvfVar.r = true;
                                        btfVar3.c(btfVar2);
                                        btfVar3.setAlpha(1.0f);
                                        btfVar2.setAlpha(0.0f);
                                        tvfVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                }
                            }
                            if (SystemClock.uptimeMillis() - tvfVar.t <= 450 && viewGroup2.isAttachedToWindow()) {
                                tvfVar.h.postOnAnimation(tvfVar.u);
                                return;
                            }
                            tvfVar.r = true;
                            btfVar3.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    default:
                        tvfVar.q = true;
                        return;
                }
            }
        };
        this.a = w22Var;
        this.b = viewGroup;
        this.c = view;
        this.d = btfVar;
        this.l = btfVar.getAlpha();
        this.e = wrfVar;
        this.f = wallettransaction;
        this.g = runnable;
        RectF a = a(btfVar, viewGroup);
        this.n = a;
        rvf rvfVar = new rvf(this, viewGroup.getContext());
        this.h = rvfVar;
        rvfVar.setClipChildren(false);
        rvfVar.setClipToPadding(false);
        rvfVar.setClickable(true);
        btf btfVar2 = new btf(60, viewGroup.getContext(), true);
        this.i = btfVar2;
        btfVar2.setContinuousRotation(540.0f);
        btfVar2.c(btfVar);
        btfVar2.setAlpha(0.0f);
        rvfVar.addView(btfVar2, euh.e(60, 60, 51));
        viewGroup.addView(rvfVar, new ViewGroup.LayoutParams(-1, -1));
        c(a.centerX(), a.centerY(), a.width());
        btfVar2.l(new Runnable(this) {
            public final tvf b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                r0f r0fVar;
                TL_wallet.walletTransaction wallettransaction2;
                byte b = r2;
                tvf tvfVar = this.b;
                switch (b) {
                    case 0:
                        btf btfVar22 = tvfVar.d;
                        ViewGroup viewGroup2 = tvfVar.b;
                        AnimatorSet animatorSet2 = tvfVar.m;
                        btf btfVar3 = tvfVar.i;
                        RectF rectF = tvfVar.o;
                        RectF rectF2 = tvfVar.n;
                        if (!tvfVar.s && !tvfVar.r) {
                            tvfVar.e();
                            tvfVar.c(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            wrf wrfVar2 = tvfVar.e;
                            TL_wallet.walletTransaction wallettransaction3 = tvfVar.f;
                            l8f l8fVar = wrfVar2.C0[0];
                            r0f r0fVar2 = null;
                            if (l8fVar != null) {
                                int i = 0;
                                while (true) {
                                    if (i < l8fVar.getChildCount()) {
                                        View childAt = l8fVar.getChildAt(i);
                                        if ((childAt instanceof r0f) && (wallettransaction2 = (r0fVar = (r0f) childAt).c0) != null && p0f.j(wallettransaction2, wallettransaction3)) {
                                            r0fVar2 = r0fVar;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                            }
                            if (r0fVar2 != null && r0fVar2.getWidth() > 0) {
                                r0f r0fVar3 = tvfVar.p;
                                if (r0fVar3 != r0fVar2) {
                                    if (r0fVar3 != null) {
                                        r0fVar3.f(false);
                                    }
                                    tvfVar.p = r0fVar2;
                                    r0fVar2.f(true);
                                }
                                btf pendingDiamond = tvfVar.p.getPendingDiamond();
                                if (tvfVar.q && pendingDiamond != null && pendingDiamond.getWidth() > 0 && !tvfVar.p.isLayoutRequested()) {
                                    rectF.set(tvfVar.d(pendingDiamond));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight()) {
                                        tvfVar.r = true;
                                        btfVar3.c(btfVar22);
                                        btfVar3.setAlpha(1.0f);
                                        btfVar22.setAlpha(0.0f);
                                        tvfVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                }
                            }
                            if (SystemClock.uptimeMillis() - tvfVar.t <= 450 && viewGroup2.isAttachedToWindow()) {
                                tvfVar.h.postOnAnimation(tvfVar.u);
                                return;
                            }
                            tvfVar.r = true;
                            btfVar3.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    default:
                        tvfVar.q = true;
                        return;
                }
            }
        });
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(600L);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new mtf(this, (byte) 5));
        animatorSet.playTogether(ofFloat);
        animatorSet.addListener(new svf(this, w22Var, btfVar));
        wrfVar.h1();
        wrfVar.q1(false);
        xa xaVar = wrfVar.a;
        if (xaVar != null) {
            xaVar.I0();
            wrfVar.a.i3.g1(0, 0);
            l8f l8fVar = wrfVar.C0[0];
            if (l8fVar != null) {
                f8f f8fVar = l8fVar.j3;
                l8fVar.I0();
                f8fVar.O(false);
                for (int i = 0; i < f8fVar.H.size(); i++) {
                    v6f G = f8fVar.G(i);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof TL_wallet.walletTransaction) {
                            TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                            int i2 = p0f.b;
                            if ((wallettransaction2 instanceof o0f ? ((o0f) wallettransaction2).a : wallettransaction2) == wallettransaction || c.D0((TL_wallet.walletTransaction) obj, wallettransaction)) {
                                l8fVar.i3.g1(i, 0);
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
        qvf qvfVar = this.u;
        rvf rvfVar = this.h;
        rvfVar.removeCallbacks(qvfVar);
        btf btfVar = this.i;
        btfVar.l(null);
        r0f r0fVar = this.p;
        if (r0fVar != null && (wallettransaction = r0fVar.c0) != null && p0f.j(wallettransaction, this.f)) {
            btf pendingDiamond = this.p.getPendingDiamond();
            if (pendingDiamond != null) {
                pendingDiamond.c(btfVar);
            }
            this.p.f(false);
            RectF rectF = this.o;
            if (!rectF.isEmpty()) {
                float centerY = (((rectF.centerY() - (Math.min(this.n.centerY(), rectF.centerY()) - nm.M(150.0f))) * 2.0f) / 0.6f) / nm.p;
                r0f r0fVar2 = this.p;
                r0fVar2.d();
                sza szaVar = new sza(new pp4(0.0f));
                r0fVar2.P = szaVar;
                tza tzaVar = new tza(0.0f);
                tzaVar.a(0.65f);
                tzaVar.b(200.0f);
                szaVar.m = tzaVar;
                r0fVar2.P.f(0.001f);
                r0fVar2.P.a = Math.max(20.0f, Math.min(36.0f, centerY * 0.04f));
                r0fVar2.P.b(new j30(r0fVar2, (byte) 18));
                r0fVar2.P.h();
            }
        }
        btfVar.setPaused(true);
        rvfVar.removeView(btfVar);
        rvfVar.setClickable(false);
        this.d.setAlpha(this.l);
        w22 w22Var = this.a;
        ViewGroup viewGroup = this.b;
        if (w22Var == null) {
            this.c.setTranslationY(0.0f);
        } else {
            w22Var.V0(1.0f);
            if (this.j.d()) {
                wrf wrfVar = this.e;
                if (wrfVar.getParentLayout() != null) {
                    ViewGroup view = wrfVar.getParentLayout().getView();
                    if (view.isAttachedToWindow()) {
                        int[] iArr = new int[2];
                        int[] iArr2 = new int[2];
                        viewGroup.getLocationOnScreen(iArr);
                        view.getLocationOnScreen(iArr2);
                        viewGroup.removeView(rvfVar);
                        rvfVar.setTranslationX(iArr[0] - iArr2[0]);
                        rvfVar.setTranslationY(iArr[1] - iArr2[1]);
                        view.addView(rvfVar, new ViewGroup.LayoutParams(-1, -1));
                        viewGroup = view;
                    }
                }
            }
        }
        this.g.run();
        nm.i3(new lkf(this, viewGroup, (byte) 29), 650L);
    }

    public final void c(float f, float f2, float f3) {
        float M = nm.M(60.0f);
        rvf rvfVar = this.h;
        float f4 = M / 2.0f;
        btf btfVar = this.i;
        btfVar.setTranslationX((f - rvfVar.getLeft()) - f4);
        btfVar.setTranslationY((f2 - rvfVar.getTop()) - f4);
        float f5 = f3 / M;
        btfVar.setScaleX(f5);
        btfVar.setScaleY(f5);
    }

    public final RectF d(btf btfVar) {
        w22 w22Var = this.a;
        ViewGroup viewGroup = this.b;
        if (w22Var == null) {
            return a(btfVar, viewGroup);
        }
        ViewGroup viewGroup2 = (ViewGroup) btfVar.getRootView();
        RectF a = a(btfVar, viewGroup2);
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
        btf btfVar = this.d;
        if (w22Var == null) {
            f(btfVar, this.c, viewGroup, rectF);
        } else if (btfVar.isAttachedToWindow() && btfVar.getRootView() == viewGroup.getRootView()) {
            rectF.set(a(btfVar, viewGroup));
            rectF.offset(0.0f, -w22Var.H1);
        }
    }
}
