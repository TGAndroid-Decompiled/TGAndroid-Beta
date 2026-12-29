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
public final class qsf {
    public final ViewGroup a;
    public final View b;
    public final w22 c;
    public final btf d;
    public final yv1 e;
    public final TL_wallet.walletTransaction f;
    public final Runnable g;
    public final nsf h;
    public final btf i;
    public final ivf j = new ivf();
    public final PathInterpolator k = new PathInterpolator(0.3f, 0.0f, 0.8f, 0.15f);
    public final float l;
    public final AnimatorSet m;
    public final RectF n;
    public final RectF o;
    public xh2 p;
    public final osf q;
    public float r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public final long w;
    public final msf x;

    public qsf(ViewGroup viewGroup, View view, btf btfVar, yv1 yv1Var, TL_wallet.walletTransaction wallettransaction, Runnable runnable, w22 w22Var) {
        AnimatorSet animatorSet = new AnimatorSet();
        this.m = animatorSet;
        this.o = new RectF();
        this.w = SystemClock.uptimeMillis();
        ?? r1 = new Runnable(this) {
            public final qsf b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                qsf qsfVar = this.b;
                switch (b) {
                    case 0:
                        btf btfVar2 = qsfVar.d;
                        float f = qsfVar.l;
                        ViewGroup viewGroup2 = qsfVar.a;
                        osf osfVar = qsfVar.q;
                        AnimatorSet animatorSet2 = qsfVar.m;
                        btf btfVar3 = qsfVar.i;
                        RectF rectF = qsfVar.o;
                        RectF rectF2 = qsfVar.n;
                        if (!qsfVar.v && !qsfVar.u) {
                            qsfVar.e();
                            qsfVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            xh2 W6 = qsfVar.e.W6(qsfVar.f);
                            if (W6 != null && W6.getWidth() > 0) {
                                xh2 xh2Var = qsfVar.p;
                                if (xh2Var != W6) {
                                    if (xh2Var != null) {
                                        xh2Var.H0.q(false);
                                    }
                                    qsfVar.p = W6;
                                } else {
                                    W6 = xh2Var;
                                }
                                zpf zpfVar = W6.H0.m;
                                if (qsfVar.t && osfVar.n && zpfVar != null && zpfVar.n && zpfVar.getWidth() > 0 && !qsfVar.p.isLayoutRequested()) {
                                    rectF.set(qsfVar.c(zpfVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        qsfVar.u = true;
                                        qsfVar.p.H0.q(true);
                                        btfVar3.c(btfVar2);
                                        btfVar3.setAlpha(f);
                                        btfVar2.setAlpha(0.0f);
                                        qsfVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - qsfVar.w <= 700 && !qsfVar.s && viewGroup2.isAttachedToWindow()) {
                                qsfVar.h.postOnAnimation(qsfVar.x);
                                return;
                            }
                            qsfVar.u = true;
                            btfVar3.setAlpha(0.0f);
                            osfVar.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        qsfVar.d();
                        return;
                    default:
                        qsfVar.t = true;
                        return;
                }
            }
        };
        this.x = r1;
        this.c = w22Var;
        this.a = viewGroup;
        this.b = view;
        this.d = btfVar;
        this.l = btfVar.getAlpha();
        this.e = yv1Var;
        this.f = wallettransaction;
        this.g = runnable;
        RectF a = tvf.a(btfVar, viewGroup);
        this.n = a;
        e();
        nsf nsfVar = new nsf(this, viewGroup.getContext());
        this.h = nsfVar;
        nsfVar.setClipChildren(false);
        nsfVar.setClipToPadding(false);
        nsfVar.setClickable(true);
        btf btfVar2 = new btf(60, viewGroup.getContext(), true);
        this.i = btfVar2;
        btfVar2.setContinuousRotation(540.0f);
        btfVar2.c(btfVar);
        btfVar2.setAlpha(0.0f);
        nsfVar.addView(btfVar2, euh.e(60, 60, 51));
        osf osfVar = new osf(this, viewGroup.getContext(), new Runnable(this) {
            public final qsf b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                qsf qsfVar = this.b;
                switch (b) {
                    case 0:
                        btf btfVar22 = qsfVar.d;
                        float f = qsfVar.l;
                        ViewGroup viewGroup2 = qsfVar.a;
                        osf osfVar2 = qsfVar.q;
                        AnimatorSet animatorSet2 = qsfVar.m;
                        btf btfVar3 = qsfVar.i;
                        RectF rectF = qsfVar.o;
                        RectF rectF2 = qsfVar.n;
                        if (!qsfVar.v && !qsfVar.u) {
                            qsfVar.e();
                            qsfVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            xh2 W6 = qsfVar.e.W6(qsfVar.f);
                            if (W6 != null && W6.getWidth() > 0) {
                                xh2 xh2Var = qsfVar.p;
                                if (xh2Var != W6) {
                                    if (xh2Var != null) {
                                        xh2Var.H0.q(false);
                                    }
                                    qsfVar.p = W6;
                                } else {
                                    W6 = xh2Var;
                                }
                                zpf zpfVar = W6.H0.m;
                                if (qsfVar.t && osfVar2.n && zpfVar != null && zpfVar.n && zpfVar.getWidth() > 0 && !qsfVar.p.isLayoutRequested()) {
                                    rectF.set(qsfVar.c(zpfVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        qsfVar.u = true;
                                        qsfVar.p.H0.q(true);
                                        btfVar3.c(btfVar22);
                                        btfVar3.setAlpha(f);
                                        btfVar22.setAlpha(0.0f);
                                        qsfVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - qsfVar.w <= 700 && !qsfVar.s && viewGroup2.isAttachedToWindow()) {
                                qsfVar.h.postOnAnimation(qsfVar.x);
                                return;
                            }
                            qsfVar.u = true;
                            btfVar3.setAlpha(0.0f);
                            osfVar2.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        qsfVar.d();
                        return;
                    default:
                        qsfVar.t = true;
                        return;
                }
            }
        });
        this.q = osfVar;
        osfVar.setAlpha(0.001f);
        osfVar.setPaused(false);
        nsfVar.addView(osfVar, euh.e(60, 60, 51));
        viewGroup.addView(nsfVar, new ViewGroup.LayoutParams(-1, -1));
        b(a.centerX(), a.centerY(), a.width());
        btfVar2.l(new Runnable(this) {
            public final qsf b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                qsf qsfVar = this.b;
                switch (b) {
                    case 0:
                        btf btfVar22 = qsfVar.d;
                        float f = qsfVar.l;
                        ViewGroup viewGroup2 = qsfVar.a;
                        osf osfVar2 = qsfVar.q;
                        AnimatorSet animatorSet2 = qsfVar.m;
                        btf btfVar3 = qsfVar.i;
                        RectF rectF = qsfVar.o;
                        RectF rectF2 = qsfVar.n;
                        if (!qsfVar.v && !qsfVar.u) {
                            qsfVar.e();
                            qsfVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            xh2 W6 = qsfVar.e.W6(qsfVar.f);
                            if (W6 != null && W6.getWidth() > 0) {
                                xh2 xh2Var = qsfVar.p;
                                if (xh2Var != W6) {
                                    if (xh2Var != null) {
                                        xh2Var.H0.q(false);
                                    }
                                    qsfVar.p = W6;
                                } else {
                                    W6 = xh2Var;
                                }
                                zpf zpfVar = W6.H0.m;
                                if (qsfVar.t && osfVar2.n && zpfVar != null && zpfVar.n && zpfVar.getWidth() > 0 && !qsfVar.p.isLayoutRequested()) {
                                    rectF.set(qsfVar.c(zpfVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        qsfVar.u = true;
                                        qsfVar.p.H0.q(true);
                                        btfVar3.c(btfVar22);
                                        btfVar3.setAlpha(f);
                                        btfVar22.setAlpha(0.0f);
                                        qsfVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - qsfVar.w <= 700 && !qsfVar.s && viewGroup2.isAttachedToWindow()) {
                                qsfVar.h.postOnAnimation(qsfVar.x);
                                return;
                            }
                            qsfVar.u = true;
                            btfVar3.setAlpha(0.0f);
                            osfVar2.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        qsfVar.d();
                        return;
                    default:
                        qsfVar.t = true;
                        return;
                }
            }
        });
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(600L);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new jib(this, (byte) 28));
        animatorSet.playTogether(ofFloat);
        animatorSet.addListener(new psf(this, w22Var, btfVar));
        nsfVar.post(r1);
    }

    public final void a(boolean z) {
        if (this.v) {
            return;
        }
        this.v = true;
        msf msfVar = this.x;
        nsf nsfVar = this.h;
        nsfVar.removeCallbacks(msfVar);
        btf btfVar = this.i;
        btfVar.l(null);
        xh2 xh2Var = this.p;
        if (xh2Var != null) {
            xh2Var.H0.q(false);
            if (z && this.r >= 1.0f) {
                RectF rectF = this.o;
                if (!rectF.isEmpty() && this.p.isAttachedToWindow() && c.W(this.p.getMessageObject(), this.f)) {
                    float centerY = (((rectF.centerY() - (Math.min(this.n.centerY(), rectF.centerY()) - nm.M(150.0f))) * 2.0f) / 0.6f) / nm.p;
                    aqf aqfVar = this.p.H0;
                    aqfVar.t();
                    sza szaVar = new sza(new pp4(0.0f));
                    aqfVar.b0 = szaVar;
                    tza tzaVar = new tza(0.0f);
                    tzaVar.a(0.65f);
                    tzaVar.b(200.0f);
                    szaVar.m = tzaVar;
                    aqfVar.b0.f(0.001f);
                    aqfVar.b0.a = Math.max(20.0f, Math.min(36.0f, centerY * 0.04f));
                    aqfVar.b0.b(new upf(aqfVar, (byte) 1));
                    aqfVar.b0.h();
                }
            }
        }
        osf osfVar = this.q;
        osfVar.setPaused(true);
        nsfVar.removeView(osfVar);
        btfVar.setPaused(true);
        nsfVar.removeView(btfVar);
        nsfVar.setClickable(false);
        this.d.setAlpha(this.l);
        w22 w22Var = this.c;
        ViewGroup viewGroup = this.a;
        if (w22Var == null) {
            this.b.setTranslationY(0.0f);
        } else {
            w22Var.V0(1.0f);
            if (z && this.j.d()) {
                yv1 yv1Var = this.e;
                if (yv1Var.getParentLayout() != null) {
                    ViewGroup view = yv1Var.getParentLayout().getView();
                    if (view.isAttachedToWindow()) {
                        int[] iArr = new int[2];
                        int[] iArr2 = new int[2];
                        viewGroup.getLocationOnScreen(iArr);
                        view.getLocationOnScreen(iArr2);
                        viewGroup.removeView(nsfVar);
                        nsfVar.setTranslationX(iArr[0] - iArr2[0]);
                        nsfVar.setTranslationY(iArr[1] - iArr2[1]);
                        view.addView(nsfVar, new ViewGroup.LayoutParams(-1, -1));
                        viewGroup = view;
                    }
                }
            }
        }
        this.g.run();
        nm.i3(new lkf(this, viewGroup, (byte) 21), 650L);
    }

    public final void b(float f, float f2, float f3) {
        float M = nm.M(60.0f);
        nsf nsfVar = this.h;
        float f4 = M / 2.0f;
        btf btfVar = this.i;
        btfVar.setTranslationX((f - nsfVar.getLeft()) - f4);
        btfVar.setTranslationY((f2 - nsfVar.getTop()) - f4);
        float f5 = f3 / M;
        btfVar.setScaleX(f5);
        btfVar.setScaleY(f5);
        float translationX = btfVar.getTranslationX();
        osf osfVar = this.q;
        osfVar.setTranslationX(translationX);
        osfVar.setTranslationY(btfVar.getTranslationY());
        osfVar.setScaleX(f5);
        osfVar.setScaleY(f5);
    }

    public final RectF c(zpf zpfVar) {
        w22 w22Var = this.c;
        ViewGroup viewGroup = this.a;
        if (w22Var == null) {
            return tvf.a(zpfVar, viewGroup);
        }
        ViewGroup viewGroup2 = (ViewGroup) zpfVar.getRootView();
        RectF a = tvf.a(zpfVar, viewGroup2);
        int[] iArr = new int[2];
        viewGroup2.getLocationOnScreen(iArr);
        a.offset(iArr[0], iArr[1]);
        viewGroup.getLocationOnScreen(iArr);
        a.offset(-iArr[0], -iArr[1]);
        return a;
    }

    public final void d() {
        osf osfVar = this.q;
        if (osfVar == null) {
            return;
        }
        btf btfVar = this.i;
        float flightYaw = btfVar.getFlightYaw();
        float flightPitch = btfVar.getFlightPitch();
        if (this.p != null) {
            float j = eu2.j(this.r, 0.55f, 0.45f, 1.0f, 0.0f);
            float B = mob.B(j, 2.0f, 3.0f, j * j);
            flightYaw += ((float) Math.IEEEremainder(this.p.H0.p() - flightYaw, 6.283185307179586d)) * B;
            flightPitch += ((this.p.H0.k.I * 0.14f) - flightPitch) * B;
        }
        osfVar.r = flightYaw;
        osfVar.s = flightPitch;
        osfVar.w = true;
        osfVar.x = true;
    }

    public final void e() {
        btf btfVar = this.d;
        if (btfVar.isAttachedToWindow()) {
            View rootView = btfVar.getRootView();
            ViewGroup viewGroup = this.a;
            if (rootView == viewGroup.getRootView()) {
                w22 w22Var = this.c;
                RectF rectF = this.n;
                if (w22Var == null) {
                    tvf.f(btfVar, this.b, viewGroup, rectF);
                    return;
                }
                rectF.set(tvf.a(btfVar, viewGroup));
                rectF.offset(0.0f, -w22Var.H1);
            }
        }
    }
}
