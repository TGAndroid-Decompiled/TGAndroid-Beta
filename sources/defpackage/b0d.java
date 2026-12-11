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
public final class b0d {
    public final ViewGroup a;
    public final View b;
    public final b32 c;
    public final m0d d;
    public final hw1 e;
    public final TL_wallet.walletTransaction f;
    public final Runnable g;
    public final yzc h;
    public final m0d i;
    public final r2d j = new r2d();
    public final PathInterpolator k = new PathInterpolator(0.3f, 0.0f, 0.8f, 0.15f);
    public final float l;
    public final AnimatorSet m;
    public final RectF n;
    public final RectF o;
    public mm1 p;
    public final zzc q;
    public float r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public final long w;
    public final xzc x;

    public b0d(ViewGroup viewGroup, View view, m0d m0dVar, hw1 hw1Var, TL_wallet.walletTransaction wallettransaction, Runnable runnable, b32 b32Var) {
        AnimatorSet animatorSet = new AnimatorSet();
        this.m = animatorSet;
        this.o = new RectF();
        this.w = SystemClock.uptimeMillis();
        ?? r1 = new Runnable(this) {
            public final b0d b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                b0d b0dVar = this.b;
                switch (b) {
                    case 0:
                        m0d m0dVar2 = b0dVar.d;
                        float f = b0dVar.l;
                        ViewGroup viewGroup2 = b0dVar.a;
                        zzc zzcVar = b0dVar.q;
                        AnimatorSet animatorSet2 = b0dVar.m;
                        m0d m0dVar3 = b0dVar.i;
                        RectF rectF = b0dVar.o;
                        RectF rectF2 = b0dVar.n;
                        if (!b0dVar.v && !b0dVar.u) {
                            b0dVar.e();
                            b0dVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            mm1 N6 = b0dVar.e.N6(b0dVar.f);
                            if (N6 != null && N6.getWidth() > 0) {
                                mm1 mm1Var = b0dVar.p;
                                if (mm1Var != N6) {
                                    if (mm1Var != null) {
                                        mm1Var.I0.i(false);
                                    }
                                    b0dVar.p = N6;
                                } else {
                                    N6 = mm1Var;
                                }
                                jxc jxcVar = N6.I0.m;
                                if (b0dVar.t && zzcVar.n && jxcVar != null && jxcVar.n && jxcVar.getWidth() > 0 && !b0dVar.p.isLayoutRequested()) {
                                    rectF.set(b0dVar.c(jxcVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        b0dVar.u = true;
                                        b0dVar.p.I0.i(true);
                                        m0dVar3.c(m0dVar2);
                                        m0dVar3.setAlpha(f);
                                        m0dVar2.setAlpha(0.0f);
                                        b0dVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - b0dVar.w <= 700 && !b0dVar.s && viewGroup2.isAttachedToWindow()) {
                                b0dVar.h.postOnAnimation(b0dVar.x);
                                return;
                            }
                            b0dVar.u = true;
                            m0dVar3.setAlpha(0.0f);
                            zzcVar.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        b0dVar.d();
                        return;
                    default:
                        b0dVar.t = true;
                        return;
                }
            }
        };
        this.x = r1;
        this.c = b32Var;
        this.a = viewGroup;
        this.b = view;
        this.d = m0dVar;
        this.l = m0dVar.getAlpha();
        this.e = hw1Var;
        this.f = wallettransaction;
        this.g = runnable;
        RectF a = c3d.a(m0dVar, viewGroup);
        this.n = a;
        e();
        yzc yzcVar = new yzc(this, viewGroup.getContext());
        this.h = yzcVar;
        yzcVar.setClipChildren(false);
        yzcVar.setClipToPadding(false);
        yzcVar.setClickable(true);
        m0d m0dVar2 = new m0d(60, viewGroup.getContext(), true);
        this.i = m0dVar2;
        m0dVar2.setContinuousRotation(540.0f);
        m0dVar2.c(m0dVar);
        m0dVar2.setAlpha(0.0f);
        yzcVar.addView(m0dVar2, b1f.e(60, 60, 51));
        zzc zzcVar = new zzc(this, viewGroup.getContext(), new Runnable(this) {
            public final b0d b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                b0d b0dVar = this.b;
                switch (b) {
                    case 0:
                        m0d m0dVar22 = b0dVar.d;
                        float f = b0dVar.l;
                        ViewGroup viewGroup2 = b0dVar.a;
                        zzc zzcVar2 = b0dVar.q;
                        AnimatorSet animatorSet2 = b0dVar.m;
                        m0d m0dVar3 = b0dVar.i;
                        RectF rectF = b0dVar.o;
                        RectF rectF2 = b0dVar.n;
                        if (!b0dVar.v && !b0dVar.u) {
                            b0dVar.e();
                            b0dVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            mm1 N6 = b0dVar.e.N6(b0dVar.f);
                            if (N6 != null && N6.getWidth() > 0) {
                                mm1 mm1Var = b0dVar.p;
                                if (mm1Var != N6) {
                                    if (mm1Var != null) {
                                        mm1Var.I0.i(false);
                                    }
                                    b0dVar.p = N6;
                                } else {
                                    N6 = mm1Var;
                                }
                                jxc jxcVar = N6.I0.m;
                                if (b0dVar.t && zzcVar2.n && jxcVar != null && jxcVar.n && jxcVar.getWidth() > 0 && !b0dVar.p.isLayoutRequested()) {
                                    rectF.set(b0dVar.c(jxcVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        b0dVar.u = true;
                                        b0dVar.p.I0.i(true);
                                        m0dVar3.c(m0dVar22);
                                        m0dVar3.setAlpha(f);
                                        m0dVar22.setAlpha(0.0f);
                                        b0dVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - b0dVar.w <= 700 && !b0dVar.s && viewGroup2.isAttachedToWindow()) {
                                b0dVar.h.postOnAnimation(b0dVar.x);
                                return;
                            }
                            b0dVar.u = true;
                            m0dVar3.setAlpha(0.0f);
                            zzcVar2.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        b0dVar.d();
                        return;
                    default:
                        b0dVar.t = true;
                        return;
                }
            }
        });
        this.q = zzcVar;
        zzcVar.setAlpha(0.001f);
        zzcVar.setPaused(false);
        yzcVar.addView(zzcVar, b1f.e(60, 60, 51));
        viewGroup.addView(yzcVar, new ViewGroup.LayoutParams(-1, -1));
        b(a.centerX(), a.centerY(), a.width());
        m0dVar2.l(new Runnable(this) {
            public final b0d b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                b0d b0dVar = this.b;
                switch (b) {
                    case 0:
                        m0d m0dVar22 = b0dVar.d;
                        float f = b0dVar.l;
                        ViewGroup viewGroup2 = b0dVar.a;
                        zzc zzcVar2 = b0dVar.q;
                        AnimatorSet animatorSet2 = b0dVar.m;
                        m0d m0dVar3 = b0dVar.i;
                        RectF rectF = b0dVar.o;
                        RectF rectF2 = b0dVar.n;
                        if (!b0dVar.v && !b0dVar.u) {
                            b0dVar.e();
                            b0dVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            mm1 N6 = b0dVar.e.N6(b0dVar.f);
                            if (N6 != null && N6.getWidth() > 0) {
                                mm1 mm1Var = b0dVar.p;
                                if (mm1Var != N6) {
                                    if (mm1Var != null) {
                                        mm1Var.I0.i(false);
                                    }
                                    b0dVar.p = N6;
                                } else {
                                    N6 = mm1Var;
                                }
                                jxc jxcVar = N6.I0.m;
                                if (b0dVar.t && zzcVar2.n && jxcVar != null && jxcVar.n && jxcVar.getWidth() > 0 && !b0dVar.p.isLayoutRequested()) {
                                    rectF.set(b0dVar.c(jxcVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        b0dVar.u = true;
                                        b0dVar.p.I0.i(true);
                                        m0dVar3.c(m0dVar22);
                                        m0dVar3.setAlpha(f);
                                        m0dVar22.setAlpha(0.0f);
                                        b0dVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - b0dVar.w <= 700 && !b0dVar.s && viewGroup2.isAttachedToWindow()) {
                                b0dVar.h.postOnAnimation(b0dVar.x);
                                return;
                            }
                            b0dVar.u = true;
                            m0dVar3.setAlpha(0.0f);
                            zzcVar2.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        b0dVar.d();
                        return;
                    default:
                        b0dVar.t = true;
                        return;
                }
            }
        });
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(600L);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new pmb(this, (byte) 23));
        animatorSet.playTogether(ofFloat);
        animatorSet.addListener(new a0d(this, b32Var, m0dVar));
        yzcVar.post(r1);
    }

    public final void a(boolean z) {
        if (this.v) {
            return;
        }
        this.v = true;
        xzc xzcVar = this.x;
        yzc yzcVar = this.h;
        yzcVar.removeCallbacks(xzcVar);
        m0d m0dVar = this.i;
        m0dVar.l(null);
        mm1 mm1Var = this.p;
        if (mm1Var != null) {
            mm1Var.I0.i(false);
            if (z && this.r >= 1.0f) {
                RectF rectF = this.o;
                if (!rectF.isEmpty() && this.p.isAttachedToWindow() && c.T(this.p.getMessageObject(), this.f)) {
                    float centerY = (((rectF.centerY() - (Math.min(this.n.centerY(), rectF.centerY()) - am.M(150.0f))) * 2.0f) / 0.6f) / am.p;
                    kxc kxcVar = this.p.I0;
                    kxcVar.l();
                    zxa zxaVar = new zxa(new eo4(0.0f));
                    kxcVar.b0 = zxaVar;
                    aya ayaVar = new aya(0.0f);
                    ayaVar.a(0.65f);
                    ayaVar.b(200.0f);
                    zxaVar.m = ayaVar;
                    kxcVar.b0.f(0.001f);
                    kxcVar.b0.a = Math.max(20.0f, Math.min(36.0f, centerY * 0.04f));
                    kxcVar.b0.b(new exc(kxcVar, (byte) 1));
                    kxcVar.b0.h();
                }
            }
        }
        zzc zzcVar = this.q;
        zzcVar.setPaused(true);
        yzcVar.removeView(zzcVar);
        m0dVar.setPaused(true);
        yzcVar.removeView(m0dVar);
        yzcVar.setClickable(false);
        this.d.setAlpha(this.l);
        b32 b32Var = this.c;
        ViewGroup viewGroup = this.a;
        if (b32Var == null) {
            this.b.setTranslationY(0.0f);
        } else {
            b32Var.V0(1.0f);
            if (z && this.j.d()) {
                hw1 hw1Var = this.e;
                if (hw1Var.getParentLayout() != null) {
                    ViewGroup view = hw1Var.getParentLayout().getView();
                    if (view.isAttachedToWindow()) {
                        int[] iArr = new int[2];
                        int[] iArr2 = new int[2];
                        viewGroup.getLocationOnScreen(iArr);
                        view.getLocationOnScreen(iArr2);
                        viewGroup.removeView(yzcVar);
                        yzcVar.setTranslationX(iArr[0] - iArr2[0]);
                        yzcVar.setTranslationY(iArr[1] - iArr2[1]);
                        view.addView(yzcVar, new ViewGroup.LayoutParams(-1, -1));
                        viewGroup = view;
                    }
                }
            }
        }
        this.g.run();
        am.g3(new xvc(this, viewGroup, (byte) 14), 650L);
    }

    public final void b(float f, float f2, float f3) {
        float M = am.M(60.0f);
        yzc yzcVar = this.h;
        float f4 = M / 2.0f;
        m0d m0dVar = this.i;
        m0dVar.setTranslationX((f - yzcVar.getLeft()) - f4);
        m0dVar.setTranslationY((f2 - yzcVar.getTop()) - f4);
        float f5 = f3 / M;
        m0dVar.setScaleX(f5);
        m0dVar.setScaleY(f5);
        float translationX = m0dVar.getTranslationX();
        zzc zzcVar = this.q;
        zzcVar.setTranslationX(translationX);
        zzcVar.setTranslationY(m0dVar.getTranslationY());
        zzcVar.setScaleX(f5);
        zzcVar.setScaleY(f5);
    }

    public final RectF c(jxc jxcVar) {
        b32 b32Var = this.c;
        ViewGroup viewGroup = this.a;
        if (b32Var == null) {
            return c3d.a(jxcVar, viewGroup);
        }
        ViewGroup viewGroup2 = (ViewGroup) jxcVar.getRootView();
        RectF a = c3d.a(jxcVar, viewGroup2);
        int[] iArr = new int[2];
        viewGroup2.getLocationOnScreen(iArr);
        a.offset(iArr[0], iArr[1]);
        viewGroup.getLocationOnScreen(iArr);
        a.offset(-iArr[0], -iArr[1]);
        return a;
    }

    public final void d() {
        zzc zzcVar = this.q;
        if (zzcVar == null) {
            return;
        }
        m0d m0dVar = this.i;
        float flightYaw = m0dVar.getFlightYaw();
        float flightPitch = m0dVar.getFlightPitch();
        if (this.p != null) {
            float h = ku2.h(this.r, 0.55f, 0.45f, 1.0f, 0.0f);
            float B = gwb.B(h, 2.0f, 3.0f, h * h);
            flightYaw += ((float) Math.IEEEremainder(this.p.I0.g() - flightYaw, 6.283185307179586d)) * B;
            flightPitch += ((this.p.I0.k.F * 0.14f) - flightPitch) * B;
        }
        zzcVar.r = flightYaw;
        zzcVar.s = flightPitch;
        zzcVar.w = true;
        zzcVar.x = true;
    }

    public final void e() {
        m0d m0dVar = this.d;
        if (m0dVar.isAttachedToWindow()) {
            View rootView = m0dVar.getRootView();
            ViewGroup viewGroup = this.a;
            if (rootView == viewGroup.getRootView()) {
                b32 b32Var = this.c;
                RectF rectF = this.n;
                if (b32Var == null) {
                    c3d.f(m0dVar, this.b, viewGroup, rectF);
                    return;
                }
                rectF.set(c3d.a(m0dVar, viewGroup));
                rectF.offset(0.0f, -b32Var.E1);
            }
        }
    }
}
