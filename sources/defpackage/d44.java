package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class d44 extends EditTextBoldCursor {
    public final byte N1;
    public final f44 O1;

    public d44(f44 f44Var, Context context, int i) {
        super(context);
        this.O1 = f44Var;
        this.N1 = i;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        int i2;
        f44 f44Var;
        View view;
        v86 v86Var;
        ?? r16;
        mc9 mc9Var;
        f44 f44Var2;
        int i3;
        boolean z;
        boolean z2;
        s34 s34Var;
        float f;
        f44 f44Var3 = this.O1;
        r44 r44Var = f44Var3.H;
        d44 d44Var = f44Var3.d;
        if (!d44Var.isEnabled()) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            int i4 = 2;
            if (!r44Var.u1.z()) {
                mc9 mc9Var2 = r44Var.E0;
                mc9 mc9Var3 = r44Var.Q;
                w34 w34Var = r44Var.k0;
                mc9 mc9Var4 = r44Var.i0;
                AnimatorSet animatorSet = r44Var.N0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    r44Var.N0 = null;
                }
                boolean z3 = false;
                r44Var.J0 = false;
                r44Var.r0 = false;
                r44Var.d0 = false;
                int i5 = 0;
                while (i5 < 3) {
                    if (i5 == 0) {
                        f44Var = r44Var.W;
                        view = r44Var.J;
                        v86Var = r44Var.R;
                        r16 = z3;
                        mc9Var = mc9Var3;
                    } else if (i5 == 1) {
                        f44Var = r44Var.p0;
                        view = r44Var.q0;
                        v86Var = r44Var.j0;
                        r16 = z3;
                        mc9Var = mc9Var4;
                    } else {
                        f44Var = r44Var.H0;
                        view = r44Var.C0;
                        v86Var = r44Var.F0;
                        r16 = z3;
                        mc9Var = mc9Var2;
                    }
                    if (f44Var == null) {
                        f44Var2 = f44Var3;
                        i3 = i4;
                        z = r16;
                    } else if (f44Var3 == f44Var && (s34Var = r44Var.u1) != null && s34Var.A()) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        r44Var.N0 = animatorSet2;
                        Property property = View.TRANSLATION_Y;
                        if (view != null && i5 != i4) {
                            int i6 = i4;
                            f44Var2 = f44Var3;
                            float[] fArr = new float[1];
                            fArr[r16] = -ol.M(40.0f);
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, property, fArr);
                            float[] fArr2 = new float[1];
                            fArr2[r16] = -ol.M(36.0f);
                            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(mc9Var, property, fArr2);
                            float[] fArr3 = new float[1];
                            fArr3[r16] = ol.M(0.0f);
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(f44Var, property, fArr3);
                            Animator[] animatorArr = new Animator[3];
                            animatorArr[r16] = ofFloat;
                            animatorArr[1] = ofFloat2;
                            animatorArr[i6] = ofFloat3;
                            animatorSet2.playTogether(animatorArr);
                        } else {
                            f44Var2 = f44Var3;
                            if (i5 == i4) {
                                f = 0.0f;
                            } else {
                                f = -ol.M(36.0f);
                            }
                            float[] fArr4 = new float[1];
                            fArr4[r16] = f;
                            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(mc9Var, property, fArr4);
                            float[] fArr5 = new float[1];
                            fArr5[r16] = ol.M(0.0f);
                            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(f44Var, property, fArr5);
                            Animator[] animatorArr2 = new Animator[2];
                            animatorArr2[r16] = ofFloat4;
                            animatorArr2[1] = ofFloat5;
                            animatorSet2.playTogether(animatorArr2);
                        }
                        r44Var.N0.setDuration(220L);
                        r44Var.N0.setInterpolator(j63.f);
                        r44Var.N0.addListener(new v5(r44Var, mc9Var, (byte) 20));
                        r44Var.N0.start();
                        z = r16;
                        i3 = 2;
                    } else {
                        f44Var2 = f44Var3;
                        f44Var.setTranslationY(ol.M(0.0f));
                        i3 = 2;
                        if (view != null && i5 != 2) {
                            view.setTranslationY(-ol.M(40.0f));
                        }
                        if (mc9Var == mc9Var2) {
                            int i7 = r16;
                            mc9Var.setPadding(i7, i7, i7, r44Var.q2);
                        } else {
                            int i8 = r16;
                            if (mc9Var == mc9Var3) {
                                mc9Var.setPadding(ol.M(5.0f), i8, ol.M(5.0f), r44Var.q2);
                            } else if (mc9Var == mc9Var4) {
                                mc9Var.setPadding(i8, r44Var.c1, i8, r44Var.q2);
                            }
                        }
                        if (mc9Var == mc9Var4) {
                            if (r44Var.o0.y.size() > 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            w34Var.L = z2;
                            if (z2) {
                                w34Var.G("", true);
                                if (mc9Var4.getAdapter() != w34Var) {
                                    mc9Var4.setAdapter(w34Var);
                                }
                            }
                        }
                        z = false;
                        v86Var.g1(0, 0);
                    }
                    i5++;
                    i4 = i3;
                    z3 = z;
                    f44Var3 = f44Var2;
                }
                i = i4;
                r44Var.M(z3);
            } else {
                i = 2;
            }
            s34 s34Var2 = r44Var.u1;
            if (this.N1 == 1) {
                i2 = i;
            } else {
                i2 = 1;
            }
            s34Var2.j(i2);
            d44Var.requestFocus();
            ol.F3(d44Var);
        }
        return super.onTouchEvent(motionEvent);
    }
}
