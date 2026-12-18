package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class u74 extends EditTextBoldCursor {
    public final byte Q1;
    public final w74 R1;

    public u74(w74 w74Var, Context context, int i) {
        super(context);
        this.R1 = w74Var;
        this.Q1 = i;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        int i2;
        w74 w74Var;
        View view;
        ug6 ug6Var;
        ?? r16;
        n54 n54Var;
        w74 w74Var2;
        int i3;
        boolean z;
        boolean z2;
        j74 j74Var;
        float f;
        w74 w74Var3 = this.R1;
        i84 i84Var = w74Var3.K;
        u74 u74Var = w74Var3.d;
        if (!u74Var.isEnabled()) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            int i4 = 2;
            if (!i84Var.x1.z()) {
                View view2 = i84Var.H0;
                View view3 = i84Var.T;
                n74 n74Var = i84Var.n0;
                n54 n54Var2 = i84Var.l0;
                AnimatorSet animatorSet = i84Var.Q0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    i84Var.Q0 = null;
                }
                boolean z3 = false;
                i84Var.M0 = false;
                i84Var.u0 = false;
                i84Var.g0 = false;
                int i5 = 0;
                while (i5 < 3) {
                    if (i5 == 0) {
                        w74Var = i84Var.c0;
                        view = i84Var.M;
                        ug6Var = i84Var.U;
                        r16 = z3;
                        n54Var = view3;
                    } else if (i5 == 1) {
                        w74Var = i84Var.s0;
                        view = i84Var.t0;
                        ug6Var = i84Var.m0;
                        r16 = z3;
                        n54Var = n54Var2;
                    } else {
                        w74Var = i84Var.K0;
                        view = i84Var.F0;
                        ug6Var = i84Var.I0;
                        r16 = z3;
                        n54Var = view2;
                    }
                    if (w74Var == null) {
                        w74Var2 = w74Var3;
                        i3 = i4;
                        z = r16;
                    } else if (w74Var3 == w74Var && (j74Var = i84Var.x1) != null && j74Var.A()) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        i84Var.Q0 = animatorSet2;
                        Property property = View.TRANSLATION_Y;
                        if (view != null && i5 != i4) {
                            int i6 = i4;
                            w74Var2 = w74Var3;
                            float[] fArr = new float[1];
                            fArr[r16] = -cm.M(40.0f);
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, property, fArr);
                            float[] fArr2 = new float[1];
                            fArr2[r16] = -cm.M(36.0f);
                            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(n54Var, property, fArr2);
                            float[] fArr3 = new float[1];
                            fArr3[r16] = cm.M(0.0f);
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(w74Var, property, fArr3);
                            Animator[] animatorArr = new Animator[3];
                            animatorArr[r16] = ofFloat;
                            animatorArr[1] = ofFloat2;
                            animatorArr[i6] = ofFloat3;
                            animatorSet2.playTogether(animatorArr);
                        } else {
                            w74Var2 = w74Var3;
                            if (i5 == i4) {
                                f = 0.0f;
                            } else {
                                f = -cm.M(36.0f);
                            }
                            float[] fArr4 = new float[1];
                            fArr4[r16] = f;
                            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(n54Var, property, fArr4);
                            float[] fArr5 = new float[1];
                            fArr5[r16] = cm.M(0.0f);
                            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(w74Var, property, fArr5);
                            Animator[] animatorArr2 = new Animator[2];
                            animatorArr2[r16] = ofFloat4;
                            animatorArr2[1] = ofFloat5;
                            animatorSet2.playTogether(animatorArr2);
                        }
                        i84Var.Q0.setDuration(220L);
                        i84Var.Q0.setInterpolator(i83.f);
                        i84Var.Q0.addListener(new v5(i84Var, n54Var, (byte) 22));
                        i84Var.Q0.start();
                        z = r16;
                        i3 = 2;
                    } else {
                        w74Var2 = w74Var3;
                        w74Var.setTranslationY(cm.M(0.0f));
                        i3 = 2;
                        if (view != null && i5 != 2) {
                            view.setTranslationY(-cm.M(40.0f));
                        }
                        if (n54Var == view2) {
                            int i7 = r16;
                            n54Var.setPadding(i7, i7, i7, i84Var.s2);
                        } else {
                            int i8 = r16;
                            if (n54Var == view3) {
                                n54Var.setPadding(cm.M(5.0f), i8, cm.M(5.0f), i84Var.s2);
                            } else if (n54Var == n54Var2) {
                                n54Var.setPadding(i8, i84Var.f1, i8, i84Var.s2);
                            }
                        }
                        if (n54Var == n54Var2) {
                            if (i84Var.r0.y.size() > 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            n74Var.O = z2;
                            if (z2) {
                                n74Var.G("", true);
                                if (n54Var2.getAdapter() != n74Var) {
                                    n54Var2.setAdapter(n74Var);
                                }
                            }
                        }
                        z = false;
                        ug6Var.g1(0, 0);
                    }
                    i5++;
                    i4 = i3;
                    z3 = z;
                    w74Var3 = w74Var2;
                }
                i = i4;
                i84Var.K(z3);
            } else {
                i = 2;
            }
            j74 j74Var2 = i84Var.x1;
            if (this.Q1 == 1) {
                i2 = i;
            } else {
                i2 = 1;
            }
            j74Var2.j(i2);
            u74Var.requestFocus();
            cm.H3(u74Var);
        }
        return super.onTouchEvent(motionEvent);
    }
}
