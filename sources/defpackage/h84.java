package defpackage;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import androidx.recyclerview.widget.RecyclerView;
public class h84 extends sn9 {
    public final byte a;
    public boolean b;
    public final i84 c;

    public h84(i84 i84Var, int i) {
        this.c = i84Var;
        this.a = i;
    }

    @Override
    public void a(RecyclerView recyclerView, int i) {
        ObjectAnimator objectAnimator;
        w74 w74Var;
        float f;
        int i2;
        final i84 i84Var = this.c;
        ObjectAnimator[] objectAnimatorArr = i84Var.V0;
        yn9 yn9Var = recyclerView.getLayoutManager().e;
        boolean z = true;
        if (yn9Var != null && yn9Var.e) {
            this.b = true;
            return;
        }
        final byte b = this.a;
        if (i == 0) {
            if (!this.b) {
                int[] iArr = i84Var.U0;
                j74 j74Var = i84Var.x1;
                if ((j74Var == null || !j74Var.z()) && b != 0) {
                    float f2 = 48.0f;
                    if (b == 1) {
                        f = 36.0f;
                    } else {
                        f = 48.0f;
                    }
                    float O = cm.O(f);
                    float f3 = iArr[b] / (-O);
                    if (f3 > 0.0f && f3 < 1.0f) {
                        HorizontalScrollView w = i84Var.w(b);
                        if (f3 > 0.5f) {
                            i2 = (int) (-Math.ceil(O));
                            i84Var.e(b, i2, false);
                        } else {
                            i2 = 0;
                        }
                        if (b == 1) {
                            i84Var.i(i2);
                        }
                        ObjectAnimator objectAnimator2 = objectAnimatorArr[b];
                        if (objectAnimator2 == null) {
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(w, View.TRANSLATION_Y, w.getTranslationY(), i2);
                            objectAnimatorArr[b] = ofFloat;
                            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                                @Override
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    i84.this.U0[b] = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                }
                            });
                            objectAnimatorArr[b].setDuration(200L);
                        } else {
                            objectAnimator2.setFloatValues(w.getTranslationY(), i2);
                        }
                        objectAnimatorArr[b].start();
                    } else {
                        bn9 v = i84Var.v(b);
                        if (b == 1) {
                            f2 = 38.0f;
                        }
                        int M = cm.M(f2);
                        co9 N = v.N(0);
                        if (N != null) {
                            int bottom = N.a.getBottom();
                            int i3 = iArr[b];
                            float f4 = (bottom - (M + i3)) / i84Var.f1;
                            if (f4 > 0.0f || f4 < 1.0f) {
                                if (f4 <= 0.5f) {
                                    z = false;
                                }
                                i84Var.e(b, i3, z);
                            }
                        }
                    }
                }
            }
            if (i84Var.N0) {
                i84Var.N0 = false;
            }
            this.b = false;
            return;
        }
        if (i == 1) {
            if (i84Var.N0) {
                i84Var.N0 = false;
            }
            if (b != 0) {
                if (b != 1) {
                    if (b == 2) {
                        w74Var = i84Var.s0;
                    } else {
                        nn6.k(le9.l(b, "Unexpected argument: "));
                        return;
                    }
                } else {
                    w74Var = i84Var.c0;
                }
            } else {
                w74Var = i84Var.K0;
            }
            if (w74Var != null) {
                w74Var.a();
            }
            this.b = false;
        }
        if (!this.b && (objectAnimator = objectAnimatorArr[b]) != null && objectAnimator.isRunning()) {
            objectAnimatorArr[b].cancel();
        }
        if (b == 0) {
            if (i84Var.X0 == null) {
                c64 c64Var = new c64(i84Var, i84Var.g1, i84Var.x1.a(), i84Var.x1.f(), (byte) 0);
                i84Var.X0 = c64Var;
                c64Var.a();
            }
            i84Var.X0.b();
        }
    }

    @Override
    public void b(RecyclerView recyclerView, int i, int i2) {
        int M;
        i84 i84Var = this.c;
        byte b = this.a;
        i84Var.m(b);
        i84Var.o(b, i2);
        if (b != 0) {
            if (b != 1) {
                if (b == 2) {
                    i84Var.k(false);
                }
            } else {
                i84Var.h(false);
            }
        } else {
            i84Var.n(false);
        }
        if (!this.b) {
            float f = i2;
            FrameLayout frameLayout = i84Var.n;
            if (SystemClock.elapsedRealtime() - i84Var.F2 >= ViewConfiguration.getTapTimeout()) {
                i84Var.L += f;
                if (i84Var.h.getCurrentItem() == 0) {
                    M = cm.M(38.0f);
                } else {
                    M = cm.M(48.0f);
                }
                float f2 = i84Var.L;
                if (f2 >= M) {
                    i84Var.K(false);
                } else if (f2 <= (-M)) {
                    i84Var.K(true);
                } else if ((frameLayout.getTag() == null && i84Var.L < 0.0f) || (frameLayout.getTag() != null && i84Var.L > 0.0f)) {
                    i84Var.L = 0.0f;
                }
            }
        }
    }
}
