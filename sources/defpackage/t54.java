package defpackage;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import androidx.recyclerview.widget.RecyclerView;
public class t54 extends sh9 {
    public final byte a;
    public boolean b;
    public final u54 c;

    public t54(u54 u54Var, int i) {
        this.c = u54Var;
        this.a = i;
    }

    @Override
    public void a(RecyclerView recyclerView, int i) {
        ObjectAnimator objectAnimator;
        i34 i34Var;
        float f;
        int i2;
        final u54 u54Var = this.c;
        ObjectAnimator[] objectAnimatorArr = u54Var.V0;
        yh9 yh9Var = recyclerView.getLayoutManager().e;
        boolean z = true;
        if (yh9Var != null && yh9Var.e) {
            this.b = true;
            return;
        }
        final byte b = this.a;
        if (i == 0) {
            if (!this.b) {
                int[] iArr = u54Var.U0;
                w44 w44Var = u54Var.x1;
                if ((w44Var == null || !w44Var.y()) && b != 0) {
                    float f2 = 48.0f;
                    if (b == 1) {
                        f = 36.0f;
                    } else {
                        f = 48.0f;
                    }
                    float O = nm.O(f);
                    float f3 = iArr[b] / (-O);
                    if (f3 > 0.0f && f3 < 1.0f) {
                        HorizontalScrollView w = u54Var.w(b);
                        if (f3 > 0.5f) {
                            i2 = (int) (-Math.ceil(O));
                            u54Var.e(b, i2, false);
                        } else {
                            i2 = 0;
                        }
                        if (b == 1) {
                            u54Var.i(i2);
                        }
                        ObjectAnimator objectAnimator2 = objectAnimatorArr[b];
                        if (objectAnimator2 == null) {
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(w, View.TRANSLATION_Y, w.getTranslationY(), i2);
                            objectAnimatorArr[b] = ofFloat;
                            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                                @Override
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    u54.this.U0[b] = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                }
                            });
                            objectAnimatorArr[b].setDuration(200L);
                        } else {
                            objectAnimator2.setFloatValues(w.getTranslationY(), i2);
                        }
                        objectAnimatorArr[b].start();
                    } else {
                        ch9 v = u54Var.v(b);
                        if (b == 1) {
                            f2 = 38.0f;
                        }
                        int M = nm.M(f2);
                        ci9 N = v.N(0);
                        if (N != null) {
                            int bottom = N.a.getBottom();
                            int i3 = iArr[b];
                            float f4 = (bottom - (M + i3)) / u54Var.f1;
                            if (f4 > 0.0f || f4 < 1.0f) {
                                if (f4 <= 0.5f) {
                                    z = false;
                                }
                                u54Var.e(b, i3, z);
                            }
                        }
                    }
                }
            }
            if (u54Var.N0) {
                u54Var.N0 = false;
            }
            this.b = false;
            return;
        }
        if (i == 1) {
            if (u54Var.N0) {
                u54Var.N0 = false;
            }
            if (b != 0) {
                if (b != 1) {
                    if (b == 2) {
                        i34Var = u54Var.s0;
                    } else {
                        ej6.j(mob.j(b, "Unexpected argument: "));
                        return;
                    }
                } else {
                    i34Var = u54Var.c0;
                }
            } else {
                i34Var = u54Var.K0;
            }
            if (i34Var != null) {
                i34Var.a();
            }
            this.b = false;
        }
        if (!this.b && (objectAnimator = objectAnimatorArr[b]) != null && objectAnimator.isRunning()) {
            objectAnimatorArr[b].cancel();
        }
        if (b == 0) {
            if (u54Var.X0 == null) {
                t34 t34Var = new t34(u54Var, u54Var.g1, u54Var.x1.a(), u54Var.x1.d(), (byte) 0);
                u54Var.X0 = t34Var;
                t34Var.a();
            }
            u54Var.X0.b();
        }
    }

    @Override
    public void b(RecyclerView recyclerView, int i, int i2) {
        int M;
        u54 u54Var = this.c;
        byte b = this.a;
        u54Var.m(b);
        u54Var.o(b, i2);
        if (b != 0) {
            if (b != 1) {
                if (b == 2) {
                    u54Var.k(false);
                }
            } else {
                u54Var.h(false);
            }
        } else {
            u54Var.n(false);
        }
        if (!this.b) {
            float f = i2;
            FrameLayout frameLayout = u54Var.n;
            if (SystemClock.elapsedRealtime() - u54Var.F2 >= ViewConfiguration.getTapTimeout()) {
                u54Var.L += f;
                if (u54Var.h.getCurrentItem() == 0) {
                    M = nm.M(38.0f);
                } else {
                    M = nm.M(48.0f);
                }
                float f2 = u54Var.L;
                if (f2 >= M) {
                    u54Var.L(false);
                } else if (f2 <= (-M)) {
                    u54Var.L(true);
                } else if ((frameLayout.getTag() == null && u54Var.L < 0.0f) || (frameLayout.getTag() != null && u54Var.L > 0.0f)) {
                    u54Var.L = 0.0f;
                }
            }
        }
    }
}
