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
public final class pcd {
    public final ViewGroup a;
    public final View b;
    public final d42 c;
    public final add d;
    public final zw1 e;
    public final TL_wallet.walletTransaction f;
    public final Runnable g;
    public final mcd h;
    public final add i;
    public final hfd j = new hfd();
    public final PathInterpolator k = new PathInterpolator(0.3f, 0.0f, 0.8f, 0.15f);
    public final float l;
    public final AnimatorSet m;
    public final RectF n;
    public final RectF o;
    public oj2 p;
    public final ncd q;
    public float r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public final long w;
    public final lcd x;

    public pcd(ViewGroup viewGroup, View view, add addVar, zw1 zw1Var, TL_wallet.walletTransaction wallettransaction, Runnable runnable, d42 d42Var) {
        AnimatorSet animatorSet = new AnimatorSet();
        this.m = animatorSet;
        this.o = new RectF();
        this.w = SystemClock.uptimeMillis();
        ?? r1 = new Runnable(this) {
            public final pcd b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                pcd pcdVar = this.b;
                switch (b) {
                    case 0:
                        add addVar2 = pcdVar.d;
                        float f = pcdVar.l;
                        ViewGroup viewGroup2 = pcdVar.a;
                        ncd ncdVar = pcdVar.q;
                        AnimatorSet animatorSet2 = pcdVar.m;
                        add addVar3 = pcdVar.i;
                        RectF rectF = pcdVar.o;
                        RectF rectF2 = pcdVar.n;
                        if (!pcdVar.v && !pcdVar.u) {
                            pcdVar.e();
                            pcdVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            oj2 S6 = pcdVar.e.S6(pcdVar.f);
                            if (S6 != null && S6.getWidth() > 0) {
                                oj2 oj2Var = pcdVar.p;
                                if (oj2Var != S6) {
                                    if (oj2Var != null) {
                                        oj2Var.H0.q(false);
                                    }
                                    pcdVar.p = S6;
                                } else {
                                    S6 = oj2Var;
                                }
                                z9d z9dVar = S6.H0.m;
                                if (pcdVar.t && ncdVar.n && z9dVar != null && z9dVar.n && z9dVar.getWidth() > 0 && !pcdVar.p.isLayoutRequested()) {
                                    rectF.set(pcdVar.c(z9dVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        pcdVar.u = true;
                                        pcdVar.p.H0.q(true);
                                        addVar3.c(addVar2);
                                        addVar3.setAlpha(f);
                                        addVar2.setAlpha(0.0f);
                                        pcdVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - pcdVar.w <= 700 && !pcdVar.s && viewGroup2.isAttachedToWindow()) {
                                pcdVar.h.postOnAnimation(pcdVar.x);
                                return;
                            }
                            pcdVar.u = true;
                            addVar3.setAlpha(0.0f);
                            ncdVar.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        pcdVar.d();
                        return;
                    default:
                        pcdVar.t = true;
                        return;
                }
            }
        };
        this.x = r1;
        this.c = d42Var;
        this.a = viewGroup;
        this.b = view;
        this.d = addVar;
        this.l = addVar.getAlpha();
        this.e = zw1Var;
        this.f = wallettransaction;
        this.g = runnable;
        RectF a = rfd.a(addVar, viewGroup);
        this.n = a;
        e();
        mcd mcdVar = new mcd(this, viewGroup.getContext());
        this.h = mcdVar;
        mcdVar.setClipChildren(false);
        mcdVar.setClipToPadding(false);
        mcdVar.setClickable(true);
        add addVar2 = new add(60, viewGroup.getContext(), true);
        this.i = addVar2;
        addVar2.setContinuousRotation(540.0f);
        addVar2.c(addVar);
        addVar2.setAlpha(0.0f);
        mcdVar.addView(addVar2, zdf.e(60, 60, 51));
        ncd ncdVar = new ncd(this, viewGroup.getContext(), new Runnable(this) {
            public final pcd b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                pcd pcdVar = this.b;
                switch (b) {
                    case 0:
                        add addVar22 = pcdVar.d;
                        float f = pcdVar.l;
                        ViewGroup viewGroup2 = pcdVar.a;
                        ncd ncdVar2 = pcdVar.q;
                        AnimatorSet animatorSet2 = pcdVar.m;
                        add addVar3 = pcdVar.i;
                        RectF rectF = pcdVar.o;
                        RectF rectF2 = pcdVar.n;
                        if (!pcdVar.v && !pcdVar.u) {
                            pcdVar.e();
                            pcdVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            oj2 S6 = pcdVar.e.S6(pcdVar.f);
                            if (S6 != null && S6.getWidth() > 0) {
                                oj2 oj2Var = pcdVar.p;
                                if (oj2Var != S6) {
                                    if (oj2Var != null) {
                                        oj2Var.H0.q(false);
                                    }
                                    pcdVar.p = S6;
                                } else {
                                    S6 = oj2Var;
                                }
                                z9d z9dVar = S6.H0.m;
                                if (pcdVar.t && ncdVar2.n && z9dVar != null && z9dVar.n && z9dVar.getWidth() > 0 && !pcdVar.p.isLayoutRequested()) {
                                    rectF.set(pcdVar.c(z9dVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        pcdVar.u = true;
                                        pcdVar.p.H0.q(true);
                                        addVar3.c(addVar22);
                                        addVar3.setAlpha(f);
                                        addVar22.setAlpha(0.0f);
                                        pcdVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - pcdVar.w <= 700 && !pcdVar.s && viewGroup2.isAttachedToWindow()) {
                                pcdVar.h.postOnAnimation(pcdVar.x);
                                return;
                            }
                            pcdVar.u = true;
                            addVar3.setAlpha(0.0f);
                            ncdVar2.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        pcdVar.d();
                        return;
                    default:
                        pcdVar.t = true;
                        return;
                }
            }
        });
        this.q = ncdVar;
        ncdVar.setAlpha(0.001f);
        ncdVar.setPaused(false);
        mcdVar.addView(ncdVar, zdf.e(60, 60, 51));
        viewGroup.addView(mcdVar, new ViewGroup.LayoutParams(-1, -1));
        b(a.centerX(), a.centerY(), a.width());
        addVar2.l(new Runnable(this) {
            public final pcd b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                pcd pcdVar = this.b;
                switch (b) {
                    case 0:
                        add addVar22 = pcdVar.d;
                        float f = pcdVar.l;
                        ViewGroup viewGroup2 = pcdVar.a;
                        ncd ncdVar2 = pcdVar.q;
                        AnimatorSet animatorSet2 = pcdVar.m;
                        add addVar3 = pcdVar.i;
                        RectF rectF = pcdVar.o;
                        RectF rectF2 = pcdVar.n;
                        if (!pcdVar.v && !pcdVar.u) {
                            pcdVar.e();
                            pcdVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            oj2 S6 = pcdVar.e.S6(pcdVar.f);
                            if (S6 != null && S6.getWidth() > 0) {
                                oj2 oj2Var = pcdVar.p;
                                if (oj2Var != S6) {
                                    if (oj2Var != null) {
                                        oj2Var.H0.q(false);
                                    }
                                    pcdVar.p = S6;
                                } else {
                                    S6 = oj2Var;
                                }
                                z9d z9dVar = S6.H0.m;
                                if (pcdVar.t && ncdVar2.n && z9dVar != null && z9dVar.n && z9dVar.getWidth() > 0 && !pcdVar.p.isLayoutRequested()) {
                                    rectF.set(pcdVar.c(z9dVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        pcdVar.u = true;
                                        pcdVar.p.H0.q(true);
                                        addVar3.c(addVar22);
                                        addVar3.setAlpha(f);
                                        addVar22.setAlpha(0.0f);
                                        pcdVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - pcdVar.w <= 700 && !pcdVar.s && viewGroup2.isAttachedToWindow()) {
                                pcdVar.h.postOnAnimation(pcdVar.x);
                                return;
                            }
                            pcdVar.u = true;
                            addVar3.setAlpha(0.0f);
                            ncdVar2.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        pcdVar.d();
                        return;
                    default:
                        pcdVar.t = true;
                        return;
                }
            }
        });
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(600L);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new grb(this, (byte) 26));
        animatorSet.playTogether(ofFloat);
        animatorSet.addListener(new ocd(this, d42Var, addVar));
        mcdVar.post(r1);
    }

    public final void a(boolean z) {
        if (this.v) {
            return;
        }
        this.v = true;
        lcd lcdVar = this.x;
        mcd mcdVar = this.h;
        mcdVar.removeCallbacks(lcdVar);
        add addVar = this.i;
        addVar.l(null);
        oj2 oj2Var = this.p;
        if (oj2Var != null) {
            oj2Var.H0.q(false);
            if (z && this.r >= 1.0f) {
                RectF rectF = this.o;
                if (!rectF.isEmpty() && this.p.isAttachedToWindow() && c.T(this.p.getMessageObject(), this.f)) {
                    float centerY = (((rectF.centerY() - (Math.min(this.n.centerY(), rectF.centerY()) - cm.M(150.0f))) * 2.0f) / 0.6f) / cm.p;
                    aad aadVar = this.p.H0;
                    aadVar.t();
                    j7b j7bVar = new j7b(new ns4(0.0f));
                    aadVar.b0 = j7bVar;
                    k7b k7bVar = new k7b(0.0f);
                    k7bVar.a(0.65f);
                    k7bVar.b(200.0f);
                    j7bVar.m = k7bVar;
                    aadVar.b0.f(0.001f);
                    aadVar.b0.a = Math.max(20.0f, Math.min(36.0f, centerY * 0.04f));
                    aadVar.b0.b(new u9d(aadVar, (byte) 1));
                    aadVar.b0.h();
                }
            }
        }
        ncd ncdVar = this.q;
        ncdVar.setPaused(true);
        mcdVar.removeView(ncdVar);
        addVar.setPaused(true);
        mcdVar.removeView(addVar);
        mcdVar.setClickable(false);
        this.d.setAlpha(this.l);
        d42 d42Var = this.c;
        ViewGroup viewGroup = this.a;
        if (d42Var == null) {
            this.b.setTranslationY(0.0f);
        } else {
            d42Var.V0(1.0f);
            if (z && this.j.d()) {
                zw1 zw1Var = this.e;
                if (zw1Var.getParentLayout() != null) {
                    ViewGroup view = zw1Var.getParentLayout().getView();
                    if (view.isAttachedToWindow()) {
                        int[] iArr = new int[2];
                        int[] iArr2 = new int[2];
                        viewGroup.getLocationOnScreen(iArr);
                        view.getLocationOnScreen(iArr2);
                        viewGroup.removeView(mcdVar);
                        mcdVar.setTranslationX(iArr[0] - iArr2[0]);
                        mcdVar.setTranslationY(iArr[1] - iArr2[1]);
                        view.addView(mcdVar, new ViewGroup.LayoutParams(-1, -1));
                        viewGroup = view;
                    }
                }
            }
        }
        this.g.run();
        cm.g3(new mad(this, viewGroup, (byte) 6), 650L);
    }

    public final void b(float f, float f2, float f3) {
        float M = cm.M(60.0f);
        mcd mcdVar = this.h;
        float f4 = M / 2.0f;
        add addVar = this.i;
        addVar.setTranslationX((f - mcdVar.getLeft()) - f4);
        addVar.setTranslationY((f2 - mcdVar.getTop()) - f4);
        float f5 = f3 / M;
        addVar.setScaleX(f5);
        addVar.setScaleY(f5);
        float translationX = addVar.getTranslationX();
        ncd ncdVar = this.q;
        ncdVar.setTranslationX(translationX);
        ncdVar.setTranslationY(addVar.getTranslationY());
        ncdVar.setScaleX(f5);
        ncdVar.setScaleY(f5);
    }

    public final RectF c(z9d z9dVar) {
        d42 d42Var = this.c;
        ViewGroup viewGroup = this.a;
        if (d42Var == null) {
            return rfd.a(z9dVar, viewGroup);
        }
        ViewGroup viewGroup2 = (ViewGroup) z9dVar.getRootView();
        RectF a = rfd.a(z9dVar, viewGroup2);
        int[] iArr = new int[2];
        viewGroup2.getLocationOnScreen(iArr);
        a.offset(iArr[0], iArr[1]);
        viewGroup.getLocationOnScreen(iArr);
        a.offset(-iArr[0], -iArr[1]);
        return a;
    }

    public final void d() {
        ncd ncdVar = this.q;
        if (ncdVar == null) {
            return;
        }
        add addVar = this.i;
        float flightYaw = addVar.getFlightYaw();
        float flightPitch = addVar.getFlightPitch();
        if (this.p != null) {
            float j = xv2.j(this.r, 0.55f, 0.45f, 1.0f, 0.0f);
            float B = cyb.B(j, 2.0f, 3.0f, j * j);
            flightYaw += ((float) Math.IEEEremainder(this.p.H0.p() - flightYaw, 6.283185307179586d)) * B;
            flightPitch += ((this.p.H0.k.I * 0.14f) - flightPitch) * B;
        }
        ncdVar.r = flightYaw;
        ncdVar.s = flightPitch;
        ncdVar.w = true;
        ncdVar.x = true;
    }

    public final void e() {
        add addVar = this.d;
        if (addVar.isAttachedToWindow()) {
            View rootView = addVar.getRootView();
            ViewGroup viewGroup = this.a;
            if (rootView == viewGroup.getRootView()) {
                d42 d42Var = this.c;
                RectF rectF = this.n;
                if (d42Var == null) {
                    rfd.f(addVar, this.b, viewGroup, rectF);
                    return;
                }
                rectF.set(rfd.a(addVar, viewGroup));
                rectF.offset(0.0f, -d42Var.H1);
            }
        }
    }
}
