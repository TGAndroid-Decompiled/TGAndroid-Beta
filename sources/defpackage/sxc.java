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
public final class sxc {
    public final ViewGroup a;
    public final View b;
    public final w22 c;
    public final eyc d;
    public final bw1 e;
    public final TL_wallet.walletTransaction f;
    public final Runnable g;
    public final pxc h;
    public final eyc i;
    public final l0d j = new l0d();
    public final PathInterpolator k = new PathInterpolator(0.3f, 0.0f, 0.8f, 0.15f);
    public final float l;
    public final AnimatorSet m;
    public final RectF n;
    public final RectF o;
    public em1 p;
    public final qxc q;
    public float r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public final long w;
    public final oxc x;

    public sxc(ViewGroup viewGroup, View view, eyc eycVar, bw1 bw1Var, TL_wallet.walletTransaction wallettransaction, Runnable runnable, w22 w22Var) {
        AnimatorSet animatorSet = new AnimatorSet();
        this.m = animatorSet;
        this.o = new RectF();
        this.w = SystemClock.uptimeMillis();
        ?? r1 = new Runnable(this) {
            public final sxc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                sxc sxcVar = this.b;
                switch (b) {
                    case 0:
                        eyc eycVar2 = sxcVar.d;
                        float f = sxcVar.l;
                        ViewGroup viewGroup2 = sxcVar.a;
                        qxc qxcVar = sxcVar.q;
                        AnimatorSet animatorSet2 = sxcVar.m;
                        eyc eycVar3 = sxcVar.i;
                        RectF rectF = sxcVar.o;
                        RectF rectF2 = sxcVar.n;
                        if (!sxcVar.v && !sxcVar.u) {
                            sxcVar.e();
                            sxcVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            em1 M6 = sxcVar.e.M6(sxcVar.f);
                            if (M6 != null && M6.getWidth() > 0) {
                                em1 em1Var = sxcVar.p;
                                if (em1Var != M6) {
                                    if (em1Var != null) {
                                        em1Var.J0.i(false);
                                    }
                                    sxcVar.p = M6;
                                } else {
                                    M6 = em1Var;
                                }
                                bvc bvcVar = M6.J0.m;
                                if (sxcVar.t && qxcVar.n && bvcVar != null && bvcVar.n && bvcVar.getWidth() > 0 && !sxcVar.p.isLayoutRequested()) {
                                    rectF.set(sxcVar.c(bvcVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        sxcVar.u = true;
                                        sxcVar.p.J0.i(true);
                                        eycVar3.c(eycVar2);
                                        eycVar3.setAlpha(f);
                                        eycVar2.setAlpha(0.0f);
                                        sxcVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - sxcVar.w <= 700 && !sxcVar.s && viewGroup2.isAttachedToWindow()) {
                                sxcVar.h.postOnAnimation(sxcVar.x);
                                return;
                            }
                            sxcVar.u = true;
                            eycVar3.setAlpha(0.0f);
                            qxcVar.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        sxcVar.d();
                        return;
                    default:
                        sxcVar.t = true;
                        return;
                }
            }
        };
        this.x = r1;
        this.c = w22Var;
        this.a = viewGroup;
        this.b = view;
        this.d = eycVar;
        this.l = eycVar.getAlpha();
        this.e = bw1Var;
        this.f = wallettransaction;
        this.g = runnable;
        RectF a = v0d.a(eycVar, viewGroup);
        this.n = a;
        e();
        pxc pxcVar = new pxc(this, viewGroup.getContext());
        this.h = pxcVar;
        pxcVar.setClipChildren(false);
        pxcVar.setClipToPadding(false);
        pxcVar.setClickable(true);
        eyc eycVar2 = new eyc(60, viewGroup.getContext(), true);
        this.i = eycVar2;
        eycVar2.setContinuousRotation(540.0f);
        eycVar2.c(eycVar);
        eycVar2.setAlpha(0.0f);
        pxcVar.addView(eycVar2, sye.e(60, 60, 51));
        qxc qxcVar = new qxc(this, viewGroup.getContext(), new Runnable(this) {
            public final sxc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                sxc sxcVar = this.b;
                switch (b) {
                    case 0:
                        eyc eycVar22 = sxcVar.d;
                        float f = sxcVar.l;
                        ViewGroup viewGroup2 = sxcVar.a;
                        qxc qxcVar2 = sxcVar.q;
                        AnimatorSet animatorSet2 = sxcVar.m;
                        eyc eycVar3 = sxcVar.i;
                        RectF rectF = sxcVar.o;
                        RectF rectF2 = sxcVar.n;
                        if (!sxcVar.v && !sxcVar.u) {
                            sxcVar.e();
                            sxcVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            em1 M6 = sxcVar.e.M6(sxcVar.f);
                            if (M6 != null && M6.getWidth() > 0) {
                                em1 em1Var = sxcVar.p;
                                if (em1Var != M6) {
                                    if (em1Var != null) {
                                        em1Var.J0.i(false);
                                    }
                                    sxcVar.p = M6;
                                } else {
                                    M6 = em1Var;
                                }
                                bvc bvcVar = M6.J0.m;
                                if (sxcVar.t && qxcVar2.n && bvcVar != null && bvcVar.n && bvcVar.getWidth() > 0 && !sxcVar.p.isLayoutRequested()) {
                                    rectF.set(sxcVar.c(bvcVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        sxcVar.u = true;
                                        sxcVar.p.J0.i(true);
                                        eycVar3.c(eycVar22);
                                        eycVar3.setAlpha(f);
                                        eycVar22.setAlpha(0.0f);
                                        sxcVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - sxcVar.w <= 700 && !sxcVar.s && viewGroup2.isAttachedToWindow()) {
                                sxcVar.h.postOnAnimation(sxcVar.x);
                                return;
                            }
                            sxcVar.u = true;
                            eycVar3.setAlpha(0.0f);
                            qxcVar2.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        sxcVar.d();
                        return;
                    default:
                        sxcVar.t = true;
                        return;
                }
            }
        });
        this.q = qxcVar;
        qxcVar.setAlpha(0.001f);
        qxcVar.setPaused(false);
        pxcVar.addView(qxcVar, sye.e(60, 60, 51));
        viewGroup.addView(pxcVar, new ViewGroup.LayoutParams(-1, -1));
        b(a.centerX(), a.centerY(), a.width());
        eycVar2.l(new Runnable(this) {
            public final sxc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                sxc sxcVar = this.b;
                switch (b) {
                    case 0:
                        eyc eycVar22 = sxcVar.d;
                        float f = sxcVar.l;
                        ViewGroup viewGroup2 = sxcVar.a;
                        qxc qxcVar2 = sxcVar.q;
                        AnimatorSet animatorSet2 = sxcVar.m;
                        eyc eycVar3 = sxcVar.i;
                        RectF rectF = sxcVar.o;
                        RectF rectF2 = sxcVar.n;
                        if (!sxcVar.v && !sxcVar.u) {
                            sxcVar.e();
                            sxcVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            em1 M6 = sxcVar.e.M6(sxcVar.f);
                            if (M6 != null && M6.getWidth() > 0) {
                                em1 em1Var = sxcVar.p;
                                if (em1Var != M6) {
                                    if (em1Var != null) {
                                        em1Var.J0.i(false);
                                    }
                                    sxcVar.p = M6;
                                } else {
                                    M6 = em1Var;
                                }
                                bvc bvcVar = M6.J0.m;
                                if (sxcVar.t && qxcVar2.n && bvcVar != null && bvcVar.n && bvcVar.getWidth() > 0 && !sxcVar.p.isLayoutRequested()) {
                                    rectF.set(sxcVar.c(bvcVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        sxcVar.u = true;
                                        sxcVar.p.J0.i(true);
                                        eycVar3.c(eycVar22);
                                        eycVar3.setAlpha(f);
                                        eycVar22.setAlpha(0.0f);
                                        sxcVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - sxcVar.w <= 700 && !sxcVar.s && viewGroup2.isAttachedToWindow()) {
                                sxcVar.h.postOnAnimation(sxcVar.x);
                                return;
                            }
                            sxcVar.u = true;
                            eycVar3.setAlpha(0.0f);
                            qxcVar2.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        sxcVar.d();
                        return;
                    default:
                        sxcVar.t = true;
                        return;
                }
            }
        });
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(600L);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new s2c(this, (byte) 16));
        animatorSet.playTogether(ofFloat);
        animatorSet.addListener(new rxc(this, w22Var, eycVar));
        pxcVar.post(r1);
    }

    public final void a(boolean z) {
        if (this.v) {
            return;
        }
        this.v = true;
        oxc oxcVar = this.x;
        pxc pxcVar = this.h;
        pxcVar.removeCallbacks(oxcVar);
        eyc eycVar = this.i;
        eycVar.l(null);
        em1 em1Var = this.p;
        if (em1Var != null) {
            em1Var.J0.i(false);
            if (z && this.r >= 1.0f) {
                RectF rectF = this.o;
                if (!rectF.isEmpty() && this.p.isAttachedToWindow() && c.T(this.p.getMessageObject(), this.f)) {
                    float centerY = (((rectF.centerY() - (Math.min(this.n.centerY(), rectF.centerY()) - ol.M(150.0f))) * 2.0f) / 0.6f) / ol.p;
                    cvc cvcVar = this.p.J0;
                    cvcVar.l();
                    mva mvaVar = new mva(new on4(0.0f));
                    cvcVar.b0 = mvaVar;
                    nva nvaVar = new nva(0.0f);
                    nvaVar.a(0.65f);
                    nvaVar.b(200.0f);
                    mvaVar.m = nvaVar;
                    cvcVar.b0.f(0.001f);
                    cvcVar.b0.a = Math.max(20.0f, Math.min(36.0f, centerY * 0.04f));
                    cvcVar.b0.b(new wuc(cvcVar, (byte) 1));
                    cvcVar.b0.h();
                }
            }
        }
        qxc qxcVar = this.q;
        qxcVar.setPaused(true);
        pxcVar.removeView(qxcVar);
        eycVar.setPaused(true);
        pxcVar.removeView(eycVar);
        pxcVar.setClickable(false);
        this.d.setAlpha(this.l);
        w22 w22Var = this.c;
        ViewGroup viewGroup = this.a;
        if (w22Var == null) {
            this.b.setTranslationY(0.0f);
        } else {
            w22Var.V0(1.0f);
            if (z && this.j.d()) {
                bw1 bw1Var = this.e;
                if (bw1Var.getParentLayout() != null) {
                    ViewGroup view = bw1Var.getParentLayout().getView();
                    if (view.isAttachedToWindow()) {
                        int[] iArr = new int[2];
                        int[] iArr2 = new int[2];
                        viewGroup.getLocationOnScreen(iArr);
                        view.getLocationOnScreen(iArr2);
                        viewGroup.removeView(pxcVar);
                        pxcVar.setTranslationX(iArr[0] - iArr2[0]);
                        pxcVar.setTranslationY(iArr[1] - iArr2[1]);
                        view.addView(pxcVar, new ViewGroup.LayoutParams(-1, -1));
                        viewGroup = view;
                    }
                }
            }
        }
        this.g.run();
        ol.e3(new imc(this, viewGroup, (byte) 23), 650L);
    }

    public final void b(float f, float f2, float f3) {
        float M = ol.M(60.0f);
        pxc pxcVar = this.h;
        float f4 = M / 2.0f;
        eyc eycVar = this.i;
        eycVar.setTranslationX((f - pxcVar.getLeft()) - f4);
        eycVar.setTranslationY((f2 - pxcVar.getTop()) - f4);
        float f5 = f3 / M;
        eycVar.setScaleX(f5);
        eycVar.setScaleY(f5);
        float translationX = eycVar.getTranslationX();
        qxc qxcVar = this.q;
        qxcVar.setTranslationX(translationX);
        qxcVar.setTranslationY(eycVar.getTranslationY());
        qxcVar.setScaleX(f5);
        qxcVar.setScaleY(f5);
    }

    public final RectF c(bvc bvcVar) {
        w22 w22Var = this.c;
        ViewGroup viewGroup = this.a;
        if (w22Var == null) {
            return v0d.a(bvcVar, viewGroup);
        }
        ViewGroup viewGroup2 = (ViewGroup) bvcVar.getRootView();
        RectF a = v0d.a(bvcVar, viewGroup2);
        int[] iArr = new int[2];
        viewGroup2.getLocationOnScreen(iArr);
        a.offset(iArr[0], iArr[1]);
        viewGroup.getLocationOnScreen(iArr);
        a.offset(-iArr[0], -iArr[1]);
        return a;
    }

    public final void d() {
        qxc qxcVar = this.q;
        if (qxcVar == null) {
            return;
        }
        eyc eycVar = this.i;
        float flightYaw = eycVar.getFlightYaw();
        float flightPitch = eycVar.getFlightPitch();
        if (this.p != null) {
            float max = Math.max(0.0f, Math.min(1.0f, (this.r - 0.55f) / 0.45f));
            float B = ttb.B(max, 2.0f, 3.0f, max * max);
            flightYaw += ((float) Math.IEEEremainder(this.p.J0.g() - flightYaw, 6.283185307179586d)) * B;
            flightPitch += ((this.p.J0.k.F * 0.14f) - flightPitch) * B;
        }
        qxcVar.r = flightYaw;
        qxcVar.s = flightPitch;
        qxcVar.w = true;
        qxcVar.x = true;
    }

    public final void e() {
        eyc eycVar = this.d;
        if (eycVar.isAttachedToWindow()) {
            View rootView = eycVar.getRootView();
            ViewGroup viewGroup = this.a;
            if (rootView == viewGroup.getRootView()) {
                w22 w22Var = this.c;
                RectF rectF = this.n;
                if (w22Var == null) {
                    v0d.f(eycVar, this.b, viewGroup, rectF);
                    return;
                }
                rectF.set(v0d.a(eycVar, viewGroup));
                rectF.offset(0.0f, -w22Var.E1);
            }
        }
    }
}
