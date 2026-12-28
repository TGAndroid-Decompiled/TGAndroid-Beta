package defpackage;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import androidx.recyclerview.widget.RecyclerView;
public class s54 extends ag9 {
    public final byte a;
    public boolean b;
    public final t54 c;

    public s54(t54 t54Var, int i) {
        this.c = t54Var;
        this.a = i;
    }

    @Override
    public void a(RecyclerView recyclerView, int i) {
        ObjectAnimator objectAnimator;
        h34 h34Var;
        float f;
        int i2;
        final t54 t54Var = this.c;
        ObjectAnimator[] objectAnimatorArr = t54Var.V0;
        gg9 gg9Var = recyclerView.getLayoutManager().e;
        boolean z = true;
        if (gg9Var != null && gg9Var.e) {
            this.b = true;
            return;
        }
        final byte b = this.a;
        if (i == 0) {
            if (!this.b) {
                int[] iArr = t54Var.U0;
                v44 v44Var = t54Var.x1;
                if ((v44Var == null || !v44Var.y()) && b != 0) {
                    float f2 = 48.0f;
                    if (b == 1) {
                        f = 36.0f;
                    } else {
                        f = 48.0f;
                    }
                    float O = nm.O(f);
                    float f3 = iArr[b] / (-O);
                    if (f3 > 0.0f && f3 < 1.0f) {
                        HorizontalScrollView w = t54Var.w(b);
                        if (f3 > 0.5f) {
                            i2 = (int) (-Math.ceil(O));
                            t54Var.e(b, i2, false);
                        } else {
                            i2 = 0;
                        }
                        if (b == 1) {
                            t54Var.i(i2);
                        }
                        ObjectAnimator objectAnimator2 = objectAnimatorArr[b];
                        if (objectAnimator2 == null) {
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(w, View.TRANSLATION_Y, w.getTranslationY(), i2);
                            objectAnimatorArr[b] = ofFloat;
                            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                                @Override
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    t54.this.U0[b] = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                }
                            });
                            objectAnimatorArr[b].setDuration(200L);
                        } else {
                            objectAnimator2.setFloatValues(w.getTranslationY(), i2);
                        }
                        objectAnimatorArr[b].start();
                    } else {
                        kf9 v = t54Var.v(b);
                        if (b == 1) {
                            f2 = 38.0f;
                        }
                        int M = nm.M(f2);
                        kg9 N = v.N(0);
                        if (N != null) {
                            int bottom = N.a.getBottom();
                            int i3 = iArr[b];
                            float f4 = (bottom - (M + i3)) / t54Var.f1;
                            if (f4 > 0.0f || f4 < 1.0f) {
                                if (f4 <= 0.5f) {
                                    z = false;
                                }
                                t54Var.e(b, i3, z);
                            }
                        }
                    }
                }
            }
            if (t54Var.N0) {
                t54Var.N0 = false;
            }
            this.b = false;
            return;
        }
        if (i == 1) {
            if (t54Var.N0) {
                t54Var.N0 = false;
            }
            if (b != 0) {
                if (b != 1) {
                    if (b == 2) {
                        h34Var = t54Var.s0;
                    } else {
                        ji6.l(emb.j(b, "Unexpected argument: "));
                        return;
                    }
                } else {
                    h34Var = t54Var.c0;
                }
            } else {
                h34Var = t54Var.K0;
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
            if (t54Var.X0 == null) {
                s34 s34Var = new s34(t54Var, t54Var.g1, t54Var.x1.a(), t54Var.x1.d(), (byte) 0);
                t54Var.X0 = s34Var;
                s34Var.a();
            }
            t54Var.X0.b();
        }
    }

    @Override
    public void b(RecyclerView recyclerView, int i, int i2) {
        int M;
        t54 t54Var = this.c;
        byte b = this.a;
        t54Var.m(b);
        t54Var.o(b, i2);
        if (b != 0) {
            if (b != 1) {
                if (b == 2) {
                    t54Var.k(false);
                }
            } else {
                t54Var.h(false);
            }
        } else {
            t54Var.n(false);
        }
        if (!this.b) {
            float f = i2;
            FrameLayout frameLayout = t54Var.n;
            if (SystemClock.elapsedRealtime() - t54Var.F2 >= ViewConfiguration.getTapTimeout()) {
                t54Var.L += f;
                if (t54Var.h.getCurrentItem() == 0) {
                    M = nm.M(38.0f);
                } else {
                    M = nm.M(48.0f);
                }
                float f2 = t54Var.L;
                if (f2 >= M) {
                    t54Var.L(false);
                } else if (f2 <= (-M)) {
                    t54Var.L(true);
                } else if ((frameLayout.getTag() == null && t54Var.L < 0.0f) || (frameLayout.getTag() != null && t54Var.L > 0.0f)) {
                    t54Var.L = 0.0f;
                }
            }
        }
    }
}
