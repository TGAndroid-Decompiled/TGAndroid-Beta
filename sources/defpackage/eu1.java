package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class eu1 extends ChatActivityEnterView {
    public int A9;
    public int B9;
    public int C9;
    public final rx1 D9;

    public eu1(rx1 rx1Var, Activity activity, b6b b6bVar, rx1 rx1Var2, boolean z, krd krdVar) {
        super(activity, b6bVar, rx1Var2, z, krdVar);
        this.D9 = rx1Var;
    }

    @Override
    public final boolean A1() {
        if (!this.D9.k6) {
            return false;
        }
        return true;
    }

    public final void A3() {
        a aVar;
        d93 d93Var;
        d93 d93Var2;
        rx1 rx1Var = this.D9;
        aVar = ((e) rx1Var).actionBar;
        if (!aVar.D() && !rx1Var.m8()) {
            int backgroundTop = getBackgroundTop();
            int i = rx1Var.h0;
            if (i != 0 && backgroundTop != i && this.A9 == rx1Var.q1.getMeasuredHeight()) {
                int i2 = (this.L2 + rx1Var.h0) - backgroundTop;
                setAnimatedTop(i2);
                this.q2.invalidate();
                ValueAnimator valueAnimator = rx1Var.V9;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    rx1Var.V9.cancel();
                }
                View view = this.y2;
                if (view != null && view.getVisibility() == 0) {
                    this.y2.setTranslationY(((1.0f - getTopViewEnterProgress()) * this.y2.getLayoutParams().height) + this.L2);
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(i2, 0.0f);
                rx1Var.V9 = ofFloat;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final eu1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        byte b = r2;
                        eu1 eu1Var = this.b;
                        switch (b) {
                            case 0:
                                rx1 rx1Var2 = eu1Var.D9;
                                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                eu1Var.setAnimatedTop((int) floatValue);
                                View view2 = eu1Var.y2;
                                if (view2 != null && view2.getVisibility() == 0) {
                                    eu1Var.y2.setTranslationY(((1.0f - eu1Var.getTopViewEnterProgress()) * eu1Var.y2.getLayoutParams().height) + floatValue);
                                } else {
                                    rx1Var2.W7();
                                    rx1Var2.Y7();
                                }
                                eu1Var.q2.invalidate();
                                eu1Var.invalidate();
                                return;
                            default:
                                eu1Var.I0.setOffsetY(((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                return;
                        }
                    }
                });
                rx1Var.V9.addListener(new k01(this, (byte) 10));
                rx1Var.V9.setDuration(J0());
                ValueAnimator valueAnimator2 = rx1Var.V9;
                d93 d93Var3 = ye2.V;
                if (this.I1 > 0 && SystemClock.uptimeMillis() < this.I1 && (d93Var2 = this.J1) != null) {
                    d93Var3 = d93Var2;
                }
                valueAnimator2.setInterpolator(d93Var3);
                rx1Var.V9.setStartDelay(getLineAnimationDelay());
                if (!rx1Var.U9) {
                    rx1Var.V9.start();
                }
                rx1Var.W7();
                rx1Var.Y7();
                rx1Var.h0 = 0;
            } else if (this.A9 != rx1Var.q1.getMeasuredHeight()) {
                rx1Var.h0 = 0;
            }
            if (this.f4) {
                float scrollY = (this.C9 - this.I0.getScrollY()) + (this.B9 - this.I0.getMeasuredHeight());
                p02 p02Var = this.I0;
                p02Var.setOffsetY(p02Var.getOffsetY() - scrollY);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.I0.getOffsetY(), 0.0f);
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final eu1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                        byte b = r2;
                        eu1 eu1Var = this.b;
                        switch (b) {
                            case 0:
                                rx1 rx1Var2 = eu1Var.D9;
                                float floatValue = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                eu1Var.setAnimatedTop((int) floatValue);
                                View view2 = eu1Var.y2;
                                if (view2 != null && view2.getVisibility() == 0) {
                                    eu1Var.y2.setTranslationY(((1.0f - eu1Var.getTopViewEnterProgress()) * eu1Var.y2.getLayoutParams().height) + floatValue);
                                } else {
                                    rx1Var2.W7();
                                    rx1Var2.Y7();
                                }
                                eu1Var.q2.invalidate();
                                eu1Var.invalidate();
                                return;
                            default:
                                eu1Var.I0.setOffsetY(((Float) valueAnimator22.getAnimatedValue()).floatValue());
                                return;
                        }
                    }
                });
                ValueAnimator valueAnimator3 = rx1Var.W9;
                if (valueAnimator3 != null) {
                    valueAnimator3.cancel();
                }
                rx1Var.W9 = ofFloat2;
                ofFloat2.setDuration(J0());
                d93 d93Var4 = ye2.V;
                if (this.I1 > 0 && SystemClock.uptimeMillis() < this.I1 && (d93Var = this.J1) != null) {
                    d93Var4 = d93Var;
                }
                ofFloat2.setInterpolator(d93Var4);
                ofFloat2.setStartDelay(getLineAnimationDelay());
                ofFloat2.start();
                this.f4 = false;
            }
            this.A9 = rx1Var.q1.getMeasuredHeight();
            return;
        }
        ValueAnimator valueAnimator4 = rx1Var.W9;
        if (valueAnimator4 != null) {
            valueAnimator4.cancel();
        }
        ValueAnimator valueAnimator5 = rx1Var.V9;
        if (valueAnimator5 != null) {
            valueAnimator5.cancel();
        }
        rx1Var.h0 = 0;
        this.f4 = false;
    }

    @Override
    public final void U0(boolean z) {
        super.U0(z);
        rx1 rx1Var = this.D9;
        ro1 ro1Var = rx1Var.vc;
        if (ro1Var != null) {
            an.h3(ro1Var);
            rx1Var.vc = null;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (getAlpha() != 1.0f) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void l1(float f) {
        this.D9.J5();
    }

    @Override
    public final void n1(int i, int i2) {
        a aVar;
        a aVar2;
        rx1 rx1Var = this.D9;
        if (rx1Var.e0 != null) {
            if (rx1Var.E0 != null) {
                if (rx1Var.nb <= 0.0f) {
                    aVar = ((e) rx1Var).actionBar;
                    if (aVar != null) {
                        aVar2 = ((e) rx1Var).actionBar;
                        if (aVar2.D()) {
                            return;
                        }
                    }
                } else {
                    return;
                }
            }
            this.f4 = true;
            this.B9 = this.I0.getMeasuredHeight();
            this.C9 = this.I0.getScrollY();
            rx1Var.q1.invalidate();
            rx1Var.h0 = rx1Var.e0.getBackgroundTop();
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
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.D9.jd();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (getAlpha() != 1.0f) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        super.setVisibility(i);
        rx1 rx1Var = this.D9;
        bsh bshVar = rx1Var.Sd;
        boolean z2 = false;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        if (getMeasuredWidth() > 0 && !rx1Var.Id) {
            z2 = true;
        }
        bshVar.s(1, z, z2);
        rx1Var.jd();
    }

    @Override
    public final void u1() {
        if (this.D9.ob != null) {
            return;
        }
        super.u1();
    }
}
