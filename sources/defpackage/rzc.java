package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class rzc {
    public final ViewGroup a;
    public final View b;
    public final b32 c;
    public final c0d d;
    public final gw1 e;
    public final TL_wallet.walletTransaction f;
    public final Runnable g;
    public final ozc h;
    public final c0d i;
    public final g2d j = new g2d();
    public final PathInterpolator k = new PathInterpolator(0.3f, 0.0f, 0.8f, 0.15f);
    public final float l;
    public final AnimatorSet m;
    public final RectF n;
    public final RectF o;
    public km1 p;
    public final pzc q;
    public float r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public final long w;
    public final nzc x;

    public rzc(ViewGroup viewGroup, View view, c0d c0dVar, gw1 gw1Var, TL_wallet.walletTransaction wallettransaction, Runnable runnable, b32 b32Var) {
        AnimatorSet animatorSet = new AnimatorSet();
        this.m = animatorSet;
        this.o = new RectF();
        this.w = SystemClock.uptimeMillis();
        ?? r1 = new Runnable(this) {
            public final rzc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                rzc rzcVar = this.b;
                switch (b) {
                    case 0:
                        c0d c0dVar2 = rzcVar.d;
                        float f = rzcVar.l;
                        ViewGroup viewGroup2 = rzcVar.a;
                        pzc pzcVar = rzcVar.q;
                        AnimatorSet animatorSet2 = rzcVar.m;
                        c0d c0dVar3 = rzcVar.i;
                        RectF rectF = rzcVar.o;
                        RectF rectF2 = rzcVar.n;
                        if (!rzcVar.v && !rzcVar.u) {
                            rzcVar.e();
                            rzcVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            km1 M6 = rzcVar.e.M6(rzcVar.f);
                            if (M6 != null && M6.getWidth() > 0) {
                                km1 km1Var = rzcVar.p;
                                if (km1Var != M6) {
                                    if (km1Var != null) {
                                        km1Var.I0.i(false);
                                    }
                                    rzcVar.p = M6;
                                } else {
                                    M6 = km1Var;
                                }
                                zwc zwcVar = M6.I0.m;
                                if (rzcVar.t && pzcVar.n && zwcVar != null && zwcVar.n && zwcVar.getWidth() > 0 && !rzcVar.p.isLayoutRequested()) {
                                    rectF.set(rzcVar.c(zwcVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        rzcVar.u = true;
                                        rzcVar.p.I0.i(true);
                                        c0dVar3.c(c0dVar2);
                                        c0dVar3.setAlpha(f);
                                        c0dVar2.setAlpha(0.0f);
                                        rzcVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - rzcVar.w <= 700 && !rzcVar.s && viewGroup2.isAttachedToWindow()) {
                                rzcVar.h.postOnAnimation(rzcVar.x);
                                return;
                            }
                            rzcVar.u = true;
                            c0dVar3.setAlpha(0.0f);
                            pzcVar.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        rzcVar.d();
                        return;
                    default:
                        rzcVar.t = true;
                        return;
                }
            }
        };
        this.x = r1;
        this.c = b32Var;
        this.a = viewGroup;
        this.b = view;
        this.d = c0dVar;
        this.l = c0dVar.getAlpha();
        this.e = gw1Var;
        this.f = wallettransaction;
        this.g = runnable;
        RectF a = q2d.a(c0dVar, viewGroup);
        this.n = a;
        e();
        ozc ozcVar = new ozc(this, viewGroup.getContext());
        this.h = ozcVar;
        ozcVar.setClipChildren(false);
        ozcVar.setClipToPadding(false);
        ozcVar.setClickable(true);
        c0d c0dVar2 = new c0d(60, viewGroup.getContext(), true);
        this.i = c0dVar2;
        c0dVar2.setContinuousRotation(540.0f);
        c0dVar2.c(c0dVar);
        c0dVar2.setAlpha(0.0f);
        ozcVar.addView(c0dVar2, n0f.e(60, 60, 51));
        pzc pzcVar = new pzc(this, viewGroup.getContext(), new Runnable(this) {
            public final rzc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                rzc rzcVar = this.b;
                switch (b) {
                    case 0:
                        c0d c0dVar22 = rzcVar.d;
                        float f = rzcVar.l;
                        ViewGroup viewGroup2 = rzcVar.a;
                        pzc pzcVar2 = rzcVar.q;
                        AnimatorSet animatorSet2 = rzcVar.m;
                        c0d c0dVar3 = rzcVar.i;
                        RectF rectF = rzcVar.o;
                        RectF rectF2 = rzcVar.n;
                        if (!rzcVar.v && !rzcVar.u) {
                            rzcVar.e();
                            rzcVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            km1 M6 = rzcVar.e.M6(rzcVar.f);
                            if (M6 != null && M6.getWidth() > 0) {
                                km1 km1Var = rzcVar.p;
                                if (km1Var != M6) {
                                    if (km1Var != null) {
                                        km1Var.I0.i(false);
                                    }
                                    rzcVar.p = M6;
                                } else {
                                    M6 = km1Var;
                                }
                                zwc zwcVar = M6.I0.m;
                                if (rzcVar.t && pzcVar2.n && zwcVar != null && zwcVar.n && zwcVar.getWidth() > 0 && !rzcVar.p.isLayoutRequested()) {
                                    rectF.set(rzcVar.c(zwcVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        rzcVar.u = true;
                                        rzcVar.p.I0.i(true);
                                        c0dVar3.c(c0dVar22);
                                        c0dVar3.setAlpha(f);
                                        c0dVar22.setAlpha(0.0f);
                                        rzcVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - rzcVar.w <= 700 && !rzcVar.s && viewGroup2.isAttachedToWindow()) {
                                rzcVar.h.postOnAnimation(rzcVar.x);
                                return;
                            }
                            rzcVar.u = true;
                            c0dVar3.setAlpha(0.0f);
                            pzcVar2.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        rzcVar.d();
                        return;
                    default:
                        rzcVar.t = true;
                        return;
                }
            }
        });
        this.q = pzcVar;
        pzcVar.setAlpha(0.001f);
        pzcVar.setPaused(false);
        ozcVar.addView(pzcVar, n0f.e(60, 60, 51));
        viewGroup.addView(ozcVar, new ViewGroup.LayoutParams(-1, -1));
        b(a.centerX(), a.centerY(), a.width());
        c0dVar2.l(new Runnable(this) {
            public final rzc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                rzc rzcVar = this.b;
                switch (b) {
                    case 0:
                        c0d c0dVar22 = rzcVar.d;
                        float f = rzcVar.l;
                        ViewGroup viewGroup2 = rzcVar.a;
                        pzc pzcVar2 = rzcVar.q;
                        AnimatorSet animatorSet2 = rzcVar.m;
                        c0d c0dVar3 = rzcVar.i;
                        RectF rectF = rzcVar.o;
                        RectF rectF2 = rzcVar.n;
                        if (!rzcVar.v && !rzcVar.u) {
                            rzcVar.e();
                            rzcVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            km1 M6 = rzcVar.e.M6(rzcVar.f);
                            if (M6 != null && M6.getWidth() > 0) {
                                km1 km1Var = rzcVar.p;
                                if (km1Var != M6) {
                                    if (km1Var != null) {
                                        km1Var.I0.i(false);
                                    }
                                    rzcVar.p = M6;
                                } else {
                                    M6 = km1Var;
                                }
                                zwc zwcVar = M6.I0.m;
                                if (rzcVar.t && pzcVar2.n && zwcVar != null && zwcVar.n && zwcVar.getWidth() > 0 && !rzcVar.p.isLayoutRequested()) {
                                    rectF.set(rzcVar.c(zwcVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        rzcVar.u = true;
                                        rzcVar.p.I0.i(true);
                                        c0dVar3.c(c0dVar22);
                                        c0dVar3.setAlpha(f);
                                        c0dVar22.setAlpha(0.0f);
                                        rzcVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - rzcVar.w <= 700 && !rzcVar.s && viewGroup2.isAttachedToWindow()) {
                                rzcVar.h.postOnAnimation(rzcVar.x);
                                return;
                            }
                            rzcVar.u = true;
                            c0dVar3.setAlpha(0.0f);
                            pzcVar2.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        rzcVar.d();
                        return;
                    default:
                        rzcVar.t = true;
                        return;
                }
            }
        });
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(600L);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new dxb(this, (byte) 20));
        animatorSet.playTogether(ofFloat);
        animatorSet.addListener(new qzc(this, b32Var, c0dVar));
        ozcVar.post(r1);
    }

    public final void a(boolean z) {
        if (this.v) {
            return;
        }
        this.v = true;
        nzc nzcVar = this.x;
        ozc ozcVar = this.h;
        ozcVar.removeCallbacks(nzcVar);
        c0d c0dVar = this.i;
        c0dVar.l(null);
        km1 km1Var = this.p;
        if (km1Var != null) {
            km1Var.I0.i(false);
            if (z && this.r >= 1.0f) {
                RectF rectF = this.o;
                if (!rectF.isEmpty() && this.p.isAttachedToWindow() && c.T(this.p.getMessageObject(), this.f)) {
                    float centerY = (((rectF.centerY() - (Math.min(this.n.centerY(), rectF.centerY()) - ul.M(150.0f))) * 2.0f) / 0.6f) / ul.p;
                    axc axcVar = this.p.I0;
                    axcVar.l();
                    jxa jxaVar = new jxa(new ao4(0.0f));
                    axcVar.b0 = jxaVar;
                    kxa kxaVar = new kxa(0.0f);
                    kxaVar.a(0.65f);
                    kxaVar.b(200.0f);
                    jxaVar.m = kxaVar;
                    axcVar.b0.f(0.001f);
                    axcVar.b0.a = Math.max(20.0f, Math.min(36.0f, centerY * 0.04f));
                    axcVar.b0.b(new twc(axcVar, (byte) 1));
                    axcVar.b0.h();
                }
            }
        }
        pzc pzcVar = this.q;
        pzcVar.setPaused(true);
        ozcVar.removeView(pzcVar);
        c0dVar.setPaused(true);
        ozcVar.removeView(c0dVar);
        ozcVar.setClickable(false);
        this.d.setAlpha(this.l);
        b32 b32Var = this.c;
        ViewGroup viewGroup = this.a;
        if (b32Var == null) {
            this.b.setTranslationY(0.0f);
        } else {
            b32Var.V0(1.0f);
            if (z && this.j.d()) {
                gw1 gw1Var = this.e;
                if (gw1Var.getParentLayout() != null) {
                    ViewGroup view = gw1Var.getParentLayout().getView();
                    if (view.isAttachedToWindow()) {
                        int[] iArr = new int[2];
                        int[] iArr2 = new int[2];
                        viewGroup.getLocationOnScreen(iArr);
                        view.getLocationOnScreen(iArr2);
                        viewGroup.removeView(ozcVar);
                        ozcVar.setTranslationX(iArr[0] - iArr2[0]);
                        ozcVar.setTranslationY(iArr[1] - iArr2[1]);
                        view.addView(ozcVar, new ViewGroup.LayoutParams(-1, -1));
                        viewGroup = view;
                    }
                }
            }
        }
        this.g.run();
        ul.f3(new pxc(this, viewGroup, (byte) 4), 650L);
    }

    public final void b(float f, float f2, float f3) {
        float M = ul.M(60.0f);
        ozc ozcVar = this.h;
        float f4 = M / 2.0f;
        c0d c0dVar = this.i;
        c0dVar.setTranslationX((f - ozcVar.getLeft()) - f4);
        c0dVar.setTranslationY((f2 - ozcVar.getTop()) - f4);
        float f5 = f3 / M;
        c0dVar.setScaleX(f5);
        c0dVar.setScaleY(f5);
        float translationX = c0dVar.getTranslationX();
        pzc pzcVar = this.q;
        pzcVar.setTranslationX(translationX);
        pzcVar.setTranslationY(c0dVar.getTranslationY());
        pzcVar.setScaleX(f5);
        pzcVar.setScaleY(f5);
    }

    public final RectF c(zwc zwcVar) {
        b32 b32Var = this.c;
        ViewGroup viewGroup = this.a;
        if (b32Var == null) {
            return q2d.a(zwcVar, viewGroup);
        }
        ViewGroup viewGroup2 = (ViewGroup) zwcVar.getRootView();
        RectF a = q2d.a(zwcVar, viewGroup2);
        int[] iArr = new int[2];
        viewGroup2.getLocationOnScreen(iArr);
        a.offset(iArr[0], iArr[1]);
        viewGroup.getLocationOnScreen(iArr);
        a.offset(-iArr[0], -iArr[1]);
        return a;
    }

    public final void d() {
        pzc pzcVar = this.q;
        if (pzcVar == null) {
            return;
        }
        c0d c0dVar = this.i;
        float flightYaw = c0dVar.getFlightYaw();
        float flightPitch = c0dVar.getFlightPitch();
        if (this.p != null) {
            float h = gu2.h(this.r, 0.55f, 0.45f, 1.0f, 0.0f);
            float B = pvb.B(h, 2.0f, 3.0f, h * h);
            flightYaw += ((float) Math.IEEEremainder(this.p.I0.g() - flightYaw, 6.283185307179586d)) * B;
            flightPitch += ((this.p.I0.k.F * 0.14f) - flightPitch) * B;
        }
        pzcVar.r = flightYaw;
        pzcVar.s = flightPitch;
        pzcVar.w = true;
        pzcVar.x = true;
    }

    public final void e() {
        c0d c0dVar = this.d;
        if (c0dVar.isAttachedToWindow()) {
            View rootView = c0dVar.getRootView();
            ViewGroup viewGroup = this.a;
            if (rootView == viewGroup.getRootView()) {
                b32 b32Var = this.c;
                RectF rectF = this.n;
                if (b32Var == null) {
                    q2d.f(c0dVar, this.b, viewGroup, rectF);
                    return;
                }
                rectF.set(q2d.a(c0dVar, viewGroup));
                rectF.offset(0.0f, -b32Var.E1);
            }
        }
    }
}
