package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class ju1 extends ChatActivityEnterView {
    public int A9;
    public int B9;
    public int C9;
    public final wx1 D9;

    public ju1(wx1 wx1Var, Activity activity, j5b j5bVar, wx1 wx1Var2, boolean z, z6c z6cVar) {
        super(activity, j5bVar, wx1Var2, z, z6cVar);
        this.D9 = wx1Var;
    }

    @Override
    public final boolean A1() {
        if (!this.D9.j6) {
            return false;
        }
        return true;
    }

    public final void B3() {
        a aVar;
        k93 k93Var;
        k93 k93Var2;
        wx1 wx1Var = this.D9;
        aVar = ((e) wx1Var).actionBar;
        if (!aVar.E() && !wx1Var.j8()) {
            int backgroundTop = getBackgroundTop();
            int i = wx1Var.h0;
            if (i != 0 && backgroundTop != i && this.A9 == wx1Var.q1.getMeasuredHeight()) {
                int i2 = (this.L2 + wx1Var.h0) - backgroundTop;
                setAnimatedTop(i2);
                this.q2.invalidate();
                ValueAnimator valueAnimator = wx1Var.U9;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    wx1Var.U9.cancel();
                }
                View view = this.y2;
                if (view != null && view.getVisibility() == 0) {
                    this.y2.setTranslationY(((1.0f - getTopViewEnterProgress()) * this.y2.getLayoutParams().height) + this.L2);
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(i2, 0.0f);
                wx1Var.U9 = ofFloat;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final ju1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        byte b = r2;
                        ju1 ju1Var = this.b;
                        switch (b) {
                            case 0:
                                wx1 wx1Var2 = ju1Var.D9;
                                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                ju1Var.setAnimatedTop((int) floatValue);
                                View view2 = ju1Var.y2;
                                if (view2 != null && view2.getVisibility() == 0) {
                                    ju1Var.y2.setTranslationY(((1.0f - ju1Var.getTopViewEnterProgress()) * ju1Var.y2.getLayoutParams().height) + floatValue);
                                } else {
                                    wx1Var2.T7();
                                    wx1Var2.V7();
                                }
                                ju1Var.q2.invalidate();
                                ju1Var.invalidate();
                                return;
                            default:
                                ju1Var.I0.setOffsetY(((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                return;
                        }
                    }
                });
                wx1Var.U9.addListener(new p01(this, (byte) 10));
                wx1Var.U9.setDuration(J0());
                ValueAnimator valueAnimator2 = wx1Var.U9;
                k93 k93Var3 = ff2.V;
                if (this.I1 > 0 && SystemClock.uptimeMillis() < this.I1 && (k93Var2 = this.J1) != null) {
                    k93Var3 = k93Var2;
                }
                valueAnimator2.setInterpolator(k93Var3);
                wx1Var.U9.setStartDelay(getLineAnimationDelay());
                if (!wx1Var.T9) {
                    wx1Var.U9.start();
                }
                wx1Var.T7();
                wx1Var.V7();
                wx1Var.h0 = 0;
            } else if (this.A9 != wx1Var.q1.getMeasuredHeight()) {
                wx1Var.h0 = 0;
            }
            if (this.f4) {
                float scrollY = (this.C9 - this.I0.getScrollY()) + (this.B9 - this.I0.getMeasuredHeight());
                u02 u02Var = this.I0;
                u02Var.setOffsetY(u02Var.getOffsetY() - scrollY);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.I0.getOffsetY(), 0.0f);
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final ju1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                        byte b = r2;
                        ju1 ju1Var = this.b;
                        switch (b) {
                            case 0:
                                wx1 wx1Var2 = ju1Var.D9;
                                float floatValue = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                ju1Var.setAnimatedTop((int) floatValue);
                                View view2 = ju1Var.y2;
                                if (view2 != null && view2.getVisibility() == 0) {
                                    ju1Var.y2.setTranslationY(((1.0f - ju1Var.getTopViewEnterProgress()) * ju1Var.y2.getLayoutParams().height) + floatValue);
                                } else {
                                    wx1Var2.T7();
                                    wx1Var2.V7();
                                }
                                ju1Var.q2.invalidate();
                                ju1Var.invalidate();
                                return;
                            default:
                                ju1Var.I0.setOffsetY(((Float) valueAnimator22.getAnimatedValue()).floatValue());
                                return;
                        }
                    }
                });
                ValueAnimator valueAnimator3 = wx1Var.V9;
                if (valueAnimator3 != null) {
                    valueAnimator3.cancel();
                }
                wx1Var.V9 = ofFloat2;
                ofFloat2.setDuration(J0());
                k93 k93Var4 = ff2.V;
                if (this.I1 > 0 && SystemClock.uptimeMillis() < this.I1 && (k93Var = this.J1) != null) {
                    k93Var4 = k93Var;
                }
                ofFloat2.setInterpolator(k93Var4);
                ofFloat2.setStartDelay(getLineAnimationDelay());
                ofFloat2.start();
                this.f4 = false;
            }
            this.A9 = wx1Var.q1.getMeasuredHeight();
            return;
        }
        ValueAnimator valueAnimator4 = wx1Var.V9;
        if (valueAnimator4 != null) {
            valueAnimator4.cancel();
        }
        ValueAnimator valueAnimator5 = wx1Var.U9;
        if (valueAnimator5 != null) {
            valueAnimator5.cancel();
        }
        wx1Var.h0 = 0;
        this.f4 = false;
    }

    @Override
    public final void U0(boolean z) {
        super.U0(z);
        wx1 wx1Var = this.D9;
        vo1 vo1Var = wx1Var.uc;
        if (vo1Var != null) {
            cn.g3(vo1Var);
            wx1Var.uc = null;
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
        this.D9.I5();
    }

    @Override
    public final void n1(int i, int i2) {
        a aVar;
        a aVar2;
        wx1 wx1Var = this.D9;
        if (wx1Var.e0 != null) {
            if (wx1Var.E0 != null) {
                if (wx1Var.mb <= 0.0f) {
                    aVar = ((e) wx1Var).actionBar;
                    if (aVar != null) {
                        aVar2 = ((e) wx1Var).actionBar;
                        if (aVar2.E()) {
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
            wx1Var.q1.invalidate();
            wx1Var.h0 = wx1Var.e0.getBackgroundTop();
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
        this.D9.fd();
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
        wx1 wx1Var = this.D9;
        l7g l7gVar = wx1Var.Rd;
        boolean z2 = false;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        if (getMeasuredWidth() > 0 && !wx1Var.Hd) {
            z2 = true;
        }
        l7gVar.s(1, z, z2);
        wx1Var.fd();
    }

    @Override
    public final void u1() {
        if (this.D9.nb != null) {
            return;
        }
        super.u1();
    }
}
