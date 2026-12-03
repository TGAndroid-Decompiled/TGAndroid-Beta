package defpackage;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import androidx.recyclerview.widget.RecyclerView;
public class r44 extends fd9 {
    public final byte a;
    public boolean b;
    public final s44 c;

    public r44(s44 s44Var, int i) {
        this.c = s44Var;
        this.a = i;
    }

    @Override
    public void a(RecyclerView recyclerView, int i) {
        ObjectAnimator objectAnimator;
        g44 g44Var;
        float f;
        int i2;
        final s44 s44Var = this.c;
        ObjectAnimator[] objectAnimatorArr = s44Var.S0;
        ld9 ld9Var = recyclerView.getLayoutManager().e;
        boolean z = true;
        if (ld9Var != null && ld9Var.e) {
            this.b = true;
            return;
        }
        final byte b = this.a;
        if (i == 0) {
            if (!this.b) {
                int[] iArr = s44Var.R0;
                t34 t34Var = s44Var.u1;
                if ((t34Var == null || !t34Var.z()) && b != 0) {
                    float f2 = 48.0f;
                    if (b == 1) {
                        f = 36.0f;
                    } else {
                        f = 48.0f;
                    }
                    float O = pl.O(f);
                    float f3 = iArr[b] / (-O);
                    if (f3 > 0.0f && f3 < 1.0f) {
                        HorizontalScrollView w = s44Var.w(b);
                        if (f3 > 0.5f) {
                            i2 = (int) (-Math.ceil(O));
                            s44Var.e(b, i2, false);
                        } else {
                            i2 = 0;
                        }
                        if (b == 1) {
                            s44Var.i(i2);
                        }
                        ObjectAnimator objectAnimator2 = objectAnimatorArr[b];
                        if (objectAnimator2 == null) {
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(w, View.TRANSLATION_Y, w.getTranslationY(), i2);
                            objectAnimatorArr[b] = ofFloat;
                            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                                @Override
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    s44.this.R0[b] = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                }
                            });
                            objectAnimatorArr[b].setDuration(200L);
                        } else {
                            objectAnimator2.setFloatValues(w.getTranslationY(), i2);
                        }
                        objectAnimatorArr[b].start();
                    } else {
                        mc9 v = s44Var.v(b);
                        if (b == 1) {
                            f2 = 38.0f;
                        }
                        int M = pl.M(f2);
                        pd9 L = v.L(0);
                        if (L != null) {
                            int bottom = L.a.getBottom();
                            int i3 = iArr[b];
                            float f4 = (bottom - (M + i3)) / s44Var.c1;
                            if (f4 > 0.0f || f4 < 1.0f) {
                                if (f4 <= 0.5f) {
                                    z = false;
                                }
                                s44Var.e(b, i3, z);
                            }
                        }
                    }
                }
            }
            if (s44Var.K0) {
                s44Var.K0 = false;
            }
            this.b = false;
            return;
        }
        if (i == 1) {
            if (s44Var.K0) {
                s44Var.K0 = false;
            }
            if (b != 0) {
                if (b != 1) {
                    if (b == 2) {
                        g44Var = s44Var.p0;
                    } else {
                        pf6.i(ep9.j(b, "Unexpected argument: "));
                        return;
                    }
                } else {
                    g44Var = s44Var.W;
                }
            } else {
                g44Var = s44Var.H0;
            }
            if (g44Var != null) {
                g44Var.a();
            }
            this.b = false;
        }
        if (!this.b && (objectAnimator = objectAnimatorArr[b]) != null && objectAnimator.isRunning()) {
            objectAnimatorArr[b].cancel();
        }
        if (b == 0) {
            if (s44Var.U0 == null) {
                l24 l24Var = new l24(s44Var, s44Var.d1, s44Var.u1.a(), s44Var.u1.f(), (byte) 0);
                s44Var.U0 = l24Var;
                l24Var.a();
            }
            s44Var.U0.b();
        }
    }

    @Override
    public void b(RecyclerView recyclerView, int i, int i2) {
        int M;
        s44 s44Var = this.c;
        byte b = this.a;
        s44Var.m(b);
        s44Var.o(b, i2);
        if (b != 0) {
            if (b != 1) {
                if (b == 2) {
                    s44Var.k(false);
                }
            } else {
                s44Var.h(false);
            }
        } else {
            s44Var.n(false);
        }
        if (!this.b) {
            float f = i2;
            FrameLayout frameLayout = s44Var.n;
            if (SystemClock.elapsedRealtime() - s44Var.D2 >= ViewConfiguration.getTapTimeout()) {
                s44Var.I += f;
                if (s44Var.h.getCurrentItem() == 0) {
                    M = pl.M(38.0f);
                } else {
                    M = pl.M(48.0f);
                }
                float f2 = s44Var.I;
                if (f2 >= M) {
                    s44Var.M(false);
                } else if (f2 <= (-M)) {
                    s44Var.M(true);
                } else if ((frameLayout.getTag() == null && s44Var.I < 0.0f) || (frameLayout.getTag() != null && s44Var.I > 0.0f)) {
                    s44Var.I = 0.0f;
                }
            }
        }
    }
}
