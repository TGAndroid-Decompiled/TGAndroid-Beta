package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class lu1 extends ChatActivityEnterView {
    public int A9;
    public int B9;
    public int C9;
    public final yx1 D9;

    public lu1(yx1 yx1Var, Activity activity, i6b i6bVar, yx1 yx1Var2, boolean z, h8c h8cVar) {
        super(activity, i6bVar, yx1Var2, z, h8cVar);
        this.D9 = yx1Var;
    }

    @Override
    public final boolean A1() {
        if (!this.D9.j6) {
            return false;
        }
        return true;
    }

    public final void A3() {
        a aVar;
        m93 m93Var;
        m93 m93Var2;
        yx1 yx1Var = this.D9;
        aVar = ((e) yx1Var).actionBar;
        if (!aVar.D() && !yx1Var.i8()) {
            int backgroundTop = getBackgroundTop();
            int i = yx1Var.h0;
            if (i != 0 && backgroundTop != i && this.A9 == yx1Var.q1.getMeasuredHeight()) {
                int i2 = (this.L2 + yx1Var.h0) - backgroundTop;
                setAnimatedTop(i2);
                this.q2.invalidate();
                ValueAnimator valueAnimator = yx1Var.U9;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    yx1Var.U9.cancel();
                }
                View view = this.y2;
                if (view != null && view.getVisibility() == 0) {
                    this.y2.setTranslationY(((1.0f - getTopViewEnterProgress()) * this.y2.getLayoutParams().height) + this.L2);
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(i2, 0.0f);
                yx1Var.U9 = ofFloat;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final lu1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        byte b = r2;
                        lu1 lu1Var = this.b;
                        switch (b) {
                            case 0:
                                yx1 yx1Var2 = lu1Var.D9;
                                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                lu1Var.setAnimatedTop((int) floatValue);
                                View view2 = lu1Var.y2;
                                if (view2 != null && view2.getVisibility() == 0) {
                                    lu1Var.y2.setTranslationY(((1.0f - lu1Var.getTopViewEnterProgress()) * lu1Var.y2.getLayoutParams().height) + floatValue);
                                } else {
                                    yx1Var2.T7();
                                    yx1Var2.V7();
                                }
                                lu1Var.q2.invalidate();
                                lu1Var.invalidate();
                                return;
                            default:
                                lu1Var.I0.setOffsetY(((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                return;
                        }
                    }
                });
                yx1Var.U9.addListener(new q01(this, (byte) 10));
                yx1Var.U9.setDuration(J0());
                ValueAnimator valueAnimator2 = yx1Var.U9;
                m93 m93Var3 = gf2.V;
                if (this.I1 > 0 && SystemClock.uptimeMillis() < this.I1 && (m93Var2 = this.J1) != null) {
                    m93Var3 = m93Var2;
                }
                valueAnimator2.setInterpolator(m93Var3);
                yx1Var.U9.setStartDelay(getLineAnimationDelay());
                if (!yx1Var.T9) {
                    yx1Var.U9.start();
                }
                yx1Var.T7();
                yx1Var.V7();
                yx1Var.h0 = 0;
            } else if (this.A9 != yx1Var.q1.getMeasuredHeight()) {
                yx1Var.h0 = 0;
            }
            if (this.f4) {
                float scrollY = (this.C9 - this.I0.getScrollY()) + (this.B9 - this.I0.getMeasuredHeight());
                w02 w02Var = this.I0;
                w02Var.setOffsetY(w02Var.getOffsetY() - scrollY);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.I0.getOffsetY(), 0.0f);
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final lu1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                        byte b = r2;
                        lu1 lu1Var = this.b;
                        switch (b) {
                            case 0:
                                yx1 yx1Var2 = lu1Var.D9;
                                float floatValue = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                lu1Var.setAnimatedTop((int) floatValue);
                                View view2 = lu1Var.y2;
                                if (view2 != null && view2.getVisibility() == 0) {
                                    lu1Var.y2.setTranslationY(((1.0f - lu1Var.getTopViewEnterProgress()) * lu1Var.y2.getLayoutParams().height) + floatValue);
                                } else {
                                    yx1Var2.T7();
                                    yx1Var2.V7();
                                }
                                lu1Var.q2.invalidate();
                                lu1Var.invalidate();
                                return;
                            default:
                                lu1Var.I0.setOffsetY(((Float) valueAnimator22.getAnimatedValue()).floatValue());
                                return;
                        }
                    }
                });
                ValueAnimator valueAnimator3 = yx1Var.V9;
                if (valueAnimator3 != null) {
                    valueAnimator3.cancel();
                }
                yx1Var.V9 = ofFloat2;
                ofFloat2.setDuration(J0());
                m93 m93Var4 = gf2.V;
                if (this.I1 > 0 && SystemClock.uptimeMillis() < this.I1 && (m93Var = this.J1) != null) {
                    m93Var4 = m93Var;
                }
                ofFloat2.setInterpolator(m93Var4);
                ofFloat2.setStartDelay(getLineAnimationDelay());
                ofFloat2.start();
                this.f4 = false;
            }
            this.A9 = yx1Var.q1.getMeasuredHeight();
            return;
        }
        ValueAnimator valueAnimator4 = yx1Var.V9;
        if (valueAnimator4 != null) {
            valueAnimator4.cancel();
        }
        ValueAnimator valueAnimator5 = yx1Var.U9;
        if (valueAnimator5 != null) {
            valueAnimator5.cancel();
        }
        yx1Var.h0 = 0;
        this.f4 = false;
    }

    @Override
    public final void U0(boolean z) {
        super.U0(z);
        yx1 yx1Var = this.D9;
        xo1 xo1Var = yx1Var.uc;
        if (xo1Var != null) {
            cn.g3(xo1Var);
            yx1Var.uc = null;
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
        yx1 yx1Var = this.D9;
        if (yx1Var.e0 != null) {
            if (yx1Var.E0 != null) {
                if (yx1Var.mb <= 0.0f) {
                    aVar = ((e) yx1Var).actionBar;
                    if (aVar != null) {
                        aVar2 = ((e) yx1Var).actionBar;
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
            yx1Var.q1.invalidate();
            yx1Var.h0 = yx1Var.e0.getBackgroundTop();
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
        this.D9.ed();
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
        yx1 yx1Var = this.D9;
        u8g u8gVar = yx1Var.Rd;
        boolean z2 = false;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        if (getMeasuredWidth() > 0 && !yx1Var.Hd) {
            z2 = true;
        }
        u8gVar.s(1, z, z2);
        yx1Var.ed();
    }

    @Override
    public final void u1() {
        if (this.D9.nb != null) {
            return;
        }
        super.u1();
    }
}
