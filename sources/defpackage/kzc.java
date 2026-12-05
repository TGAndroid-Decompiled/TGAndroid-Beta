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
public final class kzc {
    public final ViewGroup a;
    public final View b;
    public final w22 c;
    public final vzc d;
    public final bw1 e;
    public final TL_wallet.walletTransaction f;
    public final Runnable g;
    public final hzc h;
    public final vzc i;
    public final z1d j = new z1d();
    public final PathInterpolator k = new PathInterpolator(0.3f, 0.0f, 0.8f, 0.15f);
    public final float l;
    public final AnimatorSet m;
    public final RectF n;
    public final RectF o;
    public em1 p;
    public final izc q;
    public float r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public final long w;
    public final gzc x;

    public kzc(ViewGroup viewGroup, View view, vzc vzcVar, bw1 bw1Var, TL_wallet.walletTransaction wallettransaction, Runnable runnable, w22 w22Var) {
        AnimatorSet animatorSet = new AnimatorSet();
        this.m = animatorSet;
        this.o = new RectF();
        this.w = SystemClock.uptimeMillis();
        ?? r1 = new Runnable(this) {
            public final kzc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                kzc kzcVar = this.b;
                switch (b) {
                    case 0:
                        vzc vzcVar2 = kzcVar.d;
                        float f = kzcVar.l;
                        ViewGroup viewGroup2 = kzcVar.a;
                        izc izcVar = kzcVar.q;
                        AnimatorSet animatorSet2 = kzcVar.m;
                        vzc vzcVar3 = kzcVar.i;
                        RectF rectF = kzcVar.o;
                        RectF rectF2 = kzcVar.n;
                        if (!kzcVar.v && !kzcVar.u) {
                            kzcVar.e();
                            kzcVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            em1 M6 = kzcVar.e.M6(kzcVar.f);
                            if (M6 != null && M6.getWidth() > 0) {
                                em1 em1Var = kzcVar.p;
                                if (em1Var != M6) {
                                    if (em1Var != null) {
                                        em1Var.J0.i(false);
                                    }
                                    kzcVar.p = M6;
                                } else {
                                    M6 = em1Var;
                                }
                                swc swcVar = M6.J0.m;
                                if (kzcVar.t && izcVar.n && swcVar != null && swcVar.n && swcVar.getWidth() > 0 && !kzcVar.p.isLayoutRequested()) {
                                    rectF.set(kzcVar.c(swcVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        kzcVar.u = true;
                                        kzcVar.p.J0.i(true);
                                        vzcVar3.c(vzcVar2);
                                        vzcVar3.setAlpha(f);
                                        vzcVar2.setAlpha(0.0f);
                                        kzcVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - kzcVar.w <= 700 && !kzcVar.s && viewGroup2.isAttachedToWindow()) {
                                kzcVar.h.postOnAnimation(kzcVar.x);
                                return;
                            }
                            kzcVar.u = true;
                            vzcVar3.setAlpha(0.0f);
                            izcVar.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        kzcVar.d();
                        return;
                    default:
                        kzcVar.t = true;
                        return;
                }
            }
        };
        this.x = r1;
        this.c = w22Var;
        this.a = viewGroup;
        this.b = view;
        this.d = vzcVar;
        this.l = vzcVar.getAlpha();
        this.e = bw1Var;
        this.f = wallettransaction;
        this.g = runnable;
        RectF a = j2d.a(vzcVar, viewGroup);
        this.n = a;
        e();
        hzc hzcVar = new hzc(this, viewGroup.getContext());
        this.h = hzcVar;
        hzcVar.setClipChildren(false);
        hzcVar.setClipToPadding(false);
        hzcVar.setClickable(true);
        vzc vzcVar2 = new vzc(60, viewGroup.getContext(), true);
        this.i = vzcVar2;
        vzcVar2.setContinuousRotation(540.0f);
        vzcVar2.c(vzcVar);
        vzcVar2.setAlpha(0.0f);
        hzcVar.addView(vzcVar2, j0f.e(60, 60, 51));
        izc izcVar = new izc(this, viewGroup.getContext(), new Runnable(this) {
            public final kzc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                kzc kzcVar = this.b;
                switch (b) {
                    case 0:
                        vzc vzcVar22 = kzcVar.d;
                        float f = kzcVar.l;
                        ViewGroup viewGroup2 = kzcVar.a;
                        izc izcVar2 = kzcVar.q;
                        AnimatorSet animatorSet2 = kzcVar.m;
                        vzc vzcVar3 = kzcVar.i;
                        RectF rectF = kzcVar.o;
                        RectF rectF2 = kzcVar.n;
                        if (!kzcVar.v && !kzcVar.u) {
                            kzcVar.e();
                            kzcVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            em1 M6 = kzcVar.e.M6(kzcVar.f);
                            if (M6 != null && M6.getWidth() > 0) {
                                em1 em1Var = kzcVar.p;
                                if (em1Var != M6) {
                                    if (em1Var != null) {
                                        em1Var.J0.i(false);
                                    }
                                    kzcVar.p = M6;
                                } else {
                                    M6 = em1Var;
                                }
                                swc swcVar = M6.J0.m;
                                if (kzcVar.t && izcVar2.n && swcVar != null && swcVar.n && swcVar.getWidth() > 0 && !kzcVar.p.isLayoutRequested()) {
                                    rectF.set(kzcVar.c(swcVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        kzcVar.u = true;
                                        kzcVar.p.J0.i(true);
                                        vzcVar3.c(vzcVar22);
                                        vzcVar3.setAlpha(f);
                                        vzcVar22.setAlpha(0.0f);
                                        kzcVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - kzcVar.w <= 700 && !kzcVar.s && viewGroup2.isAttachedToWindow()) {
                                kzcVar.h.postOnAnimation(kzcVar.x);
                                return;
                            }
                            kzcVar.u = true;
                            vzcVar3.setAlpha(0.0f);
                            izcVar2.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        kzcVar.d();
                        return;
                    default:
                        kzcVar.t = true;
                        return;
                }
            }
        });
        this.q = izcVar;
        izcVar.setAlpha(0.001f);
        izcVar.setPaused(false);
        hzcVar.addView(izcVar, j0f.e(60, 60, 51));
        viewGroup.addView(hzcVar, new ViewGroup.LayoutParams(-1, -1));
        b(a.centerX(), a.centerY(), a.width());
        vzcVar2.l(new Runnable(this) {
            public final kzc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                kzc kzcVar = this.b;
                switch (b) {
                    case 0:
                        vzc vzcVar22 = kzcVar.d;
                        float f = kzcVar.l;
                        ViewGroup viewGroup2 = kzcVar.a;
                        izc izcVar2 = kzcVar.q;
                        AnimatorSet animatorSet2 = kzcVar.m;
                        vzc vzcVar3 = kzcVar.i;
                        RectF rectF = kzcVar.o;
                        RectF rectF2 = kzcVar.n;
                        if (!kzcVar.v && !kzcVar.u) {
                            kzcVar.e();
                            kzcVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            em1 M6 = kzcVar.e.M6(kzcVar.f);
                            if (M6 != null && M6.getWidth() > 0) {
                                em1 em1Var = kzcVar.p;
                                if (em1Var != M6) {
                                    if (em1Var != null) {
                                        em1Var.J0.i(false);
                                    }
                                    kzcVar.p = M6;
                                } else {
                                    M6 = em1Var;
                                }
                                swc swcVar = M6.J0.m;
                                if (kzcVar.t && izcVar2.n && swcVar != null && swcVar.n && swcVar.getWidth() > 0 && !kzcVar.p.isLayoutRequested()) {
                                    rectF.set(kzcVar.c(swcVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        kzcVar.u = true;
                                        kzcVar.p.J0.i(true);
                                        vzcVar3.c(vzcVar22);
                                        vzcVar3.setAlpha(f);
                                        vzcVar22.setAlpha(0.0f);
                                        kzcVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - kzcVar.w <= 700 && !kzcVar.s && viewGroup2.isAttachedToWindow()) {
                                kzcVar.h.postOnAnimation(kzcVar.x);
                                return;
                            }
                            kzcVar.u = true;
                            vzcVar3.setAlpha(0.0f);
                            izcVar2.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        kzcVar.d();
                        return;
                    default:
                        kzcVar.t = true;
                        return;
                }
            }
        });
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(600L);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new wwb(this, (byte) 20));
        animatorSet.playTogether(ofFloat);
        animatorSet.addListener(new jzc(this, w22Var, vzcVar));
        hzcVar.post(r1);
    }

    public final void a(boolean z) {
        if (this.v) {
            return;
        }
        this.v = true;
        gzc gzcVar = this.x;
        hzc hzcVar = this.h;
        hzcVar.removeCallbacks(gzcVar);
        vzc vzcVar = this.i;
        vzcVar.l(null);
        em1 em1Var = this.p;
        if (em1Var != null) {
            em1Var.J0.i(false);
            if (z && this.r >= 1.0f) {
                RectF rectF = this.o;
                if (!rectF.isEmpty() && this.p.isAttachedToWindow() && c.T(this.p.getMessageObject(), this.f)) {
                    float centerY = (((rectF.centerY() - (Math.min(this.n.centerY(), rectF.centerY()) - pl.M(150.0f))) * 2.0f) / 0.6f) / pl.p;
                    twc twcVar = this.p.J0;
                    twcVar.l();
                    axa axaVar = new axa(new zn4(0.0f));
                    twcVar.b0 = axaVar;
                    bxa bxaVar = new bxa(0.0f);
                    bxaVar.a(0.65f);
                    bxaVar.b(200.0f);
                    axaVar.m = bxaVar;
                    twcVar.b0.f(0.001f);
                    twcVar.b0.a = Math.max(20.0f, Math.min(36.0f, centerY * 0.04f));
                    twcVar.b0.b(new mwc(twcVar, (byte) 1));
                    twcVar.b0.h();
                }
            }
        }
        izc izcVar = this.q;
        izcVar.setPaused(true);
        hzcVar.removeView(izcVar);
        vzcVar.setPaused(true);
        hzcVar.removeView(vzcVar);
        hzcVar.setClickable(false);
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
                        viewGroup.removeView(hzcVar);
                        hzcVar.setTranslationX(iArr[0] - iArr2[0]);
                        hzcVar.setTranslationY(iArr[1] - iArr2[1]);
                        view.addView(hzcVar, new ViewGroup.LayoutParams(-1, -1));
                        viewGroup = view;
                    }
                }
            }
        }
        this.g.run();
        pl.f3(new ixc(this, viewGroup, (byte) 4), 650L);
    }

    public final void b(float f, float f2, float f3) {
        float M = pl.M(60.0f);
        hzc hzcVar = this.h;
        float f4 = M / 2.0f;
        vzc vzcVar = this.i;
        vzcVar.setTranslationX((f - hzcVar.getLeft()) - f4);
        vzcVar.setTranslationY((f2 - hzcVar.getTop()) - f4);
        float f5 = f3 / M;
        vzcVar.setScaleX(f5);
        vzcVar.setScaleY(f5);
        float translationX = vzcVar.getTranslationX();
        izc izcVar = this.q;
        izcVar.setTranslationX(translationX);
        izcVar.setTranslationY(vzcVar.getTranslationY());
        izcVar.setScaleX(f5);
        izcVar.setScaleY(f5);
    }

    public final RectF c(swc swcVar) {
        w22 w22Var = this.c;
        ViewGroup viewGroup = this.a;
        if (w22Var == null) {
            return j2d.a(swcVar, viewGroup);
        }
        ViewGroup viewGroup2 = (ViewGroup) swcVar.getRootView();
        RectF a = j2d.a(swcVar, viewGroup2);
        int[] iArr = new int[2];
        viewGroup2.getLocationOnScreen(iArr);
        a.offset(iArr[0], iArr[1]);
        viewGroup.getLocationOnScreen(iArr);
        a.offset(-iArr[0], -iArr[1]);
        return a;
    }

    public final void d() {
        izc izcVar = this.q;
        if (izcVar == null) {
            return;
        }
        vzc vzcVar = this.i;
        float flightYaw = vzcVar.getFlightYaw();
        float flightPitch = vzcVar.getFlightPitch();
        if (this.p != null) {
            float i = zt2.i(this.r, 0.55f, 0.45f, 1.0f, 0.0f);
            float B = wub.B(i, 2.0f, 3.0f, i * i);
            flightYaw += ((float) Math.IEEEremainder(this.p.J0.g() - flightYaw, 6.283185307179586d)) * B;
            flightPitch += ((this.p.J0.k.F * 0.14f) - flightPitch) * B;
        }
        izcVar.r = flightYaw;
        izcVar.s = flightPitch;
        izcVar.w = true;
        izcVar.x = true;
    }

    public final void e() {
        vzc vzcVar = this.d;
        if (vzcVar.isAttachedToWindow()) {
            View rootView = vzcVar.getRootView();
            ViewGroup viewGroup = this.a;
            if (rootView == viewGroup.getRootView()) {
                w22 w22Var = this.c;
                RectF rectF = this.n;
                if (w22Var == null) {
                    j2d.f(vzcVar, this.b, viewGroup, rectF);
                    return;
                }
                rectF.set(j2d.a(vzcVar, viewGroup));
                rectF.offset(0.0f, -w22Var.E1);
            }
        }
    }
}
