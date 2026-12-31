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
public final class q0g {
    public final ViewGroup a;
    public final View b;
    public final s12 c;
    public final b1g d;
    public final wu1 e;
    public final TL_wallet.walletTransaction f;
    public final Runnable g;
    public final n0g h;
    public final b1g i;
    public final g3g j = new g3g();
    public final PathInterpolator k = new PathInterpolator(0.3f, 0.0f, 0.8f, 0.15f);
    public final float l;
    public final AnimatorSet m;
    public final RectF n;
    public final RectF o;
    public kg2 p;
    public final o0g q;
    public float r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public final long w;
    public final m0g x;

    public q0g(ViewGroup viewGroup, View view, b1g b1gVar, wu1 wu1Var, TL_wallet.walletTransaction wallettransaction, Runnable runnable, s12 s12Var) {
        AnimatorSet animatorSet = new AnimatorSet();
        this.m = animatorSet;
        this.o = new RectF();
        this.w = SystemClock.uptimeMillis();
        ?? r1 = new Runnable(this) {
            public final q0g b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                q0g q0gVar = this.b;
                switch (b) {
                    case 0:
                        b1g b1gVar2 = q0gVar.d;
                        float f = q0gVar.l;
                        ViewGroup viewGroup2 = q0gVar.a;
                        o0g o0gVar = q0gVar.q;
                        AnimatorSet animatorSet2 = q0gVar.m;
                        b1g b1gVar3 = q0gVar.i;
                        RectF rectF = q0gVar.o;
                        RectF rectF2 = q0gVar.n;
                        if (!q0gVar.v && !q0gVar.u) {
                            q0gVar.e();
                            q0gVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            kg2 W6 = q0gVar.e.W6(q0gVar.f);
                            if (W6 != null && W6.getWidth() > 0) {
                                kg2 kg2Var = q0gVar.p;
                                if (kg2Var != W6) {
                                    if (kg2Var != null) {
                                        kg2Var.H0.q(false);
                                    }
                                    q0gVar.p = W6;
                                } else {
                                    W6 = kg2Var;
                                }
                                cyf cyfVar = W6.H0.m;
                                if (q0gVar.t && o0gVar.n && cyfVar != null && cyfVar.n && cyfVar.getWidth() > 0 && !q0gVar.p.isLayoutRequested()) {
                                    rectF.set(q0gVar.c(cyfVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        q0gVar.u = true;
                                        q0gVar.p.H0.q(true);
                                        b1gVar3.c(b1gVar2);
                                        b1gVar3.setAlpha(f);
                                        b1gVar2.setAlpha(0.0f);
                                        q0gVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - q0gVar.w <= 700 && !q0gVar.s && viewGroup2.isAttachedToWindow()) {
                                q0gVar.h.postOnAnimation(q0gVar.x);
                                return;
                            }
                            q0gVar.u = true;
                            b1gVar3.setAlpha(0.0f);
                            o0gVar.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        q0gVar.d();
                        return;
                    default:
                        q0gVar.t = true;
                        return;
                }
            }
        };
        this.x = r1;
        this.c = s12Var;
        this.a = viewGroup;
        this.b = view;
        this.d = b1gVar;
        this.l = b1gVar.getAlpha();
        this.e = wu1Var;
        this.f = wallettransaction;
        this.g = runnable;
        RectF a = q3g.a(b1gVar, viewGroup);
        this.n = a;
        e();
        n0g n0gVar = new n0g(this, viewGroup.getContext());
        this.h = n0gVar;
        n0gVar.setClipChildren(false);
        n0gVar.setClipToPadding(false);
        n0gVar.setClickable(true);
        b1g b1gVar2 = new b1g(60, viewGroup.getContext(), true);
        this.i = b1gVar2;
        b1gVar2.setContinuousRotation(540.0f);
        b1gVar2.c(b1gVar);
        b1gVar2.setAlpha(0.0f);
        n0gVar.addView(b1gVar2, g2i.e(60, 60, 51));
        o0g o0gVar = new o0g(this, viewGroup.getContext(), new Runnable(this) {
            public final q0g b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                q0g q0gVar = this.b;
                switch (b) {
                    case 0:
                        b1g b1gVar22 = q0gVar.d;
                        float f = q0gVar.l;
                        ViewGroup viewGroup2 = q0gVar.a;
                        o0g o0gVar2 = q0gVar.q;
                        AnimatorSet animatorSet2 = q0gVar.m;
                        b1g b1gVar3 = q0gVar.i;
                        RectF rectF = q0gVar.o;
                        RectF rectF2 = q0gVar.n;
                        if (!q0gVar.v && !q0gVar.u) {
                            q0gVar.e();
                            q0gVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            kg2 W6 = q0gVar.e.W6(q0gVar.f);
                            if (W6 != null && W6.getWidth() > 0) {
                                kg2 kg2Var = q0gVar.p;
                                if (kg2Var != W6) {
                                    if (kg2Var != null) {
                                        kg2Var.H0.q(false);
                                    }
                                    q0gVar.p = W6;
                                } else {
                                    W6 = kg2Var;
                                }
                                cyf cyfVar = W6.H0.m;
                                if (q0gVar.t && o0gVar2.n && cyfVar != null && cyfVar.n && cyfVar.getWidth() > 0 && !q0gVar.p.isLayoutRequested()) {
                                    rectF.set(q0gVar.c(cyfVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        q0gVar.u = true;
                                        q0gVar.p.H0.q(true);
                                        b1gVar3.c(b1gVar22);
                                        b1gVar3.setAlpha(f);
                                        b1gVar22.setAlpha(0.0f);
                                        q0gVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - q0gVar.w <= 700 && !q0gVar.s && viewGroup2.isAttachedToWindow()) {
                                q0gVar.h.postOnAnimation(q0gVar.x);
                                return;
                            }
                            q0gVar.u = true;
                            b1gVar3.setAlpha(0.0f);
                            o0gVar2.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        q0gVar.d();
                        return;
                    default:
                        q0gVar.t = true;
                        return;
                }
            }
        });
        this.q = o0gVar;
        o0gVar.setAlpha(0.001f);
        o0gVar.setPaused(false);
        n0gVar.addView(o0gVar, g2i.e(60, 60, 51));
        viewGroup.addView(n0gVar, new ViewGroup.LayoutParams(-1, -1));
        b(a.centerX(), a.centerY(), a.width());
        b1gVar2.l(new Runnable(this) {
            public final q0g b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                q0g q0gVar = this.b;
                switch (b) {
                    case 0:
                        b1g b1gVar22 = q0gVar.d;
                        float f = q0gVar.l;
                        ViewGroup viewGroup2 = q0gVar.a;
                        o0g o0gVar2 = q0gVar.q;
                        AnimatorSet animatorSet2 = q0gVar.m;
                        b1g b1gVar3 = q0gVar.i;
                        RectF rectF = q0gVar.o;
                        RectF rectF2 = q0gVar.n;
                        if (!q0gVar.v && !q0gVar.u) {
                            q0gVar.e();
                            q0gVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            kg2 W6 = q0gVar.e.W6(q0gVar.f);
                            if (W6 != null && W6.getWidth() > 0) {
                                kg2 kg2Var = q0gVar.p;
                                if (kg2Var != W6) {
                                    if (kg2Var != null) {
                                        kg2Var.H0.q(false);
                                    }
                                    q0gVar.p = W6;
                                } else {
                                    W6 = kg2Var;
                                }
                                cyf cyfVar = W6.H0.m;
                                if (q0gVar.t && o0gVar2.n && cyfVar != null && cyfVar.n && cyfVar.getWidth() > 0 && !q0gVar.p.isLayoutRequested()) {
                                    rectF.set(q0gVar.c(cyfVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        q0gVar.u = true;
                                        q0gVar.p.H0.q(true);
                                        b1gVar3.c(b1gVar22);
                                        b1gVar3.setAlpha(f);
                                        b1gVar22.setAlpha(0.0f);
                                        q0gVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - q0gVar.w <= 700 && !q0gVar.s && viewGroup2.isAttachedToWindow()) {
                                q0gVar.h.postOnAnimation(q0gVar.x);
                                return;
                            }
                            q0gVar.u = true;
                            b1gVar3.setAlpha(0.0f);
                            o0gVar2.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        q0gVar.d();
                        return;
                    default:
                        q0gVar.t = true;
                        return;
                }
            }
        });
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(600L);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new fbb(this, (byte) 28));
        animatorSet.playTogether(ofFloat);
        animatorSet.addListener(new p0g(this, s12Var, b1gVar));
        n0gVar.post(r1);
    }

    public final void a(boolean z) {
        if (this.v) {
            return;
        }
        this.v = true;
        m0g m0gVar = this.x;
        n0g n0gVar = this.h;
        n0gVar.removeCallbacks(m0gVar);
        b1g b1gVar = this.i;
        b1gVar.l(null);
        kg2 kg2Var = this.p;
        if (kg2Var != null) {
            kg2Var.H0.q(false);
            if (z && this.r >= 1.0f) {
                RectF rectF = this.o;
                if (!rectF.isEmpty() && this.p.isAttachedToWindow() && c.W(this.p.getMessageObject(), this.f)) {
                    float centerY = (((rectF.centerY() - (Math.min(this.n.centerY(), rectF.centerY()) - pm.M(150.0f))) * 2.0f) / 0.6f) / pm.p;
                    dyf dyfVar = this.p.H0;
                    dyfVar.t();
                    ata ataVar = new ata(new dn4(0.0f));
                    dyfVar.b0 = ataVar;
                    bta btaVar = new bta(0.0f);
                    btaVar.a(0.65f);
                    btaVar.b(200.0f);
                    ataVar.m = btaVar;
                    dyfVar.b0.f(0.001f);
                    dyfVar.b0.a = Math.max(20.0f, Math.min(36.0f, centerY * 0.04f));
                    dyfVar.b0.b(new xxf(dyfVar, (byte) 1));
                    dyfVar.b0.h();
                }
            }
        }
        o0g o0gVar = this.q;
        o0gVar.setPaused(true);
        n0gVar.removeView(o0gVar);
        b1gVar.setPaused(true);
        n0gVar.removeView(b1gVar);
        n0gVar.setClickable(false);
        this.d.setAlpha(this.l);
        s12 s12Var = this.c;
        ViewGroup viewGroup = this.a;
        if (s12Var == null) {
            this.b.setTranslationY(0.0f);
        } else {
            s12Var.V0(1.0f);
            if (z && this.j.d()) {
                wu1 wu1Var = this.e;
                if (wu1Var.getParentLayout() != null) {
                    ViewGroup view = wu1Var.getParentLayout().getView();
                    if (view.isAttachedToWindow()) {
                        int[] iArr = new int[2];
                        int[] iArr2 = new int[2];
                        viewGroup.getLocationOnScreen(iArr);
                        view.getLocationOnScreen(iArr2);
                        viewGroup.removeView(n0gVar);
                        n0gVar.setTranslationX(iArr[0] - iArr2[0]);
                        n0gVar.setTranslationY(iArr[1] - iArr2[1]);
                        view.addView(n0gVar, new ViewGroup.LayoutParams(-1, -1));
                        viewGroup = view;
                    }
                }
            }
        }
        this.g.run();
        pm.i3(new psf(this, viewGroup, (byte) 21), 650L);
    }

    public final void b(float f, float f2, float f3) {
        float M = pm.M(60.0f);
        n0g n0gVar = this.h;
        float f4 = M / 2.0f;
        b1g b1gVar = this.i;
        b1gVar.setTranslationX((f - n0gVar.getLeft()) - f4);
        b1gVar.setTranslationY((f2 - n0gVar.getTop()) - f4);
        float f5 = f3 / M;
        b1gVar.setScaleX(f5);
        b1gVar.setScaleY(f5);
        float translationX = b1gVar.getTranslationX();
        o0g o0gVar = this.q;
        o0gVar.setTranslationX(translationX);
        o0gVar.setTranslationY(b1gVar.getTranslationY());
        o0gVar.setScaleX(f5);
        o0gVar.setScaleY(f5);
    }

    public final RectF c(cyf cyfVar) {
        s12 s12Var = this.c;
        ViewGroup viewGroup = this.a;
        if (s12Var == null) {
            return q3g.a(cyfVar, viewGroup);
        }
        ViewGroup viewGroup2 = (ViewGroup) cyfVar.getRootView();
        RectF a = q3g.a(cyfVar, viewGroup2);
        int[] iArr = new int[2];
        viewGroup2.getLocationOnScreen(iArr);
        a.offset(iArr[0], iArr[1]);
        viewGroup.getLocationOnScreen(iArr);
        a.offset(-iArr[0], -iArr[1]);
        return a;
    }

    public final void d() {
        o0g o0gVar = this.q;
        if (o0gVar == null) {
            return;
        }
        b1g b1gVar = this.i;
        float flightYaw = b1gVar.getFlightYaw();
        float flightPitch = b1gVar.getFlightPitch();
        if (this.p != null) {
            float j = os2.j(this.r, 0.55f, 0.45f, 1.0f, 0.0f);
            float B = loa.B(j, 2.0f, 3.0f, j * j);
            flightYaw += ((float) Math.IEEEremainder(this.p.H0.p() - flightYaw, 6.283185307179586d)) * B;
            flightPitch += ((this.p.H0.k.I * 0.14f) - flightPitch) * B;
        }
        o0gVar.r = flightYaw;
        o0gVar.s = flightPitch;
        o0gVar.w = true;
        o0gVar.x = true;
    }

    public final void e() {
        b1g b1gVar = this.d;
        if (b1gVar.isAttachedToWindow()) {
            View rootView = b1gVar.getRootView();
            ViewGroup viewGroup = this.a;
            if (rootView == viewGroup.getRootView()) {
                s12 s12Var = this.c;
                RectF rectF = this.n;
                if (s12Var == null) {
                    q3g.f(b1gVar, this.b, viewGroup, rectF);
                    return;
                }
                rectF.set(q3g.a(b1gVar, viewGroup));
                rectF.offset(0.0f, -s12Var.H1);
            }
        }
    }
}
