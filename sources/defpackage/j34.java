package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class j34 extends EditTextBoldCursor {
    public final byte N1;
    public final l34 O1;

    public j34(l34 l34Var, Context context, int i) {
        super(context);
        this.O1 = l34Var;
        this.N1 = i;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        int i2;
        l34 l34Var;
        View view;
        b86 b86Var;
        ?? r16;
        a14 a14Var;
        l34 l34Var2;
        int i3;
        boolean z;
        boolean z2;
        y24 y24Var;
        float f;
        l34 l34Var3 = this.O1;
        x34 x34Var = l34Var3.H;
        j34 j34Var = l34Var3.d;
        if (!j34Var.isEnabled()) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            int i4 = 2;
            if (!x34Var.u1.z()) {
                View view2 = x34Var.E0;
                View view3 = x34Var.Q;
                c34 c34Var = x34Var.k0;
                a14 a14Var2 = x34Var.i0;
                AnimatorSet animatorSet = x34Var.N0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    x34Var.N0 = null;
                }
                boolean z3 = false;
                x34Var.J0 = false;
                x34Var.r0 = false;
                x34Var.d0 = false;
                int i5 = 0;
                while (i5 < 3) {
                    if (i5 == 0) {
                        l34Var = x34Var.W;
                        view = x34Var.J;
                        b86Var = x34Var.R;
                        r16 = z3;
                        a14Var = view3;
                    } else if (i5 == 1) {
                        l34Var = x34Var.p0;
                        view = x34Var.q0;
                        b86Var = x34Var.j0;
                        r16 = z3;
                        a14Var = a14Var2;
                    } else {
                        l34Var = x34Var.H0;
                        view = x34Var.C0;
                        b86Var = x34Var.F0;
                        r16 = z3;
                        a14Var = view2;
                    }
                    if (l34Var == null) {
                        l34Var2 = l34Var3;
                        i3 = i4;
                        z = r16;
                    } else if (l34Var3 == l34Var && (y24Var = x34Var.u1) != null && y24Var.A()) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        x34Var.N0 = animatorSet2;
                        Property property = View.TRANSLATION_Y;
                        if (view != null && i5 != i4) {
                            int i6 = i4;
                            l34Var2 = l34Var3;
                            float[] fArr = new float[1];
                            fArr[r16] = -gl.M(40.0f);
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, property, fArr);
                            float[] fArr2 = new float[1];
                            fArr2[r16] = -gl.M(36.0f);
                            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(a14Var, property, fArr2);
                            float[] fArr3 = new float[1];
                            fArr3[r16] = gl.M(0.0f);
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(l34Var, property, fArr3);
                            Animator[] animatorArr = new Animator[3];
                            animatorArr[r16] = ofFloat;
                            animatorArr[1] = ofFloat2;
                            animatorArr[i6] = ofFloat3;
                            animatorSet2.playTogether(animatorArr);
                        } else {
                            l34Var2 = l34Var3;
                            if (i5 == i4) {
                                f = 0.0f;
                            } else {
                                f = -gl.M(36.0f);
                            }
                            float[] fArr4 = new float[1];
                            fArr4[r16] = f;
                            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(a14Var, property, fArr4);
                            float[] fArr5 = new float[1];
                            fArr5[r16] = gl.M(0.0f);
                            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(l34Var, property, fArr5);
                            Animator[] animatorArr2 = new Animator[2];
                            animatorArr2[r16] = ofFloat4;
                            animatorArr2[1] = ofFloat5;
                            animatorSet2.playTogether(animatorArr2);
                        }
                        x34Var.N0.setDuration(220L);
                        x34Var.N0.setInterpolator(q53.f);
                        x34Var.N0.addListener(new v5(x34Var, a14Var, (byte) 20));
                        x34Var.N0.start();
                        z = r16;
                        i3 = 2;
                    } else {
                        l34Var2 = l34Var3;
                        l34Var.setTranslationY(gl.M(0.0f));
                        i3 = 2;
                        if (view != null && i5 != 2) {
                            view.setTranslationY(-gl.M(40.0f));
                        }
                        if (a14Var == view2) {
                            int i7 = r16;
                            a14Var.setPadding(i7, i7, i7, x34Var.q2);
                        } else {
                            int i8 = r16;
                            if (a14Var == view3) {
                                a14Var.setPadding(gl.M(5.0f), i8, gl.M(5.0f), x34Var.q2);
                            } else if (a14Var == a14Var2) {
                                a14Var.setPadding(i8, x34Var.c1, i8, x34Var.q2);
                            }
                        }
                        if (a14Var == a14Var2) {
                            if (x34Var.o0.y.size() > 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            c34Var.L = z2;
                            if (z2) {
                                c34Var.G("", true);
                                if (a14Var2.getAdapter() != c34Var) {
                                    a14Var2.setAdapter(c34Var);
                                }
                            }
                        }
                        z = false;
                        b86Var.g1(0, 0);
                    }
                    i5++;
                    i4 = i3;
                    z3 = z;
                    l34Var3 = l34Var2;
                }
                i = i4;
                x34Var.M(z3);
            } else {
                i = 2;
            }
            y24 y24Var2 = x34Var.u1;
            if (this.N1 == 1) {
                i2 = i;
            } else {
                i2 = 1;
            }
            y24Var2.j(i2);
            j34Var.requestFocus();
            gl.F3(j34Var);
        }
        return super.onTouchEvent(motionEvent);
    }
}
