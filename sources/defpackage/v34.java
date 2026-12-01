package defpackage;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import androidx.recyclerview.widget.RecyclerView;
public class v34 extends lc9 {
    public final byte a;
    public boolean b;
    public final w34 c;

    public v34(w34 w34Var, int i) {
        this.c = w34Var;
        this.a = i;
    }

    @Override
    public void a(RecyclerView recyclerView, int i) {
        ObjectAnimator objectAnimator;
        k34 k34Var;
        float f;
        int i2;
        final w34 w34Var = this.c;
        ObjectAnimator[] objectAnimatorArr = w34Var.S0;
        rc9 rc9Var = recyclerView.getLayoutManager().e;
        boolean z = true;
        if (rc9Var != null && rc9Var.e) {
            this.b = true;
            return;
        }
        final byte b = this.a;
        if (i == 0) {
            if (!this.b) {
                int[] iArr = w34Var.R0;
                x24 x24Var = w34Var.u1;
                if ((x24Var == null || !x24Var.z()) && b != 0) {
                    float f2 = 48.0f;
                    if (b == 1) {
                        f = 36.0f;
                    } else {
                        f = 48.0f;
                    }
                    float O = gl.O(f);
                    float f3 = iArr[b] / (-O);
                    if (f3 > 0.0f && f3 < 1.0f) {
                        HorizontalScrollView x = w34Var.x(b);
                        if (f3 > 0.5f) {
                            i2 = (int) (-Math.ceil(O));
                            w34Var.e(b, i2, false);
                        } else {
                            i2 = 0;
                        }
                        if (b == 1) {
                            w34Var.i(i2);
                        }
                        ObjectAnimator objectAnimator2 = objectAnimatorArr[b];
                        if (objectAnimator2 == null) {
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(x, View.TRANSLATION_Y, x.getTranslationY(), i2);
                            objectAnimatorArr[b] = ofFloat;
                            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                                @Override
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    w34.this.R0[b] = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                }
                            });
                            objectAnimatorArr[b].setDuration(200L);
                        } else {
                            objectAnimator2.setFloatValues(x.getTranslationY(), i2);
                        }
                        objectAnimatorArr[b].start();
                    } else {
                        qb9 w = w34Var.w(b);
                        if (b == 1) {
                            f2 = 38.0f;
                        }
                        int M = gl.M(f2);
                        vc9 L = w.L(0);
                        if (L != null) {
                            int bottom = L.a.getBottom();
                            int i3 = iArr[b];
                            float f4 = (bottom - (M + i3)) / w34Var.c1;
                            if (f4 > 0.0f || f4 < 1.0f) {
                                if (f4 <= 0.5f) {
                                    z = false;
                                }
                                w34Var.e(b, i3, z);
                            }
                        }
                    }
                }
            }
            if (w34Var.K0) {
                w34Var.K0 = false;
            }
            this.b = false;
            return;
        }
        if (i == 1) {
            if (w34Var.K0) {
                w34Var.K0 = false;
            }
            if (b != 0) {
                if (b != 1) {
                    if (b == 2) {
                        k34Var = w34Var.p0;
                    } else {
                        te6.j(jm9.j(b, "Unexpected argument: "));
                        return;
                    }
                } else {
                    k34Var = w34Var.W;
                }
            } else {
                k34Var = w34Var.H0;
            }
            if (k34Var != null) {
                k34Var.a();
            }
            this.b = false;
        }
        if (!this.b && (objectAnimator = objectAnimatorArr[b]) != null && objectAnimator.isRunning()) {
            objectAnimatorArr[b].cancel();
        }
        if (b == 0) {
            if (w34Var.U0 == null) {
                p14 p14Var = new p14(w34Var, w34Var.d1, w34Var.u1.a(), w34Var.u1.f(), (byte) 0);
                w34Var.U0 = p14Var;
                p14Var.a();
            }
            w34Var.U0.b();
        }
    }

    @Override
    public void b(RecyclerView recyclerView, int i, int i2) {
        int M;
        w34 w34Var = this.c;
        byte b = this.a;
        w34Var.m(b);
        w34Var.o(b, i2);
        if (b != 0) {
            if (b != 1) {
                if (b == 2) {
                    w34Var.k(false);
                }
            } else {
                w34Var.h(false);
            }
        } else {
            w34Var.n(false);
        }
        if (!this.b) {
            float f = i2;
            FrameLayout frameLayout = w34Var.n;
            if (SystemClock.elapsedRealtime() - w34Var.D2 >= ViewConfiguration.getTapTimeout()) {
                w34Var.I += f;
                if (w34Var.h.getCurrentItem() == 0) {
                    M = gl.M(38.0f);
                } else {
                    M = gl.M(48.0f);
                }
                float f2 = w34Var.I;
                if (f2 >= M) {
                    w34Var.M(false);
                } else if (f2 <= (-M)) {
                    w34Var.M(true);
                } else if ((frameLayout.getTag() == null && w34Var.I < 0.0f) || (frameLayout.getTag() != null && w34Var.I > 0.0f)) {
                    w34Var.I = 0.0f;
                }
            }
        }
    }
}
