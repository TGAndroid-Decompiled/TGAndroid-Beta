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
public final class t1d {
    public final ViewGroup a;
    public final View b;
    public final b32 c;
    public final f2d d;
    public final gw1 e;
    public final TL_wallet.walletTransaction f;
    public final Runnable g;
    public final q1d h;
    public final f2d i;
    public final l4d j = new l4d();
    public final PathInterpolator k = new PathInterpolator(0.3f, 0.0f, 0.8f, 0.15f);
    public final float l;
    public final AnimatorSet m;
    public final RectF n;
    public final RectF o;
    public li2 p;
    public final r1d q;
    public float r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public final long w;
    public final p1d x;

    public t1d(ViewGroup viewGroup, View view, f2d f2dVar, gw1 gw1Var, TL_wallet.walletTransaction wallettransaction, Runnable runnable, b32 b32Var) {
        AnimatorSet animatorSet = new AnimatorSet();
        this.m = animatorSet;
        this.o = new RectF();
        this.w = SystemClock.uptimeMillis();
        ?? r1 = new Runnable(this) {
            public final t1d b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                t1d t1dVar = this.b;
                switch (b) {
                    case 0:
                        f2d f2dVar2 = t1dVar.d;
                        float f = t1dVar.l;
                        ViewGroup viewGroup2 = t1dVar.a;
                        r1d r1dVar = t1dVar.q;
                        AnimatorSet animatorSet2 = t1dVar.m;
                        f2d f2dVar3 = t1dVar.i;
                        RectF rectF = t1dVar.o;
                        RectF rectF2 = t1dVar.n;
                        if (!t1dVar.v && !t1dVar.u) {
                            t1dVar.e();
                            t1dVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            li2 L6 = t1dVar.e.L6(t1dVar.f);
                            if (L6 != null && L6.getWidth() > 0) {
                                li2 li2Var = t1dVar.p;
                                if (li2Var != L6) {
                                    if (li2Var != null) {
                                        li2Var.E0.q(false);
                                    }
                                    t1dVar.p = L6;
                                } else {
                                    L6 = li2Var;
                                }
                                czc czcVar = L6.E0.m;
                                if (t1dVar.t && r1dVar.n && czcVar != null && czcVar.n && czcVar.getWidth() > 0 && !t1dVar.p.isLayoutRequested()) {
                                    rectF.set(t1dVar.c(czcVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        t1dVar.u = true;
                                        t1dVar.p.E0.q(true);
                                        f2dVar3.c(f2dVar2);
                                        f2dVar3.setAlpha(f);
                                        f2dVar2.setAlpha(0.0f);
                                        t1dVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - t1dVar.w <= 700 && !t1dVar.s && viewGroup2.isAttachedToWindow()) {
                                t1dVar.h.postOnAnimation(t1dVar.x);
                                return;
                            }
                            t1dVar.u = true;
                            f2dVar3.setAlpha(0.0f);
                            r1dVar.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        t1dVar.d();
                        return;
                    default:
                        t1dVar.t = true;
                        return;
                }
            }
        };
        this.x = r1;
        this.c = b32Var;
        this.a = viewGroup;
        this.b = view;
        this.d = f2dVar;
        this.l = f2dVar.getAlpha();
        this.e = gw1Var;
        this.f = wallettransaction;
        this.g = runnable;
        RectF a = v4d.a(f2dVar, viewGroup);
        this.n = a;
        e();
        q1d q1dVar = new q1d(this, viewGroup.getContext());
        this.h = q1dVar;
        q1dVar.setClipChildren(false);
        q1dVar.setClipToPadding(false);
        q1dVar.setClickable(true);
        f2d f2dVar2 = new f2d(60, viewGroup.getContext(), true);
        this.i = f2dVar2;
        f2dVar2.setContinuousRotation(540.0f);
        f2dVar2.c(f2dVar);
        f2dVar2.setAlpha(0.0f);
        q1dVar.addView(f2dVar2, x2f.e(60, 60, 51));
        r1d r1dVar = new r1d(this, viewGroup.getContext(), new Runnable(this) {
            public final t1d b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                t1d t1dVar = this.b;
                switch (b) {
                    case 0:
                        f2d f2dVar22 = t1dVar.d;
                        float f = t1dVar.l;
                        ViewGroup viewGroup2 = t1dVar.a;
                        r1d r1dVar2 = t1dVar.q;
                        AnimatorSet animatorSet2 = t1dVar.m;
                        f2d f2dVar3 = t1dVar.i;
                        RectF rectF = t1dVar.o;
                        RectF rectF2 = t1dVar.n;
                        if (!t1dVar.v && !t1dVar.u) {
                            t1dVar.e();
                            t1dVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            li2 L6 = t1dVar.e.L6(t1dVar.f);
                            if (L6 != null && L6.getWidth() > 0) {
                                li2 li2Var = t1dVar.p;
                                if (li2Var != L6) {
                                    if (li2Var != null) {
                                        li2Var.E0.q(false);
                                    }
                                    t1dVar.p = L6;
                                } else {
                                    L6 = li2Var;
                                }
                                czc czcVar = L6.E0.m;
                                if (t1dVar.t && r1dVar2.n && czcVar != null && czcVar.n && czcVar.getWidth() > 0 && !t1dVar.p.isLayoutRequested()) {
                                    rectF.set(t1dVar.c(czcVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        t1dVar.u = true;
                                        t1dVar.p.E0.q(true);
                                        f2dVar3.c(f2dVar22);
                                        f2dVar3.setAlpha(f);
                                        f2dVar22.setAlpha(0.0f);
                                        t1dVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - t1dVar.w <= 700 && !t1dVar.s && viewGroup2.isAttachedToWindow()) {
                                t1dVar.h.postOnAnimation(t1dVar.x);
                                return;
                            }
                            t1dVar.u = true;
                            f2dVar3.setAlpha(0.0f);
                            r1dVar2.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        t1dVar.d();
                        return;
                    default:
                        t1dVar.t = true;
                        return;
                }
            }
        });
        this.q = r1dVar;
        r1dVar.setAlpha(0.001f);
        r1dVar.setPaused(false);
        q1dVar.addView(r1dVar, x2f.e(60, 60, 51));
        viewGroup.addView(q1dVar, new ViewGroup.LayoutParams(-1, -1));
        b(a.centerX(), a.centerY(), a.width());
        f2dVar2.l(new Runnable(this) {
            public final t1d b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                t1d t1dVar = this.b;
                switch (b) {
                    case 0:
                        f2d f2dVar22 = t1dVar.d;
                        float f = t1dVar.l;
                        ViewGroup viewGroup2 = t1dVar.a;
                        r1d r1dVar2 = t1dVar.q;
                        AnimatorSet animatorSet2 = t1dVar.m;
                        f2d f2dVar3 = t1dVar.i;
                        RectF rectF = t1dVar.o;
                        RectF rectF2 = t1dVar.n;
                        if (!t1dVar.v && !t1dVar.u) {
                            t1dVar.e();
                            t1dVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            li2 L6 = t1dVar.e.L6(t1dVar.f);
                            if (L6 != null && L6.getWidth() > 0) {
                                li2 li2Var = t1dVar.p;
                                if (li2Var != L6) {
                                    if (li2Var != null) {
                                        li2Var.E0.q(false);
                                    }
                                    t1dVar.p = L6;
                                } else {
                                    L6 = li2Var;
                                }
                                czc czcVar = L6.E0.m;
                                if (t1dVar.t && r1dVar2.n && czcVar != null && czcVar.n && czcVar.getWidth() > 0 && !t1dVar.p.isLayoutRequested()) {
                                    rectF.set(t1dVar.c(czcVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        t1dVar.u = true;
                                        t1dVar.p.E0.q(true);
                                        f2dVar3.c(f2dVar22);
                                        f2dVar3.setAlpha(f);
                                        f2dVar22.setAlpha(0.0f);
                                        t1dVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - t1dVar.w <= 700 && !t1dVar.s && viewGroup2.isAttachedToWindow()) {
                                t1dVar.h.postOnAnimation(t1dVar.x);
                                return;
                            }
                            t1dVar.u = true;
                            f2dVar3.setAlpha(0.0f);
                            r1dVar2.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        t1dVar.d();
                        return;
                    default:
                        t1dVar.t = true;
                        return;
                }
            }
        });
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(600L);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new mjb(this, (byte) 25));
        animatorSet.playTogether(ofFloat);
        animatorSet.addListener(new s1d(this, b32Var, f2dVar));
        q1dVar.post(r1);
    }

    public final void a(boolean z) {
        if (this.v) {
            return;
        }
        this.v = true;
        p1d p1dVar = this.x;
        q1d q1dVar = this.h;
        q1dVar.removeCallbacks(p1dVar);
        f2d f2dVar = this.i;
        f2dVar.l(null);
        li2 li2Var = this.p;
        if (li2Var != null) {
            li2Var.E0.q(false);
            if (z && this.r >= 1.0f) {
                RectF rectF = this.o;
                if (!rectF.isEmpty() && this.p.isAttachedToWindow() && c.T(this.p.getMessageObject(), this.f)) {
                    float centerY = (((rectF.centerY() - (Math.min(this.n.centerY(), rectF.centerY()) - bm.M(150.0f))) * 2.0f) / 0.6f) / bm.p;
                    dzc dzcVar = this.p.E0;
                    dzcVar.t();
                    jza jzaVar = new jza(new so4(0.0f));
                    dzcVar.b0 = jzaVar;
                    kza kzaVar = new kza(0.0f);
                    kzaVar.a(0.65f);
                    kzaVar.b(200.0f);
                    jzaVar.m = kzaVar;
                    dzcVar.b0.f(0.001f);
                    dzcVar.b0.a = Math.max(20.0f, Math.min(36.0f, centerY * 0.04f));
                    dzcVar.b0.b(new xyc(dzcVar, (byte) 1));
                    dzcVar.b0.h();
                }
            }
        }
        r1d r1dVar = this.q;
        r1dVar.setPaused(true);
        q1dVar.removeView(r1dVar);
        f2dVar.setPaused(true);
        q1dVar.removeView(f2dVar);
        q1dVar.setClickable(false);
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
                        viewGroup.removeView(q1dVar);
                        q1dVar.setTranslationX(iArr[0] - iArr2[0]);
                        q1dVar.setTranslationY(iArr[1] - iArr2[1]);
                        view.addView(q1dVar, new ViewGroup.LayoutParams(-1, -1));
                        viewGroup = view;
                    }
                }
            }
        }
        this.g.run();
        bm.g3(new qxc(this, viewGroup, (byte) 14), 650L);
    }

    public final void b(float f, float f2, float f3) {
        float M = bm.M(60.0f);
        q1d q1dVar = this.h;
        float f4 = M / 2.0f;
        f2d f2dVar = this.i;
        f2dVar.setTranslationX((f - q1dVar.getLeft()) - f4);
        f2dVar.setTranslationY((f2 - q1dVar.getTop()) - f4);
        float f5 = f3 / M;
        f2dVar.setScaleX(f5);
        f2dVar.setScaleY(f5);
        float translationX = f2dVar.getTranslationX();
        r1d r1dVar = this.q;
        r1dVar.setTranslationX(translationX);
        r1dVar.setTranslationY(f2dVar.getTranslationY());
        r1dVar.setScaleX(f5);
        r1dVar.setScaleY(f5);
    }

    public final RectF c(czc czcVar) {
        b32 b32Var = this.c;
        ViewGroup viewGroup = this.a;
        if (b32Var == null) {
            return v4d.a(czcVar, viewGroup);
        }
        ViewGroup viewGroup2 = (ViewGroup) czcVar.getRootView();
        RectF a = v4d.a(czcVar, viewGroup2);
        int[] iArr = new int[2];
        viewGroup2.getLocationOnScreen(iArr);
        a.offset(iArr[0], iArr[1]);
        viewGroup.getLocationOnScreen(iArr);
        a.offset(-iArr[0], -iArr[1]);
        return a;
    }

    public final void d() {
        r1d r1dVar = this.q;
        if (r1dVar == null) {
            return;
        }
        f2d f2dVar = this.i;
        float flightYaw = f2dVar.getFlightYaw();
        float flightPitch = f2dVar.getFlightPitch();
        if (this.p != null) {
            float g = zu2.g(this.r, 0.55f, 0.45f, 1.0f, 0.0f);
            float z = c4c.z(g, 2.0f, 3.0f, g * g);
            flightYaw += ((float) Math.IEEEremainder(this.p.E0.p() - flightYaw, 6.283185307179586d)) * z;
            flightPitch += ((this.p.E0.k.F * 0.14f) - flightPitch) * z;
        }
        r1dVar.r = flightYaw;
        r1dVar.s = flightPitch;
        r1dVar.w = true;
        r1dVar.x = true;
    }

    public final void e() {
        f2d f2dVar = this.d;
        if (f2dVar.isAttachedToWindow()) {
            View rootView = f2dVar.getRootView();
            ViewGroup viewGroup = this.a;
            if (rootView == viewGroup.getRootView()) {
                b32 b32Var = this.c;
                RectF rectF = this.n;
                if (b32Var == null) {
                    v4d.f(f2dVar, this.b, viewGroup, rectF);
                    return;
                }
                rectF.set(v4d.a(f2dVar, viewGroup));
                rectF.offset(0.0f, -b32Var.E1);
            }
        }
    }
}
