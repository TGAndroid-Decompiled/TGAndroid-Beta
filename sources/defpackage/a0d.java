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
public final class a0d {
    public final j22 a;
    public final ViewGroup b;
    public final View c;
    public final ixc d;
    public final cwc e;
    public final TL_wallet.walletTransaction f;
    public final Runnable g;
    public final yzc h;
    public final ixc i;
    public final pzc j = new pzc();
    public final PathInterpolator k = new PathInterpolator(0.3f, 0.0f, 0.8f, 0.15f);
    public final float l;
    public final AnimatorSet m;
    public final RectF n;
    public final RectF o;
    public o7c p;
    public boolean q;
    public boolean r;
    public boolean s;
    public final long t;
    public final wzc u;

    public a0d(ViewGroup viewGroup, View view, ixc ixcVar, cwc cwcVar, TL_wallet.walletTransaction wallettransaction, Runnable runnable, j22 j22Var) {
        AnimatorSet animatorSet = new AnimatorSet();
        this.m = animatorSet;
        this.o = new RectF();
        this.t = SystemClock.uptimeMillis();
        this.u = new Runnable(this) {
            public final a0d b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                o7c o7cVar;
                TL_wallet.walletTransaction wallettransaction2;
                byte b = r2;
                a0d a0dVar = this.b;
                switch (b) {
                    case 0:
                        ixc ixcVar2 = a0dVar.d;
                        ViewGroup viewGroup2 = a0dVar.b;
                        AnimatorSet animatorSet2 = a0dVar.m;
                        ixc ixcVar3 = a0dVar.i;
                        RectF rectF = a0dVar.o;
                        RectF rectF2 = a0dVar.n;
                        if (!a0dVar.s && !a0dVar.r) {
                            a0dVar.e();
                            a0dVar.c(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            cwc cwcVar2 = a0dVar.e;
                            TL_wallet.walletTransaction wallettransaction3 = a0dVar.f;
                            tec tecVar = cwcVar2.z0[0];
                            o7c o7cVar2 = null;
                            if (tecVar != null) {
                                int i = 0;
                                while (true) {
                                    if (i < tecVar.getChildCount()) {
                                        View childAt = tecVar.getChildAt(i);
                                        if ((childAt instanceof o7c) && (wallettransaction2 = (o7cVar = (o7c) childAt).W) != null && m7c.j(wallettransaction2, wallettransaction3)) {
                                            o7cVar2 = o7cVar;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                            }
                            if (o7cVar2 != null && o7cVar2.getWidth() > 0) {
                                o7c o7cVar3 = a0dVar.p;
                                if (o7cVar3 != o7cVar2) {
                                    if (o7cVar3 != null) {
                                        o7cVar3.f(false);
                                    }
                                    a0dVar.p = o7cVar2;
                                    o7cVar2.f(true);
                                }
                                ixc pendingDiamond = a0dVar.p.getPendingDiamond();
                                if (a0dVar.q && pendingDiamond != null && pendingDiamond.getWidth() > 0 && !a0dVar.p.isLayoutRequested()) {
                                    rectF.set(a0dVar.d(pendingDiamond));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight()) {
                                        a0dVar.r = true;
                                        ixcVar3.c(ixcVar2);
                                        ixcVar3.setAlpha(1.0f);
                                        ixcVar2.setAlpha(0.0f);
                                        a0dVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                }
                            }
                            if (SystemClock.uptimeMillis() - a0dVar.t <= 450 && viewGroup2.isAttachedToWindow()) {
                                a0dVar.h.postOnAnimation(a0dVar.u);
                                return;
                            }
                            a0dVar.r = true;
                            ixcVar3.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    default:
                        a0dVar.q = true;
                        return;
                }
            }
        };
        this.a = j22Var;
        this.b = viewGroup;
        this.c = view;
        this.d = ixcVar;
        this.l = ixcVar.getAlpha();
        this.e = cwcVar;
        this.f = wallettransaction;
        this.g = runnable;
        RectF a = a(ixcVar, viewGroup);
        this.n = a;
        yzc yzcVar = new yzc(this, viewGroup.getContext());
        this.h = yzcVar;
        yzcVar.setClipChildren(false);
        yzcVar.setClipToPadding(false);
        yzcVar.setClickable(true);
        ixc ixcVar2 = new ixc(60, viewGroup.getContext(), true);
        this.i = ixcVar2;
        ixcVar2.setContinuousRotation(540.0f);
        ixcVar2.c(ixcVar);
        ixcVar2.setAlpha(0.0f);
        yzcVar.addView(ixcVar2, uxe.e(60, 60, 51));
        viewGroup.addView(yzcVar, new ViewGroup.LayoutParams(-1, -1));
        c(a.centerX(), a.centerY(), a.width());
        ixcVar2.l(new Runnable(this) {
            public final a0d b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                o7c o7cVar;
                TL_wallet.walletTransaction wallettransaction2;
                byte b = r2;
                a0d a0dVar = this.b;
                switch (b) {
                    case 0:
                        ixc ixcVar22 = a0dVar.d;
                        ViewGroup viewGroup2 = a0dVar.b;
                        AnimatorSet animatorSet2 = a0dVar.m;
                        ixc ixcVar3 = a0dVar.i;
                        RectF rectF = a0dVar.o;
                        RectF rectF2 = a0dVar.n;
                        if (!a0dVar.s && !a0dVar.r) {
                            a0dVar.e();
                            a0dVar.c(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            cwc cwcVar2 = a0dVar.e;
                            TL_wallet.walletTransaction wallettransaction3 = a0dVar.f;
                            tec tecVar = cwcVar2.z0[0];
                            o7c o7cVar2 = null;
                            if (tecVar != null) {
                                int i = 0;
                                while (true) {
                                    if (i < tecVar.getChildCount()) {
                                        View childAt = tecVar.getChildAt(i);
                                        if ((childAt instanceof o7c) && (wallettransaction2 = (o7cVar = (o7c) childAt).W) != null && m7c.j(wallettransaction2, wallettransaction3)) {
                                            o7cVar2 = o7cVar;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                            }
                            if (o7cVar2 != null && o7cVar2.getWidth() > 0) {
                                o7c o7cVar3 = a0dVar.p;
                                if (o7cVar3 != o7cVar2) {
                                    if (o7cVar3 != null) {
                                        o7cVar3.f(false);
                                    }
                                    a0dVar.p = o7cVar2;
                                    o7cVar2.f(true);
                                }
                                ixc pendingDiamond = a0dVar.p.getPendingDiamond();
                                if (a0dVar.q && pendingDiamond != null && pendingDiamond.getWidth() > 0 && !a0dVar.p.isLayoutRequested()) {
                                    rectF.set(a0dVar.d(pendingDiamond));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight()) {
                                        a0dVar.r = true;
                                        ixcVar3.c(ixcVar22);
                                        ixcVar3.setAlpha(1.0f);
                                        ixcVar22.setAlpha(0.0f);
                                        a0dVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                }
                            }
                            if (SystemClock.uptimeMillis() - a0dVar.t <= 450 && viewGroup2.isAttachedToWindow()) {
                                a0dVar.h.postOnAnimation(a0dVar.u);
                                return;
                            }
                            a0dVar.r = true;
                            ixcVar3.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    default:
                        a0dVar.q = true;
                        return;
                }
            }
        });
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(600L);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new y1c(this, (byte) 23));
        animatorSet.playTogether(ofFloat);
        animatorSet.addListener(new zzc(this, j22Var, ixcVar));
        cwcVar.V0();
        cwcVar.e1(false);
        va vaVar = cwcVar.a;
        if (vaVar != null) {
            vaVar.G0();
            cwcVar.a.f3.g1(0, 0);
            tec tecVar = cwcVar.z0[0];
            if (tecVar != null) {
                oec oecVar = tecVar.g3;
                tecVar.G0();
                oecVar.O(false);
                for (int i = 0; i < oecVar.E.size(); i++) {
                    fdc G = oecVar.G(i);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof TL_wallet.walletTransaction) {
                            TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                            int i2 = m7c.b;
                            if ((wallettransaction2 instanceof l7c ? ((l7c) wallettransaction2).a : wallettransaction2) == wallettransaction || c.z0((TL_wallet.walletTransaction) obj, wallettransaction)) {
                                tecVar.f3.g1(i, 0);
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
        wzc wzcVar = this.u;
        yzc yzcVar = this.h;
        yzcVar.removeCallbacks(wzcVar);
        ixc ixcVar = this.i;
        ixcVar.l(null);
        o7c o7cVar = this.p;
        if (o7cVar != null && (wallettransaction = o7cVar.W) != null && m7c.j(wallettransaction, this.f)) {
            ixc pendingDiamond = this.p.getPendingDiamond();
            if (pendingDiamond != null) {
                pendingDiamond.c(ixcVar);
            }
            this.p.f(false);
            RectF rectF = this.o;
            if (!rectF.isEmpty()) {
                float centerY = (((rectF.centerY() - (Math.min(this.n.centerY(), rectF.centerY()) - gl.M(150.0f))) * 2.0f) / 0.6f) / gl.p;
                o7c o7cVar2 = this.p;
                o7cVar2.d();
                tua tuaVar = new tua(new wm4(0.0f));
                o7cVar2.M = tuaVar;
                uua uuaVar = new uua(0.0f);
                uuaVar.a(0.65f);
                uuaVar.b(200.0f);
                tuaVar.m = uuaVar;
                o7cVar2.M.f(0.001f);
                o7cVar2.M.a = Math.max(20.0f, Math.min(36.0f, centerY * 0.04f));
                o7cVar2.M.b(new s10(o7cVar2, (byte) 18));
                o7cVar2.M.h();
            }
        }
        ixcVar.setPaused(true);
        yzcVar.removeView(ixcVar);
        yzcVar.setClickable(false);
        this.d.setAlpha(this.l);
        j22 j22Var = this.a;
        ViewGroup viewGroup = this.b;
        if (j22Var == null) {
            this.c.setTranslationY(0.0f);
        } else {
            j22Var.V0(1.0f);
            if (this.j.d()) {
                cwc cwcVar = this.e;
                if (cwcVar.getParentLayout() != null) {
                    ViewGroup view = cwcVar.getParentLayout().getView();
                    if (view.isAttachedToWindow()) {
                        int[] iArr = new int[2];
                        int[] iArr2 = new int[2];
                        viewGroup.getLocationOnScreen(iArr);
                        view.getLocationOnScreen(iArr2);
                        viewGroup.removeView(yzcVar);
                        yzcVar.setTranslationX(iArr[0] - iArr2[0]);
                        yzcVar.setTranslationY(iArr[1] - iArr2[1]);
                        view.addView(yzcVar, new ViewGroup.LayoutParams(-1, -1));
                        viewGroup = view;
                    }
                }
            }
        }
        this.g.run();
        gl.e3(new xzc(this, viewGroup, (byte) 0), 650L);
    }

    public final void c(float f, float f2, float f3) {
        float M = gl.M(60.0f);
        yzc yzcVar = this.h;
        float f4 = M / 2.0f;
        ixc ixcVar = this.i;
        ixcVar.setTranslationX((f - yzcVar.getLeft()) - f4);
        ixcVar.setTranslationY((f2 - yzcVar.getTop()) - f4);
        float f5 = f3 / M;
        ixcVar.setScaleX(f5);
        ixcVar.setScaleY(f5);
    }

    public final RectF d(ixc ixcVar) {
        j22 j22Var = this.a;
        ViewGroup viewGroup = this.b;
        if (j22Var == null) {
            return a(ixcVar, viewGroup);
        }
        ViewGroup viewGroup2 = (ViewGroup) ixcVar.getRootView();
        RectF a = a(ixcVar, viewGroup2);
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
        j22 j22Var = this.a;
        ixc ixcVar = this.d;
        if (j22Var == null) {
            f(ixcVar, this.c, viewGroup, rectF);
        } else if (ixcVar.isAttachedToWindow() && ixcVar.getRootView() == viewGroup.getRootView()) {
            rectF.set(a(ixcVar, viewGroup));
            rectF.offset(0.0f, -j22Var.E1);
        }
    }
}
