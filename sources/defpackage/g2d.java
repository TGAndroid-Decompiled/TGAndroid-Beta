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
public final class g2d {
    public final ViewGroup a;
    public final View b;
    public final b32 c;
    public final t2d d;
    public final gw1 e;
    public final TL_wallet.walletTransaction f;
    public final Runnable g;
    public final d2d h;
    public final t2d i;
    public final z4d j = new z4d();
    public final PathInterpolator k = new PathInterpolator(0.3f, 0.0f, 0.8f, 0.15f);
    public final float l;
    public final AnimatorSet m;
    public final RectF n;
    public final RectF o;
    public li2 p;
    public final e2d q;
    public float r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public final long w;
    public final c2d x;

    public g2d(ViewGroup viewGroup, View view, t2d t2dVar, gw1 gw1Var, TL_wallet.walletTransaction wallettransaction, Runnable runnable, b32 b32Var) {
        AnimatorSet animatorSet = new AnimatorSet();
        this.m = animatorSet;
        this.o = new RectF();
        this.w = SystemClock.uptimeMillis();
        ?? r1 = new Runnable(this) {
            public final g2d b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                g2d g2dVar = this.b;
                switch (b) {
                    case 0:
                        t2d t2dVar2 = g2dVar.d;
                        float f = g2dVar.l;
                        ViewGroup viewGroup2 = g2dVar.a;
                        e2d e2dVar = g2dVar.q;
                        AnimatorSet animatorSet2 = g2dVar.m;
                        t2d t2dVar3 = g2dVar.i;
                        RectF rectF = g2dVar.o;
                        RectF rectF2 = g2dVar.n;
                        if (!g2dVar.v && !g2dVar.u) {
                            g2dVar.e();
                            g2dVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            li2 L6 = g2dVar.e.L6(g2dVar.f);
                            if (L6 != null && L6.getWidth() > 0) {
                                li2 li2Var = g2dVar.p;
                                if (li2Var != L6) {
                                    if (li2Var != null) {
                                        li2Var.E0.q(false);
                                    }
                                    g2dVar.p = L6;
                                } else {
                                    L6 = li2Var;
                                }
                                pzc pzcVar = L6.E0.m;
                                if (g2dVar.t && e2dVar.n && pzcVar != null && pzcVar.n && pzcVar.getWidth() > 0 && !g2dVar.p.isLayoutRequested()) {
                                    rectF.set(g2dVar.c(pzcVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        g2dVar.u = true;
                                        g2dVar.p.E0.q(true);
                                        t2dVar3.c(t2dVar2);
                                        t2dVar3.setAlpha(f);
                                        t2dVar2.setAlpha(0.0f);
                                        g2dVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - g2dVar.w <= 700 && !g2dVar.s && viewGroup2.isAttachedToWindow()) {
                                g2dVar.h.postOnAnimation(g2dVar.x);
                                return;
                            }
                            g2dVar.u = true;
                            t2dVar3.setAlpha(0.0f);
                            e2dVar.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        g2dVar.d();
                        return;
                    default:
                        g2dVar.t = true;
                        return;
                }
            }
        };
        this.x = r1;
        this.c = b32Var;
        this.a = viewGroup;
        this.b = view;
        this.d = t2dVar;
        this.l = t2dVar.getAlpha();
        this.e = gw1Var;
        this.f = wallettransaction;
        this.g = runnable;
        RectF a = j5d.a(t2dVar, viewGroup);
        this.n = a;
        e();
        d2d d2dVar = new d2d(this, viewGroup.getContext());
        this.h = d2dVar;
        d2dVar.setClipChildren(false);
        d2dVar.setClipToPadding(false);
        d2dVar.setClickable(true);
        t2d t2dVar2 = new t2d(60, viewGroup.getContext(), true);
        this.i = t2dVar2;
        t2dVar2.setContinuousRotation(540.0f);
        t2dVar2.c(t2dVar);
        t2dVar2.setAlpha(0.0f);
        d2dVar.addView(t2dVar2, l3f.e(60, 60, 51));
        e2d e2dVar = new e2d(this, viewGroup.getContext(), new Runnable(this) {
            public final g2d b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                g2d g2dVar = this.b;
                switch (b) {
                    case 0:
                        t2d t2dVar22 = g2dVar.d;
                        float f = g2dVar.l;
                        ViewGroup viewGroup2 = g2dVar.a;
                        e2d e2dVar2 = g2dVar.q;
                        AnimatorSet animatorSet2 = g2dVar.m;
                        t2d t2dVar3 = g2dVar.i;
                        RectF rectF = g2dVar.o;
                        RectF rectF2 = g2dVar.n;
                        if (!g2dVar.v && !g2dVar.u) {
                            g2dVar.e();
                            g2dVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            li2 L6 = g2dVar.e.L6(g2dVar.f);
                            if (L6 != null && L6.getWidth() > 0) {
                                li2 li2Var = g2dVar.p;
                                if (li2Var != L6) {
                                    if (li2Var != null) {
                                        li2Var.E0.q(false);
                                    }
                                    g2dVar.p = L6;
                                } else {
                                    L6 = li2Var;
                                }
                                pzc pzcVar = L6.E0.m;
                                if (g2dVar.t && e2dVar2.n && pzcVar != null && pzcVar.n && pzcVar.getWidth() > 0 && !g2dVar.p.isLayoutRequested()) {
                                    rectF.set(g2dVar.c(pzcVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        g2dVar.u = true;
                                        g2dVar.p.E0.q(true);
                                        t2dVar3.c(t2dVar22);
                                        t2dVar3.setAlpha(f);
                                        t2dVar22.setAlpha(0.0f);
                                        g2dVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - g2dVar.w <= 700 && !g2dVar.s && viewGroup2.isAttachedToWindow()) {
                                g2dVar.h.postOnAnimation(g2dVar.x);
                                return;
                            }
                            g2dVar.u = true;
                            t2dVar3.setAlpha(0.0f);
                            e2dVar2.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        g2dVar.d();
                        return;
                    default:
                        g2dVar.t = true;
                        return;
                }
            }
        });
        this.q = e2dVar;
        e2dVar.setAlpha(0.001f);
        e2dVar.setPaused(false);
        d2dVar.addView(e2dVar, l3f.e(60, 60, 51));
        viewGroup.addView(d2dVar, new ViewGroup.LayoutParams(-1, -1));
        b(a.centerX(), a.centerY(), a.width());
        t2dVar2.l(new Runnable(this) {
            public final g2d b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                g2d g2dVar = this.b;
                switch (b) {
                    case 0:
                        t2d t2dVar22 = g2dVar.d;
                        float f = g2dVar.l;
                        ViewGroup viewGroup2 = g2dVar.a;
                        e2d e2dVar2 = g2dVar.q;
                        AnimatorSet animatorSet2 = g2dVar.m;
                        t2d t2dVar3 = g2dVar.i;
                        RectF rectF = g2dVar.o;
                        RectF rectF2 = g2dVar.n;
                        if (!g2dVar.v && !g2dVar.u) {
                            g2dVar.e();
                            g2dVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            li2 L6 = g2dVar.e.L6(g2dVar.f);
                            if (L6 != null && L6.getWidth() > 0) {
                                li2 li2Var = g2dVar.p;
                                if (li2Var != L6) {
                                    if (li2Var != null) {
                                        li2Var.E0.q(false);
                                    }
                                    g2dVar.p = L6;
                                } else {
                                    L6 = li2Var;
                                }
                                pzc pzcVar = L6.E0.m;
                                if (g2dVar.t && e2dVar2.n && pzcVar != null && pzcVar.n && pzcVar.getWidth() > 0 && !g2dVar.p.isLayoutRequested()) {
                                    rectF.set(g2dVar.c(pzcVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        g2dVar.u = true;
                                        g2dVar.p.E0.q(true);
                                        t2dVar3.c(t2dVar22);
                                        t2dVar3.setAlpha(f);
                                        t2dVar22.setAlpha(0.0f);
                                        g2dVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - g2dVar.w <= 700 && !g2dVar.s && viewGroup2.isAttachedToWindow()) {
                                g2dVar.h.postOnAnimation(g2dVar.x);
                                return;
                            }
                            g2dVar.u = true;
                            t2dVar3.setAlpha(0.0f);
                            e2dVar2.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        g2dVar.d();
                        return;
                    default:
                        g2dVar.t = true;
                        return;
                }
            }
        });
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(600L);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new yjb(this, (byte) 25));
        animatorSet.playTogether(ofFloat);
        animatorSet.addListener(new f2d(this, b32Var, t2dVar));
        d2dVar.post(r1);
    }

    public final void a(boolean z) {
        if (this.v) {
            return;
        }
        this.v = true;
        c2d c2dVar = this.x;
        d2d d2dVar = this.h;
        d2dVar.removeCallbacks(c2dVar);
        t2d t2dVar = this.i;
        t2dVar.l(null);
        li2 li2Var = this.p;
        if (li2Var != null) {
            li2Var.E0.q(false);
            if (z && this.r >= 1.0f) {
                RectF rectF = this.o;
                if (!rectF.isEmpty() && this.p.isAttachedToWindow() && c.T(this.p.getMessageObject(), this.f)) {
                    float centerY = (((rectF.centerY() - (Math.min(this.n.centerY(), rectF.centerY()) - bm.M(150.0f))) * 2.0f) / 0.6f) / bm.p;
                    qzc qzcVar = this.p.E0;
                    qzcVar.t();
                    pza pzaVar = new pza(new vo4(0.0f));
                    qzcVar.b0 = pzaVar;
                    qza qzaVar = new qza(0.0f);
                    qzaVar.a(0.65f);
                    qzaVar.b(200.0f);
                    pzaVar.m = qzaVar;
                    qzcVar.b0.f(0.001f);
                    qzcVar.b0.a = Math.max(20.0f, Math.min(36.0f, centerY * 0.04f));
                    qzcVar.b0.b(new kzc(qzcVar, (byte) 1));
                    qzcVar.b0.h();
                }
            }
        }
        e2d e2dVar = this.q;
        e2dVar.setPaused(true);
        d2dVar.removeView(e2dVar);
        t2dVar.setPaused(true);
        d2dVar.removeView(t2dVar);
        d2dVar.setClickable(false);
        this.d.setAlpha(this.l);
        b32 b32Var = this.c;
        ViewGroup viewGroup = this.a;
        if (b32Var == null) {
            this.b.setTranslationY(0.0f);
        } else {
            b32Var.V0(1.0f);
            if (z && this.j.d()) {
                gw1 gw1Var = this.e;
                if (gw1Var.getParentLayout() != null) {
                    ViewGroup view = gw1Var.getParentLayout().getView();
                    if (view.isAttachedToWindow()) {
                        int[] iArr = new int[2];
                        int[] iArr2 = new int[2];
                        viewGroup.getLocationOnScreen(iArr);
                        view.getLocationOnScreen(iArr2);
                        viewGroup.removeView(d2dVar);
                        d2dVar.setTranslationX(iArr[0] - iArr2[0]);
                        d2dVar.setTranslationY(iArr[1] - iArr2[1]);
                        view.addView(d2dVar, new ViewGroup.LayoutParams(-1, -1));
                        viewGroup = view;
                    }
                }
            }
        }
        this.g.run();
        bm.g3(new kwc(this, viewGroup, (byte) 15), 650L);
    }

    public final void b(float f, float f2, float f3) {
        float M = bm.M(60.0f);
        d2d d2dVar = this.h;
        float f4 = M / 2.0f;
        t2d t2dVar = this.i;
        t2dVar.setTranslationX((f - d2dVar.getLeft()) - f4);
        t2dVar.setTranslationY((f2 - d2dVar.getTop()) - f4);
        float f5 = f3 / M;
        t2dVar.setScaleX(f5);
        t2dVar.setScaleY(f5);
        float translationX = t2dVar.getTranslationX();
        e2d e2dVar = this.q;
        e2dVar.setTranslationX(translationX);
        e2dVar.setTranslationY(t2dVar.getTranslationY());
        e2dVar.setScaleX(f5);
        e2dVar.setScaleY(f5);
    }

    public final RectF c(pzc pzcVar) {
        b32 b32Var = this.c;
        ViewGroup viewGroup = this.a;
        if (b32Var == null) {
            return j5d.a(pzcVar, viewGroup);
        }
        ViewGroup viewGroup2 = (ViewGroup) pzcVar.getRootView();
        RectF a = j5d.a(pzcVar, viewGroup2);
        int[] iArr = new int[2];
        viewGroup2.getLocationOnScreen(iArr);
        a.offset(iArr[0], iArr[1]);
        viewGroup.getLocationOnScreen(iArr);
        a.offset(-iArr[0], -iArr[1]);
        return a;
    }

    public final void d() {
        e2d e2dVar = this.q;
        if (e2dVar == null) {
            return;
        }
        t2d t2dVar = this.i;
        float flightYaw = t2dVar.getFlightYaw();
        float flightPitch = t2dVar.getFlightPitch();
        if (this.p != null) {
            float g = zu2.g(this.r, 0.55f, 0.45f, 1.0f, 0.0f);
            float z = n4c.z(g, 2.0f, 3.0f, g * g);
            flightYaw += ((float) Math.IEEEremainder(this.p.E0.p() - flightYaw, 6.283185307179586d)) * z;
            flightPitch += ((this.p.E0.k.F * 0.14f) - flightPitch) * z;
        }
        e2dVar.r = flightYaw;
        e2dVar.s = flightPitch;
        e2dVar.w = true;
        e2dVar.x = true;
    }

    public final void e() {
        t2d t2dVar = this.d;
        if (t2dVar.isAttachedToWindow()) {
            View rootView = t2dVar.getRootView();
            ViewGroup viewGroup = this.a;
            if (rootView == viewGroup.getRootView()) {
                b32 b32Var = this.c;
                RectF rectF = this.n;
                if (b32Var == null) {
                    j5d.f(t2dVar, this.b, viewGroup, rectF);
                    return;
                }
                rectF.set(j5d.a(t2dVar, viewGroup));
                rectF.offset(0.0f, -b32Var.E1);
            }
        }
    }
}
