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
public final class b0d {
    public final j22 a;
    public final ViewGroup b;
    public final View c;
    public final jxc d;
    public final dwc e;
    public final TL_wallet.walletTransaction f;
    public final Runnable g;
    public final zzc h;
    public final jxc i;
    public final rzc j = new rzc();
    public final PathInterpolator k = new PathInterpolator(0.3f, 0.0f, 0.8f, 0.15f);
    public final float l;
    public final AnimatorSet m;
    public final RectF n;
    public final RectF o;
    public q7c p;
    public boolean q;
    public boolean r;
    public boolean s;
    public final long t;
    public final yzc u;

    public b0d(ViewGroup viewGroup, View view, jxc jxcVar, dwc dwcVar, TL_wallet.walletTransaction wallettransaction, Runnable runnable, j22 j22Var) {
        AnimatorSet animatorSet = new AnimatorSet();
        this.m = animatorSet;
        this.o = new RectF();
        this.t = SystemClock.uptimeMillis();
        this.u = new Runnable(this) {
            public final b0d b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                q7c q7cVar;
                TL_wallet.walletTransaction wallettransaction2;
                byte b = r2;
                b0d b0dVar = this.b;
                switch (b) {
                    case 0:
                        jxc jxcVar2 = b0dVar.d;
                        ViewGroup viewGroup2 = b0dVar.b;
                        AnimatorSet animatorSet2 = b0dVar.m;
                        jxc jxcVar3 = b0dVar.i;
                        RectF rectF = b0dVar.o;
                        RectF rectF2 = b0dVar.n;
                        if (!b0dVar.s && !b0dVar.r) {
                            b0dVar.e();
                            b0dVar.c(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            dwc dwcVar2 = b0dVar.e;
                            TL_wallet.walletTransaction wallettransaction3 = b0dVar.f;
                            vec vecVar = dwcVar2.z0[0];
                            q7c q7cVar2 = null;
                            if (vecVar != null) {
                                int i = 0;
                                while (true) {
                                    if (i < vecVar.getChildCount()) {
                                        View childAt = vecVar.getChildAt(i);
                                        if ((childAt instanceof q7c) && (wallettransaction2 = (q7cVar = (q7c) childAt).W) != null && o7c.j(wallettransaction2, wallettransaction3)) {
                                            q7cVar2 = q7cVar;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                            }
                            if (q7cVar2 != null && q7cVar2.getWidth() > 0) {
                                q7c q7cVar3 = b0dVar.p;
                                if (q7cVar3 != q7cVar2) {
                                    if (q7cVar3 != null) {
                                        q7cVar3.f(false);
                                    }
                                    b0dVar.p = q7cVar2;
                                    q7cVar2.f(true);
                                }
                                jxc pendingDiamond = b0dVar.p.getPendingDiamond();
                                if (b0dVar.q && pendingDiamond != null && pendingDiamond.getWidth() > 0 && !b0dVar.p.isLayoutRequested()) {
                                    rectF.set(b0dVar.d(pendingDiamond));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight()) {
                                        b0dVar.r = true;
                                        jxcVar3.c(jxcVar2);
                                        jxcVar3.setAlpha(1.0f);
                                        jxcVar2.setAlpha(0.0f);
                                        b0dVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                }
                            }
                            if (SystemClock.uptimeMillis() - b0dVar.t <= 450 && viewGroup2.isAttachedToWindow()) {
                                b0dVar.h.postOnAnimation(b0dVar.u);
                                return;
                            }
                            b0dVar.r = true;
                            jxcVar3.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    default:
                        b0dVar.q = true;
                        return;
                }
            }
        };
        this.a = j22Var;
        this.b = viewGroup;
        this.c = view;
        this.d = jxcVar;
        this.l = jxcVar.getAlpha();
        this.e = dwcVar;
        this.f = wallettransaction;
        this.g = runnable;
        RectF a = a(jxcVar, viewGroup);
        this.n = a;
        zzc zzcVar = new zzc(this, viewGroup.getContext());
        this.h = zzcVar;
        zzcVar.setClipChildren(false);
        zzcVar.setClipToPadding(false);
        zzcVar.setClickable(true);
        jxc jxcVar2 = new jxc(60, viewGroup.getContext(), true);
        this.i = jxcVar2;
        jxcVar2.setContinuousRotation(540.0f);
        jxcVar2.c(jxcVar);
        jxcVar2.setAlpha(0.0f);
        zzcVar.addView(jxcVar2, vxe.e(60, 60, 51));
        viewGroup.addView(zzcVar, new ViewGroup.LayoutParams(-1, -1));
        c(a.centerX(), a.centerY(), a.width());
        jxcVar2.l(new Runnable(this) {
            public final b0d b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                q7c q7cVar;
                TL_wallet.walletTransaction wallettransaction2;
                byte b = r2;
                b0d b0dVar = this.b;
                switch (b) {
                    case 0:
                        jxc jxcVar22 = b0dVar.d;
                        ViewGroup viewGroup2 = b0dVar.b;
                        AnimatorSet animatorSet2 = b0dVar.m;
                        jxc jxcVar3 = b0dVar.i;
                        RectF rectF = b0dVar.o;
                        RectF rectF2 = b0dVar.n;
                        if (!b0dVar.s && !b0dVar.r) {
                            b0dVar.e();
                            b0dVar.c(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            dwc dwcVar2 = b0dVar.e;
                            TL_wallet.walletTransaction wallettransaction3 = b0dVar.f;
                            vec vecVar = dwcVar2.z0[0];
                            q7c q7cVar2 = null;
                            if (vecVar != null) {
                                int i = 0;
                                while (true) {
                                    if (i < vecVar.getChildCount()) {
                                        View childAt = vecVar.getChildAt(i);
                                        if ((childAt instanceof q7c) && (wallettransaction2 = (q7cVar = (q7c) childAt).W) != null && o7c.j(wallettransaction2, wallettransaction3)) {
                                            q7cVar2 = q7cVar;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                            }
                            if (q7cVar2 != null && q7cVar2.getWidth() > 0) {
                                q7c q7cVar3 = b0dVar.p;
                                if (q7cVar3 != q7cVar2) {
                                    if (q7cVar3 != null) {
                                        q7cVar3.f(false);
                                    }
                                    b0dVar.p = q7cVar2;
                                    q7cVar2.f(true);
                                }
                                jxc pendingDiamond = b0dVar.p.getPendingDiamond();
                                if (b0dVar.q && pendingDiamond != null && pendingDiamond.getWidth() > 0 && !b0dVar.p.isLayoutRequested()) {
                                    rectF.set(b0dVar.d(pendingDiamond));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight()) {
                                        b0dVar.r = true;
                                        jxcVar3.c(jxcVar22);
                                        jxcVar3.setAlpha(1.0f);
                                        jxcVar22.setAlpha(0.0f);
                                        b0dVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                }
                            }
                            if (SystemClock.uptimeMillis() - b0dVar.t <= 450 && viewGroup2.isAttachedToWindow()) {
                                b0dVar.h.postOnAnimation(b0dVar.u);
                                return;
                            }
                            b0dVar.r = true;
                            jxcVar3.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    default:
                        b0dVar.q = true;
                        return;
                }
            }
        });
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(600L);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new a2c(this, (byte) 23));
        animatorSet.playTogether(ofFloat);
        animatorSet.addListener(new a0d(this, j22Var, jxcVar));
        dwcVar.W0();
        dwcVar.f1(false);
        va vaVar = dwcVar.a;
        if (vaVar != null) {
            vaVar.G0();
            dwcVar.a.f3.g1(0, 0);
            vec vecVar = dwcVar.z0[0];
            if (vecVar != null) {
                qec qecVar = vecVar.g3;
                vecVar.G0();
                qecVar.O(false);
                for (int i = 0; i < qecVar.E.size(); i++) {
                    hdc G = qecVar.G(i);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof TL_wallet.walletTransaction) {
                            TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                            int i2 = o7c.b;
                            if ((wallettransaction2 instanceof n7c ? ((n7c) wallettransaction2).a : wallettransaction2) == wallettransaction || c.z0((TL_wallet.walletTransaction) obj, wallettransaction)) {
                                vecVar.f3.g1(i, 0);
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
        yzc yzcVar = this.u;
        zzc zzcVar = this.h;
        zzcVar.removeCallbacks(yzcVar);
        jxc jxcVar = this.i;
        jxcVar.l(null);
        q7c q7cVar = this.p;
        if (q7cVar != null && (wallettransaction = q7cVar.W) != null && o7c.j(wallettransaction, this.f)) {
            jxc pendingDiamond = this.p.getPendingDiamond();
            if (pendingDiamond != null) {
                pendingDiamond.c(jxcVar);
            }
            this.p.f(false);
            RectF rectF = this.o;
            if (!rectF.isEmpty()) {
                float centerY = (((rectF.centerY() - (Math.min(this.n.centerY(), rectF.centerY()) - gl.M(150.0f))) * 2.0f) / 0.6f) / gl.p;
                q7c q7cVar2 = this.p;
                q7cVar2.d();
                uua uuaVar = new uua(new vm4(0.0f));
                q7cVar2.M = uuaVar;
                vua vuaVar = new vua(0.0f);
                vuaVar.a(0.65f);
                vuaVar.b(200.0f);
                uuaVar.m = vuaVar;
                q7cVar2.M.f(0.001f);
                q7cVar2.M.a = Math.max(20.0f, Math.min(36.0f, centerY * 0.04f));
                q7cVar2.M.b(new s10(q7cVar2, (byte) 18));
                q7cVar2.M.h();
            }
        }
        jxcVar.setPaused(true);
        zzcVar.removeView(jxcVar);
        zzcVar.setClickable(false);
        this.d.setAlpha(this.l);
        j22 j22Var = this.a;
        ViewGroup viewGroup = this.b;
        if (j22Var == null) {
            this.c.setTranslationY(0.0f);
        } else {
            j22Var.V0(1.0f);
            if (this.j.d()) {
                dwc dwcVar = this.e;
                if (dwcVar.getParentLayout() != null) {
                    ViewGroup view = dwcVar.getParentLayout().getView();
                    if (view.isAttachedToWindow()) {
                        int[] iArr = new int[2];
                        int[] iArr2 = new int[2];
                        viewGroup.getLocationOnScreen(iArr);
                        view.getLocationOnScreen(iArr2);
                        viewGroup.removeView(zzcVar);
                        zzcVar.setTranslationX(iArr[0] - iArr2[0]);
                        zzcVar.setTranslationY(iArr[1] - iArr2[1]);
                        view.addView(zzcVar, new ViewGroup.LayoutParams(-1, -1));
                        viewGroup = view;
                    }
                }
            }
        }
        this.g.run();
        gl.e3(new vyc(this, viewGroup, (byte) 1), 650L);
    }

    public final void c(float f, float f2, float f3) {
        float M = gl.M(60.0f);
        zzc zzcVar = this.h;
        float f4 = M / 2.0f;
        jxc jxcVar = this.i;
        jxcVar.setTranslationX((f - zzcVar.getLeft()) - f4);
        jxcVar.setTranslationY((f2 - zzcVar.getTop()) - f4);
        float f5 = f3 / M;
        jxcVar.setScaleX(f5);
        jxcVar.setScaleY(f5);
    }

    public final RectF d(jxc jxcVar) {
        j22 j22Var = this.a;
        ViewGroup viewGroup = this.b;
        if (j22Var == null) {
            return a(jxcVar, viewGroup);
        }
        ViewGroup viewGroup2 = (ViewGroup) jxcVar.getRootView();
        RectF a = a(jxcVar, viewGroup2);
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
        jxc jxcVar = this.d;
        if (j22Var == null) {
            f(jxcVar, this.c, viewGroup, rectF);
        } else if (jxcVar.isAttachedToWindow() && jxcVar.getRootView() == viewGroup.getRootView()) {
            rectF.set(a(jxcVar, viewGroup));
            rectF.offset(0.0f, -j22Var.E1);
        }
    }
}
