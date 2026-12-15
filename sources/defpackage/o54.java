package defpackage;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import androidx.recyclerview.widget.RecyclerView;
public class o54 extends xg9 {
    public final byte a;
    public boolean b;
    public final p54 c;

    public o54(p54 p54Var, int i) {
        this.c = p54Var;
        this.a = i;
    }

    @Override
    public void a(RecyclerView recyclerView, int i) {
        ObjectAnimator objectAnimator;
        d54 d54Var;
        float f;
        int i2;
        final p54 p54Var = this.c;
        ObjectAnimator[] objectAnimatorArr = p54Var.S0;
        dh9 dh9Var = recyclerView.getLayoutManager().e;
        boolean z = true;
        if (dh9Var != null && dh9Var.e) {
            this.b = true;
            return;
        }
        final byte b = this.a;
        if (i == 0) {
            if (!this.b) {
                int[] iArr = p54Var.R0;
                q44 q44Var = p54Var.u1;
                if ((q44Var == null || !q44Var.z()) && b != 0) {
                    float f2 = 48.0f;
                    if (b == 1) {
                        f = 36.0f;
                    } else {
                        f = 48.0f;
                    }
                    float O = bm.O(f);
                    float f3 = iArr[b] / (-O);
                    if (f3 > 0.0f && f3 < 1.0f) {
                        HorizontalScrollView x = p54Var.x(b);
                        if (f3 > 0.5f) {
                            i2 = (int) (-Math.ceil(O));
                            p54Var.e(b, i2, false);
                        } else {
                            i2 = 0;
                        }
                        if (b == 1) {
                            p54Var.i(i2);
                        }
                        ObjectAnimator objectAnimator2 = objectAnimatorArr[b];
                        if (objectAnimator2 == null) {
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(x, View.TRANSLATION_Y, x.getTranslationY(), i2);
                            objectAnimatorArr[b] = ofFloat;
                            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                                @Override
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    p54.this.R0[b] = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                }
                            });
                            objectAnimatorArr[b].setDuration(200L);
                        } else {
                            objectAnimator2.setFloatValues(x.getTranslationY(), i2);
                        }
                        objectAnimatorArr[b].start();
                    } else {
                        gg9 w = p54Var.w(b);
                        if (b == 1) {
                            f2 = 38.0f;
                        }
                        int M = bm.M(f2);
                        hh9 M2 = w.M(0);
                        if (M2 != null) {
                            int bottom = M2.a.getBottom();
                            int i3 = iArr[b];
                            float f4 = (bottom - (M + i3)) / p54Var.c1;
                            if (f4 > 0.0f || f4 < 1.0f) {
                                if (f4 <= 0.5f) {
                                    z = false;
                                }
                                p54Var.e(b, i3, z);
                            }
                        }
                    }
                }
            }
            if (p54Var.K0) {
                p54Var.K0 = false;
            }
            this.b = false;
            return;
        }
        if (i == 1) {
            if (p54Var.K0) {
                p54Var.K0 = false;
            }
            if (b != 0) {
                if (b != 1) {
                    if (b == 2) {
                        d54Var = p54Var.p0;
                    } else {
                        ji6.j(ss9.j(b, "Unexpected argument: "));
                        return;
                    }
                } else {
                    d54Var = p54Var.W;
                }
            } else {
                d54Var = p54Var.H0;
            }
            if (d54Var != null) {
                d54Var.a();
            }
            this.b = false;
        }
        if (!this.b && (objectAnimator = objectAnimatorArr[b]) != null && objectAnimator.isRunning()) {
            objectAnimatorArr[b].cancel();
        }
        if (b == 0) {
            if (p54Var.U0 == null) {
                i34 i34Var = new i34(p54Var, p54Var.d1, p54Var.u1.a(), p54Var.u1.f(), (byte) 0);
                p54Var.U0 = i34Var;
                i34Var.a();
            }
            p54Var.U0.b();
        }
    }

    @Override
    public void b(RecyclerView recyclerView, int i, int i2) {
        int M;
        p54 p54Var = this.c;
        byte b = this.a;
        p54Var.m(b);
        p54Var.o(b, i2);
        if (b != 0) {
            if (b != 1) {
                if (b == 2) {
                    p54Var.k(false);
                }
            } else {
                p54Var.h(false);
            }
        } else {
            p54Var.n(false);
        }
        if (!this.b) {
            float f = i2;
            FrameLayout frameLayout = p54Var.n;
            if (SystemClock.elapsedRealtime() - p54Var.D2 >= ViewConfiguration.getTapTimeout()) {
                p54Var.I += f;
                if (p54Var.h.getCurrentItem() == 0) {
                    M = bm.M(38.0f);
                } else {
                    M = bm.M(48.0f);
                }
                float f2 = p54Var.I;
                if (f2 >= M) {
                    p54Var.M(false);
                } else if (f2 <= (-M)) {
                    p54Var.M(true);
                } else if ((frameLayout.getTag() == null && p54Var.I < 0.0f) || (frameLayout.getTag() != null && p54Var.I > 0.0f)) {
                    p54Var.I = 0.0f;
                }
            }
        }
    }
}
