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
public final class n5d {
    public final ViewGroup a;
    public final View b;
    public final u22 c;
    public final y5d d;
    public final zv1 e;
    public final TL_wallet.walletTransaction f;
    public final Runnable g;
    public final k5d h;
    public final y5d i;
    public final g8d j = new g8d();
    public final PathInterpolator k = new PathInterpolator(0.3f, 0.0f, 0.8f, 0.15f);
    public final float l;
    public final AnimatorSet m;
    public final RectF n;
    public final RectF o;
    public li2 p;
    public final l5d q;
    public float r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public final long w;
    public final j5d x;

    public n5d(ViewGroup viewGroup, View view, y5d y5dVar, zv1 zv1Var, TL_wallet.walletTransaction wallettransaction, Runnable runnable, u22 u22Var) {
        AnimatorSet animatorSet = new AnimatorSet();
        this.m = animatorSet;
        this.o = new RectF();
        this.w = SystemClock.uptimeMillis();
        ?? r1 = new Runnable(this) {
            public final n5d b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                n5d n5dVar = this.b;
                switch (b) {
                    case 0:
                        y5d y5dVar2 = n5dVar.d;
                        float f = n5dVar.l;
                        ViewGroup viewGroup2 = n5dVar.a;
                        l5d l5dVar = n5dVar.q;
                        AnimatorSet animatorSet2 = n5dVar.m;
                        y5d y5dVar3 = n5dVar.i;
                        RectF rectF = n5dVar.o;
                        RectF rectF2 = n5dVar.n;
                        if (!n5dVar.v && !n5dVar.u) {
                            n5dVar.e();
                            n5dVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            li2 L6 = n5dVar.e.L6(n5dVar.f);
                            if (L6 != null && L6.getWidth() > 0) {
                                li2 li2Var = n5dVar.p;
                                if (li2Var != L6) {
                                    if (li2Var != null) {
                                        li2Var.E0.q(false);
                                    }
                                    n5dVar.p = L6;
                                } else {
                                    L6 = li2Var;
                                }
                                w2d w2dVar = L6.E0.m;
                                if (n5dVar.t && l5dVar.n && w2dVar != null && w2dVar.n && w2dVar.getWidth() > 0 && !n5dVar.p.isLayoutRequested()) {
                                    rectF.set(n5dVar.c(w2dVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        n5dVar.u = true;
                                        n5dVar.p.E0.q(true);
                                        y5dVar3.c(y5dVar2);
                                        y5dVar3.setAlpha(f);
                                        y5dVar2.setAlpha(0.0f);
                                        n5dVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - n5dVar.w <= 700 && !n5dVar.s && viewGroup2.isAttachedToWindow()) {
                                n5dVar.h.postOnAnimation(n5dVar.x);
                                return;
                            }
                            n5dVar.u = true;
                            y5dVar3.setAlpha(0.0f);
                            l5dVar.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        n5dVar.d();
                        return;
                    default:
                        n5dVar.t = true;
                        return;
                }
            }
        };
        this.x = r1;
        this.c = u22Var;
        this.a = viewGroup;
        this.b = view;
        this.d = y5dVar;
        this.l = y5dVar.getAlpha();
        this.e = zv1Var;
        this.f = wallettransaction;
        this.g = runnable;
        RectF a = q8d.a(y5dVar, viewGroup);
        this.n = a;
        e();
        k5d k5dVar = new k5d(this, viewGroup.getContext());
        this.h = k5dVar;
        k5dVar.setClipChildren(false);
        k5dVar.setClipToPadding(false);
        k5dVar.setClickable(true);
        y5d y5dVar2 = new y5d(60, viewGroup.getContext(), true);
        this.i = y5dVar2;
        y5dVar2.setContinuousRotation(540.0f);
        y5dVar2.c(y5dVar);
        y5dVar2.setAlpha(0.0f);
        k5dVar.addView(y5dVar2, o6f.e(60, 60, 51));
        l5d l5dVar = new l5d(this, viewGroup.getContext(), new Runnable(this) {
            public final n5d b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                n5d n5dVar = this.b;
                switch (b) {
                    case 0:
                        y5d y5dVar22 = n5dVar.d;
                        float f = n5dVar.l;
                        ViewGroup viewGroup2 = n5dVar.a;
                        l5d l5dVar2 = n5dVar.q;
                        AnimatorSet animatorSet2 = n5dVar.m;
                        y5d y5dVar3 = n5dVar.i;
                        RectF rectF = n5dVar.o;
                        RectF rectF2 = n5dVar.n;
                        if (!n5dVar.v && !n5dVar.u) {
                            n5dVar.e();
                            n5dVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            li2 L6 = n5dVar.e.L6(n5dVar.f);
                            if (L6 != null && L6.getWidth() > 0) {
                                li2 li2Var = n5dVar.p;
                                if (li2Var != L6) {
                                    if (li2Var != null) {
                                        li2Var.E0.q(false);
                                    }
                                    n5dVar.p = L6;
                                } else {
                                    L6 = li2Var;
                                }
                                w2d w2dVar = L6.E0.m;
                                if (n5dVar.t && l5dVar2.n && w2dVar != null && w2dVar.n && w2dVar.getWidth() > 0 && !n5dVar.p.isLayoutRequested()) {
                                    rectF.set(n5dVar.c(w2dVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        n5dVar.u = true;
                                        n5dVar.p.E0.q(true);
                                        y5dVar3.c(y5dVar22);
                                        y5dVar3.setAlpha(f);
                                        y5dVar22.setAlpha(0.0f);
                                        n5dVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - n5dVar.w <= 700 && !n5dVar.s && viewGroup2.isAttachedToWindow()) {
                                n5dVar.h.postOnAnimation(n5dVar.x);
                                return;
                            }
                            n5dVar.u = true;
                            y5dVar3.setAlpha(0.0f);
                            l5dVar2.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        n5dVar.d();
                        return;
                    default:
                        n5dVar.t = true;
                        return;
                }
            }
        });
        this.q = l5dVar;
        l5dVar.setAlpha(0.001f);
        l5dVar.setPaused(false);
        k5dVar.addView(l5dVar, o6f.e(60, 60, 51));
        viewGroup.addView(k5dVar, new ViewGroup.LayoutParams(-1, -1));
        b(a.centerX(), a.centerY(), a.width());
        y5dVar2.l(new Runnable(this) {
            public final n5d b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                n5d n5dVar = this.b;
                switch (b) {
                    case 0:
                        y5d y5dVar22 = n5dVar.d;
                        float f = n5dVar.l;
                        ViewGroup viewGroup2 = n5dVar.a;
                        l5d l5dVar2 = n5dVar.q;
                        AnimatorSet animatorSet2 = n5dVar.m;
                        y5d y5dVar3 = n5dVar.i;
                        RectF rectF = n5dVar.o;
                        RectF rectF2 = n5dVar.n;
                        if (!n5dVar.v && !n5dVar.u) {
                            n5dVar.e();
                            n5dVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            li2 L6 = n5dVar.e.L6(n5dVar.f);
                            if (L6 != null && L6.getWidth() > 0) {
                                li2 li2Var = n5dVar.p;
                                if (li2Var != L6) {
                                    if (li2Var != null) {
                                        li2Var.E0.q(false);
                                    }
                                    n5dVar.p = L6;
                                } else {
                                    L6 = li2Var;
                                }
                                w2d w2dVar = L6.E0.m;
                                if (n5dVar.t && l5dVar2.n && w2dVar != null && w2dVar.n && w2dVar.getWidth() > 0 && !n5dVar.p.isLayoutRequested()) {
                                    rectF.set(n5dVar.c(w2dVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        n5dVar.u = true;
                                        n5dVar.p.E0.q(true);
                                        y5dVar3.c(y5dVar22);
                                        y5dVar3.setAlpha(f);
                                        y5dVar22.setAlpha(0.0f);
                                        n5dVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - n5dVar.w <= 700 && !n5dVar.s && viewGroup2.isAttachedToWindow()) {
                                n5dVar.h.postOnAnimation(n5dVar.x);
                                return;
                            }
                            n5dVar.u = true;
                            y5dVar3.setAlpha(0.0f);
                            l5dVar2.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        n5dVar.d();
                        return;
                    default:
                        n5dVar.t = true;
                        return;
                }
            }
        });
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(600L);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new wlb(this, (byte) 25));
        animatorSet.playTogether(ofFloat);
        animatorSet.addListener(new m5d(this, u22Var, y5dVar));
        k5dVar.post(r1);
    }

    public final void a(boolean z) {
        if (this.v) {
            return;
        }
        this.v = true;
        j5d j5dVar = this.x;
        k5d k5dVar = this.h;
        k5dVar.removeCallbacks(j5dVar);
        y5d y5dVar = this.i;
        y5dVar.l(null);
        li2 li2Var = this.p;
        if (li2Var != null) {
            li2Var.E0.q(false);
            if (z && this.r >= 1.0f) {
                RectF rectF = this.o;
                if (!rectF.isEmpty() && this.p.isAttachedToWindow() && c.W(this.p.getMessageObject(), this.f)) {
                    float centerY = (((rectF.centerY() - (Math.min(this.n.centerY(), rectF.centerY()) - bm.M(150.0f))) * 2.0f) / 0.6f) / bm.p;
                    x2d x2dVar = this.p.E0;
                    x2dVar.t();
                    l1b l1bVar = new l1b(new to4(0.0f));
                    x2dVar.b0 = l1bVar;
                    m1b m1bVar = new m1b(0.0f);
                    m1bVar.a(0.65f);
                    m1bVar.b(200.0f);
                    l1bVar.m = m1bVar;
                    x2dVar.b0.f(0.001f);
                    x2dVar.b0.a = Math.max(20.0f, Math.min(36.0f, centerY * 0.04f));
                    x2dVar.b0.b(new r2d(x2dVar, (byte) 1));
                    x2dVar.b0.h();
                }
            }
        }
        l5d l5dVar = this.q;
        l5dVar.setPaused(true);
        k5dVar.removeView(l5dVar);
        y5dVar.setPaused(true);
        k5dVar.removeView(y5dVar);
        k5dVar.setClickable(false);
        this.d.setAlpha(this.l);
        u22 u22Var = this.c;
        ViewGroup viewGroup = this.a;
        if (u22Var == null) {
            this.b.setTranslationY(0.0f);
        } else {
            u22Var.V0(1.0f);
            if (z && this.j.d()) {
                zv1 zv1Var = this.e;
                if (zv1Var.getParentLayout() != null) {
                    ViewGroup view = zv1Var.getParentLayout().getView();
                    if (view.isAttachedToWindow()) {
                        int[] iArr = new int[2];
                        int[] iArr2 = new int[2];
                        viewGroup.getLocationOnScreen(iArr);
                        view.getLocationOnScreen(iArr2);
                        viewGroup.removeView(k5dVar);
                        k5dVar.setTranslationX(iArr[0] - iArr2[0]);
                        k5dVar.setTranslationY(iArr[1] - iArr2[1]);
                        view.addView(k5dVar, new ViewGroup.LayoutParams(-1, -1));
                        viewGroup = view;
                    }
                }
            }
        }
        this.g.run();
        bm.h3(new c5d(this, viewGroup, (byte) 1), 650L);
    }

    public final void b(float f, float f2, float f3) {
        float M = bm.M(60.0f);
        k5d k5dVar = this.h;
        float f4 = M / 2.0f;
        y5d y5dVar = this.i;
        y5dVar.setTranslationX((f - k5dVar.getLeft()) - f4);
        y5dVar.setTranslationY((f2 - k5dVar.getTop()) - f4);
        float f5 = f3 / M;
        y5dVar.setScaleX(f5);
        y5dVar.setScaleY(f5);
        float translationX = y5dVar.getTranslationX();
        l5d l5dVar = this.q;
        l5dVar.setTranslationX(translationX);
        l5dVar.setTranslationY(y5dVar.getTranslationY());
        l5dVar.setScaleX(f5);
        l5dVar.setScaleY(f5);
    }

    public final RectF c(w2d w2dVar) {
        u22 u22Var = this.c;
        ViewGroup viewGroup = this.a;
        if (u22Var == null) {
            return q8d.a(w2dVar, viewGroup);
        }
        ViewGroup viewGroup2 = (ViewGroup) w2dVar.getRootView();
        RectF a = q8d.a(w2dVar, viewGroup2);
        int[] iArr = new int[2];
        viewGroup2.getLocationOnScreen(iArr);
        a.offset(iArr[0], iArr[1]);
        viewGroup.getLocationOnScreen(iArr);
        a.offset(-iArr[0], -iArr[1]);
        return a;
    }

    public final void d() {
        l5d l5dVar = this.q;
        if (l5dVar == null) {
            return;
        }
        y5d y5dVar = this.i;
        float flightYaw = y5dVar.getFlightYaw();
        float flightPitch = y5dVar.getFlightPitch();
        if (this.p != null) {
            float g = xu2.g(this.r, 0.55f, 0.45f, 1.0f, 0.0f);
            float B = m0c.B(g, 2.0f, 3.0f, g * g);
            flightYaw += ((float) Math.IEEEremainder(this.p.E0.p() - flightYaw, 6.283185307179586d)) * B;
            flightPitch += ((this.p.E0.k.F * 0.14f) - flightPitch) * B;
        }
        l5dVar.r = flightYaw;
        l5dVar.s = flightPitch;
        l5dVar.w = true;
        l5dVar.x = true;
    }

    public final void e() {
        y5d y5dVar = this.d;
        if (y5dVar.isAttachedToWindow()) {
            View rootView = y5dVar.getRootView();
            ViewGroup viewGroup = this.a;
            if (rootView == viewGroup.getRootView()) {
                u22 u22Var = this.c;
                RectF rectF = this.n;
                if (u22Var == null) {
                    q8d.f(y5dVar, this.b, viewGroup, rectF);
                    return;
                }
                rectF.set(q8d.a(y5dVar, viewGroup));
                rectF.offset(0.0f, -u22Var.E1);
            }
        }
    }
}
