package defpackage;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import androidx.recyclerview.widget.RecyclerView;
public class m54 extends si9 {
    public final byte a;
    public boolean b;
    public final n54 c;

    public m54(n54 n54Var, int i) {
        this.c = n54Var;
        this.a = i;
    }

    @Override
    public void a(RecyclerView recyclerView, int i) {
        ObjectAnimator objectAnimator;
        b54 b54Var;
        float f;
        int i2;
        final n54 n54Var = this.c;
        ObjectAnimator[] objectAnimatorArr = n54Var.S0;
        yi9 yi9Var = recyclerView.getLayoutManager().e;
        boolean z = true;
        if (yi9Var != null && yi9Var.e) {
            this.b = true;
            return;
        }
        final byte b = this.a;
        if (i == 0) {
            if (!this.b) {
                int[] iArr = n54Var.R0;
                o44 o44Var = n54Var.u1;
                if ((o44Var == null || !o44Var.z()) && b != 0) {
                    float f2 = 48.0f;
                    if (b == 1) {
                        f = 36.0f;
                    } else {
                        f = 48.0f;
                    }
                    float O = bm.O(f);
                    float f3 = iArr[b] / (-O);
                    if (f3 > 0.0f && f3 < 1.0f) {
                        HorizontalScrollView w = n54Var.w(b);
                        if (f3 > 0.5f) {
                            i2 = (int) (-Math.ceil(O));
                            n54Var.e(b, i2, false);
                        } else {
                            i2 = 0;
                        }
                        if (b == 1) {
                            n54Var.i(i2);
                        }
                        ObjectAnimator objectAnimator2 = objectAnimatorArr[b];
                        if (objectAnimator2 == null) {
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(w, View.TRANSLATION_Y, w.getTranslationY(), i2);
                            objectAnimatorArr[b] = ofFloat;
                            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                                @Override
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    n54.this.R0[b] = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                }
                            });
                            objectAnimatorArr[b].setDuration(200L);
                        } else {
                            objectAnimator2.setFloatValues(w.getTranslationY(), i2);
                        }
                        objectAnimatorArr[b].start();
                    } else {
                        bi9 v = n54Var.v(b);
                        if (b == 1) {
                            f2 = 38.0f;
                        }
                        int M = bm.M(f2);
                        cj9 N = v.N(0);
                        if (N != null) {
                            int bottom = N.a.getBottom();
                            int i3 = iArr[b];
                            float f4 = (bottom - (M + i3)) / n54Var.c1;
                            if (f4 > 0.0f || f4 < 1.0f) {
                                if (f4 <= 0.5f) {
                                    z = false;
                                }
                                n54Var.e(b, i3, z);
                            }
                        }
                    }
                }
            }
            if (n54Var.K0) {
                n54Var.K0 = false;
            }
            this.b = false;
            return;
        }
        if (i == 1) {
            if (n54Var.K0) {
                n54Var.K0 = false;
            }
            if (b != 0) {
                if (b != 1) {
                    if (b == 2) {
                        b54Var = n54Var.p0;
                    } else {
                        vi6.i(nu9.k(b, "Unexpected argument: "));
                        return;
                    }
                } else {
                    b54Var = n54Var.W;
                }
            } else {
                b54Var = n54Var.H0;
            }
            if (b54Var != null) {
                b54Var.a();
            }
            this.b = false;
        }
        if (!this.b && (objectAnimator = objectAnimatorArr[b]) != null && objectAnimator.isRunning()) {
            objectAnimatorArr[b].cancel();
        }
        if (b == 0) {
            if (n54Var.U0 == null) {
                h34 h34Var = new h34(n54Var, n54Var.d1, n54Var.u1.a(), n54Var.u1.f(), (byte) 0);
                n54Var.U0 = h34Var;
                h34Var.a();
            }
            n54Var.U0.b();
        }
    }

    @Override
    public void b(RecyclerView recyclerView, int i, int i2) {
        int M;
        n54 n54Var = this.c;
        byte b = this.a;
        n54Var.m(b);
        n54Var.o(b, i2);
        if (b != 0) {
            if (b != 1) {
                if (b == 2) {
                    n54Var.k(false);
                }
            } else {
                n54Var.h(false);
            }
        } else {
            n54Var.n(false);
        }
        if (!this.b) {
            float f = i2;
            FrameLayout frameLayout = n54Var.n;
            if (SystemClock.elapsedRealtime() - n54Var.C2 >= ViewConfiguration.getTapTimeout()) {
                n54Var.I += f;
                if (n54Var.h.getCurrentItem() == 0) {
                    M = bm.M(38.0f);
                } else {
                    M = bm.M(48.0f);
                }
                float f2 = n54Var.I;
                if (f2 >= M) {
                    n54Var.L(false);
                } else if (f2 <= (-M)) {
                    n54Var.L(true);
                } else if ((frameLayout.getTag() == null && n54Var.I < 0.0f) || (frameLayout.getTag() != null && n54Var.I > 0.0f)) {
                    n54Var.I = 0.0f;
                }
            }
        }
    }
}
