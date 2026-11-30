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
public final class iuc {
    public final ViewGroup a;
    public final View b;
    public final s12 c;
    public final uuc d;
    public final cv1 e;
    public final TL_wallet.walletTransaction f;
    public final Runnable g;
    public final fuc h;
    public final uuc i;
    public final bxc j = new bxc();
    public final PathInterpolator k = new PathInterpolator(0.3f, 0.0f, 0.8f, 0.15f);
    public final float l;
    public final AnimatorSet m;
    public final RectF n;
    public final RectF o;
    public fl1 p;
    public final guc q;
    public float r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public final long w;
    public final euc x;

    public iuc(ViewGroup viewGroup, View view, uuc uucVar, cv1 cv1Var, TL_wallet.walletTransaction wallettransaction, Runnable runnable, s12 s12Var) {
        AnimatorSet animatorSet = new AnimatorSet();
        this.m = animatorSet;
        this.o = new RectF();
        this.w = SystemClock.uptimeMillis();
        ?? r1 = new Runnable(this) {
            public final iuc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                iuc iucVar = this.b;
                switch (b) {
                    case 0:
                        uuc uucVar2 = iucVar.d;
                        float f = iucVar.l;
                        ViewGroup viewGroup2 = iucVar.a;
                        guc gucVar = iucVar.q;
                        AnimatorSet animatorSet2 = iucVar.m;
                        uuc uucVar3 = iucVar.i;
                        RectF rectF = iucVar.o;
                        RectF rectF2 = iucVar.n;
                        if (!iucVar.v && !iucVar.u) {
                            iucVar.e();
                            iucVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            fl1 L6 = iucVar.e.L6(iucVar.f);
                            if (L6 != null && L6.getWidth() > 0) {
                                fl1 fl1Var = iucVar.p;
                                if (fl1Var != L6) {
                                    if (fl1Var != null) {
                                        fl1Var.J0.i(false);
                                    }
                                    iucVar.p = L6;
                                } else {
                                    L6 = fl1Var;
                                }
                                src srcVar = L6.J0.m;
                                if (iucVar.t && gucVar.n && srcVar != null && srcVar.n && srcVar.getWidth() > 0 && !iucVar.p.isLayoutRequested()) {
                                    rectF.set(iucVar.c(srcVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        iucVar.u = true;
                                        iucVar.p.J0.i(true);
                                        uucVar3.c(uucVar2);
                                        uucVar3.setAlpha(f);
                                        uucVar2.setAlpha(0.0f);
                                        iucVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - iucVar.w <= 700 && !iucVar.s && viewGroup2.isAttachedToWindow()) {
                                iucVar.h.postOnAnimation(iucVar.x);
                                return;
                            }
                            iucVar.u = true;
                            uucVar3.setAlpha(0.0f);
                            gucVar.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        iucVar.d();
                        return;
                    default:
                        iucVar.t = true;
                        return;
                }
            }
        };
        this.x = r1;
        this.c = s12Var;
        this.a = viewGroup;
        this.b = view;
        this.d = uucVar;
        this.l = uucVar.getAlpha();
        this.e = cv1Var;
        this.f = wallettransaction;
        this.g = runnable;
        RectF a = lxc.a(uucVar, viewGroup);
        this.n = a;
        e();
        fuc fucVar = new fuc(this, viewGroup.getContext());
        this.h = fucVar;
        fucVar.setClipChildren(false);
        fucVar.setClipToPadding(false);
        fucVar.setClickable(true);
        uuc uucVar2 = new uuc(60, viewGroup.getContext(), true);
        this.i = uucVar2;
        uucVar2.setContinuousRotation(540.0f);
        uucVar2.c(uucVar);
        uucVar2.setAlpha(0.0f);
        fucVar.addView(uucVar2, que.e(60, 60, 51));
        guc gucVar = new guc(this, viewGroup.getContext(), new Runnable(this) {
            public final iuc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                iuc iucVar = this.b;
                switch (b) {
                    case 0:
                        uuc uucVar22 = iucVar.d;
                        float f = iucVar.l;
                        ViewGroup viewGroup2 = iucVar.a;
                        guc gucVar2 = iucVar.q;
                        AnimatorSet animatorSet2 = iucVar.m;
                        uuc uucVar3 = iucVar.i;
                        RectF rectF = iucVar.o;
                        RectF rectF2 = iucVar.n;
                        if (!iucVar.v && !iucVar.u) {
                            iucVar.e();
                            iucVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            fl1 L6 = iucVar.e.L6(iucVar.f);
                            if (L6 != null && L6.getWidth() > 0) {
                                fl1 fl1Var = iucVar.p;
                                if (fl1Var != L6) {
                                    if (fl1Var != null) {
                                        fl1Var.J0.i(false);
                                    }
                                    iucVar.p = L6;
                                } else {
                                    L6 = fl1Var;
                                }
                                src srcVar = L6.J0.m;
                                if (iucVar.t && gucVar2.n && srcVar != null && srcVar.n && srcVar.getWidth() > 0 && !iucVar.p.isLayoutRequested()) {
                                    rectF.set(iucVar.c(srcVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        iucVar.u = true;
                                        iucVar.p.J0.i(true);
                                        uucVar3.c(uucVar22);
                                        uucVar3.setAlpha(f);
                                        uucVar22.setAlpha(0.0f);
                                        iucVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - iucVar.w <= 700 && !iucVar.s && viewGroup2.isAttachedToWindow()) {
                                iucVar.h.postOnAnimation(iucVar.x);
                                return;
                            }
                            iucVar.u = true;
                            uucVar3.setAlpha(0.0f);
                            gucVar2.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        iucVar.d();
                        return;
                    default:
                        iucVar.t = true;
                        return;
                }
            }
        });
        this.q = gucVar;
        gucVar.setAlpha(0.001f);
        gucVar.setPaused(false);
        fucVar.addView(gucVar, que.e(60, 60, 51));
        viewGroup.addView(fucVar, new ViewGroup.LayoutParams(-1, -1));
        b(a.centerX(), a.centerY(), a.width());
        uucVar2.l(new Runnable(this) {
            public final iuc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                iuc iucVar = this.b;
                switch (b) {
                    case 0:
                        uuc uucVar22 = iucVar.d;
                        float f = iucVar.l;
                        ViewGroup viewGroup2 = iucVar.a;
                        guc gucVar2 = iucVar.q;
                        AnimatorSet animatorSet2 = iucVar.m;
                        uuc uucVar3 = iucVar.i;
                        RectF rectF = iucVar.o;
                        RectF rectF2 = iucVar.n;
                        if (!iucVar.v && !iucVar.u) {
                            iucVar.e();
                            iucVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            fl1 L6 = iucVar.e.L6(iucVar.f);
                            if (L6 != null && L6.getWidth() > 0) {
                                fl1 fl1Var = iucVar.p;
                                if (fl1Var != L6) {
                                    if (fl1Var != null) {
                                        fl1Var.J0.i(false);
                                    }
                                    iucVar.p = L6;
                                } else {
                                    L6 = fl1Var;
                                }
                                src srcVar = L6.J0.m;
                                if (iucVar.t && gucVar2.n && srcVar != null && srcVar.n && srcVar.getWidth() > 0 && !iucVar.p.isLayoutRequested()) {
                                    rectF.set(iucVar.c(srcVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        iucVar.u = true;
                                        iucVar.p.J0.i(true);
                                        uucVar3.c(uucVar22);
                                        uucVar3.setAlpha(f);
                                        uucVar22.setAlpha(0.0f);
                                        iucVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - iucVar.w <= 700 && !iucVar.s && viewGroup2.isAttachedToWindow()) {
                                iucVar.h.postOnAnimation(iucVar.x);
                                return;
                            }
                            iucVar.u = true;
                            uucVar3.setAlpha(0.0f);
                            gucVar2.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        iucVar.d();
                        return;
                    default:
                        iucVar.t = true;
                        return;
                }
            }
        });
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(600L);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new h2c(this, (byte) 12));
        animatorSet.playTogether(ofFloat);
        animatorSet.addListener(new huc(this, s12Var, uucVar));
        fucVar.post(r1);
    }

    public final void a(boolean z) {
        if (this.v) {
            return;
        }
        this.v = true;
        euc eucVar = this.x;
        fuc fucVar = this.h;
        fucVar.removeCallbacks(eucVar);
        uuc uucVar = this.i;
        uucVar.l(null);
        fl1 fl1Var = this.p;
        if (fl1Var != null) {
            fl1Var.J0.i(false);
            if (z && this.r >= 1.0f) {
                RectF rectF = this.o;
                if (!rectF.isEmpty() && this.p.isAttachedToWindow() && c.Q(this.p.getMessageObject(), this.f)) {
                    float centerY = (((rectF.centerY() - (Math.min(this.n.centerY(), rectF.centerY()) - gl.M(150.0f))) * 2.0f) / 0.6f) / gl.p;
                    trc trcVar = this.p.J0;
                    trcVar.l();
                    hsa hsaVar = new hsa(new tl4(0.0f));
                    trcVar.b0 = hsaVar;
                    isa isaVar = new isa(0.0f);
                    isaVar.a(0.65f);
                    isaVar.b(200.0f);
                    hsaVar.m = isaVar;
                    trcVar.b0.f(0.001f);
                    trcVar.b0.a = Math.max(20.0f, Math.min(36.0f, centerY * 0.04f));
                    trcVar.b0.b(new nrc(trcVar, (byte) 1));
                    trcVar.b0.h();
                }
            }
        }
        guc gucVar = this.q;
        gucVar.setPaused(true);
        fucVar.removeView(gucVar);
        uucVar.setPaused(true);
        fucVar.removeView(uucVar);
        fucVar.setClickable(false);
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
                        viewGroup.removeView(fucVar);
                        fucVar.setTranslationX(iArr[0] - iArr2[0]);
                        fucVar.setTranslationY(iArr[1] - iArr2[1]);
                        view.addView(fucVar, new ViewGroup.LayoutParams(-1, -1));
                        viewGroup = view;
                    }
                }
            }
        }
        this.g.run();
        gl.e3(new fmc(this, viewGroup, (byte) 21), 650L);
    }

    public final void b(float f, float f2, float f3) {
        float M = gl.M(60.0f);
        fuc fucVar = this.h;
        float f4 = M / 2.0f;
        uuc uucVar = this.i;
        uucVar.setTranslationX((f - fucVar.getLeft()) - f4);
        uucVar.setTranslationY((f2 - fucVar.getTop()) - f4);
        float f5 = f3 / M;
        uucVar.setScaleX(f5);
        uucVar.setScaleY(f5);
        float translationX = uucVar.getTranslationX();
        guc gucVar = this.q;
        gucVar.setTranslationX(translationX);
        gucVar.setTranslationY(uucVar.getTranslationY());
        gucVar.setScaleX(f5);
        gucVar.setScaleY(f5);
    }

    public final RectF c(src srcVar) {
        s12 s12Var = this.c;
        ViewGroup viewGroup = this.a;
        if (s12Var == null) {
            return lxc.a(srcVar, viewGroup);
        }
        ViewGroup viewGroup2 = (ViewGroup) srcVar.getRootView();
        RectF a = lxc.a(srcVar, viewGroup2);
        int[] iArr = new int[2];
        viewGroup2.getLocationOnScreen(iArr);
        a.offset(iArr[0], iArr[1]);
        viewGroup.getLocationOnScreen(iArr);
        a.offset(-iArr[0], -iArr[1]);
        return a;
    }

    public final void d() {
        guc gucVar = this.q;
        if (gucVar == null) {
            return;
        }
        uuc uucVar = this.i;
        float flightYaw = uucVar.getFlightYaw();
        float flightPitch = uucVar.getFlightPitch();
        if (this.p != null) {
            float max = Math.max(0.0f, Math.min(1.0f, (this.r - 0.55f) / 0.45f));
            float B = mqb.B(max, 2.0f, 3.0f, max * max);
            flightYaw += ((float) Math.IEEEremainder(this.p.J0.g() - flightYaw, 6.283185307179586d)) * B;
            flightPitch += ((this.p.J0.k.F * 0.14f) - flightPitch) * B;
        }
        gucVar.r = flightYaw;
        gucVar.s = flightPitch;
        gucVar.w = true;
        gucVar.x = true;
    }

    public final void e() {
        uuc uucVar = this.d;
        if (uucVar.isAttachedToWindow()) {
            View rootView = uucVar.getRootView();
            ViewGroup viewGroup = this.a;
            if (rootView == viewGroup.getRootView()) {
                s12 s12Var = this.c;
                RectF rectF = this.n;
                if (s12Var == null) {
                    lxc.f(uucVar, this.b, viewGroup, rectF);
                    return;
                }
                rectF.set(lxc.a(uucVar, viewGroup));
                rectF.offset(0.0f, s12Var.i4 - s12Var.s2);
            }
        }
    }
}
