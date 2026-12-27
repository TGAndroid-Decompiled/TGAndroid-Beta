package defpackage;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import androidx.recyclerview.widget.RecyclerView;
public class i94 extends fp9 {
    public final byte a;
    public boolean b;
    public final j94 c;

    public i94(j94 j94Var, int i) {
        this.c = j94Var;
        this.a = i;
    }

    @Override
    public void a(RecyclerView recyclerView, int i) {
        ObjectAnimator objectAnimator;
        x84 x84Var;
        float f;
        int i2;
        final j94 j94Var = this.c;
        ObjectAnimator[] objectAnimatorArr = j94Var.V0;
        lp9 lp9Var = recyclerView.getLayoutManager().e;
        boolean z = true;
        if (lp9Var != null && lp9Var.e) {
            this.b = true;
            return;
        }
        final byte b = this.a;
        if (i == 0) {
            if (!this.b) {
                int[] iArr = j94Var.U0;
                k84 k84Var = j94Var.x1;
                if ((k84Var == null || !k84Var.z()) && b != 0) {
                    float f2 = 48.0f;
                    if (b == 1) {
                        f = 36.0f;
                    } else {
                        f = 48.0f;
                    }
                    float O = an.O(f);
                    float f3 = iArr[b] / (-O);
                    if (f3 > 0.0f && f3 < 1.0f) {
                        HorizontalScrollView w = j94Var.w(b);
                        if (f3 > 0.5f) {
                            i2 = (int) (-Math.ceil(O));
                            j94Var.e(b, i2, false);
                        } else {
                            i2 = 0;
                        }
                        if (b == 1) {
                            j94Var.i(i2);
                        }
                        ObjectAnimator objectAnimator2 = objectAnimatorArr[b];
                        if (objectAnimator2 == null) {
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(w, View.TRANSLATION_Y, w.getTranslationY(), i2);
                            objectAnimatorArr[b] = ofFloat;
                            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                                @Override
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    j94.this.U0[b] = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                }
                            });
                            objectAnimatorArr[b].setDuration(200L);
                        } else {
                            objectAnimator2.setFloatValues(w.getTranslationY(), i2);
                        }
                        objectAnimatorArr[b].start();
                    } else {
                        oo9 v = j94Var.v(b);
                        if (b == 1) {
                            f2 = 38.0f;
                        }
                        int M = an.M(f2);
                        pp9 N = v.N(0);
                        if (N != null) {
                            int bottom = N.a.getBottom();
                            int i3 = iArr[b];
                            float f4 = (bottom - (M + i3)) / j94Var.f1;
                            if (f4 > 0.0f || f4 < 1.0f) {
                                if (f4 <= 0.5f) {
                                    z = false;
                                }
                                j94Var.e(b, i3, z);
                            }
                        }
                    }
                }
            }
            if (j94Var.N0) {
                j94Var.N0 = false;
            }
            this.b = false;
            return;
        }
        if (i == 1) {
            if (j94Var.N0) {
                j94Var.N0 = false;
            }
            if (b != 0) {
                if (b != 1) {
                    if (b == 2) {
                        x84Var = j94Var.s0;
                    } else {
                        po6.j(ayb.i(b, "Unexpected argument: "));
                        return;
                    }
                } else {
                    x84Var = j94Var.c0;
                }
            } else {
                x84Var = j94Var.K0;
            }
            if (x84Var != null) {
                x84Var.a();
            }
            this.b = false;
        }
        if (!this.b && (objectAnimator = objectAnimatorArr[b]) != null && objectAnimator.isRunning()) {
            objectAnimatorArr[b].cancel();
        }
        if (b == 0) {
            if (j94Var.X0 == null) {
                d74 d74Var = new d74(j94Var, j94Var.g1, j94Var.x1.a(), j94Var.x1.f(), (byte) 0);
                j94Var.X0 = d74Var;
                d74Var.a();
            }
            j94Var.X0.b();
        }
    }

    @Override
    public void b(RecyclerView recyclerView, int i, int i2) {
        int M;
        j94 j94Var = this.c;
        byte b = this.a;
        j94Var.m(b);
        j94Var.o(b, i2);
        if (b != 0) {
            if (b != 1) {
                if (b == 2) {
                    j94Var.k(false);
                }
            } else {
                j94Var.h(false);
            }
        } else {
            j94Var.n(false);
        }
        if (!this.b) {
            float f = i2;
            FrameLayout frameLayout = j94Var.n;
            if (SystemClock.elapsedRealtime() - j94Var.F2 >= ViewConfiguration.getTapTimeout()) {
                j94Var.L += f;
                if (j94Var.h.getCurrentItem() == 0) {
                    M = an.M(38.0f);
                } else {
                    M = an.M(48.0f);
                }
                float f2 = j94Var.L;
                if (f2 >= M) {
                    j94Var.K(false);
                } else if (f2 <= (-M)) {
                    j94Var.K(true);
                } else if ((frameLayout.getTag() == null && j94Var.L < 0.0f) || (frameLayout.getTag() != null && j94Var.L > 0.0f)) {
                    j94Var.L = 0.0f;
                }
            }
        }
    }
}
