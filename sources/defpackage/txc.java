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
public final class txc {
    public final ViewGroup a;
    public final View b;
    public final w22 c;
    public final fyc d;
    public final bw1 e;
    public final TL_wallet.walletTransaction f;
    public final Runnable g;
    public final qxc h;
    public final fyc i;
    public final m0d j = new m0d();
    public final PathInterpolator k = new PathInterpolator(0.3f, 0.0f, 0.8f, 0.15f);
    public final float l;
    public final AnimatorSet m;
    public final RectF n;
    public final RectF o;
    public em1 p;
    public final rxc q;
    public float r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public final long w;
    public final pxc x;

    public txc(ViewGroup viewGroup, View view, fyc fycVar, bw1 bw1Var, TL_wallet.walletTransaction wallettransaction, Runnable runnable, w22 w22Var) {
        AnimatorSet animatorSet = new AnimatorSet();
        this.m = animatorSet;
        this.o = new RectF();
        this.w = SystemClock.uptimeMillis();
        ?? r1 = new Runnable(this) {
            public final txc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                txc txcVar = this.b;
                switch (b) {
                    case 0:
                        fyc fycVar2 = txcVar.d;
                        float f = txcVar.l;
                        ViewGroup viewGroup2 = txcVar.a;
                        rxc rxcVar = txcVar.q;
                        AnimatorSet animatorSet2 = txcVar.m;
                        fyc fycVar3 = txcVar.i;
                        RectF rectF = txcVar.o;
                        RectF rectF2 = txcVar.n;
                        if (!txcVar.v && !txcVar.u) {
                            txcVar.e();
                            txcVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            em1 M6 = txcVar.e.M6(txcVar.f);
                            if (M6 != null && M6.getWidth() > 0) {
                                em1 em1Var = txcVar.p;
                                if (em1Var != M6) {
                                    if (em1Var != null) {
                                        em1Var.J0.i(false);
                                    }
                                    txcVar.p = M6;
                                } else {
                                    M6 = em1Var;
                                }
                                cvc cvcVar = M6.J0.m;
                                if (txcVar.t && rxcVar.n && cvcVar != null && cvcVar.n && cvcVar.getWidth() > 0 && !txcVar.p.isLayoutRequested()) {
                                    rectF.set(txcVar.c(cvcVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        txcVar.u = true;
                                        txcVar.p.J0.i(true);
                                        fycVar3.c(fycVar2);
                                        fycVar3.setAlpha(f);
                                        fycVar2.setAlpha(0.0f);
                                        txcVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - txcVar.w <= 700 && !txcVar.s && viewGroup2.isAttachedToWindow()) {
                                txcVar.h.postOnAnimation(txcVar.x);
                                return;
                            }
                            txcVar.u = true;
                            fycVar3.setAlpha(0.0f);
                            rxcVar.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        txcVar.d();
                        return;
                    default:
                        txcVar.t = true;
                        return;
                }
            }
        };
        this.x = r1;
        this.c = w22Var;
        this.a = viewGroup;
        this.b = view;
        this.d = fycVar;
        this.l = fycVar.getAlpha();
        this.e = bw1Var;
        this.f = wallettransaction;
        this.g = runnable;
        RectF a = w0d.a(fycVar, viewGroup);
        this.n = a;
        e();
        qxc qxcVar = new qxc(this, viewGroup.getContext());
        this.h = qxcVar;
        qxcVar.setClipChildren(false);
        qxcVar.setClipToPadding(false);
        qxcVar.setClickable(true);
        fyc fycVar2 = new fyc(60, viewGroup.getContext(), true);
        this.i = fycVar2;
        fycVar2.setContinuousRotation(540.0f);
        fycVar2.c(fycVar);
        fycVar2.setAlpha(0.0f);
        qxcVar.addView(fycVar2, tye.e(60, 60, 51));
        rxc rxcVar = new rxc(this, viewGroup.getContext(), new Runnable(this) {
            public final txc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                txc txcVar = this.b;
                switch (b) {
                    case 0:
                        fyc fycVar22 = txcVar.d;
                        float f = txcVar.l;
                        ViewGroup viewGroup2 = txcVar.a;
                        rxc rxcVar2 = txcVar.q;
                        AnimatorSet animatorSet2 = txcVar.m;
                        fyc fycVar3 = txcVar.i;
                        RectF rectF = txcVar.o;
                        RectF rectF2 = txcVar.n;
                        if (!txcVar.v && !txcVar.u) {
                            txcVar.e();
                            txcVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            em1 M6 = txcVar.e.M6(txcVar.f);
                            if (M6 != null && M6.getWidth() > 0) {
                                em1 em1Var = txcVar.p;
                                if (em1Var != M6) {
                                    if (em1Var != null) {
                                        em1Var.J0.i(false);
                                    }
                                    txcVar.p = M6;
                                } else {
                                    M6 = em1Var;
                                }
                                cvc cvcVar = M6.J0.m;
                                if (txcVar.t && rxcVar2.n && cvcVar != null && cvcVar.n && cvcVar.getWidth() > 0 && !txcVar.p.isLayoutRequested()) {
                                    rectF.set(txcVar.c(cvcVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        txcVar.u = true;
                                        txcVar.p.J0.i(true);
                                        fycVar3.c(fycVar22);
                                        fycVar3.setAlpha(f);
                                        fycVar22.setAlpha(0.0f);
                                        txcVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - txcVar.w <= 700 && !txcVar.s && viewGroup2.isAttachedToWindow()) {
                                txcVar.h.postOnAnimation(txcVar.x);
                                return;
                            }
                            txcVar.u = true;
                            fycVar3.setAlpha(0.0f);
                            rxcVar2.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        txcVar.d();
                        return;
                    default:
                        txcVar.t = true;
                        return;
                }
            }
        });
        this.q = rxcVar;
        rxcVar.setAlpha(0.001f);
        rxcVar.setPaused(false);
        qxcVar.addView(rxcVar, tye.e(60, 60, 51));
        viewGroup.addView(qxcVar, new ViewGroup.LayoutParams(-1, -1));
        b(a.centerX(), a.centerY(), a.width());
        fycVar2.l(new Runnable(this) {
            public final txc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                txc txcVar = this.b;
                switch (b) {
                    case 0:
                        fyc fycVar22 = txcVar.d;
                        float f = txcVar.l;
                        ViewGroup viewGroup2 = txcVar.a;
                        rxc rxcVar2 = txcVar.q;
                        AnimatorSet animatorSet2 = txcVar.m;
                        fyc fycVar3 = txcVar.i;
                        RectF rectF = txcVar.o;
                        RectF rectF2 = txcVar.n;
                        if (!txcVar.v && !txcVar.u) {
                            txcVar.e();
                            txcVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            em1 M6 = txcVar.e.M6(txcVar.f);
                            if (M6 != null && M6.getWidth() > 0) {
                                em1 em1Var = txcVar.p;
                                if (em1Var != M6) {
                                    if (em1Var != null) {
                                        em1Var.J0.i(false);
                                    }
                                    txcVar.p = M6;
                                } else {
                                    M6 = em1Var;
                                }
                                cvc cvcVar = M6.J0.m;
                                if (txcVar.t && rxcVar2.n && cvcVar != null && cvcVar.n && cvcVar.getWidth() > 0 && !txcVar.p.isLayoutRequested()) {
                                    rectF.set(txcVar.c(cvcVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        txcVar.u = true;
                                        txcVar.p.J0.i(true);
                                        fycVar3.c(fycVar22);
                                        fycVar3.setAlpha(f);
                                        fycVar22.setAlpha(0.0f);
                                        txcVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - txcVar.w <= 700 && !txcVar.s && viewGroup2.isAttachedToWindow()) {
                                txcVar.h.postOnAnimation(txcVar.x);
                                return;
                            }
                            txcVar.u = true;
                            fycVar3.setAlpha(0.0f);
                            rxcVar2.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        txcVar.d();
                        return;
                    default:
                        txcVar.t = true;
                        return;
                }
            }
        });
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(600L);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new t2c(this, (byte) 16));
        animatorSet.playTogether(ofFloat);
        animatorSet.addListener(new sxc(this, w22Var, fycVar));
        qxcVar.post(r1);
    }

    public final void a(boolean z) {
        if (this.v) {
            return;
        }
        this.v = true;
        pxc pxcVar = this.x;
        qxc qxcVar = this.h;
        qxcVar.removeCallbacks(pxcVar);
        fyc fycVar = this.i;
        fycVar.l(null);
        em1 em1Var = this.p;
        if (em1Var != null) {
            em1Var.J0.i(false);
            if (z && this.r >= 1.0f) {
                RectF rectF = this.o;
                if (!rectF.isEmpty() && this.p.isAttachedToWindow() && c.T(this.p.getMessageObject(), this.f)) {
                    float centerY = (((rectF.centerY() - (Math.min(this.n.centerY(), rectF.centerY()) - ol.M(150.0f))) * 2.0f) / 0.6f) / ol.p;
                    dvc dvcVar = this.p.J0;
                    dvcVar.l();
                    nva nvaVar = new nva(new pn4(0.0f));
                    dvcVar.b0 = nvaVar;
                    ova ovaVar = new ova(0.0f);
                    ovaVar.a(0.65f);
                    ovaVar.b(200.0f);
                    nvaVar.m = ovaVar;
                    dvcVar.b0.f(0.001f);
                    dvcVar.b0.a = Math.max(20.0f, Math.min(36.0f, centerY * 0.04f));
                    dvcVar.b0.b(new xuc(dvcVar, (byte) 1));
                    dvcVar.b0.h();
                }
            }
        }
        rxc rxcVar = this.q;
        rxcVar.setPaused(true);
        qxcVar.removeView(rxcVar);
        fycVar.setPaused(true);
        qxcVar.removeView(fycVar);
        qxcVar.setClickable(false);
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
                        viewGroup.removeView(qxcVar);
                        qxcVar.setTranslationX(iArr[0] - iArr2[0]);
                        qxcVar.setTranslationY(iArr[1] - iArr2[1]);
                        view.addView(qxcVar, new ViewGroup.LayoutParams(-1, -1));
                        viewGroup = view;
                    }
                }
            }
        }
        this.g.run();
        ol.e3(new jmc(this, viewGroup, (byte) 23), 650L);
    }

    public final void b(float f, float f2, float f3) {
        float M = ol.M(60.0f);
        qxc qxcVar = this.h;
        float f4 = M / 2.0f;
        fyc fycVar = this.i;
        fycVar.setTranslationX((f - qxcVar.getLeft()) - f4);
        fycVar.setTranslationY((f2 - qxcVar.getTop()) - f4);
        float f5 = f3 / M;
        fycVar.setScaleX(f5);
        fycVar.setScaleY(f5);
        float translationX = fycVar.getTranslationX();
        rxc rxcVar = this.q;
        rxcVar.setTranslationX(translationX);
        rxcVar.setTranslationY(fycVar.getTranslationY());
        rxcVar.setScaleX(f5);
        rxcVar.setScaleY(f5);
    }

    public final RectF c(cvc cvcVar) {
        w22 w22Var = this.c;
        ViewGroup viewGroup = this.a;
        if (w22Var == null) {
            return w0d.a(cvcVar, viewGroup);
        }
        ViewGroup viewGroup2 = (ViewGroup) cvcVar.getRootView();
        RectF a = w0d.a(cvcVar, viewGroup2);
        int[] iArr = new int[2];
        viewGroup2.getLocationOnScreen(iArr);
        a.offset(iArr[0], iArr[1]);
        viewGroup.getLocationOnScreen(iArr);
        a.offset(-iArr[0], -iArr[1]);
        return a;
    }

    public final void d() {
        rxc rxcVar = this.q;
        if (rxcVar == null) {
            return;
        }
        fyc fycVar = this.i;
        float flightYaw = fycVar.getFlightYaw();
        float flightPitch = fycVar.getFlightPitch();
        if (this.p != null) {
            float max = Math.max(0.0f, Math.min(1.0f, (this.r - 0.55f) / 0.45f));
            float B = utb.B(max, 2.0f, 3.0f, max * max);
            flightYaw += ((float) Math.IEEEremainder(this.p.J0.g() - flightYaw, 6.283185307179586d)) * B;
            flightPitch += ((this.p.J0.k.F * 0.14f) - flightPitch) * B;
        }
        rxcVar.r = flightYaw;
        rxcVar.s = flightPitch;
        rxcVar.w = true;
        rxcVar.x = true;
    }

    public final void e() {
        fyc fycVar = this.d;
        if (fycVar.isAttachedToWindow()) {
            View rootView = fycVar.getRootView();
            ViewGroup viewGroup = this.a;
            if (rootView == viewGroup.getRootView()) {
                w22 w22Var = this.c;
                RectF rectF = this.n;
                if (w22Var == null) {
                    w0d.f(fycVar, this.b, viewGroup, rectF);
                    return;
                }
                rectF.set(w0d.a(fycVar, viewGroup));
                rectF.offset(0.0f, -w22Var.E1);
            }
        }
    }
}
