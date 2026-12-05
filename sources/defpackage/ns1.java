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
    public int Z7;
    public int a8;
    public int b8;
    public final bw1 c8;

    public ns1(bw1 bw1Var, Activity activity, bua buaVar, bw1 bw1Var2, boolean z, hvb hvbVar) {
        super(activity, buaVar, bw1Var2, z, hvbVar);
        this.c8 = bw1Var;
    }

    @Override
    public final void Q0(boolean z) {
        super.Q0(z);
        bw1 bw1Var = this.c8;
        hn1 hn1Var = bw1Var.lc;
        if (hn1Var != null) {
            pl.e3(hn1Var);
            bw1Var.lc = null;
        }
    }

    public final void U2() {
        a aVar;
        j63 j63Var;
        j63 j63Var2;
        bw1 bw1Var = this.c8;
        aVar = ((e) bw1Var).actionBar;
        if (!aVar.C() && !bw1Var.b8()) {
            int backgroundTop = getBackgroundTop();
            int i = bw1Var.d0;
            if (i != 0 && backgroundTop != i && this.Z7 == bw1Var.m1.getMeasuredHeight()) {
                int i2 = (this.I2 + bw1Var.d0) - backgroundTop;
                setAnimatedTop(i2);
                this.n2.invalidate();
                ValueAnimator valueAnimator = bw1Var.O9;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    bw1Var.O9.cancel();
                }
                View view = this.v2;
                if (view != null && view.getVisibility() == 0) {
                    this.v2.setTranslationY(((1.0f - getTopViewEnterProgress()) * this.v2.getLayoutParams().height) + this.I2);
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(i2, 0.0f);
                bw1Var.O9 = ofFloat;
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
                                bw1 bw1Var2 = ns1Var.c8;
                                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                ns1Var.setAnimatedTop((int) floatValue);
                                View view2 = ns1Var.v2;
                                if (view2 != null && view2.getVisibility() == 0) {
                                    ns1Var.v2.setTranslationY(((1.0f - ns1Var.getTopViewEnterProgress()) * ns1Var.v2.getLayoutParams().height) + floatValue);
                                } else {
                                    bw1Var2.N7();
                                    bw1Var2.P7();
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
                bw1Var.O9.addListener(new a91(this, (byte) 8));
                bw1Var.O9.setDuration(G0());
                ValueAnimator valueAnimator2 = bw1Var.O9;
                j63 j63Var3 = pc2.V;
                if (this.F1 > 0 && SystemClock.uptimeMillis() < this.F1 && (j63Var2 = this.G1) != null) {
                    j63Var3 = j63Var2;
                }
                valueAnimator2.setInterpolator(j63Var3);
                bw1Var.O9.setStartDelay(getLineAnimationDelay());
                if (!bw1Var.N9) {
                    bw1Var.O9.start();
                }
                bw1Var.N7();
                bw1Var.P7();
                bw1Var.d0 = 0;
            } else if (this.Z7 != bw1Var.m1.getMeasuredHeight()) {
                bw1Var.d0 = 0;
            }
            if (this.c4) {
                float scrollY = (this.b8 - this.F0.getScrollY()) + (this.a8 - this.F0.getMeasuredHeight());
                vy1 vy1Var = this.F0;
                vy1Var.setOffsetY(vy1Var.getOffsetY() - scrollY);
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
                                bw1 bw1Var2 = ns1Var.c8;
                                float floatValue = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                ns1Var.setAnimatedTop((int) floatValue);
                                View view2 = ns1Var.v2;
                                if (view2 != null && view2.getVisibility() == 0) {
                                    ns1Var.v2.setTranslationY(((1.0f - ns1Var.getTopViewEnterProgress()) * ns1Var.v2.getLayoutParams().height) + floatValue);
                                } else {
                                    bw1Var2.N7();
                                    bw1Var2.P7();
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
                ValueAnimator valueAnimator3 = bw1Var.P9;
                if (valueAnimator3 != null) {
                    valueAnimator3.cancel();
                }
                bw1Var.P9 = ofFloat2;
                ofFloat2.setDuration(G0());
                j63 j63Var4 = pc2.V;
                if (this.F1 > 0 && SystemClock.uptimeMillis() < this.F1 && (j63Var = this.G1) != null) {
                    j63Var4 = j63Var;
                }
                ofFloat2.setInterpolator(j63Var4);
                ofFloat2.setStartDelay(getLineAnimationDelay());
                ofFloat2.start();
                this.c4 = false;
            }
            this.Z7 = bw1Var.m1.getMeasuredHeight();
            return;
        }
        ValueAnimator valueAnimator4 = bw1Var.P9;
        if (valueAnimator4 != null) {
            valueAnimator4.cancel();
        }
        ValueAnimator valueAnimator5 = bw1Var.O9;
        if (valueAnimator5 != null) {
            valueAnimator5.cancel();
        }
        bw1Var.d0 = 0;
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
    public final void e1(float f) {
        this.c8.C5();
    }

    @Override
    public final void g1(int i, int i2) {
        a aVar;
        a aVar2;
        bw1 bw1Var = this.c8;
        if (bw1Var.a0 != null) {
            if (bw1Var.A0 != null) {
                if (bw1Var.db <= 0.0f) {
                    aVar = ((e) bw1Var).actionBar;
                    if (aVar != null) {
                        aVar2 = ((e) bw1Var).actionBar;
                        if (aVar2.C()) {
                            return;
                        }
                    }
                } else {
                    return;
                }
            }
            this.c4 = true;
            this.a8 = this.F0.getMeasuredHeight();
            this.b8 = this.F0.getScrollY();
            bw1Var.m1.invalidate();
            bw1Var.d0 = bw1Var.a0.getBackgroundTop();
        }
    }

    @Override
    public final void n1() {
        if (this.c8.eb != null) {
            return;
        }
        super.n1();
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
        this.c8.Sc();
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
        bw1 bw1Var = this.c8;
        etf etfVar = bw1Var.Gd;
        boolean z2 = false;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        if (getMeasuredWidth() > 0 && !bw1Var.wd) {
            z2 = true;
        }
        etfVar.s(1, z, z2);
        bw1Var.Sc();
    }

    @Override
    public final boolean t1() {
        if (!this.c8.f6) {
            return false;
        }
        return true;
    }
}
