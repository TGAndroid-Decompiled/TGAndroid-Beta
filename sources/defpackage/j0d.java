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
public final class j0d {
    public final ViewGroup a;
    public final View b;
    public final f32 c;
    public final v0d d;
    public final kw1 e;
    public final TL_wallet.walletTransaction f;
    public final Runnable g;
    public final g0d h;
    public final v0d i;
    public final c3d j = new c3d();
    public final PathInterpolator k = new PathInterpolator(0.3f, 0.0f, 0.8f, 0.15f);
    public final float l;
    public final AnimatorSet m;
    public final RectF n;
    public final RectF o;
    public pm1 p;
    public final h0d q;
    public float r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public final long w;
    public final f0d x;

    public j0d(ViewGroup viewGroup, View view, v0d v0dVar, kw1 kw1Var, TL_wallet.walletTransaction wallettransaction, Runnable runnable, f32 f32Var) {
        AnimatorSet animatorSet = new AnimatorSet();
        this.m = animatorSet;
        this.o = new RectF();
        this.w = SystemClock.uptimeMillis();
        ?? r1 = new Runnable(this) {
            public final j0d b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                j0d j0dVar = this.b;
                switch (b) {
                    case 0:
                        v0d v0dVar2 = j0dVar.d;
                        float f = j0dVar.l;
                        ViewGroup viewGroup2 = j0dVar.a;
                        h0d h0dVar = j0dVar.q;
                        AnimatorSet animatorSet2 = j0dVar.m;
                        v0d v0dVar3 = j0dVar.i;
                        RectF rectF = j0dVar.o;
                        RectF rectF2 = j0dVar.n;
                        if (!j0dVar.v && !j0dVar.u) {
                            j0dVar.e();
                            j0dVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            pm1 M6 = j0dVar.e.M6(j0dVar.f);
                            if (M6 != null && M6.getWidth() > 0) {
                                pm1 pm1Var = j0dVar.p;
                                if (pm1Var != M6) {
                                    if (pm1Var != null) {
                                        pm1Var.I0.i(false);
                                    }
                                    j0dVar.p = M6;
                                } else {
                                    M6 = pm1Var;
                                }
                                sxc sxcVar = M6.I0.m;
                                if (j0dVar.t && h0dVar.n && sxcVar != null && sxcVar.n && sxcVar.getWidth() > 0 && !j0dVar.p.isLayoutRequested()) {
                                    rectF.set(j0dVar.c(sxcVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        j0dVar.u = true;
                                        j0dVar.p.I0.i(true);
                                        v0dVar3.c(v0dVar2);
                                        v0dVar3.setAlpha(f);
                                        v0dVar2.setAlpha(0.0f);
                                        j0dVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - j0dVar.w <= 700 && !j0dVar.s && viewGroup2.isAttachedToWindow()) {
                                j0dVar.h.postOnAnimation(j0dVar.x);
                                return;
                            }
                            j0dVar.u = true;
                            v0dVar3.setAlpha(0.0f);
                            h0dVar.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        j0dVar.d();
                        return;
                    default:
                        j0dVar.t = true;
                        return;
                }
            }
        };
        this.x = r1;
        this.c = f32Var;
        this.a = viewGroup;
        this.b = view;
        this.d = v0dVar;
        this.l = v0dVar.getAlpha();
        this.e = kw1Var;
        this.f = wallettransaction;
        this.g = runnable;
        RectF a = m3d.a(v0dVar, viewGroup);
        this.n = a;
        e();
        g0d g0dVar = new g0d(this, viewGroup.getContext());
        this.h = g0dVar;
        g0dVar.setClipChildren(false);
        g0dVar.setClipToPadding(false);
        g0dVar.setClickable(true);
        v0d v0dVar2 = new v0d(60, viewGroup.getContext(), true);
        this.i = v0dVar2;
        v0dVar2.setContinuousRotation(540.0f);
        v0dVar2.c(v0dVar);
        v0dVar2.setAlpha(0.0f);
        g0dVar.addView(v0dVar2, k1f.e(60, 60, 51));
        h0d h0dVar = new h0d(this, viewGroup.getContext(), new Runnable(this) {
            public final j0d b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                j0d j0dVar = this.b;
                switch (b) {
                    case 0:
                        v0d v0dVar22 = j0dVar.d;
                        float f = j0dVar.l;
                        ViewGroup viewGroup2 = j0dVar.a;
                        h0d h0dVar2 = j0dVar.q;
                        AnimatorSet animatorSet2 = j0dVar.m;
                        v0d v0dVar3 = j0dVar.i;
                        RectF rectF = j0dVar.o;
                        RectF rectF2 = j0dVar.n;
                        if (!j0dVar.v && !j0dVar.u) {
                            j0dVar.e();
                            j0dVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            pm1 M6 = j0dVar.e.M6(j0dVar.f);
                            if (M6 != null && M6.getWidth() > 0) {
                                pm1 pm1Var = j0dVar.p;
                                if (pm1Var != M6) {
                                    if (pm1Var != null) {
                                        pm1Var.I0.i(false);
                                    }
                                    j0dVar.p = M6;
                                } else {
                                    M6 = pm1Var;
                                }
                                sxc sxcVar = M6.I0.m;
                                if (j0dVar.t && h0dVar2.n && sxcVar != null && sxcVar.n && sxcVar.getWidth() > 0 && !j0dVar.p.isLayoutRequested()) {
                                    rectF.set(j0dVar.c(sxcVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        j0dVar.u = true;
                                        j0dVar.p.I0.i(true);
                                        v0dVar3.c(v0dVar22);
                                        v0dVar3.setAlpha(f);
                                        v0dVar22.setAlpha(0.0f);
                                        j0dVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - j0dVar.w <= 700 && !j0dVar.s && viewGroup2.isAttachedToWindow()) {
                                j0dVar.h.postOnAnimation(j0dVar.x);
                                return;
                            }
                            j0dVar.u = true;
                            v0dVar3.setAlpha(0.0f);
                            h0dVar2.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        j0dVar.d();
                        return;
                    default:
                        j0dVar.t = true;
                        return;
                }
            }
        });
        this.q = h0dVar;
        h0dVar.setAlpha(0.001f);
        h0dVar.setPaused(false);
        g0dVar.addView(h0dVar, k1f.e(60, 60, 51));
        viewGroup.addView(g0dVar, new ViewGroup.LayoutParams(-1, -1));
        b(a.centerX(), a.centerY(), a.width());
        v0dVar2.l(new Runnable(this) {
            public final j0d b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                j0d j0dVar = this.b;
                switch (b) {
                    case 0:
                        v0d v0dVar22 = j0dVar.d;
                        float f = j0dVar.l;
                        ViewGroup viewGroup2 = j0dVar.a;
                        h0d h0dVar2 = j0dVar.q;
                        AnimatorSet animatorSet2 = j0dVar.m;
                        v0d v0dVar3 = j0dVar.i;
                        RectF rectF = j0dVar.o;
                        RectF rectF2 = j0dVar.n;
                        if (!j0dVar.v && !j0dVar.u) {
                            j0dVar.e();
                            j0dVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            pm1 M6 = j0dVar.e.M6(j0dVar.f);
                            if (M6 != null && M6.getWidth() > 0) {
                                pm1 pm1Var = j0dVar.p;
                                if (pm1Var != M6) {
                                    if (pm1Var != null) {
                                        pm1Var.I0.i(false);
                                    }
                                    j0dVar.p = M6;
                                } else {
                                    M6 = pm1Var;
                                }
                                sxc sxcVar = M6.I0.m;
                                if (j0dVar.t && h0dVar2.n && sxcVar != null && sxcVar.n && sxcVar.getWidth() > 0 && !j0dVar.p.isLayoutRequested()) {
                                    rectF.set(j0dVar.c(sxcVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        j0dVar.u = true;
                                        j0dVar.p.I0.i(true);
                                        v0dVar3.c(v0dVar22);
                                        v0dVar3.setAlpha(f);
                                        v0dVar22.setAlpha(0.0f);
                                        j0dVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - j0dVar.w <= 700 && !j0dVar.s && viewGroup2.isAttachedToWindow()) {
                                j0dVar.h.postOnAnimation(j0dVar.x);
                                return;
                            }
                            j0dVar.u = true;
                            v0dVar3.setAlpha(0.0f);
                            h0dVar2.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        j0dVar.d();
                        return;
                    default:
                        j0dVar.t = true;
                        return;
                }
            }
        });
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(600L);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new whb(this, (byte) 24));
        animatorSet.playTogether(ofFloat);
        animatorSet.addListener(new i0d(this, f32Var, v0dVar));
        g0dVar.post(r1);
    }

    public final void a(boolean z) {
        if (this.v) {
            return;
        }
        this.v = true;
        f0d f0dVar = this.x;
        g0d g0dVar = this.h;
        g0dVar.removeCallbacks(f0dVar);
        v0d v0dVar = this.i;
        v0dVar.l(null);
        pm1 pm1Var = this.p;
        if (pm1Var != null) {
            pm1Var.I0.i(false);
            if (z && this.r >= 1.0f) {
                RectF rectF = this.o;
                if (!rectF.isEmpty() && this.p.isAttachedToWindow() && c.T(this.p.getMessageObject(), this.f)) {
                    float centerY = (((rectF.centerY() - (Math.min(this.n.centerY(), rectF.centerY()) - bm.M(150.0f))) * 2.0f) / 0.6f) / bm.p;
                    txc txcVar = this.p.I0;
                    txcVar.l();
                    fya fyaVar = new fya(new fo4(0.0f));
                    txcVar.b0 = fyaVar;
                    gya gyaVar = new gya(0.0f);
                    gyaVar.a(0.65f);
                    gyaVar.b(200.0f);
                    fyaVar.m = gyaVar;
                    txcVar.b0.f(0.001f);
                    txcVar.b0.a = Math.max(20.0f, Math.min(36.0f, centerY * 0.04f));
                    txcVar.b0.b(new nxc(txcVar, (byte) 1));
                    txcVar.b0.h();
                }
            }
        }
        h0d h0dVar = this.q;
        h0dVar.setPaused(true);
        g0dVar.removeView(h0dVar);
        v0dVar.setPaused(true);
        g0dVar.removeView(v0dVar);
        g0dVar.setClickable(false);
        this.d.setAlpha(this.l);
        f32 f32Var = this.c;
        ViewGroup viewGroup = this.a;
        if (f32Var == null) {
            this.b.setTranslationY(0.0f);
        } else {
            f32Var.V0(1.0f);
            if (z && this.j.d()) {
                kw1 kw1Var = this.e;
                if (kw1Var.getParentLayout() != null) {
                    ViewGroup view = kw1Var.getParentLayout().getView();
                    if (view.isAttachedToWindow()) {
                        int[] iArr = new int[2];
                        int[] iArr2 = new int[2];
                        viewGroup.getLocationOnScreen(iArr);
                        view.getLocationOnScreen(iArr2);
                        viewGroup.removeView(g0dVar);
                        g0dVar.setTranslationX(iArr[0] - iArr2[0]);
                        g0dVar.setTranslationY(iArr[1] - iArr2[1]);
                        view.addView(g0dVar, new ViewGroup.LayoutParams(-1, -1));
                        viewGroup = view;
                    }
                }
            }
        }
        this.g.run();
        bm.g3(new gwc(this, viewGroup, (byte) 14), 650L);
    }

    public final void b(float f, float f2, float f3) {
        float M = bm.M(60.0f);
        g0d g0dVar = this.h;
        float f4 = M / 2.0f;
        v0d v0dVar = this.i;
        v0dVar.setTranslationX((f - g0dVar.getLeft()) - f4);
        v0dVar.setTranslationY((f2 - g0dVar.getTop()) - f4);
        float f5 = f3 / M;
        v0dVar.setScaleX(f5);
        v0dVar.setScaleY(f5);
        float translationX = v0dVar.getTranslationX();
        h0d h0dVar = this.q;
        h0dVar.setTranslationX(translationX);
        h0dVar.setTranslationY(v0dVar.getTranslationY());
        h0dVar.setScaleX(f5);
        h0dVar.setScaleY(f5);
    }

    public final RectF c(sxc sxcVar) {
        f32 f32Var = this.c;
        ViewGroup viewGroup = this.a;
        if (f32Var == null) {
            return m3d.a(sxcVar, viewGroup);
        }
        ViewGroup viewGroup2 = (ViewGroup) sxcVar.getRootView();
        RectF a = m3d.a(sxcVar, viewGroup2);
        int[] iArr = new int[2];
        viewGroup2.getLocationOnScreen(iArr);
        a.offset(iArr[0], iArr[1]);
        viewGroup.getLocationOnScreen(iArr);
        a.offset(-iArr[0], -iArr[1]);
        return a;
    }

    public final void d() {
        h0d h0dVar = this.q;
        if (h0dVar == null) {
            return;
        }
        v0d v0dVar = this.i;
        float flightYaw = v0dVar.getFlightYaw();
        float flightPitch = v0dVar.getFlightPitch();
        if (this.p != null) {
            float h = lu2.h(this.r, 0.55f, 0.45f, 1.0f, 0.0f);
            float B = kwb.B(h, 2.0f, 3.0f, h * h);
            flightYaw += ((float) Math.IEEEremainder(this.p.I0.g() - flightYaw, 6.283185307179586d)) * B;
            flightPitch += ((this.p.I0.k.F * 0.14f) - flightPitch) * B;
        }
        h0dVar.r = flightYaw;
        h0dVar.s = flightPitch;
        h0dVar.w = true;
        h0dVar.x = true;
    }

    public final void e() {
        v0d v0dVar = this.d;
        if (v0dVar.isAttachedToWindow()) {
            View rootView = v0dVar.getRootView();
            ViewGroup viewGroup = this.a;
            if (rootView == viewGroup.getRootView()) {
                f32 f32Var = this.c;
                RectF rectF = this.n;
                if (f32Var == null) {
                    m3d.f(v0dVar, this.b, viewGroup, rectF);
                    return;
                }
                rectF.set(m3d.a(v0dVar, viewGroup));
                rectF.offset(0.0f, -f32Var.E1);
            }
        }
    }
}
