package defpackage;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import androidx.recyclerview.widget.RecyclerView;
public class n54 extends ug9 {
    public final byte a;
    public boolean b;
    public final o54 c;

    public n54(o54 o54Var, int i) {
        this.c = o54Var;
        this.a = i;
    }

    @Override
    public void a(RecyclerView recyclerView, int i) {
        ObjectAnimator objectAnimator;
        c54 c54Var;
        float f;
        int i2;
        final o54 o54Var = this.c;
        ObjectAnimator[] objectAnimatorArr = o54Var.S0;
        ah9 ah9Var = recyclerView.getLayoutManager().e;
        boolean z = true;
        if (ah9Var != null && ah9Var.e) {
            this.b = true;
            return;
        }
        final byte b = this.a;
        if (i == 0) {
            if (!this.b) {
                int[] iArr = o54Var.R0;
                p44 p44Var = o54Var.u1;
                if ((p44Var == null || !p44Var.z()) && b != 0) {
                    float f2 = 48.0f;
                    if (b == 1) {
                        f = 36.0f;
                    } else {
                        f = 48.0f;
                    }
                    float O = bm.O(f);
                    float f3 = iArr[b] / (-O);
                    if (f3 > 0.0f && f3 < 1.0f) {
                        HorizontalScrollView x = o54Var.x(b);
                        if (f3 > 0.5f) {
                            i2 = (int) (-Math.ceil(O));
                            o54Var.e(b, i2, false);
                        } else {
                            i2 = 0;
                        }
                        if (b == 1) {
                            o54Var.i(i2);
                        }
                        ObjectAnimator objectAnimator2 = objectAnimatorArr[b];
                        if (objectAnimator2 == null) {
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(x, View.TRANSLATION_Y, x.getTranslationY(), i2);
                            objectAnimatorArr[b] = ofFloat;
                            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                                @Override
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    o54.this.R0[b] = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                }
                            });
                            objectAnimatorArr[b].setDuration(200L);
                        } else {
                            objectAnimator2.setFloatValues(x.getTranslationY(), i2);
                        }
                        objectAnimatorArr[b].start();
                    } else {
                        dg9 w = o54Var.w(b);
                        if (b == 1) {
                            f2 = 38.0f;
                        }
                        int M = bm.M(f2);
                        eh9 M2 = w.M(0);
                        if (M2 != null) {
                            int bottom = M2.a.getBottom();
                            int i3 = iArr[b];
                            float f4 = (bottom - (M + i3)) / o54Var.c1;
                            if (f4 > 0.0f || f4 < 1.0f) {
                                if (f4 <= 0.5f) {
                                    z = false;
                                }
                                o54Var.e(b, i3, z);
                            }
                        }
                    }
                }
            }
            if (o54Var.K0) {
                o54Var.K0 = false;
            }
            this.b = false;
            return;
        }
        if (i == 1) {
            if (o54Var.K0) {
                o54Var.K0 = false;
            }
            if (b != 0) {
                if (b != 1) {
                    if (b == 2) {
                        c54Var = o54Var.p0;
                    } else {
                        gi6.j(ps9.j(b, "Unexpected argument: "));
                        return;
                    }
                } else {
                    c54Var = o54Var.W;
                }
            } else {
                c54Var = o54Var.H0;
            }
            if (c54Var != null) {
                c54Var.a();
            }
            this.b = false;
        }
        if (!this.b && (objectAnimator = objectAnimatorArr[b]) != null && objectAnimator.isRunning()) {
            objectAnimatorArr[b].cancel();
        }
        if (b == 0) {
            if (o54Var.U0 == null) {
                h34 h34Var = new h34(o54Var, o54Var.d1, o54Var.u1.a(), o54Var.u1.f(), (byte) 0);
                o54Var.U0 = h34Var;
                h34Var.a();
            }
            o54Var.U0.b();
        }
    }

    @Override
    public void b(RecyclerView recyclerView, int i, int i2) {
        int M;
        o54 o54Var = this.c;
        byte b = this.a;
        o54Var.m(b);
        o54Var.o(b, i2);
        if (b != 0) {
            if (b != 1) {
                if (b == 2) {
                    o54Var.k(false);
                }
            } else {
                o54Var.h(false);
            }
        } else {
            o54Var.n(false);
        }
        if (!this.b) {
            float f = i2;
            FrameLayout frameLayout = o54Var.n;
            if (SystemClock.elapsedRealtime() - o54Var.D2 >= ViewConfiguration.getTapTimeout()) {
                o54Var.I += f;
                if (o54Var.h.getCurrentItem() == 0) {
                    M = bm.M(38.0f);
                } else {
                    M = bm.M(48.0f);
                }
                float f2 = o54Var.I;
                if (f2 >= M) {
                    o54Var.M(false);
                } else if (f2 <= (-M)) {
                    o54Var.M(true);
                } else if ((frameLayout.getTag() == null && o54Var.I < 0.0f) || (frameLayout.getTag() != null && o54Var.I > 0.0f)) {
                    o54Var.I = 0.0f;
                }
            }
        }
    }
}
