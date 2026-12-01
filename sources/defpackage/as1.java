package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class as1 extends ChatActivityEnterView {
    public int Y7;
    public int Z7;
    public int a8;
    public final ov1 b8;

    public as1(ov1 ov1Var, Activity activity, sra sraVar, ov1 ov1Var2, boolean z, vsb vsbVar) {
        super(activity, sraVar, ov1Var2, z, vsbVar);
        this.b8 = ov1Var;
    }

    @Override
    public final void R0(boolean z) {
        super.R0(z);
        ov1 ov1Var = this.b8;
        vm1 vm1Var = ov1Var.gc;
        if (vm1Var != null) {
            gl.d3(vm1Var);
            ov1Var.gc = null;
        }
    }

    public final void W2() {
        q53 q53Var;
        q53 q53Var2;
        ov1 ov1Var = this.b8;
        if (!ov1.z3(ov1Var).C() && !ov1Var.a8()) {
            int backgroundTop = getBackgroundTop();
            int i = ov1Var.d0;
            if (i != 0 && backgroundTop != i && this.Y7 == ov1Var.m1.getMeasuredHeight()) {
                int i2 = (this.I2 + ov1Var.d0) - backgroundTop;
                setAnimatedTop(i2);
                this.n2.invalidate();
                ValueAnimator valueAnimator = ov1Var.O9;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    ov1Var.O9.cancel();
                }
                View view = this.v2;
                if (view != null && view.getVisibility() == 0) {
                    this.v2.setTranslationY(((1.0f - getTopViewEnterProgress()) * this.v2.getLayoutParams().height) + this.I2);
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(i2, 0.0f);
                ov1Var.O9 = ofFloat;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final as1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        byte b = r2;
                        as1 as1Var = this.b;
                        switch (b) {
                            case 0:
                                ov1 ov1Var2 = as1Var.b8;
                                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                as1Var.setAnimatedTop((int) floatValue);
                                View view2 = as1Var.v2;
                                if (view2 != null && view2.getVisibility() == 0) {
                                    as1Var.v2.setTranslationY(((1.0f - as1Var.getTopViewEnterProgress()) * as1Var.v2.getLayoutParams().height) + floatValue);
                                } else {
                                    ov1Var2.M7();
                                    ov1Var2.O7();
                                }
                                as1Var.n2.invalidate();
                                as1Var.invalidate();
                                return;
                            default:
                                as1Var.F0.setOffsetY(((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                return;
                        }
                    }
                });
                ov1Var.O9.addListener(new n81(this, (byte) 8));
                ov1Var.O9.setDuration(H0());
                ValueAnimator valueAnimator2 = ov1Var.O9;
                q53 q53Var3 = cc2.V;
                if (this.F1 > 0 && SystemClock.uptimeMillis() < this.F1 && (q53Var2 = this.G1) != null) {
                    q53Var3 = q53Var2;
                }
                valueAnimator2.setInterpolator(q53Var3);
                ov1Var.O9.setStartDelay(getLineAnimationDelay());
                if (!ov1Var.N9) {
                    ov1Var.O9.start();
                }
                ov1Var.M7();
                ov1Var.O7();
                ov1Var.d0 = 0;
            } else if (this.Y7 != ov1Var.m1.getMeasuredHeight()) {
                ov1Var.d0 = 0;
            }
            if (this.c4) {
                float scrollY = (this.a8 - this.F0.getScrollY()) + (this.Z7 - this.F0.getMeasuredHeight());
                iy1 iy1Var = this.F0;
                iy1Var.setOffsetY(iy1Var.getOffsetY() - scrollY);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.F0.getOffsetY(), 0.0f);
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final as1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                        byte b = r2;
                        as1 as1Var = this.b;
                        switch (b) {
                            case 0:
                                ov1 ov1Var2 = as1Var.b8;
                                float floatValue = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                as1Var.setAnimatedTop((int) floatValue);
                                View view2 = as1Var.v2;
                                if (view2 != null && view2.getVisibility() == 0) {
                                    as1Var.v2.setTranslationY(((1.0f - as1Var.getTopViewEnterProgress()) * as1Var.v2.getLayoutParams().height) + floatValue);
                                } else {
                                    ov1Var2.M7();
                                    ov1Var2.O7();
                                }
                                as1Var.n2.invalidate();
                                as1Var.invalidate();
                                return;
                            default:
                                as1Var.F0.setOffsetY(((Float) valueAnimator22.getAnimatedValue()).floatValue());
                                return;
                        }
                    }
                });
                ValueAnimator valueAnimator3 = ov1Var.P9;
                if (valueAnimator3 != null) {
                    valueAnimator3.cancel();
                }
                ov1Var.P9 = ofFloat2;
                ofFloat2.setDuration(H0());
                q53 q53Var4 = cc2.V;
                if (this.F1 > 0 && SystemClock.uptimeMillis() < this.F1 && (q53Var = this.G1) != null) {
                    q53Var4 = q53Var;
                }
                ofFloat2.setInterpolator(q53Var4);
                ofFloat2.setStartDelay(getLineAnimationDelay());
                ofFloat2.start();
                this.c4 = false;
            }
            this.Y7 = ov1Var.m1.getMeasuredHeight();
            return;
        }
        ValueAnimator valueAnimator4 = ov1Var.P9;
        if (valueAnimator4 != null) {
            valueAnimator4.cancel();
        }
        ValueAnimator valueAnimator5 = ov1Var.O9;
        if (valueAnimator5 != null) {
            valueAnimator5.cancel();
        }
        ov1Var.d0 = 0;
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
        ov1 ov1Var = this.b8;
        if (ov1Var.a0 != null) {
            if (ov1Var.A0 != null) {
                if (ov1Var.db <= 0.0f) {
                    if (ov1.B3(ov1Var) != null && ov1.C3(ov1Var).C()) {
                        return;
                    }
                } else {
                    return;
                }
            }
            this.c4 = true;
            this.Z7 = this.F0.getMeasuredHeight();
            this.a8 = this.F0.getScrollY();
            ov1Var.m1.invalidate();
            ov1Var.d0 = ov1Var.a0.getBackgroundTop();
        }
    }

    @Override
    public final void o1() {
        if (this.b8.eb != null) {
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
        ov1 ov1Var = this.b8;
        mqf mqfVar = ov1Var.Bd;
        boolean z2 = false;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        if (getMeasuredWidth() > 0 && !ov1Var.rd) {
            z2 = true;
        }
        mqfVar.s(1, z, z2);
    }

    @Override
    public final boolean u1() {
        if (!this.b8.f6) {
            return false;
        }
        return true;
    }
}
