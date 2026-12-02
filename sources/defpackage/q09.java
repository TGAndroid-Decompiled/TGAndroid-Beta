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
public abstract class q09 extends FrameLayout implements as7 {
    public final rr0 a;
    public final voc b;
    public final mbb c;
    public final p09 d;
    public int e;
    public boolean f;
    public ValueAnimator h;
    public float n;
    public boolean r;
    public final Rect s;
    public final rj8 w;

    public q09(Context context, mbb mbbVar, final tla tlaVar) {
        super(context);
        this.s = new Rect();
        this.c = mbbVar;
        Objects.requireNonNull(mbbVar);
        this.w = new rj8(mbbVar, (byte) 20);
        final ula ulaVar = (ula) this;
        rr0 rr0Var = new rr0(ulaVar, context, tlaVar, (byte) 2);
        this.a = rr0Var;
        rr0Var.setAllowDisallowInterceptTouch(true);
        p09 p09Var = new p09(ulaVar);
        this.d = p09Var;
        p09Var.a = mbbVar.a();
        rr0Var.setAdapter(p09Var);
        rr0Var.setTranslationY(ol.M(42.0f));
        voc k = rr0Var.k(10, true);
        this.b = k;
        k.h(xtb.xi, xtb.G6, xtb.vi, xtb.yi, xtb.s8);
        k.r = 12;
        k.setPreTabClick(new kic() {
            @Override
            public final Object g(Integer num, Object obj) {
                xbb storiesController;
                byte b = r3;
                final tla tlaVar2 = tlaVar;
                ula ulaVar2 = ulaVar;
                switch (b) {
                    case 0:
                        Integer num2 = (Integer) obj;
                        if (ulaVar2.f) {
                            return Boolean.TRUE;
                        }
                        if (num.intValue() == -1) {
                            qj.P(tlaVar2.a, tlaVar2.b, tlaVar2.c, new jk9(tlaVar2, (byte) 29));
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !ulaVar2.f) {
                            final int intValue = num.intValue();
                            uoa uoaVar = tlaVar2.d;
                            e eVar = uoaVar.y1;
                            storiesController = uoaVar.getStoriesController();
                            if (storiesController.h(uoaVar.m1)) {
                                cy5 K = cy5.K(eVar, view);
                                K.Z(new xy8(tlaVar2));
                                K.b(2131231770, pf6.M0(2131744441, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        tla tlaVar3 = tlaVar2;
                                        switch (b2) {
                                            case 0:
                                                uoa uoaVar2 = tlaVar3.d;
                                                uoaVar2.U0(i, uoaVar2.m1, uoaVar2.y1);
                                                return;
                                            case 1:
                                                uoa uoaVar3 = tlaVar3.d;
                                                uoaVar3.W0(i, uoaVar3.m1, uoaVar3.y1);
                                                return;
                                            case 2:
                                                tlaVar3.d.o1(i);
                                                return;
                                            default:
                                                uoa uoaVar4 = tlaVar3.d;
                                                uoaVar4.V0(i, uoaVar4.m1, uoaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                uoaVar.g(new yt8(K, (byte) 16), eVar, uoaVar.m1, intValue);
                                K.b(2131232124, pf6.M0(2131744436, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        tla tlaVar3 = tlaVar2;
                                        switch (b2) {
                                            case 0:
                                                uoa uoaVar2 = tlaVar3.d;
                                                uoaVar2.U0(i, uoaVar2.m1, uoaVar2.y1);
                                                return;
                                            case 1:
                                                uoa uoaVar3 = tlaVar3.d;
                                                uoaVar3.W0(i, uoaVar3.m1, uoaVar3.y1);
                                                return;
                                            case 2:
                                                tlaVar3.d.o1(i);
                                                return;
                                            default:
                                                uoa uoaVar4 = tlaVar3.d;
                                                uoaVar4.V0(i, uoaVar4.m1, uoaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232801, pf6.M0(2131744433, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        tla tlaVar3 = tlaVar2;
                                        switch (b2) {
                                            case 0:
                                                uoa uoaVar2 = tlaVar3.d;
                                                uoaVar2.U0(i, uoaVar2.m1, uoaVar2.y1);
                                                return;
                                            case 1:
                                                uoa uoaVar3 = tlaVar3.d;
                                                uoaVar3.W0(i, uoaVar3.m1, uoaVar3.y1);
                                                return;
                                            case 2:
                                                tlaVar3.d.o1(i);
                                                return;
                                            default:
                                                uoa uoaVar4 = tlaVar3.d;
                                                uoaVar4.V0(i, uoaVar4.m1, uoaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232116, pf6.M0(2131744439, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        tla tlaVar3 = tlaVar2;
                                        switch (b2) {
                                            case 0:
                                                uoa uoaVar2 = tlaVar3.d;
                                                uoaVar2.U0(i, uoaVar2.m1, uoaVar2.y1);
                                                return;
                                            case 1:
                                                uoa uoaVar3 = tlaVar3.d;
                                                uoaVar3.W0(i, uoaVar3.m1, uoaVar3.y1);
                                                return;
                                            case 2:
                                                tlaVar3.d.o1(i);
                                                return;
                                            default:
                                                uoa uoaVar4 = tlaVar3.d;
                                                uoaVar4.V0(i, uoaVar4.m1, uoaVar4.y1);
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
        k.setOnTabLongClick(new kic() {
            @Override
            public final Object g(Integer num, Object obj) {
                xbb storiesController;
                byte b = r3;
                final tla tlaVar2 = tlaVar;
                ula ulaVar2 = ulaVar;
                switch (b) {
                    case 0:
                        Integer num2 = (Integer) obj;
                        if (ulaVar2.f) {
                            return Boolean.TRUE;
                        }
                        if (num.intValue() == -1) {
                            qj.P(tlaVar2.a, tlaVar2.b, tlaVar2.c, new jk9(tlaVar2, (byte) 29));
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !ulaVar2.f) {
                            final int intValue = num.intValue();
                            uoa uoaVar = tlaVar2.d;
                            e eVar = uoaVar.y1;
                            storiesController = uoaVar.getStoriesController();
                            if (storiesController.h(uoaVar.m1)) {
                                cy5 K = cy5.K(eVar, view);
                                K.Z(new xy8(tlaVar2));
                                K.b(2131231770, pf6.M0(2131744441, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        tla tlaVar3 = tlaVar2;
                                        switch (b2) {
                                            case 0:
                                                uoa uoaVar2 = tlaVar3.d;
                                                uoaVar2.U0(i, uoaVar2.m1, uoaVar2.y1);
                                                return;
                                            case 1:
                                                uoa uoaVar3 = tlaVar3.d;
                                                uoaVar3.W0(i, uoaVar3.m1, uoaVar3.y1);
                                                return;
                                            case 2:
                                                tlaVar3.d.o1(i);
                                                return;
                                            default:
                                                uoa uoaVar4 = tlaVar3.d;
                                                uoaVar4.V0(i, uoaVar4.m1, uoaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                uoaVar.g(new yt8(K, (byte) 16), eVar, uoaVar.m1, intValue);
                                K.b(2131232124, pf6.M0(2131744436, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        tla tlaVar3 = tlaVar2;
                                        switch (b2) {
                                            case 0:
                                                uoa uoaVar2 = tlaVar3.d;
                                                uoaVar2.U0(i, uoaVar2.m1, uoaVar2.y1);
                                                return;
                                            case 1:
                                                uoa uoaVar3 = tlaVar3.d;
                                                uoaVar3.W0(i, uoaVar3.m1, uoaVar3.y1);
                                                return;
                                            case 2:
                                                tlaVar3.d.o1(i);
                                                return;
                                            default:
                                                uoa uoaVar4 = tlaVar3.d;
                                                uoaVar4.V0(i, uoaVar4.m1, uoaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232801, pf6.M0(2131744433, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        tla tlaVar3 = tlaVar2;
                                        switch (b2) {
                                            case 0:
                                                uoa uoaVar2 = tlaVar3.d;
                                                uoaVar2.U0(i, uoaVar2.m1, uoaVar2.y1);
                                                return;
                                            case 1:
                                                uoa uoaVar3 = tlaVar3.d;
                                                uoaVar3.W0(i, uoaVar3.m1, uoaVar3.y1);
                                                return;
                                            case 2:
                                                tlaVar3.d.o1(i);
                                                return;
                                            default:
                                                uoa uoaVar4 = tlaVar3.d;
                                                uoaVar4.V0(i, uoaVar4.m1, uoaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232116, pf6.M0(2131744439, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        tla tlaVar3 = tlaVar2;
                                        switch (b2) {
                                            case 0:
                                                uoa uoaVar2 = tlaVar3.d;
                                                uoaVar2.U0(i, uoaVar2.m1, uoaVar2.y1);
                                                return;
                                            case 1:
                                                uoa uoaVar3 = tlaVar3.d;
                                                uoaVar3.W0(i, uoaVar3.m1, uoaVar3.y1);
                                                return;
                                            case 2:
                                                tlaVar3.d.o1(i);
                                                return;
                                            default:
                                                uoa uoaVar4 = tlaVar3.d;
                                                uoaVar4.V0(i, uoaVar4.m1, uoaVar4.y1);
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
        addView(k, tye.e(-1, 42, 48));
        c(!mbbVar.h.isEmpty(), false, true);
    }

    public final void a() {
        int i;
        voc vocVar = this.b;
        if (vocVar != null) {
            i = vocVar.getCurrentTabId();
        } else {
            i = 0;
        }
        mbb mbbVar = this.c;
        boolean a = mbbVar.a();
        p09 p09Var = this.d;
        p09Var.a = a;
        this.a.l(true);
        c(!mbbVar.h.isEmpty(), true, false);
        int i2 = this.e;
        if (i2 > 0) {
            if (p09Var.i(i2) != -1) {
                ol.e3(new n09(this, this.e, (byte) 1), 500L);
                this.e = 0;
            }
        } else if (vocVar != null && i > 0 && mbbVar.b(i) == null) {
            vocVar.e(0, 0);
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
        this.h.addUpdateListener(new mt7(this, (byte) 24));
        this.h.start();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.k3 && ((Long) objArr[0]).longValue() == this.c.b) {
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
        mbb mbbVar = this.c;
        es7.f(mbbVar.a).b(this, es7.k3);
        if (this.r != mbbVar.h.isEmpty() && this.d.a == mbbVar.a()) {
            return;
        }
        a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        es7.f(this.c.a).n(this, es7.k3);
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
            ol.e3(new n09(this, i, (byte) 0), 500L);
        } else {
            this.e = i;
        }
    }

    public void setReorderingAlbums(boolean z) {
        float f;
        float f2;
        if (this.f != z) {
            this.f = z;
            voc vocVar = this.b;
            vocVar.setReordering(z);
            boolean z2 = this.f;
            ula ulaVar = (ula) this;
            uoa uoaVar = ulaVar.x;
            TextView textView = uoaVar.t0;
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
            scaleX.scaleY(f3).withEndAction(new r88((byte) 14, ulaVar, z2)).start();
            uoaVar.G1(true);
            uoaVar.Q0();
            if (z) {
                e S = LaunchActivity.S();
                if (S instanceof ProfileActivity) {
                    ProfileActivity profileActivity = (ProfileActivity) S;
                    profileActivity.k3(false);
                    ol.d3(new o09(profileActivity, (byte) 0));
                }
            }
            if (!z) {
                ol.r(this.w);
                mbb mbbVar = this.c;
                mbbVar.e();
                mbbVar.f(false);
                int currentPosition = vocVar.getCurrentPosition();
                p09 p09Var = this.d;
                int f4 = p09Var.f(currentPosition);
                this.a.l(true);
                int i = p09Var.i(f4);
                vocVar.f(0.0f, i, i);
            }
        }
    }
}
