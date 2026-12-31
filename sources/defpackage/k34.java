package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class k34 extends EditTextBoldCursor {
    public final byte Q1;
    public final o14 R1;

    public k34(o14 o14Var, Context context, int i) {
        super(context);
        this.R1 = o14Var;
        this.Q1 = i;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        int i2;
        o14 o14Var;
        View view;
        l86 l86Var;
        ?? r16;
        rb9 rb9Var;
        o14 o14Var2;
        int i3;
        boolean z;
        boolean z2;
        a34 a34Var;
        float f;
        o14 o14Var3 = this.R1;
        w34 w34Var = o14Var3.K;
        k34 k34Var = o14Var3.d;
        if (!k34Var.isEnabled()) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            int i4 = 2;
            if (!w34Var.x1.y()) {
                rb9 rb9Var2 = w34Var.H0;
                rb9 rb9Var3 = w34Var.T;
                e34 e34Var = w34Var.n0;
                rb9 rb9Var4 = w34Var.l0;
                AnimatorSet animatorSet = w34Var.Q0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    w34Var.Q0 = null;
                }
                boolean z3 = false;
                w34Var.M0 = false;
                w34Var.u0 = false;
                w34Var.g0 = false;
                int i5 = 0;
                while (i5 < 3) {
                    if (i5 == 0) {
                        o14Var = w34Var.c0;
                        view = w34Var.M;
                        l86Var = w34Var.U;
                        r16 = z3;
                        rb9Var = rb9Var3;
                    } else if (i5 == 1) {
                        o14Var = w34Var.s0;
                        view = w34Var.t0;
                        l86Var = w34Var.m0;
                        r16 = z3;
                        rb9Var = rb9Var4;
                    } else {
                        o14Var = w34Var.K0;
                        view = w34Var.F0;
                        l86Var = w34Var.I0;
                        r16 = z3;
                        rb9Var = rb9Var2;
                    }
                    if (o14Var == null) {
                        o14Var2 = o14Var3;
                        i3 = i4;
                        z = r16;
                    } else if (o14Var3 == o14Var && (a34Var = w34Var.x1) != null && a34Var.A()) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        w34Var.Q0 = animatorSet2;
                        Property property = View.TRANSLATION_Y;
                        if (view != null && i5 != i4) {
                            int i6 = i4;
                            o14Var2 = o14Var3;
                            float[] fArr = new float[1];
                            fArr[r16] = -pm.M(40.0f);
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, property, fArr);
                            float[] fArr2 = new float[1];
                            fArr2[r16] = -pm.M(36.0f);
                            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(rb9Var, property, fArr2);
                            float[] fArr3 = new float[1];
                            fArr3[r16] = pm.M(0.0f);
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(o14Var, property, fArr3);
                            Animator[] animatorArr = new Animator[3];
                            animatorArr[r16] = ofFloat;
                            animatorArr[1] = ofFloat2;
                            animatorArr[i6] = ofFloat3;
                            animatorSet2.playTogether(animatorArr);
                        } else {
                            o14Var2 = o14Var3;
                            if (i5 == i4) {
                                f = 0.0f;
                            } else {
                                f = -pm.M(36.0f);
                            }
                            float[] fArr4 = new float[1];
                            fArr4[r16] = f;
                            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(rb9Var, property, fArr4);
                            float[] fArr5 = new float[1];
                            fArr5[r16] = pm.M(0.0f);
                            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(o14Var, property, fArr5);
                            Animator[] animatorArr2 = new Animator[2];
                            animatorArr2[r16] = ofFloat4;
                            animatorArr2[1] = ofFloat5;
                            animatorSet2.playTogether(animatorArr2);
                        }
                        w34Var.Q0.setDuration(220L);
                        w34Var.Q0.setInterpolator(t43.f);
                        w34Var.Q0.addListener(new w5(w34Var, rb9Var, (byte) 22));
                        w34Var.Q0.start();
                        z = r16;
                        i3 = 2;
                    } else {
                        o14Var2 = o14Var3;
                        o14Var.setTranslationY(pm.M(0.0f));
                        i3 = 2;
                        if (view != null && i5 != 2) {
                            view.setTranslationY(-pm.M(40.0f));
                        }
                        if (rb9Var == rb9Var2) {
                            int i7 = r16;
                            rb9Var.setPadding(i7, i7, i7, w34Var.s2);
                        } else {
                            int i8 = r16;
                            if (rb9Var == rb9Var3) {
                                rb9Var.setPadding(pm.M(5.0f), i8, pm.M(5.0f), w34Var.s2);
                            } else if (rb9Var == rb9Var4) {
                                rb9Var.setPadding(i8, w34Var.f1, i8, w34Var.s2);
                            }
                        }
                        if (rb9Var == rb9Var4) {
                            if (w34Var.r0.y.size() > 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            e34Var.O = z2;
                            if (z2) {
                                e34Var.G("", true);
                                if (rb9Var4.getAdapter() != e34Var) {
                                    rb9Var4.setAdapter(e34Var);
                                }
                            }
                        }
                        z = false;
                        l86Var.g1(0, 0);
                    }
                    i5++;
                    i4 = i3;
                    z3 = z;
                    o14Var3 = o14Var2;
                }
                i = i4;
                w34Var.K(z3);
            } else {
                i = 2;
            }
            a34 a34Var2 = w34Var.x1;
            if (this.Q1 == 1) {
                i2 = i;
            } else {
                i2 = 1;
            }
            a34Var2.h(i2);
            k34Var.requestFocus();
            pm.J3(k34Var);
        }
        return super.onTouchEvent(motionEvent);
    }
}
