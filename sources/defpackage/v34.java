package defpackage;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import androidx.recyclerview.widget.RecyclerView;
public class v34 extends hc9 {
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
        o14 o14Var;
        float f;
        int i2;
        final w34 w34Var = this.c;
        ObjectAnimator[] objectAnimatorArr = w34Var.V0;
        nc9 nc9Var = recyclerView.getLayoutManager().e;
        boolean z = true;
        if (nc9Var != null && nc9Var.e) {
            this.b = true;
            return;
        }
        final byte b = this.a;
        if (i == 0) {
            if (!this.b) {
                int[] iArr = w34Var.U0;
                a34 a34Var = w34Var.x1;
                if ((a34Var == null || !a34Var.y()) && b != 0) {
                    float f2 = 48.0f;
                    if (b == 1) {
                        f = 36.0f;
                    } else {
                        f = 48.0f;
                    }
                    float O = pm.O(f);
                    float f3 = iArr[b] / (-O);
                    if (f3 > 0.0f && f3 < 1.0f) {
                        HorizontalScrollView w = w34Var.w(b);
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
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(w, View.TRANSLATION_Y, w.getTranslationY(), i2);
                            objectAnimatorArr[b] = ofFloat;
                            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                                @Override
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    w34.this.U0[b] = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                }
                            });
                            objectAnimatorArr[b].setDuration(200L);
                        } else {
                            objectAnimator2.setFloatValues(w.getTranslationY(), i2);
                        }
                        objectAnimatorArr[b].start();
                    } else {
                        rb9 v = w34Var.v(b);
                        if (b == 1) {
                            f2 = 38.0f;
                        }
                        int M = pm.M(f2);
                        rc9 N = v.N(0);
                        if (N != null) {
                            int bottom = N.a.getBottom();
                            int i3 = iArr[b];
                            float f4 = (bottom - (M + i3)) / w34Var.f1;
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
            if (w34Var.N0) {
                w34Var.N0 = false;
            }
            this.b = false;
            return;
        }
        if (i == 1) {
            if (w34Var.N0) {
                w34Var.N0 = false;
            }
            if (b != 0) {
                if (b != 1) {
                    if (b == 2) {
                        o14Var = w34Var.s0;
                    } else {
                        qf6.j(loa.k(b, "Unexpected argument: "));
                        return;
                    }
                } else {
                    o14Var = w34Var.c0;
                }
            } else {
                o14Var = w34Var.K0;
            }
            if (o14Var != null) {
                o14Var.a();
            }
            this.b = false;
        }
        if (!this.b && (objectAnimator = objectAnimatorArr[b]) != null && objectAnimator.isRunning()) {
            objectAnimatorArr[b].cancel();
        }
        if (b == 0) {
            if (w34Var.X0 == null) {
                z14 z14Var = new z14(w34Var, w34Var.g1, w34Var.x1.a(), w34Var.x1.d(), (byte) 0);
                w34Var.X0 = z14Var;
                z14Var.a();
            }
            w34Var.X0.b();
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
            if (SystemClock.elapsedRealtime() - w34Var.F2 >= ViewConfiguration.getTapTimeout()) {
                w34Var.L += f;
                if (w34Var.h.getCurrentItem() == 0) {
                    M = pm.M(38.0f);
                } else {
                    M = pm.M(48.0f);
                }
                float f2 = w34Var.L;
                if (f2 >= M) {
                    w34Var.K(false);
                } else if (f2 <= (-M)) {
                    w34Var.K(true);
                } else if ((frameLayout.getTag() == null && w34Var.L < 0.0f) || (frameLayout.getTag() != null && w34Var.L > 0.0f)) {
                    w34Var.L = 0.0f;
                }
            }
        }
    }
}
