package defpackage;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import androidx.recyclerview.widget.RecyclerView;
public class v44 extends ue9 {
    public final byte a;
    public boolean b;
    public final w44 c;

    public v44(w44 w44Var, int i) {
        this.c = w44Var;
        this.a = i;
    }

    @Override
    public void a(RecyclerView recyclerView, int i) {
        ObjectAnimator objectAnimator;
        k44 k44Var;
        float f;
        int i2;
        final w44 w44Var = this.c;
        ObjectAnimator[] objectAnimatorArr = w44Var.S0;
        af9 af9Var = recyclerView.getLayoutManager().e;
        boolean z = true;
        if (af9Var != null && af9Var.e) {
            this.b = true;
            return;
        }
        final byte b = this.a;
        if (i == 0) {
            if (!this.b) {
                int[] iArr = w44Var.R0;
                x34 x34Var = w44Var.u1;
                if ((x34Var == null || !x34Var.z()) && b != 0) {
                    float f2 = 48.0f;
                    if (b == 1) {
                        f = 36.0f;
                    } else {
                        f = 48.0f;
                    }
                    float O = ul.O(f);
                    float f3 = iArr[b] / (-O);
                    if (f3 > 0.0f && f3 < 1.0f) {
                        HorizontalScrollView x = w44Var.x(b);
                        if (f3 > 0.5f) {
                            i2 = (int) (-Math.ceil(O));
                            w44Var.e(b, i2, false);
                        } else {
                            i2 = 0;
                        }
                        if (b == 1) {
                            w44Var.i(i2);
                        }
                        ObjectAnimator objectAnimator2 = objectAnimatorArr[b];
                        if (objectAnimator2 == null) {
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(x, View.TRANSLATION_Y, x.getTranslationY(), i2);
                            objectAnimatorArr[b] = ofFloat;
                            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                                @Override
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    w44.this.R0[b] = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                }
                            });
                            objectAnimatorArr[b].setDuration(200L);
                        } else {
                            objectAnimator2.setFloatValues(x.getTranslationY(), i2);
                        }
                        objectAnimatorArr[b].start();
                    } else {
                        ce9 w = w44Var.w(b);
                        if (b == 1) {
                            f2 = 38.0f;
                        }
                        int M = ul.M(f2);
                        ef9 L = w.L(0);
                        if (L != null) {
                            int bottom = L.a.getBottom();
                            int i3 = iArr[b];
                            float f4 = (bottom - (M + i3)) / w44Var.c1;
                            if (f4 > 0.0f || f4 < 1.0f) {
                                if (f4 <= 0.5f) {
                                    z = false;
                                }
                                w44Var.e(b, i3, z);
                            }
                        }
                    }
                }
            }
            if (w44Var.K0) {
                w44Var.K0 = false;
            }
            this.b = false;
            return;
        }
        if (i == 1) {
            if (w44Var.K0) {
                w44Var.K0 = false;
            }
            if (b != 0) {
                if (b != 1) {
                    if (b == 2) {
                        k44Var = w44Var.p0;
                    } else {
                        eg6.i(to9.k(b, "Unexpected argument: "));
                        return;
                    }
                } else {
                    k44Var = w44Var.W;
                }
            } else {
                k44Var = w44Var.H0;
            }
            if (k44Var != null) {
                k44Var.a();
            }
            this.b = false;
        }
        if (!this.b && (objectAnimator = objectAnimatorArr[b]) != null && objectAnimator.isRunning()) {
            objectAnimatorArr[b].cancel();
        }
        if (b == 0) {
            if (w44Var.U0 == null) {
                p24 p24Var = new p24(w44Var, w44Var.d1, w44Var.u1.a(), w44Var.u1.f(), (byte) 0);
                w44Var.U0 = p24Var;
                p24Var.a();
            }
            w44Var.U0.b();
        }
    }

    @Override
    public void b(RecyclerView recyclerView, int i, int i2) {
        int M;
        w44 w44Var = this.c;
        byte b = this.a;
        w44Var.m(b);
        w44Var.o(b, i2);
        if (b != 0) {
            if (b != 1) {
                if (b == 2) {
                    w44Var.k(false);
                }
            } else {
                w44Var.h(false);
            }
        } else {
            w44Var.n(false);
        }
        if (!this.b) {
            float f = i2;
            FrameLayout frameLayout = w44Var.n;
            if (SystemClock.elapsedRealtime() - w44Var.D2 >= ViewConfiguration.getTapTimeout()) {
                w44Var.I += f;
                if (w44Var.h.getCurrentItem() == 0) {
                    M = ul.M(38.0f);
                } else {
                    M = ul.M(48.0f);
                }
                float f2 = w44Var.I;
                if (f2 >= M) {
                    w44Var.M(false);
                } else if (f2 <= (-M)) {
                    w44Var.M(true);
                } else if ((frameLayout.getTag() == null && w44Var.I < 0.0f) || (frameLayout.getTag() != null && w44Var.I > 0.0f)) {
                    w44Var.I = 0.0f;
                }
            }
        }
    }
}
