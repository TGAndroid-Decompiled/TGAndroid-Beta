package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class j24 extends EditTextBoldCursor {
    public final byte N1;
    public final l24 O1;

    public j24(l24 l24Var, Context context, int i) {
        super(context);
        this.O1 = l24Var;
        this.N1 = i;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        int i2;
        l24 l24Var;
        View view;
        a66 a66Var;
        ?? r16;
        a04 a04Var;
        l24 l24Var2;
        int i3;
        boolean z;
        boolean z2;
        y14 y14Var;
        float f;
        l24 l24Var3 = this.O1;
        x24 x24Var = l24Var3.H;
        j24 j24Var = l24Var3.d;
        if (!j24Var.isEnabled()) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            int i4 = 2;
            if (!x24Var.u1.z()) {
                View view2 = x24Var.E0;
                View view3 = x24Var.Q;
                c24 c24Var = x24Var.k0;
                a04 a04Var2 = x24Var.i0;
                AnimatorSet animatorSet = x24Var.N0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    x24Var.N0 = null;
                }
                boolean z3 = false;
                x24Var.J0 = false;
                x24Var.r0 = false;
                x24Var.d0 = false;
                int i5 = 0;
                while (i5 < 3) {
                    if (i5 == 0) {
                        l24Var = x24Var.W;
                        view = x24Var.J;
                        a66Var = x24Var.R;
                        r16 = z3;
                        a04Var = view3;
                    } else if (i5 == 1) {
                        l24Var = x24Var.p0;
                        view = x24Var.q0;
                        a66Var = x24Var.j0;
                        r16 = z3;
                        a04Var = a04Var2;
                    } else {
                        l24Var = x24Var.H0;
                        view = x24Var.C0;
                        a66Var = x24Var.F0;
                        r16 = z3;
                        a04Var = view2;
                    }
                    if (l24Var == null) {
                        l24Var2 = l24Var3;
                        i3 = i4;
                        z = r16;
                    } else if (l24Var3 == l24Var && (y14Var = x24Var.u1) != null && y14Var.A()) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        x24Var.N0 = animatorSet2;
                        Property property = View.TRANSLATION_Y;
                        if (view != null && i5 != i4) {
                            int i6 = i4;
                            l24Var2 = l24Var3;
                            float[] fArr = new float[1];
                            fArr[r16] = -gl.M(40.0f);
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, property, fArr);
                            float[] fArr2 = new float[1];
                            fArr2[r16] = -gl.M(36.0f);
                            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(a04Var, property, fArr2);
                            float[] fArr3 = new float[1];
                            fArr3[r16] = gl.M(0.0f);
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(l24Var, property, fArr3);
                            Animator[] animatorArr = new Animator[3];
                            animatorArr[r16] = ofFloat;
                            animatorArr[1] = ofFloat2;
                            animatorArr[i6] = ofFloat3;
                            animatorSet2.playTogether(animatorArr);
                        } else {
                            l24Var2 = l24Var3;
                            if (i5 == i4) {
                                f = 0.0f;
                            } else {
                                f = -gl.M(36.0f);
                            }
                            float[] fArr4 = new float[1];
                            fArr4[r16] = f;
                            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(a04Var, property, fArr4);
                            float[] fArr5 = new float[1];
                            fArr5[r16] = gl.M(0.0f);
                            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(l24Var, property, fArr5);
                            Animator[] animatorArr2 = new Animator[2];
                            animatorArr2[r16] = ofFloat4;
                            animatorArr2[1] = ofFloat5;
                            animatorSet2.playTogether(animatorArr2);
                        }
                        x24Var.N0.setDuration(220L);
                        x24Var.N0.setInterpolator(t43.f);
                        x24Var.N0.addListener(new v5(x24Var, a04Var, (byte) 20));
                        x24Var.N0.start();
                        z = r16;
                        i3 = 2;
                    } else {
                        l24Var2 = l24Var3;
                        l24Var.setTranslationY(gl.M(0.0f));
                        i3 = 2;
                        if (view != null && i5 != 2) {
                            view.setTranslationY(-gl.M(40.0f));
                        }
                        if (a04Var == view2) {
                            int i7 = r16;
                            a04Var.setPadding(i7, i7, i7, x24Var.q2);
                        } else {
                            int i8 = r16;
                            if (a04Var == view3) {
                                a04Var.setPadding(gl.M(5.0f), i8, gl.M(5.0f), x24Var.q2);
                            } else if (a04Var == a04Var2) {
                                a04Var.setPadding(i8, x24Var.c1, i8, x24Var.q2);
                            }
                        }
                        if (a04Var == a04Var2) {
                            if (x24Var.o0.y.size() > 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            c24Var.L = z2;
                            if (z2) {
                                c24Var.G("", true);
                                if (a04Var2.getAdapter() != c24Var) {
                                    a04Var2.setAdapter(c24Var);
                                }
                            }
                        }
                        z = false;
                        a66Var.g1(0, 0);
                    }
                    i5++;
                    i4 = i3;
                    z3 = z;
                    l24Var3 = l24Var2;
                }
                i = i4;
                x24Var.L(z3);
            } else {
                i = 2;
            }
            y14 y14Var2 = x24Var.u1;
            if (this.N1 == 1) {
                i2 = i;
            } else {
                i2 = 1;
            }
            y14Var2.j(i2);
            j24Var.requestFocus();
            gl.F3(j24Var);
        }
        return super.onTouchEvent(motionEvent);
    }
}
