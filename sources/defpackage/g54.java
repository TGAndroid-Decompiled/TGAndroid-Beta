package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class g54 extends EditTextBoldCursor {
    public final byte Q1;
    public final h34 R1;

    public g54(h34 h34Var, Context context, int i) {
        super(context);
        this.R1 = h34Var;
        this.Q1 = i;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        int i2;
        h34 h34Var;
        View view;
        tb6 tb6Var;
        ?? r16;
        View view2;
        h34 h34Var2;
        int i3;
        boolean z;
        boolean z2;
        v44 v44Var;
        float f;
        h34 h34Var3 = this.R1;
        t54 t54Var = h34Var3.K;
        g54 g54Var = h34Var3.d;
        if (!g54Var.isEnabled()) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            int i4 = 2;
            if (!t54Var.x1.y()) {
                View view3 = t54Var.H0;
                View view4 = t54Var.T;
                z44 z44Var = t54Var.n0;
                j34 j34Var = t54Var.l0;
                AnimatorSet animatorSet = t54Var.Q0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    t54Var.Q0 = null;
                }
                boolean z3 = false;
                t54Var.M0 = false;
                t54Var.u0 = false;
                t54Var.g0 = false;
                int i5 = 0;
                while (i5 < 3) {
                    if (i5 == 0) {
                        h34Var = t54Var.c0;
                        view = t54Var.M;
                        tb6Var = t54Var.U;
                        r16 = z3;
                        view2 = view4;
                    } else if (i5 == 1) {
                        h34Var = t54Var.s0;
                        view = t54Var.t0;
                        tb6Var = t54Var.m0;
                        r16 = z3;
                        view2 = j34Var;
                    } else {
                        h34Var = t54Var.K0;
                        view = t54Var.F0;
                        tb6Var = t54Var.I0;
                        r16 = z3;
                        view2 = view3;
                    }
                    if (h34Var == null) {
                        h34Var2 = h34Var3;
                        i3 = i4;
                        z = r16;
                    } else if (h34Var3 == h34Var && (v44Var = t54Var.x1) != null && v44Var.A()) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        t54Var.Q0 = animatorSet2;
                        Property property = View.TRANSLATION_Y;
                        if (view != null && i5 != i4) {
                            int i6 = i4;
                            h34Var2 = h34Var3;
                            float[] fArr = new float[1];
                            fArr[r16] = -nm.M(40.0f);
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, property, fArr);
                            float[] fArr2 = new float[1];
                            fArr2[r16] = -nm.M(36.0f);
                            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view2, property, fArr2);
                            float[] fArr3 = new float[1];
                            fArr3[r16] = nm.M(0.0f);
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(h34Var, property, fArr3);
                            Animator[] animatorArr = new Animator[3];
                            animatorArr[r16] = ofFloat;
                            animatorArr[1] = ofFloat2;
                            animatorArr[i6] = ofFloat3;
                            animatorSet2.playTogether(animatorArr);
                        } else {
                            h34Var2 = h34Var3;
                            if (i5 == i4) {
                                f = 0.0f;
                            } else {
                                f = -nm.M(36.0f);
                            }
                            float[] fArr4 = new float[1];
                            fArr4[r16] = f;
                            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(view2, property, fArr4);
                            float[] fArr5 = new float[1];
                            fArr5[r16] = nm.M(0.0f);
                            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(h34Var, property, fArr5);
                            Animator[] animatorArr2 = new Animator[2];
                            animatorArr2[r16] = ofFloat4;
                            animatorArr2[1] = ofFloat5;
                            animatorSet2.playTogether(animatorArr2);
                        }
                        t54Var.Q0.setDuration(220L);
                        t54Var.Q0.setInterpolator(h63.f);
                        t54Var.Q0.addListener(new u5(t54Var, view2, (byte) 22));
                        t54Var.Q0.start();
                        z = r16;
                        i3 = 2;
                    } else {
                        h34Var2 = h34Var3;
                        h34Var.setTranslationY(nm.M(0.0f));
                        i3 = 2;
                        if (view != null && i5 != 2) {
                            view.setTranslationY(-nm.M(40.0f));
                        }
                        if (view2 == view3) {
                            int i7 = r16;
                            view2.setPadding(i7, i7, i7, t54Var.s2);
                        } else {
                            int i8 = r16;
                            if (view2 == view4) {
                                view2.setPadding(nm.M(5.0f), i8, nm.M(5.0f), t54Var.s2);
                            } else if (view2 == j34Var) {
                                view2.setPadding(i8, t54Var.f1, i8, t54Var.s2);
                            }
                        }
                        if (view2 == j34Var) {
                            if (t54Var.r0.y.size() > 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            z44Var.O = z2;
                            if (z2) {
                                z44Var.G("", true);
                                if (j34Var.getAdapter() != z44Var) {
                                    j34Var.setAdapter(z44Var);
                                }
                            }
                        }
                        z = false;
                        tb6Var.g1(0, 0);
                    }
                    i5++;
                    i4 = i3;
                    z3 = z;
                    h34Var3 = h34Var2;
                }
                i = i4;
                t54Var.L(z3);
            } else {
                i = 2;
            }
            v44 v44Var2 = t54Var.x1;
            if (this.Q1 == 1) {
                i2 = i;
            } else {
                i2 = 1;
            }
            v44Var2.h(i2);
            g54Var.requestFocus();
            nm.J3(g54Var);
        }
        return super.onTouchEvent(motionEvent);
    }
}
