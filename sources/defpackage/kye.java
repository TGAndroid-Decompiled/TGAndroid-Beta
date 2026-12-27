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
public final class kye {
    public final ViewGroup a;
    public final View b;
    public final t42 c;
    public final vye d;
    public final rx1 e;
    public final TL_wallet.walletTransaction f;
    public final Runnable g;
    public final hye h;
    public final vye i;
    public final e1f j = new e1f();
    public final PathInterpolator k = new PathInterpolator(0.3f, 0.0f, 0.8f, 0.15f);
    public final float l;
    public final AnimatorSet m;
    public final RectF n;
    public final RectF o;
    public jk2 p;
    public final iye q;
    public float r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public final long w;
    public final gye x;

    public kye(ViewGroup viewGroup, View view, vye vyeVar, rx1 rx1Var, TL_wallet.walletTransaction wallettransaction, Runnable runnable, t42 t42Var) {
        AnimatorSet animatorSet = new AnimatorSet();
        this.m = animatorSet;
        this.o = new RectF();
        this.w = SystemClock.uptimeMillis();
        ?? r1 = new Runnable(this) {
            public final kye b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                kye kyeVar = this.b;
                switch (b) {
                    case 0:
                        vye vyeVar2 = kyeVar.d;
                        float f = kyeVar.l;
                        ViewGroup viewGroup2 = kyeVar.a;
                        iye iyeVar = kyeVar.q;
                        AnimatorSet animatorSet2 = kyeVar.m;
                        vye vyeVar3 = kyeVar.i;
                        RectF rectF = kyeVar.o;
                        RectF rectF2 = kyeVar.n;
                        if (!kyeVar.v && !kyeVar.u) {
                            kyeVar.e();
                            kyeVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            jk2 W6 = kyeVar.e.W6(kyeVar.f);
                            if (W6 != null && W6.getWidth() > 0) {
                                jk2 jk2Var = kyeVar.p;
                                if (jk2Var != W6) {
                                    if (jk2Var != null) {
                                        jk2Var.H0.q(false);
                                    }
                                    kyeVar.p = W6;
                                } else {
                                    W6 = jk2Var;
                                }
                                sve sveVar = W6.H0.m;
                                if (kyeVar.t && iyeVar.n && sveVar != null && sveVar.n && sveVar.getWidth() > 0 && !kyeVar.p.isLayoutRequested()) {
                                    rectF.set(kyeVar.c(sveVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        kyeVar.u = true;
                                        kyeVar.p.H0.q(true);
                                        vyeVar3.c(vyeVar2);
                                        vyeVar3.setAlpha(f);
                                        vyeVar2.setAlpha(0.0f);
                                        kyeVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - kyeVar.w <= 700 && !kyeVar.s && viewGroup2.isAttachedToWindow()) {
                                kyeVar.h.postOnAnimation(kyeVar.x);
                                return;
                            }
                            kyeVar.u = true;
                            vyeVar3.setAlpha(0.0f);
                            iyeVar.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        kyeVar.d();
                        return;
                    default:
                        kyeVar.t = true;
                        return;
                }
            }
        };
        this.x = r1;
        this.c = t42Var;
        this.a = viewGroup;
        this.b = view;
        this.d = vyeVar;
        this.l = vyeVar.getAlpha();
        this.e = rx1Var;
        this.f = wallettransaction;
        this.g = runnable;
        RectF a = o1f.a(vyeVar, viewGroup);
        this.n = a;
        e();
        hye hyeVar = new hye(this, viewGroup.getContext());
        this.h = hyeVar;
        hyeVar.setClipChildren(false);
        hyeVar.setClipToPadding(false);
        hyeVar.setClickable(true);
        vye vyeVar2 = new vye(60, viewGroup.getContext(), true);
        this.i = vyeVar2;
        vyeVar2.setContinuousRotation(540.0f);
        vyeVar2.c(vyeVar);
        vyeVar2.setAlpha(0.0f);
        hyeVar.addView(vyeVar2, tzg.e(60, 60, 51));
        iye iyeVar = new iye(this, viewGroup.getContext(), new Runnable(this) {
            public final kye b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                kye kyeVar = this.b;
                switch (b) {
                    case 0:
                        vye vyeVar22 = kyeVar.d;
                        float f = kyeVar.l;
                        ViewGroup viewGroup2 = kyeVar.a;
                        iye iyeVar2 = kyeVar.q;
                        AnimatorSet animatorSet2 = kyeVar.m;
                        vye vyeVar3 = kyeVar.i;
                        RectF rectF = kyeVar.o;
                        RectF rectF2 = kyeVar.n;
                        if (!kyeVar.v && !kyeVar.u) {
                            kyeVar.e();
                            kyeVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            jk2 W6 = kyeVar.e.W6(kyeVar.f);
                            if (W6 != null && W6.getWidth() > 0) {
                                jk2 jk2Var = kyeVar.p;
                                if (jk2Var != W6) {
                                    if (jk2Var != null) {
                                        jk2Var.H0.q(false);
                                    }
                                    kyeVar.p = W6;
                                } else {
                                    W6 = jk2Var;
                                }
                                sve sveVar = W6.H0.m;
                                if (kyeVar.t && iyeVar2.n && sveVar != null && sveVar.n && sveVar.getWidth() > 0 && !kyeVar.p.isLayoutRequested()) {
                                    rectF.set(kyeVar.c(sveVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        kyeVar.u = true;
                                        kyeVar.p.H0.q(true);
                                        vyeVar3.c(vyeVar22);
                                        vyeVar3.setAlpha(f);
                                        vyeVar22.setAlpha(0.0f);
                                        kyeVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - kyeVar.w <= 700 && !kyeVar.s && viewGroup2.isAttachedToWindow()) {
                                kyeVar.h.postOnAnimation(kyeVar.x);
                                return;
                            }
                            kyeVar.u = true;
                            vyeVar3.setAlpha(0.0f);
                            iyeVar2.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        kyeVar.d();
                        return;
                    default:
                        kyeVar.t = true;
                        return;
                }
            }
        });
        this.q = iyeVar;
        iyeVar.setAlpha(0.001f);
        iyeVar.setPaused(false);
        hyeVar.addView(iyeVar, tzg.e(60, 60, 51));
        viewGroup.addView(hyeVar, new ViewGroup.LayoutParams(-1, -1));
        b(a.centerX(), a.centerY(), a.width());
        vyeVar2.l(new Runnable(this) {
            public final kye b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                kye kyeVar = this.b;
                switch (b) {
                    case 0:
                        vye vyeVar22 = kyeVar.d;
                        float f = kyeVar.l;
                        ViewGroup viewGroup2 = kyeVar.a;
                        iye iyeVar2 = kyeVar.q;
                        AnimatorSet animatorSet2 = kyeVar.m;
                        vye vyeVar3 = kyeVar.i;
                        RectF rectF = kyeVar.o;
                        RectF rectF2 = kyeVar.n;
                        if (!kyeVar.v && !kyeVar.u) {
                            kyeVar.e();
                            kyeVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            jk2 W6 = kyeVar.e.W6(kyeVar.f);
                            if (W6 != null && W6.getWidth() > 0) {
                                jk2 jk2Var = kyeVar.p;
                                if (jk2Var != W6) {
                                    if (jk2Var != null) {
                                        jk2Var.H0.q(false);
                                    }
                                    kyeVar.p = W6;
                                } else {
                                    W6 = jk2Var;
                                }
                                sve sveVar = W6.H0.m;
                                if (kyeVar.t && iyeVar2.n && sveVar != null && sveVar.n && sveVar.getWidth() > 0 && !kyeVar.p.isLayoutRequested()) {
                                    rectF.set(kyeVar.c(sveVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        kyeVar.u = true;
                                        kyeVar.p.H0.q(true);
                                        vyeVar3.c(vyeVar22);
                                        vyeVar3.setAlpha(f);
                                        vyeVar22.setAlpha(0.0f);
                                        kyeVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - kyeVar.w <= 700 && !kyeVar.s && viewGroup2.isAttachedToWindow()) {
                                kyeVar.h.postOnAnimation(kyeVar.x);
                                return;
                            }
                            kyeVar.u = true;
                            vyeVar3.setAlpha(0.0f);
                            iyeVar2.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        kyeVar.d();
                        return;
                    default:
                        kyeVar.t = true;
                        return;
                }
            }
        });
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(600L);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new yrb(this, (byte) 28));
        animatorSet.playTogether(ofFloat);
        animatorSet.addListener(new jye(this, t42Var, vyeVar));
        hyeVar.post(r1);
    }

    public final void a(boolean z) {
        if (this.v) {
            return;
        }
        this.v = true;
        gye gyeVar = this.x;
        hye hyeVar = this.h;
        hyeVar.removeCallbacks(gyeVar);
        vye vyeVar = this.i;
        vyeVar.l(null);
        jk2 jk2Var = this.p;
        if (jk2Var != null) {
            jk2Var.H0.q(false);
            if (z && this.r >= 1.0f) {
                RectF rectF = this.o;
                if (!rectF.isEmpty() && this.p.isAttachedToWindow() && c.W(this.p.getMessageObject(), this.f)) {
                    float centerY = (((rectF.centerY() - (Math.min(this.n.centerY(), rectF.centerY()) - an.M(150.0f))) * 2.0f) / 0.6f) / an.p;
                    tve tveVar = this.p.H0;
                    tveVar.t();
                    z8b z8bVar = new z8b(new mt4(0.0f));
                    tveVar.b0 = z8bVar;
                    a9b a9bVar = new a9b(0.0f);
                    a9bVar.a(0.65f);
                    a9bVar.b(200.0f);
                    z8bVar.m = a9bVar;
                    tveVar.b0.f(0.001f);
                    tveVar.b0.a = Math.max(20.0f, Math.min(36.0f, centerY * 0.04f));
                    tveVar.b0.b(new nve(tveVar, (byte) 1));
                    tveVar.b0.h();
                }
            }
        }
        iye iyeVar = this.q;
        iyeVar.setPaused(true);
        hyeVar.removeView(iyeVar);
        vyeVar.setPaused(true);
        hyeVar.removeView(vyeVar);
        hyeVar.setClickable(false);
        this.d.setAlpha(this.l);
        t42 t42Var = this.c;
        ViewGroup viewGroup = this.a;
        if (t42Var == null) {
            this.b.setTranslationY(0.0f);
        } else {
            t42Var.V0(1.0f);
            if (z && this.j.d()) {
                rx1 rx1Var = this.e;
                if (rx1Var.getParentLayout() != null) {
                    ViewGroup view = rx1Var.getParentLayout().getView();
                    if (view.isAttachedToWindow()) {
                        int[] iArr = new int[2];
                        int[] iArr2 = new int[2];
                        viewGroup.getLocationOnScreen(iArr);
                        view.getLocationOnScreen(iArr2);
                        viewGroup.removeView(hyeVar);
                        hyeVar.setTranslationX(iArr[0] - iArr2[0]);
                        hyeVar.setTranslationY(iArr[1] - iArr2[1]);
                        view.addView(hyeVar, new ViewGroup.LayoutParams(-1, -1));
                        viewGroup = view;
                    }
                }
            }
        }
        this.g.run();
        an.i3(new lse(this, viewGroup, (byte) 17), 650L);
    }

    public final void b(float f, float f2, float f3) {
        float M = an.M(60.0f);
        hye hyeVar = this.h;
        float f4 = M / 2.0f;
        vye vyeVar = this.i;
        vyeVar.setTranslationX((f - hyeVar.getLeft()) - f4);
        vyeVar.setTranslationY((f2 - hyeVar.getTop()) - f4);
        float f5 = f3 / M;
        vyeVar.setScaleX(f5);
        vyeVar.setScaleY(f5);
        float translationX = vyeVar.getTranslationX();
        iye iyeVar = this.q;
        iyeVar.setTranslationX(translationX);
        iyeVar.setTranslationY(vyeVar.getTranslationY());
        iyeVar.setScaleX(f5);
        iyeVar.setScaleY(f5);
    }

    public final RectF c(sve sveVar) {
        t42 t42Var = this.c;
        ViewGroup viewGroup = this.a;
        if (t42Var == null) {
            return o1f.a(sveVar, viewGroup);
        }
        ViewGroup viewGroup2 = (ViewGroup) sveVar.getRootView();
        RectF a = o1f.a(sveVar, viewGroup2);
        int[] iArr = new int[2];
        viewGroup2.getLocationOnScreen(iArr);
        a.offset(iArr[0], iArr[1]);
        viewGroup.getLocationOnScreen(iArr);
        a.offset(-iArr[0], -iArr[1]);
        return a;
    }

    public final void d() {
        iye iyeVar = this.q;
        if (iyeVar == null) {
            return;
        }
        vye vyeVar = this.i;
        float flightYaw = vyeVar.getFlightYaw();
        float flightPitch = vyeVar.getFlightPitch();
        if (this.p != null) {
            float j = sw2.j(this.r, 0.55f, 0.45f, 1.0f, 0.0f);
            float B = ayb.B(j, 2.0f, 3.0f, j * j);
            flightYaw += ((float) Math.IEEEremainder(this.p.H0.p() - flightYaw, 6.283185307179586d)) * B;
            flightPitch += ((this.p.H0.k.I * 0.14f) - flightPitch) * B;
        }
        iyeVar.r = flightYaw;
        iyeVar.s = flightPitch;
        iyeVar.w = true;
        iyeVar.x = true;
    }

    public final void e() {
        vye vyeVar = this.d;
        if (vyeVar.isAttachedToWindow()) {
            View rootView = vyeVar.getRootView();
            ViewGroup viewGroup = this.a;
            if (rootView == viewGroup.getRootView()) {
                t42 t42Var = this.c;
                RectF rectF = this.n;
                if (t42Var == null) {
                    o1f.f(vyeVar, this.b, viewGroup, rectF);
                    return;
                }
                rectF.set(o1f.a(vyeVar, viewGroup));
                rectF.offset(0.0f, -t42Var.H1);
            }
        }
    }
}
