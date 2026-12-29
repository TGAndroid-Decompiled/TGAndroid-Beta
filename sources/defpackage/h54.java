package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class h54 extends EditTextBoldCursor {
    public final byte Q1;
    public final i34 R1;

    public h54(i34 i34Var, Context context, int i) {
        super(context);
        this.R1 = i34Var;
        this.Q1 = i;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        int i2;
        i34 i34Var;
        View view;
        xb6 xb6Var;
        ?? r16;
        ch9 ch9Var;
        i34 i34Var2;
        int i3;
        boolean z;
        boolean z2;
        w44 w44Var;
        float f;
        i34 i34Var3 = this.R1;
        u54 u54Var = i34Var3.K;
        h54 h54Var = i34Var3.d;
        if (!h54Var.isEnabled()) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            int i4 = 2;
            if (!u54Var.x1.y()) {
                ch9 ch9Var2 = u54Var.H0;
                ch9 ch9Var3 = u54Var.T;
                a54 a54Var = u54Var.n0;
                ch9 ch9Var4 = u54Var.l0;
                AnimatorSet animatorSet = u54Var.Q0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    u54Var.Q0 = null;
                }
                boolean z3 = false;
                u54Var.M0 = false;
                u54Var.u0 = false;
                u54Var.g0 = false;
                int i5 = 0;
                while (i5 < 3) {
                    if (i5 == 0) {
                        i34Var = u54Var.c0;
                        view = u54Var.M;
                        xb6Var = u54Var.U;
                        r16 = z3;
                        ch9Var = ch9Var3;
                    } else if (i5 == 1) {
                        i34Var = u54Var.s0;
                        view = u54Var.t0;
                        xb6Var = u54Var.m0;
                        r16 = z3;
                        ch9Var = ch9Var4;
                    } else {
                        i34Var = u54Var.K0;
                        view = u54Var.F0;
                        xb6Var = u54Var.I0;
                        r16 = z3;
                        ch9Var = ch9Var2;
                    }
                    if (i34Var == null) {
                        i34Var2 = i34Var3;
                        i3 = i4;
                        z = r16;
                    } else if (i34Var3 == i34Var && (w44Var = u54Var.x1) != null && w44Var.A()) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        u54Var.Q0 = animatorSet2;
                        Property property = View.TRANSLATION_Y;
                        if (view != null && i5 != i4) {
                            int i6 = i4;
                            i34Var2 = i34Var3;
                            float[] fArr = new float[1];
                            fArr[r16] = -nm.M(40.0f);
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, property, fArr);
                            float[] fArr2 = new float[1];
                            fArr2[r16] = -nm.M(36.0f);
                            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(ch9Var, property, fArr2);
                            float[] fArr3 = new float[1];
                            fArr3[r16] = nm.M(0.0f);
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(i34Var, property, fArr3);
                            Animator[] animatorArr = new Animator[3];
                            animatorArr[r16] = ofFloat;
                            animatorArr[1] = ofFloat2;
                            animatorArr[i6] = ofFloat3;
                            animatorSet2.playTogether(animatorArr);
                        } else {
                            i34Var2 = i34Var3;
                            if (i5 == i4) {
                                f = 0.0f;
                            } else {
                                f = -nm.M(36.0f);
                            }
                            float[] fArr4 = new float[1];
                            fArr4[r16] = f;
                            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(ch9Var, property, fArr4);
                            float[] fArr5 = new float[1];
                            fArr5[r16] = nm.M(0.0f);
                            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(i34Var, property, fArr5);
                            Animator[] animatorArr2 = new Animator[2];
                            animatorArr2[r16] = ofFloat4;
                            animatorArr2[1] = ofFloat5;
                            animatorSet2.playTogether(animatorArr2);
                        }
                        u54Var.Q0.setDuration(220L);
                        u54Var.Q0.setInterpolator(i63.f);
                        u54Var.Q0.addListener(new u5(u54Var, ch9Var, (byte) 22));
                        u54Var.Q0.start();
                        z = r16;
                        i3 = 2;
                    } else {
                        i34Var2 = i34Var3;
                        i34Var.setTranslationY(nm.M(0.0f));
                        i3 = 2;
                        if (view != null && i5 != 2) {
                            view.setTranslationY(-nm.M(40.0f));
                        }
                        if (ch9Var == ch9Var2) {
                            int i7 = r16;
                            ch9Var.setPadding(i7, i7, i7, u54Var.s2);
                        } else {
                            int i8 = r16;
                            if (ch9Var == ch9Var3) {
                                ch9Var.setPadding(nm.M(5.0f), i8, nm.M(5.0f), u54Var.s2);
                            } else if (ch9Var == ch9Var4) {
                                ch9Var.setPadding(i8, u54Var.f1, i8, u54Var.s2);
                            }
                        }
                        if (ch9Var == ch9Var4) {
                            if (u54Var.r0.y.size() > 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            a54Var.O = z2;
                            if (z2) {
                                a54Var.G("", true);
                                if (ch9Var4.getAdapter() != a54Var) {
                                    ch9Var4.setAdapter(a54Var);
                                }
                            }
                        }
                        z = false;
                        xb6Var.g1(0, 0);
                    }
                    i5++;
                    i4 = i3;
                    z3 = z;
                    i34Var3 = i34Var2;
                }
                i = i4;
                u54Var.L(z3);
            } else {
                i = 2;
            }
            w44 w44Var2 = u54Var.x1;
            if (this.Q1 == 1) {
                i2 = i;
            } else {
                i2 = 1;
            }
            w44Var2.h(i2);
            h54Var.requestFocus();
            nm.J3(h54Var);
        }
        return super.onTouchEvent(motionEvent);
    }
}
