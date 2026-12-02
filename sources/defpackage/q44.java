package defpackage;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import androidx.recyclerview.widget.RecyclerView;
public class q44 extends fd9 {
    public final byte a;
    public boolean b;
    public final r44 c;

    public q44(r44 r44Var, int i) {
        this.c = r44Var;
        this.a = i;
    }

    @Override
    public void a(RecyclerView recyclerView, int i) {
        ObjectAnimator objectAnimator;
        f44 f44Var;
        float f;
        int i2;
        final r44 r44Var = this.c;
        ObjectAnimator[] objectAnimatorArr = r44Var.S0;
        ld9 ld9Var = recyclerView.getLayoutManager().e;
        boolean z = true;
        if (ld9Var != null && ld9Var.e) {
            this.b = true;
            return;
        }
        final byte b = this.a;
        if (i == 0) {
            if (!this.b) {
                int[] iArr = r44Var.R0;
                s34 s34Var = r44Var.u1;
                if ((s34Var == null || !s34Var.z()) && b != 0) {
                    float f2 = 48.0f;
                    if (b == 1) {
                        f = 36.0f;
                    } else {
                        f = 48.0f;
                    }
                    float O = ol.O(f);
                    float f3 = iArr[b] / (-O);
                    if (f3 > 0.0f && f3 < 1.0f) {
                        HorizontalScrollView w = r44Var.w(b);
                        if (f3 > 0.5f) {
                            i2 = (int) (-Math.ceil(O));
                            r44Var.e(b, i2, false);
                        } else {
                            i2 = 0;
                        }
                        if (b == 1) {
                            r44Var.i(i2);
                        }
                        ObjectAnimator objectAnimator2 = objectAnimatorArr[b];
                        if (objectAnimator2 == null) {
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(w, View.TRANSLATION_Y, w.getTranslationY(), i2);
                            objectAnimatorArr[b] = ofFloat;
                            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                                @Override
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    r44.this.R0[b] = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                }
                            });
                            objectAnimatorArr[b].setDuration(200L);
                        } else {
                            objectAnimator2.setFloatValues(w.getTranslationY(), i2);
                        }
                        objectAnimatorArr[b].start();
                    } else {
                        mc9 v = r44Var.v(b);
                        if (b == 1) {
                            f2 = 38.0f;
                        }
                        int M = ol.M(f2);
                        pd9 L = v.L(0);
                        if (L != null) {
                            int bottom = L.a.getBottom();
                            int i3 = iArr[b];
                            float f4 = (bottom - (M + i3)) / r44Var.c1;
                            if (f4 > 0.0f || f4 < 1.0f) {
                                if (f4 <= 0.5f) {
                                    z = false;
                                }
                                r44Var.e(b, i3, z);
                            }
                        }
                    }
                }
            }
            if (r44Var.K0) {
                r44Var.K0 = false;
            }
            this.b = false;
            return;
        }
        if (i == 1) {
            if (r44Var.K0) {
                r44Var.K0 = false;
            }
            if (b != 0) {
                if (b != 1) {
                    if (b == 2) {
                        f44Var = r44Var.p0;
                    } else {
                        of6.i(dn9.k(b, "Unexpected argument: "));
                        return;
                    }
                } else {
                    f44Var = r44Var.W;
                }
            } else {
                f44Var = r44Var.H0;
            }
            if (f44Var != null) {
                f44Var.a();
            }
            this.b = false;
        }
        if (!this.b && (objectAnimator = objectAnimatorArr[b]) != null && objectAnimator.isRunning()) {
            objectAnimatorArr[b].cancel();
        }
        if (b == 0) {
            if (r44Var.U0 == null) {
                k24 k24Var = new k24(r44Var, r44Var.d1, r44Var.u1.a(), r44Var.u1.f(), (byte) 0);
                r44Var.U0 = k24Var;
                k24Var.a();
            }
            r44Var.U0.b();
        }
    }

    @Override
    public void b(RecyclerView recyclerView, int i, int i2) {
        int M;
        r44 r44Var = this.c;
        byte b = this.a;
        r44Var.m(b);
        r44Var.o(b, i2);
        if (b != 0) {
            if (b != 1) {
                if (b == 2) {
                    r44Var.k(false);
                }
            } else {
                r44Var.h(false);
            }
        } else {
            r44Var.n(false);
        }
        if (!this.b) {
            float f = i2;
            FrameLayout frameLayout = r44Var.n;
            if (SystemClock.elapsedRealtime() - r44Var.D2 >= ViewConfiguration.getTapTimeout()) {
                r44Var.I += f;
                if (r44Var.h.getCurrentItem() == 0) {
                    M = ol.M(38.0f);
                } else {
                    M = ol.M(48.0f);
                }
                float f2 = r44Var.I;
                if (f2 >= M) {
                    r44Var.M(false);
                } else if (f2 <= (-M)) {
                    r44Var.M(true);
                } else if ((frameLayout.getTag() == null && r44Var.I < 0.0f) || (frameLayout.getTag() != null && r44Var.I > 0.0f)) {
                    r44Var.I = 0.0f;
                }
            }
        }
    }
}
