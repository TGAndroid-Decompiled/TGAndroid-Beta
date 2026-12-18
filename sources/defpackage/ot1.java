package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class ot1 extends ChatActivityEnterView {
    public int r9;
    public int s9;
    public int t9;
    public final zw1 u9;

    public ot1(zw1 zw1Var, Activity activity, l4b l4bVar, zw1 zw1Var2, boolean z, f6c f6cVar) {
        super(activity, l4bVar, zw1Var2, z, f6cVar);
        this.u9 = zw1Var;
    }

    @Override
    public final void T0(boolean z) {
        super.T0(z);
        zw1 zw1Var = this.u9;
        ko1 ko1Var = zw1Var.sc;
        if (ko1Var != null) {
            cm.f3(ko1Var);
            zw1Var.sc = null;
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
    public final void h1(float f) {
        this.u9.I5();
    }

    @Override
    public final void j1(int i, int i2) {
        a aVar;
        a aVar2;
        zw1 zw1Var = this.u9;
        if (zw1Var.d0 != null) {
            if (zw1Var.D0 != null) {
                if (zw1Var.kb <= 0.0f) {
                    aVar = ((e) zw1Var).actionBar;
                    if (aVar != null) {
                        aVar2 = ((e) zw1Var).actionBar;
                        if (aVar2.B()) {
                            return;
                        }
                    }
                } else {
                    return;
                }
            }
            this.f4 = true;
            this.s9 = this.I0.getMeasuredHeight();
            this.t9 = this.I0.getScrollY();
            zw1Var.p1.invalidate();
            zw1Var.g0 = zw1Var.d0.getBackgroundTop();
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
        this.u9.Yc();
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
        if (this.u9.lb != null) {
            return;
        }
        super.q1();
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        super.setVisibility(i);
        zw1 zw1Var = this.u9;
        i6g i6gVar = zw1Var.Nd;
        boolean z2 = false;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        if (getMeasuredWidth() > 0 && !zw1Var.Dd) {
            z2 = true;
        }
        i6gVar.s(1, z, z2);
        zw1Var.Yc();
    }

    public final void u3() {
        a aVar;
        i83 i83Var;
        i83 i83Var2;
        zw1 zw1Var = this.u9;
        aVar = ((e) zw1Var).actionBar;
        if (!aVar.B() && !zw1Var.f8()) {
            int backgroundTop = getBackgroundTop();
            int i = zw1Var.g0;
            if (i != 0 && backgroundTop != i && this.r9 == zw1Var.p1.getMeasuredHeight()) {
                int i2 = (this.L2 + zw1Var.g0) - backgroundTop;
                setAnimatedTop(i2);
                this.q2.invalidate();
                ValueAnimator valueAnimator = zw1Var.S9;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    zw1Var.S9.cancel();
                }
                View view = this.y2;
                if (view != null && view.getVisibility() == 0) {
                    this.y2.setTranslationY(((1.0f - getTopViewEnterProgress()) * this.y2.getLayoutParams().height) + this.L2);
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(i2, 0.0f);
                zw1Var.S9 = ofFloat;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final ot1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        byte b = r2;
                        ot1 ot1Var = this.b;
                        switch (b) {
                            case 0:
                                zw1 zw1Var2 = ot1Var.u9;
                                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                ot1Var.setAnimatedTop((int) floatValue);
                                View view2 = ot1Var.y2;
                                if (view2 != null && view2.getVisibility() == 0) {
                                    ot1Var.y2.setTranslationY(((1.0f - ot1Var.getTopViewEnterProgress()) * ot1Var.y2.getLayoutParams().height) + floatValue);
                                } else {
                                    zw1Var2.R7();
                                    zw1Var2.T7();
                                }
                                ot1Var.q2.invalidate();
                                ot1Var.invalidate();
                                return;
                            default:
                                ot1Var.I0.setOffsetY(((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                return;
                        }
                    }
                });
                zw1Var.S9.addListener(new fa1(this, (byte) 8));
                zw1Var.S9.setDuration(I0());
                ValueAnimator valueAnimator2 = zw1Var.S9;
                i83 i83Var3 = fe2.V;
                if (this.I1 > 0 && SystemClock.uptimeMillis() < this.I1 && (i83Var2 = this.J1) != null) {
                    i83Var3 = i83Var2;
                }
                valueAnimator2.setInterpolator(i83Var3);
                zw1Var.S9.setStartDelay(getLineAnimationDelay());
                if (!zw1Var.R9) {
                    zw1Var.S9.start();
                }
                zw1Var.R7();
                zw1Var.T7();
                zw1Var.g0 = 0;
            } else if (this.r9 != zw1Var.p1.getMeasuredHeight()) {
                zw1Var.g0 = 0;
            }
            if (this.f4) {
                float scrollY = (this.t9 - this.I0.getScrollY()) + (this.s9 - this.I0.getMeasuredHeight());
                yz1 yz1Var = this.I0;
                yz1Var.setOffsetY(yz1Var.getOffsetY() - scrollY);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.I0.getOffsetY(), 0.0f);
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final ot1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                        byte b = r2;
                        ot1 ot1Var = this.b;
                        switch (b) {
                            case 0:
                                zw1 zw1Var2 = ot1Var.u9;
                                float floatValue = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                ot1Var.setAnimatedTop((int) floatValue);
                                View view2 = ot1Var.y2;
                                if (view2 != null && view2.getVisibility() == 0) {
                                    ot1Var.y2.setTranslationY(((1.0f - ot1Var.getTopViewEnterProgress()) * ot1Var.y2.getLayoutParams().height) + floatValue);
                                } else {
                                    zw1Var2.R7();
                                    zw1Var2.T7();
                                }
                                ot1Var.q2.invalidate();
                                ot1Var.invalidate();
                                return;
                            default:
                                ot1Var.I0.setOffsetY(((Float) valueAnimator22.getAnimatedValue()).floatValue());
                                return;
                        }
                    }
                });
                ValueAnimator valueAnimator3 = zw1Var.T9;
                if (valueAnimator3 != null) {
                    valueAnimator3.cancel();
                }
                zw1Var.T9 = ofFloat2;
                ofFloat2.setDuration(I0());
                i83 i83Var4 = fe2.V;
                if (this.I1 > 0 && SystemClock.uptimeMillis() < this.I1 && (i83Var = this.J1) != null) {
                    i83Var4 = i83Var;
                }
                ofFloat2.setInterpolator(i83Var4);
                ofFloat2.setStartDelay(getLineAnimationDelay());
                ofFloat2.start();
                this.f4 = false;
            }
            this.r9 = zw1Var.p1.getMeasuredHeight();
            return;
        }
        ValueAnimator valueAnimator4 = zw1Var.T9;
        if (valueAnimator4 != null) {
            valueAnimator4.cancel();
        }
        ValueAnimator valueAnimator5 = zw1Var.S9;
        if (valueAnimator5 != null) {
            valueAnimator5.cancel();
        }
        zw1Var.g0 = 0;
        this.f4 = false;
    }

    @Override
    public final boolean w1() {
        if (!this.u9.i6) {
            return false;
        }
        return true;
    }
}
