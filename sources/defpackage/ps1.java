package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class ps1 extends ChatActivityEnterView {
    public int W7;
    public int X7;
    public int Y7;
    public final zv1 Z7;

    public ps1(zv1 zv1Var, Activity activity, oya oyaVar, zv1 zv1Var2, boolean z, k0c k0cVar) {
        super(activity, oyaVar, zv1Var2, z, k0cVar);
        this.Z7 = zv1Var;
    }

    @Override
    public final void R0(boolean z) {
        super.R0(z);
        zv1 zv1Var = this.Z7;
        an1 an1Var = zv1Var.rc;
        if (an1Var != null) {
            bm.g3(an1Var);
            zv1Var.rc = null;
        }
    }

    public final void W2() {
        a aVar;
        a73 a73Var;
        a73 a73Var2;
        zv1 zv1Var = this.Z7;
        aVar = ((e) zv1Var).actionBar;
        if (!aVar.C() && !zv1Var.a8()) {
            int backgroundTop = getBackgroundTop();
            int i = zv1Var.e0;
            if (i != 0 && backgroundTop != i && this.W7 == zv1Var.n1.getMeasuredHeight()) {
                int i2 = (this.I2 + zv1Var.e0) - backgroundTop;
                setAnimatedTop(i2);
                this.n2.invalidate();
                ValueAnimator valueAnimator = zv1Var.Q9;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    zv1Var.Q9.cancel();
                }
                View view = this.v2;
                if (view != null && view.getVisibility() == 0) {
                    this.v2.setTranslationY(((1.0f - getTopViewEnterProgress()) * this.v2.getLayoutParams().height) + this.I2);
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(i2, 0.0f);
                zv1Var.Q9 = ofFloat;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final ps1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        byte b = r2;
                        ps1 ps1Var = this.b;
                        switch (b) {
                            case 0:
                                zv1 zv1Var2 = ps1Var.Z7;
                                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                ps1Var.setAnimatedTop((int) floatValue);
                                View view2 = ps1Var.v2;
                                if (view2 != null && view2.getVisibility() == 0) {
                                    ps1Var.v2.setTranslationY(((1.0f - ps1Var.getTopViewEnterProgress()) * ps1Var.v2.getLayoutParams().height) + floatValue);
                                } else {
                                    zv1Var2.L7();
                                    zv1Var2.N7();
                                }
                                ps1Var.n2.invalidate();
                                ps1Var.invalidate();
                                return;
                            default:
                                ps1Var.F0.setOffsetY(((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                return;
                        }
                    }
                });
                zv1Var.Q9.addListener(new l91(this, (byte) 8));
                zv1Var.Q9.setDuration(H0());
                ValueAnimator valueAnimator2 = zv1Var.Q9;
                a73 a73Var3 = bd2.V;
                if (this.F1 > 0 && SystemClock.uptimeMillis() < this.F1 && (a73Var2 = this.G1) != null) {
                    a73Var3 = a73Var2;
                }
                valueAnimator2.setInterpolator(a73Var3);
                zv1Var.Q9.setStartDelay(getLineAnimationDelay());
                if (!zv1Var.P9) {
                    zv1Var.Q9.start();
                }
                zv1Var.L7();
                zv1Var.N7();
                zv1Var.e0 = 0;
            } else if (this.W7 != zv1Var.n1.getMeasuredHeight()) {
                zv1Var.e0 = 0;
            }
            if (this.c4) {
                float scrollY = (this.Y7 - this.F0.getScrollY()) + (this.X7 - this.F0.getMeasuredHeight());
                ty1 ty1Var = this.F0;
                ty1Var.setOffsetY(ty1Var.getOffsetY() - scrollY);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.F0.getOffsetY(), 0.0f);
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final ps1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                        byte b = r2;
                        ps1 ps1Var = this.b;
                        switch (b) {
                            case 0:
                                zv1 zv1Var2 = ps1Var.Z7;
                                float floatValue = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                ps1Var.setAnimatedTop((int) floatValue);
                                View view2 = ps1Var.v2;
                                if (view2 != null && view2.getVisibility() == 0) {
                                    ps1Var.v2.setTranslationY(((1.0f - ps1Var.getTopViewEnterProgress()) * ps1Var.v2.getLayoutParams().height) + floatValue);
                                } else {
                                    zv1Var2.L7();
                                    zv1Var2.N7();
                                }
                                ps1Var.n2.invalidate();
                                ps1Var.invalidate();
                                return;
                            default:
                                ps1Var.F0.setOffsetY(((Float) valueAnimator22.getAnimatedValue()).floatValue());
                                return;
                        }
                    }
                });
                ValueAnimator valueAnimator3 = zv1Var.R9;
                if (valueAnimator3 != null) {
                    valueAnimator3.cancel();
                }
                zv1Var.R9 = ofFloat2;
                ofFloat2.setDuration(H0());
                a73 a73Var4 = bd2.V;
                if (this.F1 > 0 && SystemClock.uptimeMillis() < this.F1 && (a73Var = this.G1) != null) {
                    a73Var4 = a73Var;
                }
                ofFloat2.setInterpolator(a73Var4);
                ofFloat2.setStartDelay(getLineAnimationDelay());
                ofFloat2.start();
                this.c4 = false;
            }
            this.W7 = zv1Var.n1.getMeasuredHeight();
            return;
        }
        ValueAnimator valueAnimator4 = zv1Var.R9;
        if (valueAnimator4 != null) {
            valueAnimator4.cancel();
        }
        ValueAnimator valueAnimator5 = zv1Var.Q9;
        if (valueAnimator5 != null) {
            valueAnimator5.cancel();
        }
        zv1Var.e0 = 0;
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
        this.Z7.B5();
    }

    @Override
    public final void h1(int i, int i2) {
        a aVar;
        a aVar2;
        zv1 zv1Var = this.Z7;
        if (zv1Var.b0 != null) {
            if (zv1Var.B0 != null) {
                if (zv1Var.ib <= 0.0f) {
                    aVar = ((e) zv1Var).actionBar;
                    if (aVar != null) {
                        aVar2 = ((e) zv1Var).actionBar;
                        if (aVar2.C()) {
                            return;
                        }
                    }
                } else {
                    return;
                }
            }
            this.c4 = true;
            this.X7 = this.F0.getMeasuredHeight();
            this.Y7 = this.F0.getScrollY();
            zv1Var.n1.invalidate();
            zv1Var.e0 = zv1Var.b0.getBackgroundTop();
        }
    }

    @Override
    public final void o1() {
        if (this.Z7.jb != null) {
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
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.Z7.Vc();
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
        zv1 zv1Var = this.Z7;
        kzf kzfVar = zv1Var.Md;
        boolean z2 = false;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        if (getMeasuredWidth() > 0 && !zv1Var.Cd) {
            z2 = true;
        }
        kzfVar.s(1, z, z2);
        zv1Var.Vc();
    }

    @Override
    public final boolean u1() {
        if (!this.Z7.g6) {
            return false;
        }
        return true;
    }
}
