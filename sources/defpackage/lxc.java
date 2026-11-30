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
public final class lxc {
    public final s12 a;
    public final ViewGroup b;
    public final View c;
    public final uuc d;
    public final otc e;
    public final TL_wallet.walletTransaction f;
    public final Runnable g;
    public final jxc h;
    public final uuc i;
    public final bxc j = new bxc();
    public final PathInterpolator k = new PathInterpolator(0.3f, 0.0f, 0.8f, 0.15f);
    public final float l;
    public final AnimatorSet m;
    public final RectF n;
    public final RectF o;
    public c5c p;
    public boolean q;
    public boolean r;
    public boolean s;
    public final long t;
    public final ixc u;

    public lxc(ViewGroup viewGroup, View view, uuc uucVar, otc otcVar, TL_wallet.walletTransaction wallettransaction, Runnable runnable, s12 s12Var) {
        AnimatorSet animatorSet = new AnimatorSet();
        this.m = animatorSet;
        this.o = new RectF();
        this.t = SystemClock.uptimeMillis();
        this.u = new Runnable(this) {
            public final lxc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                c5c c5cVar;
                TL_wallet.walletTransaction wallettransaction2;
                byte b = r2;
                lxc lxcVar = this.b;
                switch (b) {
                    case 0:
                        uuc uucVar2 = lxcVar.d;
                        ViewGroup viewGroup2 = lxcVar.b;
                        AnimatorSet animatorSet2 = lxcVar.m;
                        uuc uucVar3 = lxcVar.i;
                        RectF rectF = lxcVar.o;
                        RectF rectF2 = lxcVar.n;
                        if (!lxcVar.s && !lxcVar.r) {
                            lxcVar.e();
                            lxcVar.c(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            otc otcVar2 = lxcVar.e;
                            TL_wallet.walletTransaction wallettransaction3 = lxcVar.f;
                            hcc hccVar = otcVar2.u0[0];
                            c5c c5cVar2 = null;
                            if (hccVar != null) {
                                int i = 0;
                                while (true) {
                                    if (i < hccVar.getChildCount()) {
                                        View childAt = hccVar.getChildAt(i);
                                        if ((childAt instanceof c5c) && (wallettransaction2 = (c5cVar = (c5c) childAt).S) != null && a5c.j(wallettransaction2, wallettransaction3)) {
                                            c5cVar2 = c5cVar;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                            }
                            if (c5cVar2 != null && c5cVar2.getWidth() > 0) {
                                c5c c5cVar3 = lxcVar.p;
                                if (c5cVar3 != c5cVar2) {
                                    if (c5cVar3 != null) {
                                        c5cVar3.f(false);
                                    }
                                    lxcVar.p = c5cVar2;
                                    c5cVar2.f(true);
                                }
                                uuc pendingDiamond = lxcVar.p.getPendingDiamond();
                                if (lxcVar.q && pendingDiamond != null && pendingDiamond.getWidth() > 0 && !lxcVar.p.isLayoutRequested()) {
                                    rectF.set(lxcVar.d(pendingDiamond));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight()) {
                                        lxcVar.r = true;
                                        uucVar3.c(uucVar2);
                                        uucVar3.setAlpha(1.0f);
                                        uucVar2.setAlpha(0.0f);
                                        lxcVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                }
                            }
                            if (SystemClock.uptimeMillis() - lxcVar.t <= 450 && viewGroup2.isAttachedToWindow()) {
                                lxcVar.h.postOnAnimation(lxcVar.u);
                                return;
                            }
                            lxcVar.r = true;
                            uucVar3.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    default:
                        lxcVar.q = true;
                        return;
                }
            }
        };
        this.a = s12Var;
        this.b = viewGroup;
        this.c = view;
        this.d = uucVar;
        this.l = uucVar.getAlpha();
        this.e = otcVar;
        this.f = wallettransaction;
        this.g = runnable;
        RectF a = a(uucVar, viewGroup);
        this.n = a;
        jxc jxcVar = new jxc(this, viewGroup.getContext());
        this.h = jxcVar;
        jxcVar.setClipChildren(false);
        jxcVar.setClipToPadding(false);
        jxcVar.setClickable(true);
        uuc uucVar2 = new uuc(60, viewGroup.getContext(), true);
        this.i = uucVar2;
        uucVar2.setContinuousRotation(540.0f);
        uucVar2.c(uucVar);
        uucVar2.setAlpha(0.0f);
        jxcVar.addView(uucVar2, que.e(60, 60, 51));
        viewGroup.addView(jxcVar, new ViewGroup.LayoutParams(-1, -1));
        c(a.centerX(), a.centerY(), a.width());
        uucVar2.l(new Runnable(this) {
            public final lxc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                c5c c5cVar;
                TL_wallet.walletTransaction wallettransaction2;
                byte b = r2;
                lxc lxcVar = this.b;
                switch (b) {
                    case 0:
                        uuc uucVar22 = lxcVar.d;
                        ViewGroup viewGroup2 = lxcVar.b;
                        AnimatorSet animatorSet2 = lxcVar.m;
                        uuc uucVar3 = lxcVar.i;
                        RectF rectF = lxcVar.o;
                        RectF rectF2 = lxcVar.n;
                        if (!lxcVar.s && !lxcVar.r) {
                            lxcVar.e();
                            lxcVar.c(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            otc otcVar2 = lxcVar.e;
                            TL_wallet.walletTransaction wallettransaction3 = lxcVar.f;
                            hcc hccVar = otcVar2.u0[0];
                            c5c c5cVar2 = null;
                            if (hccVar != null) {
                                int i = 0;
                                while (true) {
                                    if (i < hccVar.getChildCount()) {
                                        View childAt = hccVar.getChildAt(i);
                                        if ((childAt instanceof c5c) && (wallettransaction2 = (c5cVar = (c5c) childAt).S) != null && a5c.j(wallettransaction2, wallettransaction3)) {
                                            c5cVar2 = c5cVar;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                            }
                            if (c5cVar2 != null && c5cVar2.getWidth() > 0) {
                                c5c c5cVar3 = lxcVar.p;
                                if (c5cVar3 != c5cVar2) {
                                    if (c5cVar3 != null) {
                                        c5cVar3.f(false);
                                    }
                                    lxcVar.p = c5cVar2;
                                    c5cVar2.f(true);
                                }
                                uuc pendingDiamond = lxcVar.p.getPendingDiamond();
                                if (lxcVar.q && pendingDiamond != null && pendingDiamond.getWidth() > 0 && !lxcVar.p.isLayoutRequested()) {
                                    rectF.set(lxcVar.d(pendingDiamond));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight()) {
                                        lxcVar.r = true;
                                        uucVar3.c(uucVar22);
                                        uucVar3.setAlpha(1.0f);
                                        uucVar22.setAlpha(0.0f);
                                        lxcVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                }
                            }
                            if (SystemClock.uptimeMillis() - lxcVar.t <= 450 && viewGroup2.isAttachedToWindow()) {
                                lxcVar.h.postOnAnimation(lxcVar.u);
                                return;
                            }
                            lxcVar.r = true;
                            uucVar3.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    default:
                        lxcVar.q = true;
                        return;
                }
            }
        });
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(600L);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new h2c(this, (byte) 19));
        animatorSet.playTogether(ofFloat);
        animatorSet.addListener(new kxc(this, s12Var, uucVar));
        otcVar.R0();
        otcVar.a1(false);
        va vaVar = otcVar.a;
        if (vaVar != null) {
            vaVar.F0();
            otcVar.a.f3.g1(0, 0);
            hcc hccVar = otcVar.u0[0];
            if (hccVar != null) {
                ccc cccVar = hccVar.g3;
                hccVar.F0();
                cccVar.O(false);
                for (int i = 0; i < cccVar.E.size(); i++) {
                    tac G = cccVar.G(i);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof TL_wallet.walletTransaction) {
                            TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                            int i2 = a5c.b;
                            if ((wallettransaction2 instanceof z4c ? ((z4c) wallettransaction2).a : wallettransaction2) == wallettransaction || c.w0((TL_wallet.walletTransaction) obj, wallettransaction)) {
                                hccVar.f3.g1(i, 0);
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
        ixc ixcVar = this.u;
        jxc jxcVar = this.h;
        jxcVar.removeCallbacks(ixcVar);
        uuc uucVar = this.i;
        uucVar.l(null);
        c5c c5cVar = this.p;
        if (c5cVar != null && (wallettransaction = c5cVar.S) != null && a5c.j(wallettransaction, this.f)) {
            uuc pendingDiamond = this.p.getPendingDiamond();
            if (pendingDiamond != null) {
                pendingDiamond.c(uucVar);
            }
            this.p.f(false);
            RectF rectF = this.o;
            if (!rectF.isEmpty()) {
                float centerY = (((rectF.centerY() - (Math.min(this.n.centerY(), rectF.centerY()) - gl.M(150.0f))) * 2.0f) / 0.6f) / gl.p;
                c5c c5cVar2 = this.p;
                c5cVar2.d();
                hsa hsaVar = new hsa(new tl4(0.0f));
                c5cVar2.I = hsaVar;
                isa isaVar = new isa(0.0f);
                isaVar.a(0.65f);
                isaVar.b(200.0f);
                hsaVar.m = isaVar;
                c5cVar2.I.f(0.001f);
                c5cVar2.I.a = Math.max(20.0f, Math.min(36.0f, centerY * 0.04f));
                c5cVar2.I.b(new h10(c5cVar2, (byte) 19));
                c5cVar2.I.h();
            }
        }
        uucVar.setPaused(true);
        jxcVar.removeView(uucVar);
        jxcVar.setClickable(false);
        this.d.setAlpha(this.l);
        s12 s12Var = this.a;
        ViewGroup viewGroup = this.b;
        if (s12Var == null) {
            this.c.setTranslationY(0.0f);
        } else {
            s12Var.t1(1.0f);
            if (this.j.d()) {
                otc otcVar = this.e;
                if (otcVar.getParentLayout() != null) {
                    ViewGroup view = otcVar.getParentLayout().getView();
                    if (view.isAttachedToWindow()) {
                        int[] iArr = new int[2];
                        int[] iArr2 = new int[2];
                        viewGroup.getLocationOnScreen(iArr);
                        view.getLocationOnScreen(iArr2);
                        viewGroup.removeView(jxcVar);
                        jxcVar.setTranslationX(iArr[0] - iArr2[0]);
                        jxcVar.setTranslationY(iArr[1] - iArr2[1]);
                        view.addView(jxcVar, new ViewGroup.LayoutParams(-1, -1));
                        viewGroup = view;
                    }
                }
            }
        }
        this.g.run();
        gl.e3(new fmc(this, viewGroup, (byte) 29), 650L);
    }

    public final void c(float f, float f2, float f3) {
        float M = gl.M(60.0f);
        jxc jxcVar = this.h;
        float f4 = M / 2.0f;
        uuc uucVar = this.i;
        uucVar.setTranslationX((f - jxcVar.getLeft()) - f4);
        uucVar.setTranslationY((f2 - jxcVar.getTop()) - f4);
        float f5 = f3 / M;
        uucVar.setScaleX(f5);
        uucVar.setScaleY(f5);
    }

    public final RectF d(uuc uucVar) {
        s12 s12Var = this.a;
        ViewGroup viewGroup = this.b;
        if (s12Var == null) {
            return a(uucVar, viewGroup);
        }
        ViewGroup viewGroup2 = (ViewGroup) uucVar.getRootView();
        RectF a = a(uucVar, viewGroup2);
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
        uuc uucVar = this.d;
        if (s12Var == null) {
            f(uucVar, this.c, viewGroup, rectF);
        } else if (uucVar.isAttachedToWindow() && uucVar.getRootView() == viewGroup.getRootView()) {
            rectF.set(a(uucVar, viewGroup));
            rectF.offset(0.0f, s12Var.i4 - s12Var.s2);
        }
    }
}
