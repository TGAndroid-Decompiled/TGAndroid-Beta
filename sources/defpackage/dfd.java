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
public final class dfd {
    public final ViewGroup a;
    public final View b;
    public final a52 c;
    public final ofd d;
    public final yx1 e;
    public final TL_wallet.walletTransaction f;
    public final Runnable g;
    public final afd h;
    public final ofd i;
    public final vhd j = new vhd();
    public final PathInterpolator k = new PathInterpolator(0.3f, 0.0f, 0.8f, 0.15f);
    public final float l;
    public final AnimatorSet m;
    public final RectF n;
    public final RectF o;
    public sk2 p;
    public final bfd q;
    public float r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public final long w;
    public final zed x;

    public dfd(ViewGroup viewGroup, View view, ofd ofdVar, yx1 yx1Var, TL_wallet.walletTransaction wallettransaction, Runnable runnable, a52 a52Var) {
        AnimatorSet animatorSet = new AnimatorSet();
        this.m = animatorSet;
        this.o = new RectF();
        this.w = SystemClock.uptimeMillis();
        ?? r1 = new Runnable(this) {
            public final dfd b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                dfd dfdVar = this.b;
                switch (b) {
                    case 0:
                        ofd ofdVar2 = dfdVar.d;
                        float f = dfdVar.l;
                        ViewGroup viewGroup2 = dfdVar.a;
                        bfd bfdVar = dfdVar.q;
                        AnimatorSet animatorSet2 = dfdVar.m;
                        ofd ofdVar3 = dfdVar.i;
                        RectF rectF = dfdVar.o;
                        RectF rectF2 = dfdVar.n;
                        if (!dfdVar.v && !dfdVar.u) {
                            dfdVar.e();
                            dfdVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            sk2 T6 = dfdVar.e.T6(dfdVar.f);
                            if (T6 != null && T6.getWidth() > 0) {
                                sk2 sk2Var = dfdVar.p;
                                if (sk2Var != T6) {
                                    if (sk2Var != null) {
                                        sk2Var.H0.q(false);
                                    }
                                    dfdVar.p = T6;
                                } else {
                                    T6 = sk2Var;
                                }
                                lcd lcdVar = T6.H0.m;
                                if (dfdVar.t && bfdVar.n && lcdVar != null && lcdVar.n && lcdVar.getWidth() > 0 && !dfdVar.p.isLayoutRequested()) {
                                    rectF.set(dfdVar.c(lcdVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        dfdVar.u = true;
                                        dfdVar.p.H0.q(true);
                                        ofdVar3.c(ofdVar2);
                                        ofdVar3.setAlpha(f);
                                        ofdVar2.setAlpha(0.0f);
                                        dfdVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - dfdVar.w <= 700 && !dfdVar.s && viewGroup2.isAttachedToWindow()) {
                                dfdVar.h.postOnAnimation(dfdVar.x);
                                return;
                            }
                            dfdVar.u = true;
                            ofdVar3.setAlpha(0.0f);
                            bfdVar.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        dfdVar.d();
                        return;
                    default:
                        dfdVar.t = true;
                        return;
                }
            }
        };
        this.x = r1;
        this.c = a52Var;
        this.a = viewGroup;
        this.b = view;
        this.d = ofdVar;
        this.l = ofdVar.getAlpha();
        this.e = yx1Var;
        this.f = wallettransaction;
        this.g = runnable;
        RectF a = gid.a(ofdVar, viewGroup);
        this.n = a;
        e();
        afd afdVar = new afd(this, viewGroup.getContext());
        this.h = afdVar;
        afdVar.setClipChildren(false);
        afdVar.setClipToPadding(false);
        afdVar.setClickable(true);
        ofd ofdVar2 = new ofd(60, viewGroup.getContext(), true);
        this.i = ofdVar2;
        ofdVar2.setContinuousRotation(540.0f);
        ofdVar2.c(ofdVar);
        ofdVar2.setAlpha(0.0f);
        afdVar.addView(ofdVar2, mgf.e(60, 60, 51));
        bfd bfdVar = new bfd(this, viewGroup.getContext(), new Runnable(this) {
            public final dfd b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                dfd dfdVar = this.b;
                switch (b) {
                    case 0:
                        ofd ofdVar22 = dfdVar.d;
                        float f = dfdVar.l;
                        ViewGroup viewGroup2 = dfdVar.a;
                        bfd bfdVar2 = dfdVar.q;
                        AnimatorSet animatorSet2 = dfdVar.m;
                        ofd ofdVar3 = dfdVar.i;
                        RectF rectF = dfdVar.o;
                        RectF rectF2 = dfdVar.n;
                        if (!dfdVar.v && !dfdVar.u) {
                            dfdVar.e();
                            dfdVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            sk2 T6 = dfdVar.e.T6(dfdVar.f);
                            if (T6 != null && T6.getWidth() > 0) {
                                sk2 sk2Var = dfdVar.p;
                                if (sk2Var != T6) {
                                    if (sk2Var != null) {
                                        sk2Var.H0.q(false);
                                    }
                                    dfdVar.p = T6;
                                } else {
                                    T6 = sk2Var;
                                }
                                lcd lcdVar = T6.H0.m;
                                if (dfdVar.t && bfdVar2.n && lcdVar != null && lcdVar.n && lcdVar.getWidth() > 0 && !dfdVar.p.isLayoutRequested()) {
                                    rectF.set(dfdVar.c(lcdVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        dfdVar.u = true;
                                        dfdVar.p.H0.q(true);
                                        ofdVar3.c(ofdVar22);
                                        ofdVar3.setAlpha(f);
                                        ofdVar22.setAlpha(0.0f);
                                        dfdVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - dfdVar.w <= 700 && !dfdVar.s && viewGroup2.isAttachedToWindow()) {
                                dfdVar.h.postOnAnimation(dfdVar.x);
                                return;
                            }
                            dfdVar.u = true;
                            ofdVar3.setAlpha(0.0f);
                            bfdVar2.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        dfdVar.d();
                        return;
                    default:
                        dfdVar.t = true;
                        return;
                }
            }
        });
        this.q = bfdVar;
        bfdVar.setAlpha(0.001f);
        bfdVar.setPaused(false);
        afdVar.addView(bfdVar, mgf.e(60, 60, 51));
        viewGroup.addView(afdVar, new ViewGroup.LayoutParams(-1, -1));
        b(a.centerX(), a.centerY(), a.width());
        ofdVar2.l(new Runnable(this) {
            public final dfd b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                dfd dfdVar = this.b;
                switch (b) {
                    case 0:
                        ofd ofdVar22 = dfdVar.d;
                        float f = dfdVar.l;
                        ViewGroup viewGroup2 = dfdVar.a;
                        bfd bfdVar2 = dfdVar.q;
                        AnimatorSet animatorSet2 = dfdVar.m;
                        ofd ofdVar3 = dfdVar.i;
                        RectF rectF = dfdVar.o;
                        RectF rectF2 = dfdVar.n;
                        if (!dfdVar.v && !dfdVar.u) {
                            dfdVar.e();
                            dfdVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            sk2 T6 = dfdVar.e.T6(dfdVar.f);
                            if (T6 != null && T6.getWidth() > 0) {
                                sk2 sk2Var = dfdVar.p;
                                if (sk2Var != T6) {
                                    if (sk2Var != null) {
                                        sk2Var.H0.q(false);
                                    }
                                    dfdVar.p = T6;
                                } else {
                                    T6 = sk2Var;
                                }
                                lcd lcdVar = T6.H0.m;
                                if (dfdVar.t && bfdVar2.n && lcdVar != null && lcdVar.n && lcdVar.getWidth() > 0 && !dfdVar.p.isLayoutRequested()) {
                                    rectF.set(dfdVar.c(lcdVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        dfdVar.u = true;
                                        dfdVar.p.H0.q(true);
                                        ofdVar3.c(ofdVar22);
                                        ofdVar3.setAlpha(f);
                                        ofdVar22.setAlpha(0.0f);
                                        dfdVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - dfdVar.w <= 700 && !dfdVar.s && viewGroup2.isAttachedToWindow()) {
                                dfdVar.h.postOnAnimation(dfdVar.x);
                                return;
                            }
                            dfdVar.u = true;
                            ofdVar3.setAlpha(0.0f);
                            bfdVar2.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        dfdVar.d();
                        return;
                    default:
                        dfdVar.t = true;
                        return;
                }
            }
        });
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(600L);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new usb(this, (byte) 27));
        animatorSet.playTogether(ofFloat);
        animatorSet.addListener(new cfd(this, a52Var, ofdVar));
        afdVar.post(r1);
    }

    public final void a(boolean z) {
        if (this.v) {
            return;
        }
        this.v = true;
        zed zedVar = this.x;
        afd afdVar = this.h;
        afdVar.removeCallbacks(zedVar);
        ofd ofdVar = this.i;
        ofdVar.l(null);
        sk2 sk2Var = this.p;
        if (sk2Var != null) {
            sk2Var.H0.q(false);
            if (z && this.r >= 1.0f) {
                RectF rectF = this.o;
                if (!rectF.isEmpty() && this.p.isAttachedToWindow() && c.W(this.p.getMessageObject(), this.f)) {
                    float centerY = (((rectF.centerY() - (Math.min(this.n.centerY(), rectF.centerY()) - cn.M(150.0f))) * 2.0f) / 0.6f) / cn.p;
                    mcd mcdVar = this.p.H0;
                    mcdVar.t();
                    g9b g9bVar = new g9b(new tt4(0.0f));
                    mcdVar.b0 = g9bVar;
                    h9b h9bVar = new h9b(0.0f);
                    h9bVar.a(0.65f);
                    h9bVar.b(200.0f);
                    g9bVar.m = h9bVar;
                    mcdVar.b0.f(0.001f);
                    mcdVar.b0.a = Math.max(20.0f, Math.min(36.0f, centerY * 0.04f));
                    mcdVar.b0.b(new gcd(mcdVar, (byte) 1));
                    mcdVar.b0.h();
                }
            }
        }
        bfd bfdVar = this.q;
        bfdVar.setPaused(true);
        afdVar.removeView(bfdVar);
        ofdVar.setPaused(true);
        afdVar.removeView(ofdVar);
        afdVar.setClickable(false);
        this.d.setAlpha(this.l);
        a52 a52Var = this.c;
        ViewGroup viewGroup = this.a;
        if (a52Var == null) {
            this.b.setTranslationY(0.0f);
        } else {
            a52Var.V0(1.0f);
            if (z && this.j.d()) {
                yx1 yx1Var = this.e;
                if (yx1Var.getParentLayout() != null) {
                    ViewGroup view = yx1Var.getParentLayout().getView();
                    if (view.isAttachedToWindow()) {
                        int[] iArr = new int[2];
                        int[] iArr2 = new int[2];
                        viewGroup.getLocationOnScreen(iArr);
                        view.getLocationOnScreen(iArr2);
                        viewGroup.removeView(afdVar);
                        afdVar.setTranslationX(iArr[0] - iArr2[0]);
                        afdVar.setTranslationY(iArr[1] - iArr2[1]);
                        view.addView(afdVar, new ViewGroup.LayoutParams(-1, -1));
                        viewGroup = view;
                    }
                }
            }
        }
        this.g.run();
        cn.h3(new a9d(this, viewGroup, (byte) 17), 650L);
    }

    public final void b(float f, float f2, float f3) {
        float M = cn.M(60.0f);
        afd afdVar = this.h;
        float f4 = M / 2.0f;
        ofd ofdVar = this.i;
        ofdVar.setTranslationX((f - afdVar.getLeft()) - f4);
        ofdVar.setTranslationY((f2 - afdVar.getTop()) - f4);
        float f5 = f3 / M;
        ofdVar.setScaleX(f5);
        ofdVar.setScaleY(f5);
        float translationX = ofdVar.getTranslationX();
        bfd bfdVar = this.q;
        bfdVar.setTranslationX(translationX);
        bfdVar.setTranslationY(ofdVar.getTranslationY());
        bfdVar.setScaleX(f5);
        bfdVar.setScaleY(f5);
    }

    public final RectF c(lcd lcdVar) {
        a52 a52Var = this.c;
        ViewGroup viewGroup = this.a;
        if (a52Var == null) {
            return gid.a(lcdVar, viewGroup);
        }
        ViewGroup viewGroup2 = (ViewGroup) lcdVar.getRootView();
        RectF a = gid.a(lcdVar, viewGroup2);
        int[] iArr = new int[2];
        viewGroup2.getLocationOnScreen(iArr);
        a.offset(iArr[0], iArr[1]);
        viewGroup.getLocationOnScreen(iArr);
        a.offset(-iArr[0], -iArr[1]);
        return a;
    }

    public final void d() {
        bfd bfdVar = this.q;
        if (bfdVar == null) {
            return;
        }
        ofd ofdVar = this.i;
        float flightYaw = ofdVar.getFlightYaw();
        float flightPitch = ofdVar.getFlightPitch();
        if (this.p != null) {
            float j = ax2.j(this.r, 0.55f, 0.45f, 1.0f, 0.0f);
            float B = xyb.B(j, 2.0f, 3.0f, j * j);
            flightYaw += ((float) Math.IEEEremainder(this.p.H0.p() - flightYaw, 6.283185307179586d)) * B;
            flightPitch += ((this.p.H0.k.I * 0.14f) - flightPitch) * B;
        }
        bfdVar.r = flightYaw;
        bfdVar.s = flightPitch;
        bfdVar.w = true;
        bfdVar.x = true;
    }

    public final void e() {
        ofd ofdVar = this.d;
        if (ofdVar.isAttachedToWindow()) {
            View rootView = ofdVar.getRootView();
            ViewGroup viewGroup = this.a;
            if (rootView == viewGroup.getRootView()) {
                a52 a52Var = this.c;
                RectF rectF = this.n;
                if (a52Var == null) {
                    gid.f(ofdVar, this.b, viewGroup, rectF);
                    return;
                }
                rectF.set(gid.a(ofdVar, viewGroup));
                rectF.offset(0.0f, -a52Var.H1);
            }
        }
    }
}
