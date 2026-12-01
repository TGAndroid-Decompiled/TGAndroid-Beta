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
public final class twc {
    public final ViewGroup a;
    public final View b;
    public final j22 c;
    public final fxc d;
    public final ov1 e;
    public final TL_wallet.walletTransaction f;
    public final Runnable g;
    public final qwc h;
    public final fxc i;
    public final mzc j = new mzc();
    public final PathInterpolator k = new PathInterpolator(0.3f, 0.0f, 0.8f, 0.15f);
    public final float l;
    public final AnimatorSet m;
    public final RectF n;
    public final RectF o;
    public rl1 p;
    public final rwc q;
    public float r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public final long w;
    public final pwc x;

    public twc(ViewGroup viewGroup, View view, fxc fxcVar, ov1 ov1Var, TL_wallet.walletTransaction wallettransaction, Runnable runnable, j22 j22Var) {
        AnimatorSet animatorSet = new AnimatorSet();
        this.m = animatorSet;
        this.o = new RectF();
        this.w = SystemClock.uptimeMillis();
        ?? r1 = new Runnable(this) {
            public final twc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                twc twcVar = this.b;
                switch (b) {
                    case 0:
                        fxc fxcVar2 = twcVar.d;
                        float f = twcVar.l;
                        ViewGroup viewGroup2 = twcVar.a;
                        rwc rwcVar = twcVar.q;
                        AnimatorSet animatorSet2 = twcVar.m;
                        fxc fxcVar3 = twcVar.i;
                        RectF rectF = twcVar.o;
                        RectF rectF2 = twcVar.n;
                        if (!twcVar.v && !twcVar.u) {
                            twcVar.e();
                            twcVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            rl1 L6 = twcVar.e.L6(twcVar.f);
                            if (L6 != null && L6.getWidth() > 0) {
                                rl1 rl1Var = twcVar.p;
                                if (rl1Var != L6) {
                                    if (rl1Var != null) {
                                        rl1Var.J0.i(false);
                                    }
                                    twcVar.p = L6;
                                } else {
                                    L6 = rl1Var;
                                }
                                cuc cucVar = L6.J0.m;
                                if (twcVar.t && rwcVar.n && cucVar != null && cucVar.n && cucVar.getWidth() > 0 && !twcVar.p.isLayoutRequested()) {
                                    rectF.set(twcVar.c(cucVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        twcVar.u = true;
                                        twcVar.p.J0.i(true);
                                        fxcVar3.c(fxcVar2);
                                        fxcVar3.setAlpha(f);
                                        fxcVar2.setAlpha(0.0f);
                                        twcVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - twcVar.w <= 700 && !twcVar.s && viewGroup2.isAttachedToWindow()) {
                                twcVar.h.postOnAnimation(twcVar.x);
                                return;
                            }
                            twcVar.u = true;
                            fxcVar3.setAlpha(0.0f);
                            rwcVar.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        twcVar.d();
                        return;
                    default:
                        twcVar.t = true;
                        return;
                }
            }
        };
        this.x = r1;
        this.c = j22Var;
        this.a = viewGroup;
        this.b = view;
        this.d = fxcVar;
        this.l = fxcVar.getAlpha();
        this.e = ov1Var;
        this.f = wallettransaction;
        this.g = runnable;
        RectF a = xzc.a(fxcVar, viewGroup);
        this.n = a;
        e();
        qwc qwcVar = new qwc(this, viewGroup.getContext());
        this.h = qwcVar;
        qwcVar.setClipChildren(false);
        qwcVar.setClipToPadding(false);
        qwcVar.setClickable(true);
        fxc fxcVar2 = new fxc(60, viewGroup.getContext(), true);
        this.i = fxcVar2;
        fxcVar2.setContinuousRotation(540.0f);
        fxcVar2.c(fxcVar);
        fxcVar2.setAlpha(0.0f);
        qwcVar.addView(fxcVar2, rxe.e(60, 60, 51));
        rwc rwcVar = new rwc(this, viewGroup.getContext(), new Runnable(this) {
            public final twc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                twc twcVar = this.b;
                switch (b) {
                    case 0:
                        fxc fxcVar22 = twcVar.d;
                        float f = twcVar.l;
                        ViewGroup viewGroup2 = twcVar.a;
                        rwc rwcVar2 = twcVar.q;
                        AnimatorSet animatorSet2 = twcVar.m;
                        fxc fxcVar3 = twcVar.i;
                        RectF rectF = twcVar.o;
                        RectF rectF2 = twcVar.n;
                        if (!twcVar.v && !twcVar.u) {
                            twcVar.e();
                            twcVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            rl1 L6 = twcVar.e.L6(twcVar.f);
                            if (L6 != null && L6.getWidth() > 0) {
                                rl1 rl1Var = twcVar.p;
                                if (rl1Var != L6) {
                                    if (rl1Var != null) {
                                        rl1Var.J0.i(false);
                                    }
                                    twcVar.p = L6;
                                } else {
                                    L6 = rl1Var;
                                }
                                cuc cucVar = L6.J0.m;
                                if (twcVar.t && rwcVar2.n && cucVar != null && cucVar.n && cucVar.getWidth() > 0 && !twcVar.p.isLayoutRequested()) {
                                    rectF.set(twcVar.c(cucVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        twcVar.u = true;
                                        twcVar.p.J0.i(true);
                                        fxcVar3.c(fxcVar22);
                                        fxcVar3.setAlpha(f);
                                        fxcVar22.setAlpha(0.0f);
                                        twcVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - twcVar.w <= 700 && !twcVar.s && viewGroup2.isAttachedToWindow()) {
                                twcVar.h.postOnAnimation(twcVar.x);
                                return;
                            }
                            twcVar.u = true;
                            fxcVar3.setAlpha(0.0f);
                            rwcVar2.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        twcVar.d();
                        return;
                    default:
                        twcVar.t = true;
                        return;
                }
            }
        });
        this.q = rwcVar;
        rwcVar.setAlpha(0.001f);
        rwcVar.setPaused(false);
        qwcVar.addView(rwcVar, rxe.e(60, 60, 51));
        viewGroup.addView(qwcVar, new ViewGroup.LayoutParams(-1, -1));
        b(a.centerX(), a.centerY(), a.width());
        fxcVar2.l(new Runnable(this) {
            public final twc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                twc twcVar = this.b;
                switch (b) {
                    case 0:
                        fxc fxcVar22 = twcVar.d;
                        float f = twcVar.l;
                        ViewGroup viewGroup2 = twcVar.a;
                        rwc rwcVar2 = twcVar.q;
                        AnimatorSet animatorSet2 = twcVar.m;
                        fxc fxcVar3 = twcVar.i;
                        RectF rectF = twcVar.o;
                        RectF rectF2 = twcVar.n;
                        if (!twcVar.v && !twcVar.u) {
                            twcVar.e();
                            twcVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            rl1 L6 = twcVar.e.L6(twcVar.f);
                            if (L6 != null && L6.getWidth() > 0) {
                                rl1 rl1Var = twcVar.p;
                                if (rl1Var != L6) {
                                    if (rl1Var != null) {
                                        rl1Var.J0.i(false);
                                    }
                                    twcVar.p = L6;
                                } else {
                                    L6 = rl1Var;
                                }
                                cuc cucVar = L6.J0.m;
                                if (twcVar.t && rwcVar2.n && cucVar != null && cucVar.n && cucVar.getWidth() > 0 && !twcVar.p.isLayoutRequested()) {
                                    rectF.set(twcVar.c(cucVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        twcVar.u = true;
                                        twcVar.p.J0.i(true);
                                        fxcVar3.c(fxcVar22);
                                        fxcVar3.setAlpha(f);
                                        fxcVar22.setAlpha(0.0f);
                                        twcVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - twcVar.w <= 700 && !twcVar.s && viewGroup2.isAttachedToWindow()) {
                                twcVar.h.postOnAnimation(twcVar.x);
                                return;
                            }
                            twcVar.u = true;
                            fxcVar3.setAlpha(0.0f);
                            rwcVar2.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        twcVar.d();
                        return;
                    default:
                        twcVar.t = true;
                        return;
                }
            }
        });
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(600L);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new v1c(this, (byte) 16));
        animatorSet.playTogether(ofFloat);
        animatorSet.addListener(new swc(this, j22Var, fxcVar));
        qwcVar.post(r1);
    }

    public final void a(boolean z) {
        if (this.v) {
            return;
        }
        this.v = true;
        pwc pwcVar = this.x;
        qwc qwcVar = this.h;
        qwcVar.removeCallbacks(pwcVar);
        fxc fxcVar = this.i;
        fxcVar.l(null);
        rl1 rl1Var = this.p;
        if (rl1Var != null) {
            rl1Var.J0.i(false);
            if (z && this.r >= 1.0f) {
                RectF rectF = this.o;
                if (!rectF.isEmpty() && this.p.isAttachedToWindow() && c.T(this.p.getMessageObject(), this.f)) {
                    float centerY = (((rectF.centerY() - (Math.min(this.n.centerY(), rectF.centerY()) - gl.M(150.0f))) * 2.0f) / 0.6f) / gl.p;
                    duc ducVar = this.p.J0;
                    ducVar.l();
                    qua quaVar = new qua(new vm4(0.0f));
                    ducVar.b0 = quaVar;
                    rua ruaVar = new rua(0.0f);
                    ruaVar.a(0.65f);
                    ruaVar.b(200.0f);
                    quaVar.m = ruaVar;
                    ducVar.b0.f(0.001f);
                    ducVar.b0.a = Math.max(20.0f, Math.min(36.0f, centerY * 0.04f));
                    ducVar.b0.b(new xtc(ducVar, (byte) 1));
                    ducVar.b0.h();
                }
            }
        }
        rwc rwcVar = this.q;
        rwcVar.setPaused(true);
        qwcVar.removeView(rwcVar);
        fxcVar.setPaused(true);
        qwcVar.removeView(fxcVar);
        qwcVar.setClickable(false);
        this.d.setAlpha(this.l);
        j22 j22Var = this.c;
        ViewGroup viewGroup = this.a;
        if (j22Var == null) {
            this.b.setTranslationY(0.0f);
        } else {
            j22Var.V0(1.0f);
            if (z && this.j.d()) {
                ov1 ov1Var = this.e;
                if (ov1Var.getParentLayout() != null) {
                    ViewGroup view = ov1Var.getParentLayout().getView();
                    if (view.isAttachedToWindow()) {
                        int[] iArr = new int[2];
                        int[] iArr2 = new int[2];
                        viewGroup.getLocationOnScreen(iArr);
                        view.getLocationOnScreen(iArr2);
                        viewGroup.removeView(qwcVar);
                        qwcVar.setTranslationX(iArr[0] - iArr2[0]);
                        qwcVar.setTranslationY(iArr[1] - iArr2[1]);
                        view.addView(qwcVar, new ViewGroup.LayoutParams(-1, -1));
                        viewGroup = view;
                    }
                }
            }
        }
        this.g.run();
        gl.e3(new ooc(this, viewGroup, (byte) 22), 650L);
    }

    public final void b(float f, float f2, float f3) {
        float M = gl.M(60.0f);
        qwc qwcVar = this.h;
        float f4 = M / 2.0f;
        fxc fxcVar = this.i;
        fxcVar.setTranslationX((f - qwcVar.getLeft()) - f4);
        fxcVar.setTranslationY((f2 - qwcVar.getTop()) - f4);
        float f5 = f3 / M;
        fxcVar.setScaleX(f5);
        fxcVar.setScaleY(f5);
        float translationX = fxcVar.getTranslationX();
        rwc rwcVar = this.q;
        rwcVar.setTranslationX(translationX);
        rwcVar.setTranslationY(fxcVar.getTranslationY());
        rwcVar.setScaleX(f5);
        rwcVar.setScaleY(f5);
    }

    public final RectF c(cuc cucVar) {
        j22 j22Var = this.c;
        ViewGroup viewGroup = this.a;
        if (j22Var == null) {
            return xzc.a(cucVar, viewGroup);
        }
        ViewGroup viewGroup2 = (ViewGroup) cucVar.getRootView();
        RectF a = xzc.a(cucVar, viewGroup2);
        int[] iArr = new int[2];
        viewGroup2.getLocationOnScreen(iArr);
        a.offset(iArr[0], iArr[1]);
        viewGroup.getLocationOnScreen(iArr);
        a.offset(-iArr[0], -iArr[1]);
        return a;
    }

    public final void d() {
        rwc rwcVar = this.q;
        if (rwcVar == null) {
            return;
        }
        fxc fxcVar = this.i;
        float flightYaw = fxcVar.getFlightYaw();
        float flightPitch = fxcVar.getFlightPitch();
        if (this.p != null) {
            float max = Math.max(0.0f, Math.min(1.0f, (this.r - 0.55f) / 0.45f));
            float B = ksb.B(max, 2.0f, 3.0f, max * max);
            flightYaw += ((float) Math.IEEEremainder(this.p.J0.g() - flightYaw, 6.283185307179586d)) * B;
            flightPitch += ((this.p.J0.k.F * 0.14f) - flightPitch) * B;
        }
        rwcVar.r = flightYaw;
        rwcVar.s = flightPitch;
        rwcVar.w = true;
        rwcVar.x = true;
    }

    public final void e() {
        fxc fxcVar = this.d;
        if (fxcVar.isAttachedToWindow()) {
            View rootView = fxcVar.getRootView();
            ViewGroup viewGroup = this.a;
            if (rootView == viewGroup.getRootView()) {
                j22 j22Var = this.c;
                RectF rectF = this.n;
                if (j22Var == null) {
                    xzc.f(fxcVar, this.b, viewGroup, rectF);
                    return;
                }
                rectF.set(xzc.a(fxcVar, viewGroup));
                rectF.offset(0.0f, -j22Var.E1);
            }
        }
    }
}
