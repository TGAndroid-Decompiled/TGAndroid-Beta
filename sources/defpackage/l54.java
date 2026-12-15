package defpackage;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import androidx.recyclerview.widget.RecyclerView;
public class l54 extends rg9 {
    public final byte a;
    public boolean b;
    public final m54 c;

    public l54(m54 m54Var, int i) {
        this.c = m54Var;
        this.a = i;
    }

    @Override
    public void a(RecyclerView recyclerView, int i) {
        ObjectAnimator objectAnimator;
        a54 a54Var;
        float f;
        int i2;
        final m54 m54Var = this.c;
        ObjectAnimator[] objectAnimatorArr = m54Var.S0;
        xg9 xg9Var = recyclerView.getLayoutManager().e;
        boolean z = true;
        if (xg9Var != null && xg9Var.e) {
            this.b = true;
            return;
        }
        final byte b = this.a;
        if (i == 0) {
            if (!this.b) {
                int[] iArr = m54Var.R0;
                n44 n44Var = m54Var.u1;
                if ((n44Var == null || !n44Var.z()) && b != 0) {
                    float f2 = 48.0f;
                    if (b == 1) {
                        f = 36.0f;
                    } else {
                        f = 48.0f;
                    }
                    float O = bm.O(f);
                    float f3 = iArr[b] / (-O);
                    if (f3 > 0.0f && f3 < 1.0f) {
                        HorizontalScrollView x = m54Var.x(b);
                        if (f3 > 0.5f) {
                            i2 = (int) (-Math.ceil(O));
                            m54Var.e(b, i2, false);
                        } else {
                            i2 = 0;
                        }
                        if (b == 1) {
                            m54Var.i(i2);
                        }
                        ObjectAnimator objectAnimator2 = objectAnimatorArr[b];
                        if (objectAnimator2 == null) {
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(x, View.TRANSLATION_Y, x.getTranslationY(), i2);
                            objectAnimatorArr[b] = ofFloat;
                            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                                @Override
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    m54.this.R0[b] = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                }
                            });
                            objectAnimatorArr[b].setDuration(200L);
                        } else {
                            objectAnimator2.setFloatValues(x.getTranslationY(), i2);
                        }
                        objectAnimatorArr[b].start();
                    } else {
                        ag9 v = m54Var.v(b);
                        if (b == 1) {
                            f2 = 38.0f;
                        }
                        int M = bm.M(f2);
                        bh9 M2 = v.M(0);
                        if (M2 != null) {
                            int bottom = M2.a.getBottom();
                            int i3 = iArr[b];
                            float f4 = (bottom - (M + i3)) / m54Var.c1;
                            if (f4 > 0.0f || f4 < 1.0f) {
                                if (f4 <= 0.5f) {
                                    z = false;
                                }
                                m54Var.e(b, i3, z);
                            }
                        }
                    }
                }
            }
            if (m54Var.K0) {
                m54Var.K0 = false;
            }
            this.b = false;
            return;
        }
        if (i == 1) {
            if (m54Var.K0) {
                m54Var.K0 = false;
            }
            if (b != 0) {
                if (b != 1) {
                    if (b == 2) {
                        a54Var = m54Var.p0;
                    } else {
                        ei6.j(ms9.j(b, "Unexpected argument: "));
                        return;
                    }
                } else {
                    a54Var = m54Var.W;
                }
            } else {
                a54Var = m54Var.H0;
            }
            if (a54Var != null) {
                a54Var.a();
            }
            this.b = false;
        }
        if (!this.b && (objectAnimator = objectAnimatorArr[b]) != null && objectAnimator.isRunning()) {
            objectAnimatorArr[b].cancel();
        }
        if (b == 0) {
            if (m54Var.U0 == null) {
                f34 f34Var = new f34(m54Var, m54Var.d1, m54Var.u1.a(), m54Var.u1.f(), (byte) 0);
                m54Var.U0 = f34Var;
                f34Var.a();
            }
            m54Var.U0.b();
        }
    }

    @Override
    public void b(RecyclerView recyclerView, int i, int i2) {
        int M;
        m54 m54Var = this.c;
        byte b = this.a;
        m54Var.m(b);
        m54Var.o(b, i2);
        if (b != 0) {
            if (b != 1) {
                if (b == 2) {
                    m54Var.k(false);
                }
            } else {
                m54Var.h(false);
            }
        } else {
            m54Var.n(false);
        }
        if (!this.b) {
            float f = i2;
            FrameLayout frameLayout = m54Var.n;
            if (SystemClock.elapsedRealtime() - m54Var.D2 >= ViewConfiguration.getTapTimeout()) {
                m54Var.I += f;
                if (m54Var.h.getCurrentItem() == 0) {
                    M = bm.M(38.0f);
                } else {
                    M = bm.M(48.0f);
                }
                float f2 = m54Var.I;
                if (f2 >= M) {
                    m54Var.M(false);
                } else if (f2 <= (-M)) {
                    m54Var.M(true);
                } else if ((frameLayout.getTag() == null && m54Var.I < 0.0f) || (frameLayout.getTag() != null && m54Var.I > 0.0f)) {
                    m54Var.I = 0.0f;
                }
            }
        }
    }
}
