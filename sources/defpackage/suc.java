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
public final class suc {
    public final ViewGroup a;
    public final View b;
    public final o22 c;
    public final evc d;
    public final zv1 e;
    public final TL_wallet.walletTransaction f;
    public final Runnable g;
    public final puc h;
    public final evc i;
    public final lxc j = new lxc();
    public final PathInterpolator k = new PathInterpolator(0.3f, 0.0f, 0.8f, 0.15f);
    public final float l;
    public final AnimatorSet m;
    public final RectF n;
    public final RectF o;
    public dm1 p;
    public final quc q;
    public float r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public final long w;
    public final ouc x;

    public suc(ViewGroup viewGroup, View view, evc evcVar, zv1 zv1Var, TL_wallet.walletTransaction wallettransaction, Runnable runnable, o22 o22Var) {
        AnimatorSet animatorSet = new AnimatorSet();
        this.m = animatorSet;
        this.o = new RectF();
        this.w = SystemClock.uptimeMillis();
        ?? r1 = new Runnable(this) {
            public final suc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                suc sucVar = this.b;
                switch (b) {
                    case 0:
                        evc evcVar2 = sucVar.d;
                        float f = sucVar.l;
                        ViewGroup viewGroup2 = sucVar.a;
                        quc qucVar = sucVar.q;
                        AnimatorSet animatorSet2 = sucVar.m;
                        evc evcVar3 = sucVar.i;
                        RectF rectF = sucVar.o;
                        RectF rectF2 = sucVar.n;
                        if (!sucVar.v && !sucVar.u) {
                            sucVar.e();
                            sucVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            dm1 M6 = sucVar.e.M6(sucVar.f);
                            if (M6 != null && M6.getWidth() > 0) {
                                dm1 dm1Var = sucVar.p;
                                if (dm1Var != M6) {
                                    if (dm1Var != null) {
                                        dm1Var.J0.i(false);
                                    }
                                    sucVar.p = M6;
                                } else {
                                    M6 = dm1Var;
                                }
                                csc cscVar = M6.J0.m;
                                if (sucVar.t && qucVar.n && cscVar != null && cscVar.n && cscVar.getWidth() > 0 && !sucVar.p.isLayoutRequested()) {
                                    rectF.set(sucVar.c(cscVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        sucVar.u = true;
                                        sucVar.p.J0.i(true);
                                        evcVar3.c(evcVar2);
                                        evcVar3.setAlpha(f);
                                        evcVar2.setAlpha(0.0f);
                                        sucVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - sucVar.w <= 700 && !sucVar.s && viewGroup2.isAttachedToWindow()) {
                                sucVar.h.postOnAnimation(sucVar.x);
                                return;
                            }
                            sucVar.u = true;
                            evcVar3.setAlpha(0.0f);
                            qucVar.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        sucVar.d();
                        return;
                    default:
                        sucVar.t = true;
                        return;
                }
            }
        };
        this.x = r1;
        this.c = o22Var;
        this.a = viewGroup;
        this.b = view;
        this.d = evcVar;
        this.l = evcVar.getAlpha();
        this.e = zv1Var;
        this.f = wallettransaction;
        this.g = runnable;
        RectF a = vxc.a(evcVar, viewGroup);
        this.n = a;
        e();
        puc pucVar = new puc(this, viewGroup.getContext());
        this.h = pucVar;
        pucVar.setClipChildren(false);
        pucVar.setClipToPadding(false);
        pucVar.setClickable(true);
        evc evcVar2 = new evc(60, viewGroup.getContext(), true);
        this.i = evcVar2;
        evcVar2.setContinuousRotation(540.0f);
        evcVar2.c(evcVar);
        evcVar2.setAlpha(0.0f);
        pucVar.addView(evcVar2, dve.e(60, 60, 51));
        quc qucVar = new quc(this, viewGroup.getContext(), new Runnable(this) {
            public final suc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                suc sucVar = this.b;
                switch (b) {
                    case 0:
                        evc evcVar22 = sucVar.d;
                        float f = sucVar.l;
                        ViewGroup viewGroup2 = sucVar.a;
                        quc qucVar2 = sucVar.q;
                        AnimatorSet animatorSet2 = sucVar.m;
                        evc evcVar3 = sucVar.i;
                        RectF rectF = sucVar.o;
                        RectF rectF2 = sucVar.n;
                        if (!sucVar.v && !sucVar.u) {
                            sucVar.e();
                            sucVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            dm1 M6 = sucVar.e.M6(sucVar.f);
                            if (M6 != null && M6.getWidth() > 0) {
                                dm1 dm1Var = sucVar.p;
                                if (dm1Var != M6) {
                                    if (dm1Var != null) {
                                        dm1Var.J0.i(false);
                                    }
                                    sucVar.p = M6;
                                } else {
                                    M6 = dm1Var;
                                }
                                csc cscVar = M6.J0.m;
                                if (sucVar.t && qucVar2.n && cscVar != null && cscVar.n && cscVar.getWidth() > 0 && !sucVar.p.isLayoutRequested()) {
                                    rectF.set(sucVar.c(cscVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        sucVar.u = true;
                                        sucVar.p.J0.i(true);
                                        evcVar3.c(evcVar22);
                                        evcVar3.setAlpha(f);
                                        evcVar22.setAlpha(0.0f);
                                        sucVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - sucVar.w <= 700 && !sucVar.s && viewGroup2.isAttachedToWindow()) {
                                sucVar.h.postOnAnimation(sucVar.x);
                                return;
                            }
                            sucVar.u = true;
                            evcVar3.setAlpha(0.0f);
                            qucVar2.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        sucVar.d();
                        return;
                    default:
                        sucVar.t = true;
                        return;
                }
            }
        });
        this.q = qucVar;
        qucVar.setAlpha(0.001f);
        qucVar.setPaused(false);
        pucVar.addView(qucVar, dve.e(60, 60, 51));
        viewGroup.addView(pucVar, new ViewGroup.LayoutParams(-1, -1));
        b(a.centerX(), a.centerY(), a.width());
        evcVar2.l(new Runnable(this) {
            public final suc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                suc sucVar = this.b;
                switch (b) {
                    case 0:
                        evc evcVar22 = sucVar.d;
                        float f = sucVar.l;
                        ViewGroup viewGroup2 = sucVar.a;
                        quc qucVar2 = sucVar.q;
                        AnimatorSet animatorSet2 = sucVar.m;
                        evc evcVar3 = sucVar.i;
                        RectF rectF = sucVar.o;
                        RectF rectF2 = sucVar.n;
                        if (!sucVar.v && !sucVar.u) {
                            sucVar.e();
                            sucVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            dm1 M6 = sucVar.e.M6(sucVar.f);
                            if (M6 != null && M6.getWidth() > 0) {
                                dm1 dm1Var = sucVar.p;
                                if (dm1Var != M6) {
                                    if (dm1Var != null) {
                                        dm1Var.J0.i(false);
                                    }
                                    sucVar.p = M6;
                                } else {
                                    M6 = dm1Var;
                                }
                                csc cscVar = M6.J0.m;
                                if (sucVar.t && qucVar2.n && cscVar != null && cscVar.n && cscVar.getWidth() > 0 && !sucVar.p.isLayoutRequested()) {
                                    rectF.set(sucVar.c(cscVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        sucVar.u = true;
                                        sucVar.p.J0.i(true);
                                        evcVar3.c(evcVar22);
                                        evcVar3.setAlpha(f);
                                        evcVar22.setAlpha(0.0f);
                                        sucVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        return;
                                    }
                                    rectF.setEmpty();
                                }
                            }
                            if (SystemClock.uptimeMillis() - sucVar.w <= 700 && !sucVar.s && viewGroup2.isAttachedToWindow()) {
                                sucVar.h.postOnAnimation(sucVar.x);
                                return;
                            }
                            sucVar.u = true;
                            evcVar3.setAlpha(0.0f);
                            qucVar2.setAlpha(0.0f);
                            animatorSet2.setDuration(180L);
                            animatorSet2.start();
                            return;
                        }
                        return;
                    case 1:
                        sucVar.d();
                        return;
                    default:
                        sucVar.t = true;
                        return;
                }
            }
        });
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(600L);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new w1c(this, (byte) 14));
        animatorSet.playTogether(ofFloat);
        animatorSet.addListener(new ruc(this, o22Var, evcVar));
        pucVar.post(r1);
    }

    public final void a(boolean z) {
        if (this.v) {
            return;
        }
        this.v = true;
        ouc oucVar = this.x;
        puc pucVar = this.h;
        pucVar.removeCallbacks(oucVar);
        evc evcVar = this.i;
        evcVar.l(null);
        dm1 dm1Var = this.p;
        if (dm1Var != null) {
            dm1Var.J0.i(false);
            if (z && this.r >= 1.0f) {
                RectF rectF = this.o;
                if (!rectF.isEmpty() && this.p.isAttachedToWindow() && c.Q(this.p.getMessageObject(), this.f)) {
                    float centerY = (((rectF.centerY() - (Math.min(this.n.centerY(), rectF.centerY()) - hm.L(150.0f))) * 2.0f) / 0.6f) / hm.p;
                    dsc dscVar = this.p.J0;
                    dscVar.l();
                    qsa qsaVar = new qsa(new bm4(0.0f));
                    dscVar.b0 = qsaVar;
                    rsa rsaVar = new rsa(0.0f);
                    rsaVar.a(0.65f);
                    rsaVar.b(200.0f);
                    qsaVar.m = rsaVar;
                    dscVar.b0.f(0.001f);
                    dscVar.b0.a = Math.max(20.0f, Math.min(36.0f, centerY * 0.04f));
                    dscVar.b0.b(new xrc(dscVar, (byte) 1));
                    dscVar.b0.h();
                }
            }
        }
        quc qucVar = this.q;
        qucVar.setPaused(true);
        pucVar.removeView(qucVar);
        evcVar.setPaused(true);
        pucVar.removeView(evcVar);
        pucVar.setClickable(false);
        this.d.setAlpha(this.l);
        o22 o22Var = this.c;
        ViewGroup viewGroup = this.a;
        if (o22Var == null) {
            this.b.setTranslationY(0.0f);
        } else {
            o22Var.t1(1.0f);
            if (z && this.j.d()) {
                zv1 zv1Var = this.e;
                if (zv1Var.getParentLayout() != null) {
                    ViewGroup view = zv1Var.getParentLayout().getView();
                    if (view.isAttachedToWindow()) {
                        int[] iArr = new int[2];
                        int[] iArr2 = new int[2];
                        viewGroup.getLocationOnScreen(iArr);
                        view.getLocationOnScreen(iArr2);
                        viewGroup.removeView(pucVar);
                        pucVar.setTranslationX(iArr[0] - iArr2[0]);
                        pucVar.setTranslationY(iArr[1] - iArr2[1]);
                        view.addView(pucVar, new ViewGroup.LayoutParams(-1, -1));
                        viewGroup = view;
                    }
                }
            }
        }
        this.g.run();
        hm.d3(new xmc(this, viewGroup, (byte) 19), 650L);
    }

    public final void b(float f, float f2, float f3) {
        float L = hm.L(60.0f);
        puc pucVar = this.h;
        float f4 = L / 2.0f;
        evc evcVar = this.i;
        evcVar.setTranslationX((f - pucVar.getLeft()) - f4);
        evcVar.setTranslationY((f2 - pucVar.getTop()) - f4);
        float f5 = f3 / L;
        evcVar.setScaleX(f5);
        evcVar.setScaleY(f5);
        float translationX = evcVar.getTranslationX();
        quc qucVar = this.q;
        qucVar.setTranslationX(translationX);
        qucVar.setTranslationY(evcVar.getTranslationY());
        qucVar.setScaleX(f5);
        qucVar.setScaleY(f5);
    }

    public final RectF c(csc cscVar) {
        o22 o22Var = this.c;
        ViewGroup viewGroup = this.a;
        if (o22Var == null) {
            return vxc.a(cscVar, viewGroup);
        }
        ViewGroup viewGroup2 = (ViewGroup) cscVar.getRootView();
        RectF a = vxc.a(cscVar, viewGroup2);
        int[] iArr = new int[2];
        viewGroup2.getLocationOnScreen(iArr);
        a.offset(iArr[0], iArr[1]);
        viewGroup.getLocationOnScreen(iArr);
        a.offset(-iArr[0], -iArr[1]);
        return a;
    }

    public final void d() {
        quc qucVar = this.q;
        if (qucVar == null) {
            return;
        }
        evc evcVar = this.i;
        float flightYaw = evcVar.getFlightYaw();
        float flightPitch = evcVar.getFlightPitch();
        if (this.p != null) {
            float max = Math.max(0.0f, Math.min(1.0f, (this.r - 0.55f) / 0.45f));
            float B = yqb.B(max, 2.0f, 3.0f, max * max);
            flightYaw += ((float) Math.IEEEremainder(this.p.J0.g() - flightYaw, 6.283185307179586d)) * B;
            flightPitch += ((this.p.J0.k.F * 0.14f) - flightPitch) * B;
        }
        qucVar.r = flightYaw;
        qucVar.s = flightPitch;
        qucVar.w = true;
        qucVar.x = true;
    }

    public final void e() {
        evc evcVar = this.d;
        if (evcVar.isAttachedToWindow()) {
            View rootView = evcVar.getRootView();
            ViewGroup viewGroup = this.a;
            if (rootView == viewGroup.getRootView()) {
                o22 o22Var = this.c;
                RectF rectF = this.n;
                if (o22Var == null) {
                    vxc.f(evcVar, this.b, viewGroup, rectF);
                    return;
                }
                rectF.set(vxc.a(evcVar, viewGroup));
                rectF.offset(0.0f, o22Var.i4 - o22Var.s2);
            }
        }
    }
}
