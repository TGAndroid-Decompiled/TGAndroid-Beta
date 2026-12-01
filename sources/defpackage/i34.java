package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class i34 extends EditTextBoldCursor {
    public final byte N1;
    public final k34 O1;

    public i34(k34 k34Var, Context context, int i) {
        super(context);
        this.O1 = k34Var;
        this.N1 = i;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        int i2;
        k34 k34Var;
        View view;
        a86 a86Var;
        ?? r16;
        qb9 qb9Var;
        k34 k34Var2;
        int i3;
        boolean z;
        boolean z2;
        x24 x24Var;
        float f;
        k34 k34Var3 = this.O1;
        w34 w34Var = k34Var3.H;
        i34 i34Var = k34Var3.d;
        if (!i34Var.isEnabled()) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            int i4 = 2;
            if (!w34Var.u1.z()) {
                qb9 qb9Var2 = w34Var.E0;
                qb9 qb9Var3 = w34Var.Q;
                b34 b34Var = w34Var.k0;
                qb9 qb9Var4 = w34Var.i0;
                AnimatorSet animatorSet = w34Var.N0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    w34Var.N0 = null;
                }
                boolean z3 = false;
                w34Var.J0 = false;
                w34Var.r0 = false;
                w34Var.d0 = false;
                int i5 = 0;
                while (i5 < 3) {
                    if (i5 == 0) {
                        k34Var = w34Var.W;
                        view = w34Var.J;
                        a86Var = w34Var.R;
                        r16 = z3;
                        qb9Var = qb9Var3;
                    } else if (i5 == 1) {
                        k34Var = w34Var.p0;
                        view = w34Var.q0;
                        a86Var = w34Var.j0;
                        r16 = z3;
                        qb9Var = qb9Var4;
                    } else {
                        k34Var = w34Var.H0;
                        view = w34Var.C0;
                        a86Var = w34Var.F0;
                        r16 = z3;
                        qb9Var = qb9Var2;
                    }
                    if (k34Var == null) {
                        k34Var2 = k34Var3;
                        i3 = i4;
                        z = r16;
                    } else if (k34Var3 == k34Var && (x24Var = w34Var.u1) != null && x24Var.A()) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        w34Var.N0 = animatorSet2;
                        Property property = View.TRANSLATION_Y;
                        if (view != null && i5 != i4) {
                            int i6 = i4;
                            k34Var2 = k34Var3;
                            float[] fArr = new float[1];
                            fArr[r16] = -gl.M(40.0f);
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, property, fArr);
                            float[] fArr2 = new float[1];
                            fArr2[r16] = -gl.M(36.0f);
                            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(qb9Var, property, fArr2);
                            float[] fArr3 = new float[1];
                            fArr3[r16] = gl.M(0.0f);
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(k34Var, property, fArr3);
                            Animator[] animatorArr = new Animator[3];
                            animatorArr[r16] = ofFloat;
                            animatorArr[1] = ofFloat2;
                            animatorArr[i6] = ofFloat3;
                            animatorSet2.playTogether(animatorArr);
                        } else {
                            k34Var2 = k34Var3;
                            if (i5 == i4) {
                                f = 0.0f;
                            } else {
                                f = -gl.M(36.0f);
                            }
                            float[] fArr4 = new float[1];
                            fArr4[r16] = f;
                            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(qb9Var, property, fArr4);
                            float[] fArr5 = new float[1];
                            fArr5[r16] = gl.M(0.0f);
                            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(k34Var, property, fArr5);
                            Animator[] animatorArr2 = new Animator[2];
                            animatorArr2[r16] = ofFloat4;
                            animatorArr2[1] = ofFloat5;
                            animatorSet2.playTogether(animatorArr2);
                        }
                        w34Var.N0.setDuration(220L);
                        w34Var.N0.setInterpolator(q53.f);
                        w34Var.N0.addListener(new v5(w34Var, qb9Var, (byte) 20));
                        w34Var.N0.start();
                        z = r16;
                        i3 = 2;
                    } else {
                        k34Var2 = k34Var3;
                        k34Var.setTranslationY(gl.M(0.0f));
                        i3 = 2;
                        if (view != null && i5 != 2) {
                            view.setTranslationY(-gl.M(40.0f));
                        }
                        if (qb9Var == qb9Var2) {
                            int i7 = r16;
                            qb9Var.setPadding(i7, i7, i7, w34Var.q2);
                        } else {
                            int i8 = r16;
                            if (qb9Var == qb9Var3) {
                                qb9Var.setPadding(gl.M(5.0f), i8, gl.M(5.0f), w34Var.q2);
                            } else if (qb9Var == qb9Var4) {
                                qb9Var.setPadding(i8, w34Var.c1, i8, w34Var.q2);
                            }
                        }
                        if (qb9Var == qb9Var4) {
                            if (w34Var.o0.y.size() > 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            b34Var.L = z2;
                            if (z2) {
                                b34Var.G("", true);
                                if (qb9Var4.getAdapter() != b34Var) {
                                    qb9Var4.setAdapter(b34Var);
                                }
                            }
                        }
                        z = false;
                        a86Var.g1(0, 0);
                    }
                    i5++;
                    i4 = i3;
                    z3 = z;
                    k34Var3 = k34Var2;
                }
                i = i4;
                w34Var.M(z3);
            } else {
                i = 2;
            }
            x24 x24Var2 = w34Var.u1;
            if (this.N1 == 1) {
                i2 = i;
            } else {
                i2 = 1;
            }
            x24Var2.j(i2);
            i34Var.requestFocus();
            gl.F3(i34Var);
        }
        return super.onTouchEvent(motionEvent);
    }
}
