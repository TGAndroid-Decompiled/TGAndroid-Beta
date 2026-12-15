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
public final class j5d {
    public final b32 a;
    public final ViewGroup b;
    public final View c;
    public final t2d d;
    public final m1d e;
    public final TL_wallet.walletTransaction f;
    public final Runnable g;
    public final h5d h;
    public final t2d i;
    public final z4d j = new z4d();
    public final PathInterpolator k = new PathInterpolator(0.3f, 0.0f, 0.8f, 0.15f);
    public final float l;
    public final AnimatorSet m;
    public final RectF n;
    public final RectF o;
    public vcc p;
    public boolean q;
    public boolean r;
    public boolean s;
    public final long t;
    public final g5d u;

    public j5d(ViewGroup viewGroup, View view, t2d t2dVar, m1d m1dVar, TL_wallet.walletTransaction wallettransaction, Runnable runnable, b32 b32Var) {
        AnimatorSet animatorSet = new AnimatorSet();
        this.m = animatorSet;
        this.o = new RectF();
        this.t = SystemClock.uptimeMillis();
        this.u = new Runnable(this) {
            public final j5d b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                vcc vccVar;
                TL_wallet.walletTransaction wallettransaction2;
                byte b = r2;
                j5d j5dVar = this.b;
                switch (b) {
                    case 0:
                        t2d t2dVar2 = j5dVar.d;
                        ViewGroup viewGroup2 = j5dVar.b;
                        AnimatorSet animatorSet2 = j5dVar.m;
                        t2d t2dVar3 = j5dVar.i;
                        RectF rectF = j5dVar.o;
                        RectF rectF2 = j5dVar.n;
                        if (!j5dVar.s && !j5dVar.r) {
                            j5dVar.e();
                            j5dVar.c(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            m1d m1dVar2 = j5dVar.e;
                            TL_wallet.walletTransaction wallettransaction3 = j5dVar.f;
                            akc akcVar = m1dVar2.z0[0];
                            vcc vccVar2 = null;
                            if (akcVar != null) {
                                int i = 0;
                                while (true) {
                                    if (i < akcVar.getChildCount()) {
                                        View childAt = akcVar.getChildAt(i);
                                        if ((childAt instanceof vcc) && (wallettransaction2 = (vccVar = (vcc) childAt).W) != null && tcc.j(wallettransaction2, wallettransaction3)) {
                                            vccVar2 = vccVar;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                            }
                            if (vccVar2 != null && vccVar2.getWidth() > 0) {
                                vcc vccVar3 = j5dVar.p;
                                if (vccVar3 != vccVar2) {
                                    if (vccVar3 != null) {
                                        vccVar3.f(false);
                                    }
                                    j5dVar.p = vccVar2;
                                    vccVar2.f(true);
                                }
                                t2d pendingDiamond = j5dVar.p.getPendingDiamond();
                                if (j5dVar.q && pendingDiamond != null && pendingDiamond.getWidth() > 0 && !j5dVar.p.isLayoutRequested()) {
                                    rectF.set(j5dVar.d(pendingDiamond));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight()) {
                                        j5dVar.r = true;
                                        t2dVar3.c(t2dVar2);
                                        t2dVar3.setAlpha(1.0f);
                                        t2dVar2.setAlpha(0.0f);
                                        j5dVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                }
                            }
                            if (SystemClock.uptimeMillis() - j5dVar.t <= 450 && viewGroup2.isAttachedToWindow()) {
                                j5dVar.h.postOnAnimation(j5dVar.u);
                                return;
                            }
                            j5dVar.r = true;
                            t2dVar3.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    default:
                        j5dVar.q = true;
                        return;
                }
            }
        };
        this.a = b32Var;
        this.b = viewGroup;
        this.c = view;
        this.d = t2dVar;
        this.l = t2dVar.getAlpha();
        this.e = m1dVar;
        this.f = wallettransaction;
        this.g = runnable;
        RectF a = a(t2dVar, viewGroup);
        this.n = a;
        h5d h5dVar = new h5d(this, viewGroup.getContext());
        this.h = h5dVar;
        h5dVar.setClipChildren(false);
        h5dVar.setClipToPadding(false);
        h5dVar.setClickable(true);
        t2d t2dVar2 = new t2d(60, viewGroup.getContext(), true);
        this.i = t2dVar2;
        t2dVar2.setContinuousRotation(540.0f);
        t2dVar2.c(t2dVar);
        t2dVar2.setAlpha(0.0f);
        h5dVar.addView(t2dVar2, l3f.e(60, 60, 51));
        viewGroup.addView(h5dVar, new ViewGroup.LayoutParams(-1, -1));
        c(a.centerX(), a.centerY(), a.width());
        t2dVar2.l(new Runnable(this) {
            public final j5d b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                vcc vccVar;
                TL_wallet.walletTransaction wallettransaction2;
                byte b = r2;
                j5d j5dVar = this.b;
                switch (b) {
                    case 0:
                        t2d t2dVar22 = j5dVar.d;
                        ViewGroup viewGroup2 = j5dVar.b;
                        AnimatorSet animatorSet2 = j5dVar.m;
                        t2d t2dVar3 = j5dVar.i;
                        RectF rectF = j5dVar.o;
                        RectF rectF2 = j5dVar.n;
                        if (!j5dVar.s && !j5dVar.r) {
                            j5dVar.e();
                            j5dVar.c(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            m1d m1dVar2 = j5dVar.e;
                            TL_wallet.walletTransaction wallettransaction3 = j5dVar.f;
                            akc akcVar = m1dVar2.z0[0];
                            vcc vccVar2 = null;
                            if (akcVar != null) {
                                int i = 0;
                                while (true) {
                                    if (i < akcVar.getChildCount()) {
                                        View childAt = akcVar.getChildAt(i);
                                        if ((childAt instanceof vcc) && (wallettransaction2 = (vccVar = (vcc) childAt).W) != null && tcc.j(wallettransaction2, wallettransaction3)) {
                                            vccVar2 = vccVar;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                            }
                            if (vccVar2 != null && vccVar2.getWidth() > 0) {
                                vcc vccVar3 = j5dVar.p;
                                if (vccVar3 != vccVar2) {
                                    if (vccVar3 != null) {
                                        vccVar3.f(false);
                                    }
                                    j5dVar.p = vccVar2;
                                    vccVar2.f(true);
                                }
                                t2d pendingDiamond = j5dVar.p.getPendingDiamond();
                                if (j5dVar.q && pendingDiamond != null && pendingDiamond.getWidth() > 0 && !j5dVar.p.isLayoutRequested()) {
                                    rectF.set(j5dVar.d(pendingDiamond));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight()) {
                                        j5dVar.r = true;
                                        t2dVar3.c(t2dVar22);
                                        t2dVar3.setAlpha(1.0f);
                                        t2dVar22.setAlpha(0.0f);
                                        j5dVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                }
                            }
                            if (SystemClock.uptimeMillis() - j5dVar.t <= 450 && viewGroup2.isAttachedToWindow()) {
                                j5dVar.h.postOnAnimation(j5dVar.u);
                                return;
                            }
                            j5dVar.r = true;
                            t2dVar3.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    default:
                        j5dVar.q = true;
                        return;
                }
            }
        });
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(600L);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new j4d(this, (byte) 2));
        animatorSet.playTogether(ofFloat);
        animatorSet.addListener(new i5d(this, b32Var, t2dVar));
        m1dVar.X0();
        m1dVar.g1(false);
        za zaVar = m1dVar.a;
        if (zaVar != null) {
            zaVar.H0();
            m1dVar.a.g3.g1(0, 0);
            akc akcVar = m1dVar.z0[0];
            if (akcVar != null) {
                vjc vjcVar = akcVar.h3;
                akcVar.H0();
                vjcVar.O(false);
                for (int i = 0; i < vjcVar.E.size(); i++) {
                    kic G = vjcVar.G(i);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof TL_wallet.walletTransaction) {
                            TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                            int i2 = tcc.b;
                            if ((wallettransaction2 instanceof scc ? ((scc) wallettransaction2).a : wallettransaction2) == wallettransaction || c.A0((TL_wallet.walletTransaction) obj, wallettransaction)) {
                                akcVar.g3.g1(i, 0);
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
        g5d g5dVar = this.u;
        h5d h5dVar = this.h;
        h5dVar.removeCallbacks(g5dVar);
        t2d t2dVar = this.i;
        t2dVar.l(null);
        vcc vccVar = this.p;
        if (vccVar != null && (wallettransaction = vccVar.W) != null && tcc.j(wallettransaction, this.f)) {
            t2d pendingDiamond = this.p.getPendingDiamond();
            if (pendingDiamond != null) {
                pendingDiamond.c(t2dVar);
            }
            this.p.f(false);
            RectF rectF = this.o;
            if (!rectF.isEmpty()) {
                float centerY = (((rectF.centerY() - (Math.min(this.n.centerY(), rectF.centerY()) - bm.M(150.0f))) * 2.0f) / 0.6f) / bm.p;
                vcc vccVar2 = this.p;
                vccVar2.d();
                pza pzaVar = new pza(new vo4(0.0f));
                vccVar2.M = pzaVar;
                qza qzaVar = new qza(0.0f);
                qzaVar.a(0.65f);
                qzaVar.b(200.0f);
                pzaVar.m = qzaVar;
                vccVar2.M.f(0.001f);
                vccVar2.M.a = Math.max(20.0f, Math.min(36.0f, centerY * 0.04f));
                vccVar2.M.b(new p20(vccVar2, (byte) 18));
                vccVar2.M.h();
            }
        }
        t2dVar.setPaused(true);
        h5dVar.removeView(t2dVar);
        h5dVar.setClickable(false);
        this.d.setAlpha(this.l);
        b32 b32Var = this.a;
        ViewGroup viewGroup = this.b;
        if (b32Var == null) {
            this.c.setTranslationY(0.0f);
        } else {
            b32Var.V0(1.0f);
            if (this.j.d()) {
                m1d m1dVar = this.e;
                if (m1dVar.getParentLayout() != null) {
                    ViewGroup view = m1dVar.getParentLayout().getView();
                    if (view.isAttachedToWindow()) {
                        int[] iArr = new int[2];
                        int[] iArr2 = new int[2];
                        viewGroup.getLocationOnScreen(iArr);
                        view.getLocationOnScreen(iArr2);
                        viewGroup.removeView(h5dVar);
                        h5dVar.setTranslationX(iArr[0] - iArr2[0]);
                        h5dVar.setTranslationY(iArr[1] - iArr2[1]);
                        view.addView(h5dVar, new ViewGroup.LayoutParams(-1, -1));
                        viewGroup = view;
                    }
                }
            }
        }
        this.g.run();
        bm.g3(new kwc(this, viewGroup, (byte) 23), 650L);
    }

    public final void c(float f, float f2, float f3) {
        float M = bm.M(60.0f);
        h5d h5dVar = this.h;
        float f4 = M / 2.0f;
        t2d t2dVar = this.i;
        t2dVar.setTranslationX((f - h5dVar.getLeft()) - f4);
        t2dVar.setTranslationY((f2 - h5dVar.getTop()) - f4);
        float f5 = f3 / M;
        t2dVar.setScaleX(f5);
        t2dVar.setScaleY(f5);
    }

    public final RectF d(t2d t2dVar) {
        b32 b32Var = this.a;
        ViewGroup viewGroup = this.b;
        if (b32Var == null) {
            return a(t2dVar, viewGroup);
        }
        ViewGroup viewGroup2 = (ViewGroup) t2dVar.getRootView();
        RectF a = a(t2dVar, viewGroup2);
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
        t2d t2dVar = this.d;
        if (b32Var == null) {
            f(t2dVar, this.c, viewGroup, rectF);
        } else if (t2dVar.isAttachedToWindow() && t2dVar.getRootView() == viewGroup.getRootView()) {
            rectF.set(a(t2dVar, viewGroup));
            rectF.offset(0.0f, -b32Var.E1);
        }
    }
}
