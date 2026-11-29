package defpackage;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import androidx.recyclerview.widget.RecyclerView;
public class s34 extends na9 {
    public final byte a;
    public boolean b;
    public final t34 c;

    public s34(t34 t34Var, int i) {
        this.c = t34Var;
        this.a = i;
    }

    @Override
    public void a(RecyclerView recyclerView, int i) {
        ObjectAnimator objectAnimator;
        h34 h34Var;
        float f;
        int i2;
        final t34 t34Var = this.c;
        ObjectAnimator[] objectAnimatorArr = t34Var.S0;
        ta9 ta9Var = recyclerView.getLayoutManager().e;
        boolean z = true;
        if (ta9Var != null && ta9Var.e) {
            this.b = true;
            return;
        }
        final byte b = this.a;
        if (i == 0) {
            if (!this.b) {
                int[] iArr = t34Var.R0;
                u24 u24Var = t34Var.u1;
                if ((u24Var == null || !u24Var.z()) && b != 0) {
                    float f2 = 48.0f;
                    if (b == 1) {
                        f = 36.0f;
                    } else {
                        f = 48.0f;
                    }
                    float N = hm.N(f);
                    float f3 = iArr[b] / (-N);
                    if (f3 > 0.0f && f3 < 1.0f) {
                        HorizontalScrollView w = t34Var.w(b);
                        if (f3 > 0.5f) {
                            i2 = (int) (-Math.ceil(N));
                            t34Var.e(b, i2, false);
                        } else {
                            i2 = 0;
                        }
                        if (b == 1) {
                            t34Var.i(i2);
                        }
                        ObjectAnimator objectAnimator2 = objectAnimatorArr[b];
                        if (objectAnimator2 == null) {
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(w, View.TRANSLATION_Y, w.getTranslationY(), i2);
                            objectAnimatorArr[b] = ofFloat;
                            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                                @Override
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    t34.this.R0[b] = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                }
                            });
                            objectAnimatorArr[b].setDuration(200L);
                        } else {
                            objectAnimator2.setFloatValues(w.getTranslationY(), i2);
                        }
                        objectAnimatorArr[b].start();
                    } else {
                        u99 v = t34Var.v(b);
                        if (b == 1) {
                            f2 = 38.0f;
                        }
                        int L = hm.L(f2);
                        xa9 L2 = v.L(0);
                        if (L2 != null) {
                            int bottom = L2.a.getBottom();
                            int i3 = iArr[b];
                            float f4 = (bottom - (L + i3)) / t34Var.c1;
                            if (f4 > 0.0f || f4 < 1.0f) {
                                if (f4 <= 0.5f) {
                                    z = false;
                                }
                                t34Var.e(b, i3, z);
                            }
                        }
                    }
                }
            }
            if (t34Var.K0) {
                t34Var.K0 = false;
            }
            this.b = false;
            return;
        }
        if (i == 1) {
            if (t34Var.K0) {
                t34Var.K0 = false;
            }
            if (b != 0) {
                if (b != 1) {
                    if (b == 2) {
                        h34Var = t34Var.p0;
                    } else {
                        no5.i(mk9.k(b, "Unexpected argument: "));
                        return;
                    }
                } else {
                    h34Var = t34Var.W;
                }
            } else {
                h34Var = t34Var.H0;
            }
            if (h34Var != null) {
                h34Var.a();
            }
            this.b = false;
        }
        if (!this.b && (objectAnimator = objectAnimatorArr[b]) != null && objectAnimator.isRunning()) {
            objectAnimatorArr[b].cancel();
        }
        if (b == 0) {
            if (t34Var.U0 == null) {
                m14 m14Var = new m14(t34Var, t34Var.d1, t34Var.u1.a(), t34Var.u1.f(), (byte) 0);
                t34Var.U0 = m14Var;
                m14Var.a();
            }
            t34Var.U0.b();
        }
    }

    @Override
    public void b(RecyclerView recyclerView, int i, int i2) {
        int L;
        t34 t34Var = this.c;
        byte b = this.a;
        t34Var.m(b);
        t34Var.o(b, i2);
        if (b != 0) {
            if (b != 1) {
                if (b == 2) {
                    t34Var.k(false);
                }
            } else {
                t34Var.h(false);
            }
        } else {
            t34Var.n(false);
        }
        if (!this.b) {
            float f = i2;
            FrameLayout frameLayout = t34Var.n;
            if (SystemClock.elapsedRealtime() - t34Var.D2 >= ViewConfiguration.getTapTimeout()) {
                t34Var.I += f;
                if (t34Var.h.getCurrentItem() == 0) {
                    L = hm.L(38.0f);
                } else {
                    L = hm.L(48.0f);
                }
                float f2 = t34Var.I;
                if (f2 >= L) {
                    t34Var.L(false);
                } else if (f2 <= (-L)) {
                    t34Var.L(true);
                } else if ((frameLayout.getTag() == null && t34Var.I < 0.0f) || (frameLayout.getTag() != null && t34Var.I > 0.0f)) {
                    t34Var.I = 0.0f;
                }
            }
        }
    }
}
