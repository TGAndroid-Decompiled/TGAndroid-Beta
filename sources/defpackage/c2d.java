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
public final class c2d {
    public final ViewGroup a;
    public final View b;
    public final b32 c;
    public final o2d d;
    public final gw1 e;
    public final TL_wallet.walletTransaction f;
    public final Runnable g;
    public final z1d h;
    public final o2d i;
    public final v4d j = new v4d();
    public final PathInterpolator k = new PathInterpolator(0.3f, 0.0f, 0.8f, 0.15f);
    public final float l;
    public final AnimatorSet m;
    public final RectF n;
    public final RectF o;
    public li2 p;
    public final a2d q;
    public float r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public final long w;
    public final y1d x;

    public c2d(ViewGroup viewGroup, View view, o2d o2dVar, gw1 gw1Var, TL_wallet.walletTransaction wallettransaction, Runnable runnable, b32 b32Var) {
        AnimatorSet animatorSet = new AnimatorSet();
        this.m = animatorSet;
        this.o = new RectF();
        this.w = SystemClock.uptimeMillis();
        ?? r1 = new Runnable(this) {
            public final c2d b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                c2d c2dVar = this.b;
                switch (b) {
                    case 0:
                        o2d o2dVar2 = c2dVar.d;
                        float f = c2dVar.l;
                        ViewGroup viewGroup2 = c2dVar.a;
                        a2d a2dVar = c2dVar.q;
                        AnimatorSet animatorSet2 = c2dVar.m;
                        o2d o2dVar3 = c2dVar.i;
                        RectF rectF = c2dVar.o;
                        RectF rectF2 = c2dVar.n;
                        if (!c2dVar.v && !c2dVar.u) {
                            c2dVar.e();
                            c2dVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            li2 L6 = c2dVar.e.L6(c2dVar.f);
                            if (L6 != null && L6.getWidth() > 0) {
                                li2 li2Var = c2dVar.p;
                                if (li2Var != L6) {
                                    if (li2Var != null) {
                                        li2Var.E0.q(false);
                                    }
                                    c2dVar.p = L6;
                                } else {
                                    L6 = li2Var;
                                }
                                lzc lzcVar = L6.E0.m;
                                if (c2dVar.t && a2dVar.n && lzcVar != null && lzcVar.n && lzcVar.getWidth() > 0 && !c2dVar.p.isLayoutRequested()) {
                                    rectF.set(c2dVar.c(lzcVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        c2dVar.u = true;
                                        c2dVar.p.E0.q(true);
                                        o2dVar3.c(o2dVar2);
                                        o2dVar3.setAlpha(f);
                                        o2dVar2.setAlpha(0.0f);
                                        c2dVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - c2dVar.w <= 700 && !c2dVar.s && viewGroup2.isAttachedToWindow()) {
                                c2dVar.h.postOnAnimation(c2dVar.x);
                                return;
                            }
                            c2dVar.u = true;
                            o2dVar3.setAlpha(0.0f);
                            a2dVar.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        c2dVar.d();
                        return;
                    default:
                        c2dVar.t = true;
                        return;
                }
            }
        };
        this.x = r1;
        this.c = b32Var;
        this.a = viewGroup;
        this.b = view;
        this.d = o2dVar;
        this.l = o2dVar.getAlpha();
        this.e = gw1Var;
        this.f = wallettransaction;
        this.g = runnable;
        RectF a = f5d.a(o2dVar, viewGroup);
        this.n = a;
        e();
        z1d z1dVar = new z1d(this, viewGroup.getContext());
        this.h = z1dVar;
        z1dVar.setClipChildren(false);
        z1dVar.setClipToPadding(false);
        z1dVar.setClickable(true);
        o2d o2dVar2 = new o2d(60, viewGroup.getContext(), true);
        this.i = o2dVar2;
        o2dVar2.setContinuousRotation(540.0f);
        o2dVar2.c(o2dVar);
        o2dVar2.setAlpha(0.0f);
        z1dVar.addView(o2dVar2, h3f.e(60, 60, 51));
        a2d a2dVar = new a2d(this, viewGroup.getContext(), new Runnable(this) {
            public final c2d b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                c2d c2dVar = this.b;
                switch (b) {
                    case 0:
                        o2d o2dVar22 = c2dVar.d;
                        float f = c2dVar.l;
                        ViewGroup viewGroup2 = c2dVar.a;
                        a2d a2dVar2 = c2dVar.q;
                        AnimatorSet animatorSet2 = c2dVar.m;
                        o2d o2dVar3 = c2dVar.i;
                        RectF rectF = c2dVar.o;
                        RectF rectF2 = c2dVar.n;
                        if (!c2dVar.v && !c2dVar.u) {
                            c2dVar.e();
                            c2dVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            li2 L6 = c2dVar.e.L6(c2dVar.f);
                            if (L6 != null && L6.getWidth() > 0) {
                                li2 li2Var = c2dVar.p;
                                if (li2Var != L6) {
                                    if (li2Var != null) {
                                        li2Var.E0.q(false);
                                    }
                                    c2dVar.p = L6;
                                } else {
                                    L6 = li2Var;
                                }
                                lzc lzcVar = L6.E0.m;
                                if (c2dVar.t && a2dVar2.n && lzcVar != null && lzcVar.n && lzcVar.getWidth() > 0 && !c2dVar.p.isLayoutRequested()) {
                                    rectF.set(c2dVar.c(lzcVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        c2dVar.u = true;
                                        c2dVar.p.E0.q(true);
                                        o2dVar3.c(o2dVar22);
                                        o2dVar3.setAlpha(f);
                                        o2dVar22.setAlpha(0.0f);
                                        c2dVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - c2dVar.w <= 700 && !c2dVar.s && viewGroup2.isAttachedToWindow()) {
                                c2dVar.h.postOnAnimation(c2dVar.x);
                                return;
                            }
                            c2dVar.u = true;
                            o2dVar3.setAlpha(0.0f);
                            a2dVar2.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        c2dVar.d();
                        return;
                    default:
                        c2dVar.t = true;
                        return;
                }
            }
        });
        this.q = a2dVar;
        a2dVar.setAlpha(0.001f);
        a2dVar.setPaused(false);
        z1dVar.addView(a2dVar, h3f.e(60, 60, 51));
        viewGroup.addView(z1dVar, new ViewGroup.LayoutParams(-1, -1));
        b(a.centerX(), a.centerY(), a.width());
        o2dVar2.l(new Runnable(this) {
            public final c2d b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                c2d c2dVar = this.b;
                switch (b) {
                    case 0:
                        o2d o2dVar22 = c2dVar.d;
                        float f = c2dVar.l;
                        ViewGroup viewGroup2 = c2dVar.a;
                        a2d a2dVar2 = c2dVar.q;
                        AnimatorSet animatorSet2 = c2dVar.m;
                        o2d o2dVar3 = c2dVar.i;
                        RectF rectF = c2dVar.o;
                        RectF rectF2 = c2dVar.n;
                        if (!c2dVar.v && !c2dVar.u) {
                            c2dVar.e();
                            c2dVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            li2 L6 = c2dVar.e.L6(c2dVar.f);
                            if (L6 != null && L6.getWidth() > 0) {
                                li2 li2Var = c2dVar.p;
                                if (li2Var != L6) {
                                    if (li2Var != null) {
                                        li2Var.E0.q(false);
                                    }
                                    c2dVar.p = L6;
                                } else {
                                    L6 = li2Var;
                                }
                                lzc lzcVar = L6.E0.m;
                                if (c2dVar.t && a2dVar2.n && lzcVar != null && lzcVar.n && lzcVar.getWidth() > 0 && !c2dVar.p.isLayoutRequested()) {
                                    rectF.set(c2dVar.c(lzcVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        c2dVar.u = true;
                                        c2dVar.p.E0.q(true);
                                        o2dVar3.c(o2dVar22);
                                        o2dVar3.setAlpha(f);
                                        o2dVar22.setAlpha(0.0f);
                                        c2dVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - c2dVar.w <= 700 && !c2dVar.s && viewGroup2.isAttachedToWindow()) {
                                c2dVar.h.postOnAnimation(c2dVar.x);
                                return;
                            }
                            c2dVar.u = true;
                            o2dVar3.setAlpha(0.0f);
                            a2dVar2.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        c2dVar.d();
                        return;
                    default:
                        c2dVar.t = true;
                        return;
                }
            }
        });
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(600L);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new tjb(this, (byte) 25));
        animatorSet.playTogether(ofFloat);
        animatorSet.addListener(new b2d(this, b32Var, o2dVar));
        z1dVar.post(r1);
    }

    public final void a(boolean z) {
        if (this.v) {
            return;
        }
        this.v = true;
        y1d y1dVar = this.x;
        z1d z1dVar = this.h;
        z1dVar.removeCallbacks(y1dVar);
        o2d o2dVar = this.i;
        o2dVar.l(null);
        li2 li2Var = this.p;
        if (li2Var != null) {
            li2Var.E0.q(false);
            if (z && this.r >= 1.0f) {
                RectF rectF = this.o;
                if (!rectF.isEmpty() && this.p.isAttachedToWindow() && c.T(this.p.getMessageObject(), this.f)) {
                    float centerY = (((rectF.centerY() - (Math.min(this.n.centerY(), rectF.centerY()) - bm.M(150.0f))) * 2.0f) / 0.6f) / bm.p;
                    mzc mzcVar = this.p.E0;
                    mzcVar.t();
                    mza mzaVar = new mza(new uo4(0.0f));
                    mzcVar.b0 = mzaVar;
                    nza nzaVar = new nza(0.0f);
                    nzaVar.a(0.65f);
                    nzaVar.b(200.0f);
                    mzaVar.m = nzaVar;
                    mzcVar.b0.f(0.001f);
                    mzcVar.b0.a = Math.max(20.0f, Math.min(36.0f, centerY * 0.04f));
                    mzcVar.b0.b(new gzc(mzcVar, (byte) 1));
                    mzcVar.b0.h();
                }
            }
        }
        a2d a2dVar = this.q;
        a2dVar.setPaused(true);
        z1dVar.removeView(a2dVar);
        o2dVar.setPaused(true);
        z1dVar.removeView(o2dVar);
        z1dVar.setClickable(false);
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
                        viewGroup.removeView(z1dVar);
                        z1dVar.setTranslationX(iArr[0] - iArr2[0]);
                        z1dVar.setTranslationY(iArr[1] - iArr2[1]);
                        view.addView(z1dVar, new ViewGroup.LayoutParams(-1, -1));
                        viewGroup = view;
                    }
                }
            }
        }
        this.g.run();
        bm.g3(new xxc(this, viewGroup, (byte) 14), 650L);
    }

    public final void b(float f, float f2, float f3) {
        float M = bm.M(60.0f);
        z1d z1dVar = this.h;
        float f4 = M / 2.0f;
        o2d o2dVar = this.i;
        o2dVar.setTranslationX((f - z1dVar.getLeft()) - f4);
        o2dVar.setTranslationY((f2 - z1dVar.getTop()) - f4);
        float f5 = f3 / M;
        o2dVar.setScaleX(f5);
        o2dVar.setScaleY(f5);
        float translationX = o2dVar.getTranslationX();
        a2d a2dVar = this.q;
        a2dVar.setTranslationX(translationX);
        a2dVar.setTranslationY(o2dVar.getTranslationY());
        a2dVar.setScaleX(f5);
        a2dVar.setScaleY(f5);
    }

    public final RectF c(lzc lzcVar) {
        b32 b32Var = this.c;
        ViewGroup viewGroup = this.a;
        if (b32Var == null) {
            return f5d.a(lzcVar, viewGroup);
        }
        ViewGroup viewGroup2 = (ViewGroup) lzcVar.getRootView();
        RectF a = f5d.a(lzcVar, viewGroup2);
        int[] iArr = new int[2];
        viewGroup2.getLocationOnScreen(iArr);
        a.offset(iArr[0], iArr[1]);
        viewGroup.getLocationOnScreen(iArr);
        a.offset(-iArr[0], -iArr[1]);
        return a;
    }

    public final void d() {
        a2d a2dVar = this.q;
        if (a2dVar == null) {
            return;
        }
        o2d o2dVar = this.i;
        float flightYaw = o2dVar.getFlightYaw();
        float flightPitch = o2dVar.getFlightPitch();
        if (this.p != null) {
            float g = zu2.g(this.r, 0.55f, 0.45f, 1.0f, 0.0f);
            float z = j4c.z(g, 2.0f, 3.0f, g * g);
            flightYaw += ((float) Math.IEEEremainder(this.p.E0.p() - flightYaw, 6.283185307179586d)) * z;
            flightPitch += ((this.p.E0.k.F * 0.14f) - flightPitch) * z;
        }
        a2dVar.r = flightYaw;
        a2dVar.s = flightPitch;
        a2dVar.w = true;
        a2dVar.x = true;
    }

    public final void e() {
        o2d o2dVar = this.d;
        if (o2dVar.isAttachedToWindow()) {
            View rootView = o2dVar.getRootView();
            ViewGroup viewGroup = this.a;
            if (rootView == viewGroup.getRootView()) {
                b32 b32Var = this.c;
                RectF rectF = this.n;
                if (b32Var == null) {
                    f5d.f(o2dVar, this.b, viewGroup, rectF);
                    return;
                }
                rectF.set(f5d.a(o2dVar, viewGroup));
                rectF.offset(0.0f, -b32Var.E1);
            }
        }
    }
}
