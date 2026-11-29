package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class ns1 extends ChatActivityEnterView {
    public int g8;
    public int h8;
    public int i8;
    public final zv1 j8;

    public ns1(zv1 zv1Var, Activity activity, rpa rpaVar, zv1 zv1Var2, boolean z, wqb wqbVar) {
        super(activity, rpaVar, zv1Var2, z, wqbVar);
        this.j8 = zv1Var;
    }

    @Override
    public final void R0(boolean z) {
        super.R0(z);
        zv1 zv1Var = this.j8;
        hn1 hn1Var = zv1Var.dc;
        if (hn1Var != null) {
            hm.c3(hn1Var);
            zv1Var.dc = null;
        }
    }

    public final void b3() {
        a aVar;
        r53 r53Var;
        r53 r53Var2;
        zv1 zv1Var = this.j8;
        aVar = ((e) zv1Var).actionBar;
        if (!aVar.z() && !zv1Var.c8()) {
            int backgroundTop = getBackgroundTop();
            int i = zv1Var.d0;
            if (i != 0 && backgroundTop != i && this.g8 == zv1Var.m1.getMeasuredHeight()) {
                int i2 = (this.I2 + zv1Var.d0) - backgroundTop;
                setAnimatedTop(i2);
                this.n2.invalidate();
                ValueAnimator valueAnimator = zv1Var.N9;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    zv1Var.N9.cancel();
                }
                View view = this.v2;
                if (view != null && view.getVisibility() == 0) {
                    this.v2.setTranslationY(((1.0f - getTopViewEnterProgress()) * this.v2.getLayoutParams().height) + this.I2);
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(i2, 0.0f);
                zv1Var.N9 = ofFloat;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final ns1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        byte b = r2;
                        ns1 ns1Var = this.b;
                        switch (b) {
                            case 0:
                                zv1 zv1Var2 = ns1Var.j8;
                                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                ns1Var.setAnimatedTop((int) floatValue);
                                View view2 = ns1Var.v2;
                                if (view2 != null && view2.getVisibility() == 0) {
                                    ns1Var.v2.setTranslationY(((1.0f - ns1Var.getTopViewEnterProgress()) * ns1Var.v2.getLayoutParams().height) + floatValue);
                                } else {
                                    zv1Var2.O7();
                                    zv1Var2.Q7();
                                }
                                ns1Var.n2.invalidate();
                                ns1Var.invalidate();
                                return;
                            default:
                                ns1Var.F0.setOffsetY(((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                return;
                        }
                    }
                });
                zv1Var.N9.addListener(new c91(this, (byte) 8));
                zv1Var.N9.setDuration(H0());
                ValueAnimator valueAnimator2 = zv1Var.N9;
                r53 r53Var3 = fc2.V;
                if (this.F1 > 0 && SystemClock.uptimeMillis() < this.F1 && (r53Var2 = this.G1) != null) {
                    r53Var3 = r53Var2;
                }
                valueAnimator2.setInterpolator(r53Var3);
                zv1Var.N9.setStartDelay(getLineAnimationDelay());
                if (!zv1Var.M9) {
                    zv1Var.N9.start();
                }
                zv1Var.O7();
                zv1Var.Q7();
                zv1Var.d0 = 0;
            } else if (this.g8 != zv1Var.m1.getMeasuredHeight()) {
                zv1Var.d0 = 0;
            }
            if (this.c4) {
                float scrollY = (this.i8 - this.F0.getScrollY()) + (this.h8 - this.F0.getMeasuredHeight());
                ty1 ty1Var = this.F0;
                ty1Var.setOffsetY(ty1Var.getOffsetY() - scrollY);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.F0.getOffsetY(), 0.0f);
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final ns1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                        byte b = r2;
                        ns1 ns1Var = this.b;
                        switch (b) {
                            case 0:
                                zv1 zv1Var2 = ns1Var.j8;
                                float floatValue = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                ns1Var.setAnimatedTop((int) floatValue);
                                View view2 = ns1Var.v2;
                                if (view2 != null && view2.getVisibility() == 0) {
                                    ns1Var.v2.setTranslationY(((1.0f - ns1Var.getTopViewEnterProgress()) * ns1Var.v2.getLayoutParams().height) + floatValue);
                                } else {
                                    zv1Var2.O7();
                                    zv1Var2.Q7();
                                }
                                ns1Var.n2.invalidate();
                                ns1Var.invalidate();
                                return;
                            default:
                                ns1Var.F0.setOffsetY(((Float) valueAnimator22.getAnimatedValue()).floatValue());
                                return;
                        }
                    }
                });
                ValueAnimator valueAnimator3 = zv1Var.O9;
                if (valueAnimator3 != null) {
                    valueAnimator3.cancel();
                }
                zv1Var.O9 = ofFloat2;
                ofFloat2.setDuration(H0());
                r53 r53Var4 = fc2.V;
                if (this.F1 > 0 && SystemClock.uptimeMillis() < this.F1 && (r53Var = this.G1) != null) {
                    r53Var4 = r53Var;
                }
                ofFloat2.setInterpolator(r53Var4);
                ofFloat2.setStartDelay(getLineAnimationDelay());
                ofFloat2.start();
                this.c4 = false;
            }
            this.g8 = zv1Var.m1.getMeasuredHeight();
            return;
        }
        ValueAnimator valueAnimator4 = zv1Var.O9;
        if (valueAnimator4 != null) {
            valueAnimator4.cancel();
        }
        ValueAnimator valueAnimator5 = zv1Var.N9;
        if (valueAnimator5 != null) {
            valueAnimator5.cancel();
        }
        zv1Var.d0 = 0;
        this.c4 = false;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (getAlpha() != 1.0f) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void h1(float f) {
        this.j8.C5();
    }

    @Override
    public final void j1(int i, int i2) {
        a aVar;
        a aVar2;
        zv1 zv1Var = this.j8;
        if (zv1Var.a0 != null) {
            if (zv1Var.A0 != null) {
                if (zv1Var.cb <= 0.0f) {
                    aVar = ((e) zv1Var).actionBar;
                    if (aVar != null) {
                        aVar2 = ((e) zv1Var).actionBar;
                        if (aVar2.z()) {
                            return;
                        }
                    }
                } else {
                    return;
                }
            }
            this.c4 = true;
            this.h8 = this.F0.getMeasuredHeight();
            this.i8 = this.F0.getScrollY();
            zv1Var.m1.invalidate();
            zv1Var.d0 = zv1Var.a0.getBackgroundTop();
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (getAlpha() != 1.0f) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (getAlpha() != 1.0f) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public final void q1() {
        if (this.j8.db != null) {
            return;
        }
        super.q1();
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        super.setVisibility(i);
        zv1 zv1Var = this.j8;
        hof hofVar = zv1Var.Ad;
        boolean z2 = false;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        if (getMeasuredWidth() > 0 && !zv1Var.qd) {
            z2 = true;
        }
        hofVar.s(1, z, z2);
    }

    @Override
    public final boolean w1() {
        if (!this.j8.f6) {
            return false;
        }
        return true;
    }
}
