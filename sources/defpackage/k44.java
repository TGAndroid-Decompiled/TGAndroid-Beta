package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class k44 extends EditTextBoldCursor {
    public final byte N1;
    public final m44 O1;

    public k44(m44 m44Var, Context context, int i) {
        super(context);
        this.O1 = m44Var;
        this.N1 = i;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        int i2;
        m44 m44Var;
        View view;
        pa6 pa6Var;
        ?? r16;
        c24 c24Var;
        m44 m44Var2;
        int i3;
        boolean z;
        boolean z2;
        z34 z34Var;
        float f;
        m44 m44Var3 = this.O1;
        y44 y44Var = m44Var3.H;
        k44 k44Var = m44Var3.d;
        if (!k44Var.isEnabled()) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            int i4 = 2;
            if (!y44Var.u1.z()) {
                View view2 = y44Var.E0;
                View view3 = y44Var.Q;
                d44 d44Var = y44Var.k0;
                c24 c24Var2 = y44Var.i0;
                AnimatorSet animatorSet = y44Var.N0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    y44Var.N0 = null;
                }
                boolean z3 = false;
                y44Var.J0 = false;
                y44Var.r0 = false;
                y44Var.d0 = false;
                int i5 = 0;
                while (i5 < 3) {
                    if (i5 == 0) {
                        m44Var = y44Var.W;
                        view = y44Var.J;
                        pa6Var = y44Var.R;
                        r16 = z3;
                        c24Var = view3;
                    } else if (i5 == 1) {
                        m44Var = y44Var.p0;
                        view = y44Var.q0;
                        pa6Var = y44Var.j0;
                        r16 = z3;
                        c24Var = c24Var2;
                    } else {
                        m44Var = y44Var.H0;
                        view = y44Var.C0;
                        pa6Var = y44Var.F0;
                        r16 = z3;
                        c24Var = view2;
                    }
                    if (m44Var == null) {
                        m44Var2 = m44Var3;
                        i3 = i4;
                        z = r16;
                    } else if (m44Var3 == m44Var && (z34Var = y44Var.u1) != null && z34Var.A()) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        y44Var.N0 = animatorSet2;
                        Property property = View.TRANSLATION_Y;
                        if (view != null && i5 != i4) {
                            int i6 = i4;
                            m44Var2 = m44Var3;
                            float[] fArr = new float[1];
                            fArr[r16] = -am.M(40.0f);
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, property, fArr);
                            float[] fArr2 = new float[1];
                            fArr2[r16] = -am.M(36.0f);
                            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(c24Var, property, fArr2);
                            float[] fArr3 = new float[1];
                            fArr3[r16] = am.M(0.0f);
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(m44Var, property, fArr3);
                            Animator[] animatorArr = new Animator[3];
                            animatorArr[r16] = ofFloat;
                            animatorArr[1] = ofFloat2;
                            animatorArr[i6] = ofFloat3;
                            animatorSet2.playTogether(animatorArr);
                        } else {
                            m44Var2 = m44Var3;
                            if (i5 == i4) {
                                f = 0.0f;
                            } else {
                                f = -am.M(36.0f);
                            }
                            float[] fArr4 = new float[1];
                            fArr4[r16] = f;
                            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(c24Var, property, fArr4);
                            float[] fArr5 = new float[1];
                            fArr5[r16] = am.M(0.0f);
                            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(m44Var, property, fArr5);
                            Animator[] animatorArr2 = new Animator[2];
                            animatorArr2[r16] = ofFloat4;
                            animatorArr2[1] = ofFloat5;
                            animatorSet2.playTogether(animatorArr2);
                        }
                        y44Var.N0.setDuration(220L);
                        y44Var.N0.setInterpolator(r63.f);
                        y44Var.N0.addListener(new v5(y44Var, c24Var, (byte) 21));
                        y44Var.N0.start();
                        z = r16;
                        i3 = 2;
                    } else {
                        m44Var2 = m44Var3;
                        m44Var.setTranslationY(am.M(0.0f));
                        i3 = 2;
                        if (view != null && i5 != 2) {
                            view.setTranslationY(-am.M(40.0f));
                        }
                        if (c24Var == view2) {
                            int i7 = r16;
                            c24Var.setPadding(i7, i7, i7, y44Var.q2);
                        } else {
                            int i8 = r16;
                            if (c24Var == view3) {
                                c24Var.setPadding(am.M(5.0f), i8, am.M(5.0f), y44Var.q2);
                            } else if (c24Var == c24Var2) {
                                c24Var.setPadding(i8, y44Var.c1, i8, y44Var.q2);
                            }
                        }
                        if (c24Var == c24Var2) {
                            if (y44Var.o0.y.size() > 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            d44Var.L = z2;
                            if (z2) {
                                d44Var.G("", true);
                                if (c24Var2.getAdapter() != d44Var) {
                                    c24Var2.setAdapter(d44Var);
                                }
                            }
                        }
                        z = false;
                        pa6Var.g1(0, 0);
                    }
                    i5++;
                    i4 = i3;
                    z3 = z;
                    m44Var3 = m44Var2;
                }
                i = i4;
                y44Var.M(z3);
            } else {
                i = 2;
            }
            z34 z34Var2 = y44Var.u1;
            if (this.N1 == 1) {
                i2 = i;
            } else {
                i2 = 1;
            }
            z34Var2.j(i2);
            k44Var.requestFocus();
            am.H3(k44Var);
        }
        return super.onTouchEvent(motionEvent);
    }
}
