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
public final class tvc {
    public final ViewGroup a;
    public final View b;
    public final s12 c;
    public final ewc d;
    public final cv1 e;
    public final TL_wallet.walletTransaction f;
    public final Runnable g;
    public final qvc h;
    public final ewc i;
    public final myc j = new myc();
    public final PathInterpolator k = new PathInterpolator(0.3f, 0.0f, 0.8f, 0.15f);
    public final float l;
    public final AnimatorSet m;
    public final RectF n;
    public final RectF o;
    public fl1 p;
    public final rvc q;
    public float r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public final long w;
    public final pvc x;

    public tvc(ViewGroup viewGroup, View view, ewc ewcVar, cv1 cv1Var, TL_wallet.walletTransaction wallettransaction, Runnable runnable, s12 s12Var) {
        AnimatorSet animatorSet = new AnimatorSet();
        this.m = animatorSet;
        this.o = new RectF();
        this.w = SystemClock.uptimeMillis();
        ?? r1 = new Runnable(this) {
            public final tvc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                tvc tvcVar = this.b;
                switch (b) {
                    case 0:
                        ewc ewcVar2 = tvcVar.d;
                        float f = tvcVar.l;
                        ViewGroup viewGroup2 = tvcVar.a;
                        rvc rvcVar = tvcVar.q;
                        AnimatorSet animatorSet2 = tvcVar.m;
                        ewc ewcVar3 = tvcVar.i;
                        RectF rectF = tvcVar.o;
                        RectF rectF2 = tvcVar.n;
                        if (!tvcVar.v && !tvcVar.u) {
                            tvcVar.e();
                            tvcVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            fl1 L6 = tvcVar.e.L6(tvcVar.f);
                            if (L6 != null && L6.getWidth() > 0) {
                                fl1 fl1Var = tvcVar.p;
                                if (fl1Var != L6) {
                                    if (fl1Var != null) {
                                        fl1Var.J0.i(false);
                                    }
                                    tvcVar.p = L6;
                                } else {
                                    L6 = fl1Var;
                                }
                                ctc ctcVar = L6.J0.m;
                                if (tvcVar.t && rvcVar.n && ctcVar != null && ctcVar.n && ctcVar.getWidth() > 0 && !tvcVar.p.isLayoutRequested()) {
                                    rectF.set(tvcVar.c(ctcVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        tvcVar.u = true;
                                        tvcVar.p.J0.i(true);
                                        ewcVar3.c(ewcVar2);
                                        ewcVar3.setAlpha(f);
                                        ewcVar2.setAlpha(0.0f);
                                        tvcVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - tvcVar.w <= 700 && !tvcVar.s && viewGroup2.isAttachedToWindow()) {
                                tvcVar.h.postOnAnimation(tvcVar.x);
                                return;
                            }
                            tvcVar.u = true;
                            ewcVar3.setAlpha(0.0f);
                            rvcVar.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        tvcVar.d();
                        return;
                    default:
                        tvcVar.t = true;
                        return;
                }
            }
        };
        this.x = r1;
        this.c = s12Var;
        this.a = viewGroup;
        this.b = view;
        this.d = ewcVar;
        this.l = ewcVar.getAlpha();
        this.e = cv1Var;
        this.f = wallettransaction;
        this.g = runnable;
        RectF a = xyc.a(ewcVar, viewGroup);
        this.n = a;
        e();
        qvc qvcVar = new qvc(this, viewGroup.getContext());
        this.h = qvcVar;
        qvcVar.setClipChildren(false);
        qvcVar.setClipToPadding(false);
        qvcVar.setClickable(true);
        ewc ewcVar2 = new ewc(60, viewGroup.getContext(), true);
        this.i = ewcVar2;
        ewcVar2.setContinuousRotation(540.0f);
        ewcVar2.c(ewcVar);
        ewcVar2.setAlpha(0.0f);
        qvcVar.addView(ewcVar2, rwe.e(60, 60, 51));
        rvc rvcVar = new rvc(this, viewGroup.getContext(), new Runnable(this) {
            public final tvc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                tvc tvcVar = this.b;
                switch (b) {
                    case 0:
                        ewc ewcVar22 = tvcVar.d;
                        float f = tvcVar.l;
                        ViewGroup viewGroup2 = tvcVar.a;
                        rvc rvcVar2 = tvcVar.q;
                        AnimatorSet animatorSet2 = tvcVar.m;
                        ewc ewcVar3 = tvcVar.i;
                        RectF rectF = tvcVar.o;
                        RectF rectF2 = tvcVar.n;
                        if (!tvcVar.v && !tvcVar.u) {
                            tvcVar.e();
                            tvcVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            fl1 L6 = tvcVar.e.L6(tvcVar.f);
                            if (L6 != null && L6.getWidth() > 0) {
                                fl1 fl1Var = tvcVar.p;
                                if (fl1Var != L6) {
                                    if (fl1Var != null) {
                                        fl1Var.J0.i(false);
                                    }
                                    tvcVar.p = L6;
                                } else {
                                    L6 = fl1Var;
                                }
                                ctc ctcVar = L6.J0.m;
                                if (tvcVar.t && rvcVar2.n && ctcVar != null && ctcVar.n && ctcVar.getWidth() > 0 && !tvcVar.p.isLayoutRequested()) {
                                    rectF.set(tvcVar.c(ctcVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        tvcVar.u = true;
                                        tvcVar.p.J0.i(true);
                                        ewcVar3.c(ewcVar22);
                                        ewcVar3.setAlpha(f);
                                        ewcVar22.setAlpha(0.0f);
                                        tvcVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - tvcVar.w <= 700 && !tvcVar.s && viewGroup2.isAttachedToWindow()) {
                                tvcVar.h.postOnAnimation(tvcVar.x);
                                return;
                            }
                            tvcVar.u = true;
                            ewcVar3.setAlpha(0.0f);
                            rvcVar2.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        tvcVar.d();
                        return;
                    default:
                        tvcVar.t = true;
                        return;
                }
            }
        });
        this.q = rvcVar;
        rvcVar.setAlpha(0.001f);
        rvcVar.setPaused(false);
        qvcVar.addView(rvcVar, rwe.e(60, 60, 51));
        viewGroup.addView(qvcVar, new ViewGroup.LayoutParams(-1, -1));
        b(a.centerX(), a.centerY(), a.width());
        ewcVar2.l(new Runnable(this) {
            public final tvc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                tvc tvcVar = this.b;
                switch (b) {
                    case 0:
                        ewc ewcVar22 = tvcVar.d;
                        float f = tvcVar.l;
                        ViewGroup viewGroup2 = tvcVar.a;
                        rvc rvcVar2 = tvcVar.q;
                        AnimatorSet animatorSet2 = tvcVar.m;
                        ewc ewcVar3 = tvcVar.i;
                        RectF rectF = tvcVar.o;
                        RectF rectF2 = tvcVar.n;
                        if (!tvcVar.v && !tvcVar.u) {
                            tvcVar.e();
                            tvcVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            fl1 L6 = tvcVar.e.L6(tvcVar.f);
                            if (L6 != null && L6.getWidth() > 0) {
                                fl1 fl1Var = tvcVar.p;
                                if (fl1Var != L6) {
                                    if (fl1Var != null) {
                                        fl1Var.J0.i(false);
                                    }
                                    tvcVar.p = L6;
                                } else {
                                    L6 = fl1Var;
                                }
                                ctc ctcVar = L6.J0.m;
                                if (tvcVar.t && rvcVar2.n && ctcVar != null && ctcVar.n && ctcVar.getWidth() > 0 && !tvcVar.p.isLayoutRequested()) {
                                    rectF.set(tvcVar.c(ctcVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        tvcVar.u = true;
                                        tvcVar.p.J0.i(true);
                                        ewcVar3.c(ewcVar22);
                                        ewcVar3.setAlpha(f);
                                        ewcVar22.setAlpha(0.0f);
                                        tvcVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - tvcVar.w <= 700 && !tvcVar.s && viewGroup2.isAttachedToWindow()) {
                                tvcVar.h.postOnAnimation(tvcVar.x);
                                return;
                            }
                            tvcVar.u = true;
                            ewcVar3.setAlpha(0.0f);
                            rvcVar2.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        tvcVar.d();
                        return;
                    default:
                        tvcVar.t = true;
                        return;
                }
            }
        });
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(600L);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new o3c(this, (byte) 12));
        animatorSet.playTogether(ofFloat);
        animatorSet.addListener(new svc(this, s12Var, ewcVar));
        qvcVar.post(r1);
    }

    public final void a(boolean z) {
        if (this.v) {
            return;
        }
        this.v = true;
        pvc pvcVar = this.x;
        qvc qvcVar = this.h;
        qvcVar.removeCallbacks(pvcVar);
        ewc ewcVar = this.i;
        ewcVar.l(null);
        fl1 fl1Var = this.p;
        if (fl1Var != null) {
            fl1Var.J0.i(false);
            if (z && this.r >= 1.0f) {
                RectF rectF = this.o;
                if (!rectF.isEmpty() && this.p.isAttachedToWindow() && c.T(this.p.getMessageObject(), this.f)) {
                    float centerY = (((rectF.centerY() - (Math.min(this.n.centerY(), rectF.centerY()) - hl.M(150.0f))) * 2.0f) / 0.6f) / hl.p;
                    dtc dtcVar = this.p.J0;
                    dtcVar.l();
                    pta ptaVar = new pta(new yl4(0.0f));
                    dtcVar.b0 = ptaVar;
                    qta qtaVar = new qta(0.0f);
                    qtaVar.a(0.65f);
                    qtaVar.b(200.0f);
                    ptaVar.m = qtaVar;
                    dtcVar.b0.f(0.001f);
                    dtcVar.b0.a = Math.max(20.0f, Math.min(36.0f, centerY * 0.04f));
                    dtcVar.b0.b(new xsc(dtcVar, (byte) 1));
                    dtcVar.b0.h();
                }
            }
        }
        rvc rvcVar = this.q;
        rvcVar.setPaused(true);
        qvcVar.removeView(rvcVar);
        ewcVar.setPaused(true);
        qvcVar.removeView(ewcVar);
        qvcVar.setClickable(false);
        this.d.setAlpha(this.l);
        s12 s12Var = this.c;
        ViewGroup viewGroup = this.a;
        if (s12Var == null) {
            this.b.setTranslationY(0.0f);
        } else {
            s12Var.t1(1.0f);
            if (z && this.j.d()) {
                cv1 cv1Var = this.e;
                if (cv1Var.getParentLayout() != null) {
                    ViewGroup view = cv1Var.getParentLayout().getView();
                    if (view.isAttachedToWindow()) {
                        int[] iArr = new int[2];
                        int[] iArr2 = new int[2];
                        viewGroup.getLocationOnScreen(iArr);
                        view.getLocationOnScreen(iArr2);
                        viewGroup.removeView(qvcVar);
                        qvcVar.setTranslationX(iArr[0] - iArr2[0]);
                        qvcVar.setTranslationY(iArr[1] - iArr2[1]);
                        view.addView(qvcVar, new ViewGroup.LayoutParams(-1, -1));
                        viewGroup = view;
                    }
                }
            }
        }
        this.g.run();
        hl.e3(new nnc(this, viewGroup, (byte) 22), 650L);
    }

    public final void b(float f, float f2, float f3) {
        float M = hl.M(60.0f);
        qvc qvcVar = this.h;
        float f4 = M / 2.0f;
        ewc ewcVar = this.i;
        ewcVar.setTranslationX((f - qvcVar.getLeft()) - f4);
        ewcVar.setTranslationY((f2 - qvcVar.getTop()) - f4);
        float f5 = f3 / M;
        ewcVar.setScaleX(f5);
        ewcVar.setScaleY(f5);
        float translationX = ewcVar.getTranslationX();
        rvc rvcVar = this.q;
        rvcVar.setTranslationX(translationX);
        rvcVar.setTranslationY(ewcVar.getTranslationY());
        rvcVar.setScaleX(f5);
        rvcVar.setScaleY(f5);
    }

    public final RectF c(ctc ctcVar) {
        s12 s12Var = this.c;
        ViewGroup viewGroup = this.a;
        if (s12Var == null) {
            return xyc.a(ctcVar, viewGroup);
        }
        ViewGroup viewGroup2 = (ViewGroup) ctcVar.getRootView();
        RectF a = xyc.a(ctcVar, viewGroup2);
        int[] iArr = new int[2];
        viewGroup2.getLocationOnScreen(iArr);
        a.offset(iArr[0], iArr[1]);
        viewGroup.getLocationOnScreen(iArr);
        a.offset(-iArr[0], -iArr[1]);
        return a;
    }

    public final void d() {
        rvc rvcVar = this.q;
        if (rvcVar == null) {
            return;
        }
        ewc ewcVar = this.i;
        float flightYaw = ewcVar.getFlightYaw();
        float flightPitch = ewcVar.getFlightPitch();
        if (this.p != null) {
            float max = Math.max(0.0f, Math.min(1.0f, (this.r - 0.55f) / 0.45f));
            float B = irb.B(max, 2.0f, 3.0f, max * max);
            flightYaw += ((float) Math.IEEEremainder(this.p.J0.g() - flightYaw, 6.283185307179586d)) * B;
            flightPitch += ((this.p.J0.k.F * 0.14f) - flightPitch) * B;
        }
        rvcVar.r = flightYaw;
        rvcVar.s = flightPitch;
        rvcVar.w = true;
        rvcVar.x = true;
    }

    public final void e() {
        ewc ewcVar = this.d;
        if (ewcVar.isAttachedToWindow()) {
            View rootView = ewcVar.getRootView();
            ViewGroup viewGroup = this.a;
            if (rootView == viewGroup.getRootView()) {
                s12 s12Var = this.c;
                RectF rectF = this.n;
                if (s12Var == null) {
                    xyc.f(ewcVar, this.b, viewGroup, rectF);
                    return;
                }
                rectF.set(xyc.a(ewcVar, viewGroup));
                rectF.offset(0.0f, s12Var.i4 - s12Var.s2);
            }
        }
    }
}
