package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class e44 extends EditTextBoldCursor {
    public final byte N1;
    public final g44 O1;

    public e44(g44 g44Var, Context context, int i) {
        super(context);
        this.O1 = g44Var;
        this.N1 = i;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        int i2;
        g44 g44Var;
        View view;
        w86 w86Var;
        ?? r16;
        mc9 mc9Var;
        g44 g44Var2;
        int i3;
        boolean z;
        boolean z2;
        t34 t34Var;
        float f;
        g44 g44Var3 = this.O1;
        s44 s44Var = g44Var3.H;
        e44 e44Var = g44Var3.d;
        if (!e44Var.isEnabled()) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            int i4 = 2;
            if (!s44Var.u1.z()) {
                mc9 mc9Var2 = s44Var.E0;
                mc9 mc9Var3 = s44Var.Q;
                x34 x34Var = s44Var.k0;
                mc9 mc9Var4 = s44Var.i0;
                AnimatorSet animatorSet = s44Var.N0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    s44Var.N0 = null;
                }
                boolean z3 = false;
                s44Var.J0 = false;
                s44Var.r0 = false;
                s44Var.d0 = false;
                int i5 = 0;
                while (i5 < 3) {
                    if (i5 == 0) {
                        g44Var = s44Var.W;
                        view = s44Var.J;
                        w86Var = s44Var.R;
                        r16 = z3;
                        mc9Var = mc9Var3;
                    } else if (i5 == 1) {
                        g44Var = s44Var.p0;
                        view = s44Var.q0;
                        w86Var = s44Var.j0;
                        r16 = z3;
                        mc9Var = mc9Var4;
                    } else {
                        g44Var = s44Var.H0;
                        view = s44Var.C0;
                        w86Var = s44Var.F0;
                        r16 = z3;
                        mc9Var = mc9Var2;
                    }
                    if (g44Var == null) {
                        g44Var2 = g44Var3;
                        i3 = i4;
                        z = r16;
                    } else if (g44Var3 == g44Var && (t34Var = s44Var.u1) != null && t34Var.A()) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        s44Var.N0 = animatorSet2;
                        Property property = View.TRANSLATION_Y;
                        if (view != null && i5 != i4) {
                            int i6 = i4;
                            g44Var2 = g44Var3;
                            float[] fArr = new float[1];
                            fArr[r16] = -pl.M(40.0f);
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, property, fArr);
                            float[] fArr2 = new float[1];
                            fArr2[r16] = -pl.M(36.0f);
                            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(mc9Var, property, fArr2);
                            float[] fArr3 = new float[1];
                            fArr3[r16] = pl.M(0.0f);
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(g44Var, property, fArr3);
                            Animator[] animatorArr = new Animator[3];
                            animatorArr[r16] = ofFloat;
                            animatorArr[1] = ofFloat2;
                            animatorArr[i6] = ofFloat3;
                            animatorSet2.playTogether(animatorArr);
                        } else {
                            g44Var2 = g44Var3;
                            if (i5 == i4) {
                                f = 0.0f;
                            } else {
                                f = -pl.M(36.0f);
                            }
                            float[] fArr4 = new float[1];
                            fArr4[r16] = f;
                            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(mc9Var, property, fArr4);
                            float[] fArr5 = new float[1];
                            fArr5[r16] = pl.M(0.0f);
                            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(g44Var, property, fArr5);
                            Animator[] animatorArr2 = new Animator[2];
                            animatorArr2[r16] = ofFloat4;
                            animatorArr2[1] = ofFloat5;
                            animatorSet2.playTogether(animatorArr2);
                        }
                        s44Var.N0.setDuration(220L);
                        s44Var.N0.setInterpolator(k63.f);
                        s44Var.N0.addListener(new v5(s44Var, mc9Var, (byte) 20));
                        s44Var.N0.start();
                        z = r16;
                        i3 = 2;
                    } else {
                        g44Var2 = g44Var3;
                        g44Var.setTranslationY(pl.M(0.0f));
                        i3 = 2;
                        if (view != null && i5 != 2) {
                            view.setTranslationY(-pl.M(40.0f));
                        }
                        if (mc9Var == mc9Var2) {
                            int i7 = r16;
                            mc9Var.setPadding(i7, i7, i7, s44Var.q2);
                        } else {
                            int i8 = r16;
                            if (mc9Var == mc9Var3) {
                                mc9Var.setPadding(pl.M(5.0f), i8, pl.M(5.0f), s44Var.q2);
                            } else if (mc9Var == mc9Var4) {
                                mc9Var.setPadding(i8, s44Var.c1, i8, s44Var.q2);
                            }
                        }
                        if (mc9Var == mc9Var4) {
                            if (s44Var.o0.y.size() > 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            x34Var.L = z2;
                            if (z2) {
                                x34Var.G("", true);
                                if (mc9Var4.getAdapter() != x34Var) {
                                    mc9Var4.setAdapter(x34Var);
                                }
                            }
                        }
                        z = false;
                        w86Var.g1(0, 0);
                    }
                    i5++;
                    i4 = i3;
                    z3 = z;
                    g44Var3 = g44Var2;
                }
                i = i4;
                s44Var.M(z3);
            } else {
                i = 2;
            }
            t34 t34Var2 = s44Var.u1;
            if (this.N1 == 1) {
                i2 = i;
            } else {
                i2 = 1;
            }
            t34Var2.j(i2);
            e44Var.requestFocus();
            pl.G3(e44Var);
        }
        return super.onTouchEvent(motionEvent);
    }
}
