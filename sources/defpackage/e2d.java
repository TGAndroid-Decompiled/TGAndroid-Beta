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
public final class e2d {
    public final ViewGroup a;
    public final View b;
    public final b32 c;
    public final q2d d;
    public final gw1 e;
    public final TL_wallet.walletTransaction f;
    public final Runnable g;
    public final b2d h;
    public final q2d i;
    public final x4d j = new x4d();
    public final PathInterpolator k = new PathInterpolator(0.3f, 0.0f, 0.8f, 0.15f);
    public final float l;
    public final AnimatorSet m;
    public final RectF n;
    public final RectF o;
    public li2 p;
    public final c2d q;
    public float r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public final long w;
    public final a2d x;

    public e2d(ViewGroup viewGroup, View view, q2d q2dVar, gw1 gw1Var, TL_wallet.walletTransaction wallettransaction, Runnable runnable, b32 b32Var) {
        AnimatorSet animatorSet = new AnimatorSet();
        this.m = animatorSet;
        this.o = new RectF();
        this.w = SystemClock.uptimeMillis();
        ?? r1 = new Runnable(this) {
            public final e2d b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                e2d e2dVar = this.b;
                switch (b) {
                    case 0:
                        q2d q2dVar2 = e2dVar.d;
                        float f = e2dVar.l;
                        ViewGroup viewGroup2 = e2dVar.a;
                        c2d c2dVar = e2dVar.q;
                        AnimatorSet animatorSet2 = e2dVar.m;
                        q2d q2dVar3 = e2dVar.i;
                        RectF rectF = e2dVar.o;
                        RectF rectF2 = e2dVar.n;
                        if (!e2dVar.v && !e2dVar.u) {
                            e2dVar.e();
                            e2dVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            li2 L6 = e2dVar.e.L6(e2dVar.f);
                            if (L6 != null && L6.getWidth() > 0) {
                                li2 li2Var = e2dVar.p;
                                if (li2Var != L6) {
                                    if (li2Var != null) {
                                        li2Var.E0.q(false);
                                    }
                                    e2dVar.p = L6;
                                } else {
                                    L6 = li2Var;
                                }
                                nzc nzcVar = L6.E0.m;
                                if (e2dVar.t && c2dVar.n && nzcVar != null && nzcVar.n && nzcVar.getWidth() > 0 && !e2dVar.p.isLayoutRequested()) {
                                    rectF.set(e2dVar.c(nzcVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        e2dVar.u = true;
                                        e2dVar.p.E0.q(true);
                                        q2dVar3.c(q2dVar2);
                                        q2dVar3.setAlpha(f);
                                        q2dVar2.setAlpha(0.0f);
                                        e2dVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - e2dVar.w <= 700 && !e2dVar.s && viewGroup2.isAttachedToWindow()) {
                                e2dVar.h.postOnAnimation(e2dVar.x);
                                return;
                            }
                            e2dVar.u = true;
                            q2dVar3.setAlpha(0.0f);
                            c2dVar.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        e2dVar.d();
                        return;
                    default:
                        e2dVar.t = true;
                        return;
                }
            }
        };
        this.x = r1;
        this.c = b32Var;
        this.a = viewGroup;
        this.b = view;
        this.d = q2dVar;
        this.l = q2dVar.getAlpha();
        this.e = gw1Var;
        this.f = wallettransaction;
        this.g = runnable;
        RectF a = h5d.a(q2dVar, viewGroup);
        this.n = a;
        e();
        b2d b2dVar = new b2d(this, viewGroup.getContext());
        this.h = b2dVar;
        b2dVar.setClipChildren(false);
        b2dVar.setClipToPadding(false);
        b2dVar.setClickable(true);
        q2d q2dVar2 = new q2d(60, viewGroup.getContext(), true);
        this.i = q2dVar2;
        q2dVar2.setContinuousRotation(540.0f);
        q2dVar2.c(q2dVar);
        q2dVar2.setAlpha(0.0f);
        b2dVar.addView(q2dVar2, j3f.e(60, 60, 51));
        c2d c2dVar = new c2d(this, viewGroup.getContext(), new Runnable(this) {
            public final e2d b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                e2d e2dVar = this.b;
                switch (b) {
                    case 0:
                        q2d q2dVar22 = e2dVar.d;
                        float f = e2dVar.l;
                        ViewGroup viewGroup2 = e2dVar.a;
                        c2d c2dVar2 = e2dVar.q;
                        AnimatorSet animatorSet2 = e2dVar.m;
                        q2d q2dVar3 = e2dVar.i;
                        RectF rectF = e2dVar.o;
                        RectF rectF2 = e2dVar.n;
                        if (!e2dVar.v && !e2dVar.u) {
                            e2dVar.e();
                            e2dVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            li2 L6 = e2dVar.e.L6(e2dVar.f);
                            if (L6 != null && L6.getWidth() > 0) {
                                li2 li2Var = e2dVar.p;
                                if (li2Var != L6) {
                                    if (li2Var != null) {
                                        li2Var.E0.q(false);
                                    }
                                    e2dVar.p = L6;
                                } else {
                                    L6 = li2Var;
                                }
                                nzc nzcVar = L6.E0.m;
                                if (e2dVar.t && c2dVar2.n && nzcVar != null && nzcVar.n && nzcVar.getWidth() > 0 && !e2dVar.p.isLayoutRequested()) {
                                    rectF.set(e2dVar.c(nzcVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        e2dVar.u = true;
                                        e2dVar.p.E0.q(true);
                                        q2dVar3.c(q2dVar22);
                                        q2dVar3.setAlpha(f);
                                        q2dVar22.setAlpha(0.0f);
                                        e2dVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - e2dVar.w <= 700 && !e2dVar.s && viewGroup2.isAttachedToWindow()) {
                                e2dVar.h.postOnAnimation(e2dVar.x);
                                return;
                            }
                            e2dVar.u = true;
                            q2dVar3.setAlpha(0.0f);
                            c2dVar2.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        e2dVar.d();
                        return;
                    default:
                        e2dVar.t = true;
                        return;
                }
            }
        });
        this.q = c2dVar;
        c2dVar.setAlpha(0.001f);
        c2dVar.setPaused(false);
        b2dVar.addView(c2dVar, j3f.e(60, 60, 51));
        viewGroup.addView(b2dVar, new ViewGroup.LayoutParams(-1, -1));
        b(a.centerX(), a.centerY(), a.width());
        q2dVar2.l(new Runnable(this) {
            public final e2d b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                e2d e2dVar = this.b;
                switch (b) {
                    case 0:
                        q2d q2dVar22 = e2dVar.d;
                        float f = e2dVar.l;
                        ViewGroup viewGroup2 = e2dVar.a;
                        c2d c2dVar2 = e2dVar.q;
                        AnimatorSet animatorSet2 = e2dVar.m;
                        q2d q2dVar3 = e2dVar.i;
                        RectF rectF = e2dVar.o;
                        RectF rectF2 = e2dVar.n;
                        if (!e2dVar.v && !e2dVar.u) {
                            e2dVar.e();
                            e2dVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            li2 L6 = e2dVar.e.L6(e2dVar.f);
                            if (L6 != null && L6.getWidth() > 0) {
                                li2 li2Var = e2dVar.p;
                                if (li2Var != L6) {
                                    if (li2Var != null) {
                                        li2Var.E0.q(false);
                                    }
                                    e2dVar.p = L6;
                                } else {
                                    L6 = li2Var;
                                }
                                nzc nzcVar = L6.E0.m;
                                if (e2dVar.t && c2dVar2.n && nzcVar != null && nzcVar.n && nzcVar.getWidth() > 0 && !e2dVar.p.isLayoutRequested()) {
                                    rectF.set(e2dVar.c(nzcVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        e2dVar.u = true;
                                        e2dVar.p.E0.q(true);
                                        q2dVar3.c(q2dVar22);
                                        q2dVar3.setAlpha(f);
                                        q2dVar22.setAlpha(0.0f);
                                        e2dVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - e2dVar.w <= 700 && !e2dVar.s && viewGroup2.isAttachedToWindow()) {
                                e2dVar.h.postOnAnimation(e2dVar.x);
                                return;
                            }
                            e2dVar.u = true;
                            q2dVar3.setAlpha(0.0f);
                            c2dVar2.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        e2dVar.d();
                        return;
                    default:
                        e2dVar.t = true;
                        return;
                }
            }
        });
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(600L);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new wjb(this, (byte) 25));
        animatorSet.playTogether(ofFloat);
        animatorSet.addListener(new d2d(this, b32Var, q2dVar));
        b2dVar.post(r1);
    }

    public final void a(boolean z) {
        if (this.v) {
            return;
        }
        this.v = true;
        a2d a2dVar = this.x;
        b2d b2dVar = this.h;
        b2dVar.removeCallbacks(a2dVar);
        q2d q2dVar = this.i;
        q2dVar.l(null);
        li2 li2Var = this.p;
        if (li2Var != null) {
            li2Var.E0.q(false);
            if (z && this.r >= 1.0f) {
                RectF rectF = this.o;
                if (!rectF.isEmpty() && this.p.isAttachedToWindow() && c.T(this.p.getMessageObject(), this.f)) {
                    float centerY = (((rectF.centerY() - (Math.min(this.n.centerY(), rectF.centerY()) - bm.M(150.0f))) * 2.0f) / 0.6f) / bm.p;
                    ozc ozcVar = this.p.E0;
                    ozcVar.t();
                    nza nzaVar = new nza(new vo4(0.0f));
                    ozcVar.b0 = nzaVar;
                    oza ozaVar = new oza(0.0f);
                    ozaVar.a(0.65f);
                    ozaVar.b(200.0f);
                    nzaVar.m = ozaVar;
                    ozcVar.b0.f(0.001f);
                    ozcVar.b0.a = Math.max(20.0f, Math.min(36.0f, centerY * 0.04f));
                    ozcVar.b0.b(new izc(ozcVar, (byte) 1));
                    ozcVar.b0.h();
                }
            }
        }
        c2d c2dVar = this.q;
        c2dVar.setPaused(true);
        b2dVar.removeView(c2dVar);
        q2dVar.setPaused(true);
        b2dVar.removeView(q2dVar);
        b2dVar.setClickable(false);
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
                        viewGroup.removeView(b2dVar);
                        b2dVar.setTranslationX(iArr[0] - iArr2[0]);
                        b2dVar.setTranslationY(iArr[1] - iArr2[1]);
                        view.addView(b2dVar, new ViewGroup.LayoutParams(-1, -1));
                        viewGroup = view;
                    }
                }
            }
        }
        this.g.run();
        bm.g3(new iwc(this, viewGroup, (byte) 15), 650L);
    }

    public final void b(float f, float f2, float f3) {
        float M = bm.M(60.0f);
        b2d b2dVar = this.h;
        float f4 = M / 2.0f;
        q2d q2dVar = this.i;
        q2dVar.setTranslationX((f - b2dVar.getLeft()) - f4);
        q2dVar.setTranslationY((f2 - b2dVar.getTop()) - f4);
        float f5 = f3 / M;
        q2dVar.setScaleX(f5);
        q2dVar.setScaleY(f5);
        float translationX = q2dVar.getTranslationX();
        c2d c2dVar = this.q;
        c2dVar.setTranslationX(translationX);
        c2dVar.setTranslationY(q2dVar.getTranslationY());
        c2dVar.setScaleX(f5);
        c2dVar.setScaleY(f5);
    }

    public final RectF c(nzc nzcVar) {
        b32 b32Var = this.c;
        ViewGroup viewGroup = this.a;
        if (b32Var == null) {
            return h5d.a(nzcVar, viewGroup);
        }
        ViewGroup viewGroup2 = (ViewGroup) nzcVar.getRootView();
        RectF a = h5d.a(nzcVar, viewGroup2);
        int[] iArr = new int[2];
        viewGroup2.getLocationOnScreen(iArr);
        a.offset(iArr[0], iArr[1]);
        viewGroup.getLocationOnScreen(iArr);
        a.offset(-iArr[0], -iArr[1]);
        return a;
    }

    public final void d() {
        c2d c2dVar = this.q;
        if (c2dVar == null) {
            return;
        }
        q2d q2dVar = this.i;
        float flightYaw = q2dVar.getFlightYaw();
        float flightPitch = q2dVar.getFlightPitch();
        if (this.p != null) {
            float g = zu2.g(this.r, 0.55f, 0.45f, 1.0f, 0.0f);
            float z = l4c.z(g, 2.0f, 3.0f, g * g);
            flightYaw += ((float) Math.IEEEremainder(this.p.E0.p() - flightYaw, 6.283185307179586d)) * z;
            flightPitch += ((this.p.E0.k.F * 0.14f) - flightPitch) * z;
        }
        c2dVar.r = flightYaw;
        c2dVar.s = flightPitch;
        c2dVar.w = true;
        c2dVar.x = true;
    }

    public final void e() {
        q2d q2dVar = this.d;
        if (q2dVar.isAttachedToWindow()) {
            View rootView = q2dVar.getRootView();
            ViewGroup viewGroup = this.a;
            if (rootView == viewGroup.getRootView()) {
                b32 b32Var = this.c;
                RectF rectF = this.n;
                if (b32Var == null) {
                    h5d.f(q2dVar, this.b, viewGroup, rectF);
                    return;
                }
                rectF.set(h5d.a(q2dVar, viewGroup));
                rectF.offset(0.0f, -b32Var.E1);
            }
        }
    }
}
