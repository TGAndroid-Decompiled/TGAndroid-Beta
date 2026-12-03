package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import j$.util.Objects;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public abstract class p09 extends FrameLayout implements zr7 {
    public final rr0 a;
    public final uoc b;
    public final lbb c;
    public final o09 d;
    public int e;
    public boolean f;
    public ValueAnimator h;
    public float n;
    public boolean r;
    public final Rect s;
    public final qj8 w;

    public p09(Context context, lbb lbbVar, final sla slaVar) {
        super(context);
        this.s = new Rect();
        this.c = lbbVar;
        Objects.requireNonNull(lbbVar);
        this.w = new qj8(lbbVar, (byte) 20);
        final tla tlaVar = (tla) this;
        rr0 rr0Var = new rr0(tlaVar, context, slaVar, (byte) 2);
        this.a = rr0Var;
        rr0Var.setAllowDisallowInterceptTouch(true);
        o09 o09Var = new o09(tlaVar);
        this.d = o09Var;
        o09Var.a = lbbVar.a();
        rr0Var.setAdapter(o09Var);
        rr0Var.setTranslationY(ol.M(42.0f));
        uoc k = rr0Var.k(10, true);
        this.b = k;
        k.h(wtb.xi, wtb.G6, wtb.vi, wtb.yi, wtb.s8);
        k.r = 12;
        k.setPreTabClick(new jic() {
            @Override
            public final Object g(Integer num, Object obj) {
                wbb storiesController;
                byte b = r3;
                final sla slaVar2 = slaVar;
                tla tlaVar2 = tlaVar;
                switch (b) {
                    case 0:
                        Integer num2 = (Integer) obj;
                        if (tlaVar2.f) {
                            return Boolean.TRUE;
                        }
                        if (num.intValue() == -1) {
                            qj.P(slaVar2.a, slaVar2.b, slaVar2.c, new ik9(slaVar2, (byte) 29));
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !tlaVar2.f) {
                            final int intValue = num.intValue();
                            toa toaVar = slaVar2.d;
                            e eVar = toaVar.y1;
                            storiesController = toaVar.getStoriesController();
                            if (storiesController.h(toaVar.m1)) {
                                by5 K = by5.K(eVar, view);
                                K.Z(new wy8(slaVar2));
                                K.b(2131231770, of6.M0(2131744441, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        sla slaVar3 = slaVar2;
                                        switch (b2) {
                                            case 0:
                                                toa toaVar2 = slaVar3.d;
                                                toaVar2.U0(i, toaVar2.m1, toaVar2.y1);
                                                return;
                                            case 1:
                                                toa toaVar3 = slaVar3.d;
                                                toaVar3.W0(i, toaVar3.m1, toaVar3.y1);
                                                return;
                                            case 2:
                                                slaVar3.d.o1(i);
                                                return;
                                            default:
                                                toa toaVar4 = slaVar3.d;
                                                toaVar4.V0(i, toaVar4.m1, toaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                toaVar.g(new xt8(K, (byte) 16), eVar, toaVar.m1, intValue);
                                K.b(2131232124, of6.M0(2131744436, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        sla slaVar3 = slaVar2;
                                        switch (b2) {
                                            case 0:
                                                toa toaVar2 = slaVar3.d;
                                                toaVar2.U0(i, toaVar2.m1, toaVar2.y1);
                                                return;
                                            case 1:
                                                toa toaVar3 = slaVar3.d;
                                                toaVar3.W0(i, toaVar3.m1, toaVar3.y1);
                                                return;
                                            case 2:
                                                slaVar3.d.o1(i);
                                                return;
                                            default:
                                                toa toaVar4 = slaVar3.d;
                                                toaVar4.V0(i, toaVar4.m1, toaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232801, of6.M0(2131744433, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        sla slaVar3 = slaVar2;
                                        switch (b2) {
                                            case 0:
                                                toa toaVar2 = slaVar3.d;
                                                toaVar2.U0(i, toaVar2.m1, toaVar2.y1);
                                                return;
                                            case 1:
                                                toa toaVar3 = slaVar3.d;
                                                toaVar3.W0(i, toaVar3.m1, toaVar3.y1);
                                                return;
                                            case 2:
                                                slaVar3.d.o1(i);
                                                return;
                                            default:
                                                toa toaVar4 = slaVar3.d;
                                                toaVar4.V0(i, toaVar4.m1, toaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232116, of6.M0(2131744439, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        sla slaVar3 = slaVar2;
                                        switch (b2) {
                                            case 0:
                                                toa toaVar2 = slaVar3.d;
                                                toaVar2.U0(i, toaVar2.m1, toaVar2.y1);
                                                return;
                                            case 1:
                                                toa toaVar3 = slaVar3.d;
                                                toaVar3.W0(i, toaVar3.m1, toaVar3.y1);
                                                return;
                                            case 2:
                                                slaVar3.d.o1(i);
                                                return;
                                            default:
                                                toa toaVar4 = slaVar3.d;
                                                toaVar4.V0(i, toaVar4.m1, toaVar4.y1);
                                                return;
                                        }
                                    }
                                }, true);
                                K.c0();
                            }
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                }
            }
        });
        k.setOnTabLongClick(new jic() {
            @Override
            public final Object g(Integer num, Object obj) {
                wbb storiesController;
                byte b = r3;
                final sla slaVar2 = slaVar;
                tla tlaVar2 = tlaVar;
                switch (b) {
                    case 0:
                        Integer num2 = (Integer) obj;
                        if (tlaVar2.f) {
                            return Boolean.TRUE;
                        }
                        if (num.intValue() == -1) {
                            qj.P(slaVar2.a, slaVar2.b, slaVar2.c, new ik9(slaVar2, (byte) 29));
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !tlaVar2.f) {
                            final int intValue = num.intValue();
                            toa toaVar = slaVar2.d;
                            e eVar = toaVar.y1;
                            storiesController = toaVar.getStoriesController();
                            if (storiesController.h(toaVar.m1)) {
                                by5 K = by5.K(eVar, view);
                                K.Z(new wy8(slaVar2));
                                K.b(2131231770, of6.M0(2131744441, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        sla slaVar3 = slaVar2;
                                        switch (b2) {
                                            case 0:
                                                toa toaVar2 = slaVar3.d;
                                                toaVar2.U0(i, toaVar2.m1, toaVar2.y1);
                                                return;
                                            case 1:
                                                toa toaVar3 = slaVar3.d;
                                                toaVar3.W0(i, toaVar3.m1, toaVar3.y1);
                                                return;
                                            case 2:
                                                slaVar3.d.o1(i);
                                                return;
                                            default:
                                                toa toaVar4 = slaVar3.d;
                                                toaVar4.V0(i, toaVar4.m1, toaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                toaVar.g(new xt8(K, (byte) 16), eVar, toaVar.m1, intValue);
                                K.b(2131232124, of6.M0(2131744436, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        sla slaVar3 = slaVar2;
                                        switch (b2) {
                                            case 0:
                                                toa toaVar2 = slaVar3.d;
                                                toaVar2.U0(i, toaVar2.m1, toaVar2.y1);
                                                return;
                                            case 1:
                                                toa toaVar3 = slaVar3.d;
                                                toaVar3.W0(i, toaVar3.m1, toaVar3.y1);
                                                return;
                                            case 2:
                                                slaVar3.d.o1(i);
                                                return;
                                            default:
                                                toa toaVar4 = slaVar3.d;
                                                toaVar4.V0(i, toaVar4.m1, toaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232801, of6.M0(2131744433, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        sla slaVar3 = slaVar2;
                                        switch (b2) {
                                            case 0:
                                                toa toaVar2 = slaVar3.d;
                                                toaVar2.U0(i, toaVar2.m1, toaVar2.y1);
                                                return;
                                            case 1:
                                                toa toaVar3 = slaVar3.d;
                                                toaVar3.W0(i, toaVar3.m1, toaVar3.y1);
                                                return;
                                            case 2:
                                                slaVar3.d.o1(i);
                                                return;
                                            default:
                                                toa toaVar4 = slaVar3.d;
                                                toaVar4.V0(i, toaVar4.m1, toaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232116, of6.M0(2131744439, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        sla slaVar3 = slaVar2;
                                        switch (b2) {
                                            case 0:
                                                toa toaVar2 = slaVar3.d;
                                                toaVar2.U0(i, toaVar2.m1, toaVar2.y1);
                                                return;
                                            case 1:
                                                toa toaVar3 = slaVar3.d;
                                                toaVar3.W0(i, toaVar3.m1, toaVar3.y1);
                                                return;
                                            case 2:
                                                slaVar3.d.o1(i);
                                                return;
                                            default:
                                                toa toaVar4 = slaVar3.d;
                                                toaVar4.V0(i, toaVar4.m1, toaVar4.y1);
                                                return;
                                        }
                                    }
                                }, true);
                                K.c0();
                            }
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                }
            }
        });
        addView(k, sye.e(-1, 42, 48));
        c(!lbbVar.h.isEmpty(), false, true);
    }

    public final void a() {
        int i;
        uoc uocVar = this.b;
        if (uocVar != null) {
            i = uocVar.getCurrentTabId();
        } else {
            i = 0;
        }
        lbb lbbVar = this.c;
        boolean a = lbbVar.a();
        o09 o09Var = this.d;
        o09Var.a = a;
        this.a.l(true);
        c(!lbbVar.h.isEmpty(), true, false);
        int i2 = this.e;
        if (i2 > 0) {
            if (o09Var.i(i2) != -1) {
                ol.e3(new m09(this, this.e, (byte) 1), 500L);
                this.e = 0;
            }
        } else if (uocVar != null && i > 0 && lbbVar.b(i) == null) {
            uocVar.e(0, 0);
        }
    }

    public abstract void b();

    public final void c(boolean z, boolean z2, boolean z3) {
        if (this.r == z && !z3) {
            return;
        }
        this.r = z;
        setEnabled(z);
        ValueAnimator valueAnimator = this.h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.h = null;
        }
        float f = 0.0f;
        if (!z2) {
            if (z) {
                f = 1.0f;
            }
            this.n = f;
            b();
            return;
        }
        float f2 = this.n;
        if (z) {
            f = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.h = ofFloat;
        ofFloat.setDuration(480L);
        this.h.setInterpolator(j63.h);
        this.h.addUpdateListener(new lt7(this, (byte) 24));
        this.h.start();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ds7.k3 && ((Long) objArr[0]).longValue() == this.c.b) {
            a();
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.r && super.dispatchTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    public int getCurrentAlbumId() {
        return this.d.f(this.b.getCurrentPosition());
    }

    public float getVisibilityFactor() {
        return this.n;
    }

    public float getVisualHeight() {
        return getMeasuredHeight() * this.n;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lbb lbbVar = this.c;
        ds7.f(lbbVar.a).b(this, ds7.k3);
        if (this.r != lbbVar.h.isEmpty() && this.d.a == lbbVar.a()) {
            return;
        }
        a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ds7.f(this.c.a).n(this, ds7.k3);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        Rect rect = this.s;
        rect.set(0, 0, getMeasuredWidth(), (int) getVisualHeight());
        setClipBounds(rect);
    }

    public void setInitialTabId(int i) {
        if (this.d.i(i) != -1) {
            ol.e3(new m09(this, i, (byte) 0), 500L);
        } else {
            this.e = i;
        }
    }

    public void setReorderingAlbums(boolean z) {
        float f;
        float f2;
        if (this.f != z) {
            this.f = z;
            uoc uocVar = this.b;
            uocVar.setReordering(z);
            boolean z2 = this.f;
            tla tlaVar = (tla) this;
            toa toaVar = tlaVar.x;
            TextView textView = toaVar.t0;
            textView.setVisibility(0);
            ViewPropertyAnimator animate = textView.animate();
            float f3 = 1.0f;
            if (z2) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ViewPropertyAnimator alpha = animate.alpha(f);
            if (z2) {
                f2 = 1.0f;
            } else {
                f2 = 0.4f;
            }
            ViewPropertyAnimator scaleX = alpha.scaleX(f2);
            if (!z2) {
                f3 = 0.4f;
            }
            scaleX.scaleY(f3).withEndAction(new q88((byte) 14, tlaVar, z2)).start();
            toaVar.G1(true);
            toaVar.Q0();
            if (z) {
                e S = LaunchActivity.S();
                if (S instanceof ProfileActivity) {
                    ProfileActivity profileActivity = (ProfileActivity) S;
                    profileActivity.k3(false);
                    ol.d3(new n09(profileActivity, (byte) 0));
                }
            }
            if (!z) {
                ol.r(this.w);
                lbb lbbVar = this.c;
                lbbVar.e();
                lbbVar.f(false);
                int currentPosition = uocVar.getCurrentPosition();
                o09 o09Var = this.d;
                int f4 = o09Var.f(currentPosition);
                this.a.l(true);
                int i = o09Var.i(f4);
                uocVar.f(0.0f, i, i);
            }
        }
    }
}
