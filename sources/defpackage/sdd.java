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
public final class sdd {
    public final ViewGroup a;
    public final View b;
    public final y42 c;
    public final ded d;
    public final wx1 e;
    public final TL_wallet.walletTransaction f;
    public final Runnable g;
    public final pdd h;
    public final ded i;
    public final mgd j = new mgd();
    public final PathInterpolator k = new PathInterpolator(0.3f, 0.0f, 0.8f, 0.15f);
    public final float l;
    public final AnimatorSet m;
    public final RectF n;
    public final RectF o;
    public qk2 p;
    public final qdd q;
    public float r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public final long w;
    public final odd x;

    public sdd(ViewGroup viewGroup, View view, ded dedVar, wx1 wx1Var, TL_wallet.walletTransaction wallettransaction, Runnable runnable, y42 y42Var) {
        AnimatorSet animatorSet = new AnimatorSet();
        this.m = animatorSet;
        this.o = new RectF();
        this.w = SystemClock.uptimeMillis();
        ?? r1 = new Runnable(this) {
            public final sdd b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                sdd sddVar = this.b;
                switch (b) {
                    case 0:
                        ded dedVar2 = sddVar.d;
                        float f = sddVar.l;
                        ViewGroup viewGroup2 = sddVar.a;
                        qdd qddVar = sddVar.q;
                        AnimatorSet animatorSet2 = sddVar.m;
                        ded dedVar3 = sddVar.i;
                        RectF rectF = sddVar.o;
                        RectF rectF2 = sddVar.n;
                        if (!sddVar.v && !sddVar.u) {
                            sddVar.e();
                            sddVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            qk2 T6 = sddVar.e.T6(sddVar.f);
                            if (T6 != null && T6.getWidth() > 0) {
                                qk2 qk2Var = sddVar.p;
                                if (qk2Var != T6) {
                                    if (qk2Var != null) {
                                        qk2Var.H0.q(false);
                                    }
                                    sddVar.p = T6;
                                } else {
                                    T6 = qk2Var;
                                }
                                bbd bbdVar = T6.H0.m;
                                if (sddVar.t && qddVar.n && bbdVar != null && bbdVar.n && bbdVar.getWidth() > 0 && !sddVar.p.isLayoutRequested()) {
                                    rectF.set(sddVar.c(bbdVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        sddVar.u = true;
                                        sddVar.p.H0.q(true);
                                        dedVar3.c(dedVar2);
                                        dedVar3.setAlpha(f);
                                        dedVar2.setAlpha(0.0f);
                                        sddVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - sddVar.w <= 700 && !sddVar.s && viewGroup2.isAttachedToWindow()) {
                                sddVar.h.postOnAnimation(sddVar.x);
                                return;
                            }
                            sddVar.u = true;
                            dedVar3.setAlpha(0.0f);
                            qddVar.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        sddVar.d();
                        return;
                    default:
                        sddVar.t = true;
                        return;
                }
            }
        };
        this.x = r1;
        this.c = y42Var;
        this.a = viewGroup;
        this.b = view;
        this.d = dedVar;
        this.l = dedVar.getAlpha();
        this.e = wx1Var;
        this.f = wallettransaction;
        this.g = runnable;
        RectF a = xgd.a(dedVar, viewGroup);
        this.n = a;
        e();
        pdd pddVar = new pdd(this, viewGroup.getContext());
        this.h = pddVar;
        pddVar.setClipChildren(false);
        pddVar.setClipToPadding(false);
        pddVar.setClickable(true);
        ded dedVar2 = new ded(60, viewGroup.getContext(), true);
        this.i = dedVar2;
        dedVar2.setContinuousRotation(540.0f);
        dedVar2.c(dedVar);
        dedVar2.setAlpha(0.0f);
        pddVar.addView(dedVar2, eff.e(60, 60, 51));
        qdd qddVar = new qdd(this, viewGroup.getContext(), new Runnable(this) {
            public final sdd b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                sdd sddVar = this.b;
                switch (b) {
                    case 0:
                        ded dedVar22 = sddVar.d;
                        float f = sddVar.l;
                        ViewGroup viewGroup2 = sddVar.a;
                        qdd qddVar2 = sddVar.q;
                        AnimatorSet animatorSet2 = sddVar.m;
                        ded dedVar3 = sddVar.i;
                        RectF rectF = sddVar.o;
                        RectF rectF2 = sddVar.n;
                        if (!sddVar.v && !sddVar.u) {
                            sddVar.e();
                            sddVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            qk2 T6 = sddVar.e.T6(sddVar.f);
                            if (T6 != null && T6.getWidth() > 0) {
                                qk2 qk2Var = sddVar.p;
                                if (qk2Var != T6) {
                                    if (qk2Var != null) {
                                        qk2Var.H0.q(false);
                                    }
                                    sddVar.p = T6;
                                } else {
                                    T6 = qk2Var;
                                }
                                bbd bbdVar = T6.H0.m;
                                if (sddVar.t && qddVar2.n && bbdVar != null && bbdVar.n && bbdVar.getWidth() > 0 && !sddVar.p.isLayoutRequested()) {
                                    rectF.set(sddVar.c(bbdVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        sddVar.u = true;
                                        sddVar.p.H0.q(true);
                                        dedVar3.c(dedVar22);
                                        dedVar3.setAlpha(f);
                                        dedVar22.setAlpha(0.0f);
                                        sddVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - sddVar.w <= 700 && !sddVar.s && viewGroup2.isAttachedToWindow()) {
                                sddVar.h.postOnAnimation(sddVar.x);
                                return;
                            }
                            sddVar.u = true;
                            dedVar3.setAlpha(0.0f);
                            qddVar2.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        sddVar.d();
                        return;
                    default:
                        sddVar.t = true;
                        return;
                }
            }
        });
        this.q = qddVar;
        qddVar.setAlpha(0.001f);
        qddVar.setPaused(false);
        pddVar.addView(qddVar, eff.e(60, 60, 51));
        viewGroup.addView(pddVar, new ViewGroup.LayoutParams(-1, -1));
        b(a.centerX(), a.centerY(), a.width());
        dedVar2.l(new Runnable(this) {
            public final sdd b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                sdd sddVar = this.b;
                switch (b) {
                    case 0:
                        ded dedVar22 = sddVar.d;
                        float f = sddVar.l;
                        ViewGroup viewGroup2 = sddVar.a;
                        qdd qddVar2 = sddVar.q;
                        AnimatorSet animatorSet2 = sddVar.m;
                        ded dedVar3 = sddVar.i;
                        RectF rectF = sddVar.o;
                        RectF rectF2 = sddVar.n;
                        if (!sddVar.v && !sddVar.u) {
                            sddVar.e();
                            sddVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            qk2 T6 = sddVar.e.T6(sddVar.f);
                            if (T6 != null && T6.getWidth() > 0) {
                                qk2 qk2Var = sddVar.p;
                                if (qk2Var != T6) {
                                    if (qk2Var != null) {
                                        qk2Var.H0.q(false);
                                    }
                                    sddVar.p = T6;
                                } else {
                                    T6 = qk2Var;
                                }
                                bbd bbdVar = T6.H0.m;
                                if (sddVar.t && qddVar2.n && bbdVar != null && bbdVar.n && bbdVar.getWidth() > 0 && !sddVar.p.isLayoutRequested()) {
                                    rectF.set(sddVar.c(bbdVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        sddVar.u = true;
                                        sddVar.p.H0.q(true);
                                        dedVar3.c(dedVar22);
                                        dedVar3.setAlpha(f);
                                        dedVar22.setAlpha(0.0f);
                                        sddVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - sddVar.w <= 700 && !sddVar.s && viewGroup2.isAttachedToWindow()) {
                                sddVar.h.postOnAnimation(sddVar.x);
                                return;
                            }
                            sddVar.u = true;
                            dedVar3.setAlpha(0.0f);
                            qddVar2.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        sddVar.d();
                        return;
                    default:
                        sddVar.t = true;
                        return;
                }
            }
        });
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(600L);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new grb(this, (byte) 28));
        animatorSet.playTogether(ofFloat);
        animatorSet.addListener(new rdd(this, y42Var, dedVar));
        pddVar.post(r1);
    }

    public final void a(boolean z) {
        if (this.v) {
            return;
        }
        this.v = true;
        odd oddVar = this.x;
        pdd pddVar = this.h;
        pddVar.removeCallbacks(oddVar);
        ded dedVar = this.i;
        dedVar.l(null);
        qk2 qk2Var = this.p;
        if (qk2Var != null) {
            qk2Var.H0.q(false);
            if (z && this.r >= 1.0f) {
                RectF rectF = this.o;
                if (!rectF.isEmpty() && this.p.isAttachedToWindow() && c.W(this.p.getMessageObject(), this.f)) {
                    float centerY = (((rectF.centerY() - (Math.min(this.n.centerY(), rectF.centerY()) - cn.M(150.0f))) * 2.0f) / 0.6f) / cn.p;
                    cbd cbdVar = this.p.H0;
                    cbdVar.t();
                    h8b h8bVar = new h8b(new rt4(0.0f));
                    cbdVar.b0 = h8bVar;
                    i8b i8bVar = new i8b(0.0f);
                    i8bVar.a(0.65f);
                    i8bVar.b(200.0f);
                    h8bVar.m = i8bVar;
                    cbdVar.b0.f(0.001f);
                    cbdVar.b0.a = Math.max(20.0f, Math.min(36.0f, centerY * 0.04f));
                    cbdVar.b0.b(new wad(cbdVar, (byte) 1));
                    cbdVar.b0.h();
                }
            }
        }
        qdd qddVar = this.q;
        qddVar.setPaused(true);
        pddVar.removeView(qddVar);
        dedVar.setPaused(true);
        pddVar.removeView(dedVar);
        pddVar.setClickable(false);
        this.d.setAlpha(this.l);
        y42 y42Var = this.c;
        ViewGroup viewGroup = this.a;
        if (y42Var == null) {
            this.b.setTranslationY(0.0f);
        } else {
            y42Var.V0(1.0f);
            if (z && this.j.d()) {
                wx1 wx1Var = this.e;
                if (wx1Var.getParentLayout() != null) {
                    ViewGroup view = wx1Var.getParentLayout().getView();
                    if (view.isAttachedToWindow()) {
                        int[] iArr = new int[2];
                        int[] iArr2 = new int[2];
                        viewGroup.getLocationOnScreen(iArr);
                        view.getLocationOnScreen(iArr2);
                        viewGroup.removeView(pddVar);
                        pddVar.setTranslationX(iArr[0] - iArr2[0]);
                        pddVar.setTranslationY(iArr[1] - iArr2[1]);
                        view.addView(pddVar, new ViewGroup.LayoutParams(-1, -1));
                        viewGroup = view;
                    }
                }
            }
        }
        this.g.run();
        cn.h3(new l9d(this, viewGroup, (byte) 15), 650L);
    }

    public final void b(float f, float f2, float f3) {
        float M = cn.M(60.0f);
        pdd pddVar = this.h;
        float f4 = M / 2.0f;
        ded dedVar = this.i;
        dedVar.setTranslationX((f - pddVar.getLeft()) - f4);
        dedVar.setTranslationY((f2 - pddVar.getTop()) - f4);
        float f5 = f3 / M;
        dedVar.setScaleX(f5);
        dedVar.setScaleY(f5);
        float translationX = dedVar.getTranslationX();
        qdd qddVar = this.q;
        qddVar.setTranslationX(translationX);
        qddVar.setTranslationY(dedVar.getTranslationY());
        qddVar.setScaleX(f5);
        qddVar.setScaleY(f5);
    }

    public final RectF c(bbd bbdVar) {
        y42 y42Var = this.c;
        ViewGroup viewGroup = this.a;
        if (y42Var == null) {
            return xgd.a(bbdVar, viewGroup);
        }
        ViewGroup viewGroup2 = (ViewGroup) bbdVar.getRootView();
        RectF a = xgd.a(bbdVar, viewGroup2);
        int[] iArr = new int[2];
        viewGroup2.getLocationOnScreen(iArr);
        a.offset(iArr[0], iArr[1]);
        viewGroup.getLocationOnScreen(iArr);
        a.offset(-iArr[0], -iArr[1]);
        return a;
    }

    public final void d() {
        qdd qddVar = this.q;
        if (qddVar == null) {
            return;
        }
        ded dedVar = this.i;
        float flightYaw = dedVar.getFlightYaw();
        float flightPitch = dedVar.getFlightPitch();
        if (this.p != null) {
            float j = yw2.j(this.r, 0.55f, 0.45f, 1.0f, 0.0f);
            float B = bxb.B(j, 2.0f, 3.0f, j * j);
            flightYaw += ((float) Math.IEEEremainder(this.p.H0.p() - flightYaw, 6.283185307179586d)) * B;
            flightPitch += ((this.p.H0.k.I * 0.14f) - flightPitch) * B;
        }
        qddVar.r = flightYaw;
        qddVar.s = flightPitch;
        qddVar.w = true;
        qddVar.x = true;
    }

    public final void e() {
        ded dedVar = this.d;
        if (dedVar.isAttachedToWindow()) {
            View rootView = dedVar.getRootView();
            ViewGroup viewGroup = this.a;
            if (rootView == viewGroup.getRootView()) {
                y42 y42Var = this.c;
                RectF rectF = this.n;
                if (y42Var == null) {
                    xgd.f(dedVar, this.b, viewGroup, rectF);
                    return;
                }
                rectF.set(xgd.a(dedVar, viewGroup));
                rectF.offset(0.0f, -y42Var.H1);
            }
        }
    }
}
