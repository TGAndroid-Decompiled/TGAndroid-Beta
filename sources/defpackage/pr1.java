package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class pr1 extends ChatActivityEnterView {
    public int Y7;
    public int Z7;
    public int a8;
    public final cv1 b8;

    public pr1(cv1 cv1Var, Activity activity, jpa jpaVar, cv1 cv1Var2, boolean z, kqb kqbVar) {
        super(activity, jpaVar, cv1Var2, z, kqbVar);
        this.b8 = cv1Var;
    }

    @Override
    public final void R0(boolean z) {
        super.R0(z);
        cv1 cv1Var = this.b8;
        jm1 jm1Var = cv1Var.dc;
        if (jm1Var != null) {
            gl.d3(jm1Var);
            cv1Var.dc = null;
        }
    }

    public final void X2() {
        a aVar;
        t43 t43Var;
        t43 t43Var2;
        cv1 cv1Var = this.b8;
        aVar = ((e) cv1Var).actionBar;
        if (!aVar.z() && !cv1Var.b8()) {
            int backgroundTop = getBackgroundTop();
            int i = cv1Var.d0;
            if (i != 0 && backgroundTop != i && this.Y7 == cv1Var.m1.getMeasuredHeight()) {
                int i2 = (this.I2 + cv1Var.d0) - backgroundTop;
                setAnimatedTop(i2);
                this.n2.invalidate();
                ValueAnimator valueAnimator = cv1Var.N9;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    cv1Var.N9.cancel();
                }
                View view = this.v2;
                if (view != null && view.getVisibility() == 0) {
                    this.v2.setTranslationY(((1.0f - getTopViewEnterProgress()) * this.v2.getLayoutParams().height) + this.I2);
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(i2, 0.0f);
                cv1Var.N9 = ofFloat;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final pr1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        byte b = r2;
                        pr1 pr1Var = this.b;
                        switch (b) {
                            case 0:
                                cv1 cv1Var2 = pr1Var.b8;
                                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                pr1Var.setAnimatedTop((int) floatValue);
                                View view2 = pr1Var.v2;
                                if (view2 != null && view2.getVisibility() == 0) {
                                    pr1Var.v2.setTranslationY(((1.0f - pr1Var.getTopViewEnterProgress()) * pr1Var.v2.getLayoutParams().height) + floatValue);
                                } else {
                                    cv1Var2.N7();
                                    cv1Var2.P7();
                                }
                                pr1Var.n2.invalidate();
                                pr1Var.invalidate();
                                return;
                            default:
                                pr1Var.F0.setOffsetY(((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                return;
                        }
                    }
                });
                cv1Var.N9.addListener(new lb1(this, (byte) 6));
                cv1Var.N9.setDuration(H0());
                ValueAnimator valueAnimator2 = cv1Var.N9;
                t43 t43Var3 = ib2.V;
                if (this.F1 > 0 && SystemClock.uptimeMillis() < this.F1 && (t43Var2 = this.G1) != null) {
                    t43Var3 = t43Var2;
                }
                valueAnimator2.setInterpolator(t43Var3);
                cv1Var.N9.setStartDelay(getLineAnimationDelay());
                if (!cv1Var.M9) {
                    cv1Var.N9.start();
                }
                cv1Var.N7();
                cv1Var.P7();
                cv1Var.d0 = 0;
            } else if (this.Y7 != cv1Var.m1.getMeasuredHeight()) {
                cv1Var.d0 = 0;
            }
            if (this.c4) {
                float scrollY = (this.a8 - this.F0.getScrollY()) + (this.Z7 - this.F0.getMeasuredHeight());
                wx1 wx1Var = this.F0;
                wx1Var.setOffsetY(wx1Var.getOffsetY() - scrollY);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.F0.getOffsetY(), 0.0f);
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final pr1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                        byte b = r2;
                        pr1 pr1Var = this.b;
                        switch (b) {
                            case 0:
                                cv1 cv1Var2 = pr1Var.b8;
                                float floatValue = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                pr1Var.setAnimatedTop((int) floatValue);
                                View view2 = pr1Var.v2;
                                if (view2 != null && view2.getVisibility() == 0) {
                                    pr1Var.v2.setTranslationY(((1.0f - pr1Var.getTopViewEnterProgress()) * pr1Var.v2.getLayoutParams().height) + floatValue);
                                } else {
                                    cv1Var2.N7();
                                    cv1Var2.P7();
                                }
                                pr1Var.n2.invalidate();
                                pr1Var.invalidate();
                                return;
                            default:
                                pr1Var.F0.setOffsetY(((Float) valueAnimator22.getAnimatedValue()).floatValue());
                                return;
                        }
                    }
                });
                ValueAnimator valueAnimator3 = cv1Var.O9;
                if (valueAnimator3 != null) {
                    valueAnimator3.cancel();
                }
                cv1Var.O9 = ofFloat2;
                ofFloat2.setDuration(H0());
                t43 t43Var4 = ib2.V;
                if (this.F1 > 0 && SystemClock.uptimeMillis() < this.F1 && (t43Var = this.G1) != null) {
                    t43Var4 = t43Var;
                }
                ofFloat2.setInterpolator(t43Var4);
                ofFloat2.setStartDelay(getLineAnimationDelay());
                ofFloat2.start();
                this.c4 = false;
            }
            this.Y7 = cv1Var.m1.getMeasuredHeight();
            return;
        }
        ValueAnimator valueAnimator4 = cv1Var.O9;
        if (valueAnimator4 != null) {
            valueAnimator4.cancel();
        }
        ValueAnimator valueAnimator5 = cv1Var.N9;
        if (valueAnimator5 != null) {
            valueAnimator5.cancel();
        }
        cv1Var.d0 = 0;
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
    public final void f1(float f) {
        this.b8.B5();
    }

    @Override
    public final void h1(int i, int i2) {
        a aVar;
        a aVar2;
        cv1 cv1Var = this.b8;
        if (cv1Var.a0 != null) {
            if (cv1Var.A0 != null) {
                if (cv1Var.cb <= 0.0f) {
                    aVar = ((e) cv1Var).actionBar;
                    if (aVar != null) {
                        aVar2 = ((e) cv1Var).actionBar;
                        if (aVar2.z()) {
                            return;
                        }
                    }
                } else {
                    return;
                }
            }
            this.c4 = true;
            this.Z7 = this.F0.getMeasuredHeight();
            this.a8 = this.F0.getScrollY();
            cv1Var.m1.invalidate();
            cv1Var.d0 = cv1Var.a0.getBackgroundTop();
        }
    }

    @Override
    public final void o1() {
        if (this.b8.db != null) {
            return;
        }
        super.o1();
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
    public final void setVisibility(int i) {
        boolean z;
        super.setVisibility(i);
        cv1 cv1Var = this.b8;
        vnf vnfVar = cv1Var.yd;
        boolean z2 = false;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        if (getMeasuredWidth() > 0 && !cv1Var.od) {
            z2 = true;
        }
        vnfVar.s(1, z, z2);
    }

    @Override
    public final boolean u1() {
        if (!this.b8.f6) {
            return false;
        }
        return true;
    }
}
