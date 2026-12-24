package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class b94 extends EditTextBoldCursor {
    public final byte Q1;
    public final d94 R1;

    public b94(d94 d94Var, Context context, int i) {
        super(context);
        this.R1 = d94Var;
        this.Q1 = i;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        int i2;
        d94 d94Var;
        View view;
        di6 di6Var;
        ?? r16;
        u64 u64Var;
        d94 d94Var2;
        int i3;
        boolean z;
        boolean z2;
        q84 q84Var;
        float f;
        d94 d94Var3 = this.R1;
        p94 p94Var = d94Var3.K;
        b94 b94Var = d94Var3.d;
        if (!b94Var.isEnabled()) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            int i4 = 2;
            if (!p94Var.x1.z()) {
                View view2 = p94Var.H0;
                View view3 = p94Var.T;
                u84 u84Var = p94Var.n0;
                u64 u64Var2 = p94Var.l0;
                AnimatorSet animatorSet = p94Var.Q0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    p94Var.Q0 = null;
                }
                boolean z3 = false;
                p94Var.M0 = false;
                p94Var.u0 = false;
                p94Var.g0 = false;
                int i5 = 0;
                while (i5 < 3) {
                    if (i5 == 0) {
                        d94Var = p94Var.c0;
                        view = p94Var.M;
                        di6Var = p94Var.U;
                        r16 = z3;
                        u64Var = view3;
                    } else if (i5 == 1) {
                        d94Var = p94Var.s0;
                        view = p94Var.t0;
                        di6Var = p94Var.m0;
                        r16 = z3;
                        u64Var = u64Var2;
                    } else {
                        d94Var = p94Var.K0;
                        view = p94Var.F0;
                        di6Var = p94Var.I0;
                        r16 = z3;
                        u64Var = view2;
                    }
                    if (d94Var == null) {
                        d94Var2 = d94Var3;
                        i3 = i4;
                        z = r16;
                    } else if (d94Var3 == d94Var && (q84Var = p94Var.x1) != null && q84Var.A()) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        p94Var.Q0 = animatorSet2;
                        Property property = View.TRANSLATION_Y;
                        if (view != null && i5 != i4) {
                            int i6 = i4;
                            d94Var2 = d94Var3;
                            float[] fArr = new float[1];
                            fArr[r16] = -cn.M(40.0f);
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, property, fArr);
                            float[] fArr2 = new float[1];
                            fArr2[r16] = -cn.M(36.0f);
                            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(u64Var, property, fArr2);
                            float[] fArr3 = new float[1];
                            fArr3[r16] = cn.M(0.0f);
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(d94Var, property, fArr3);
                            Animator[] animatorArr = new Animator[3];
                            animatorArr[r16] = ofFloat;
                            animatorArr[1] = ofFloat2;
                            animatorArr[i6] = ofFloat3;
                            animatorSet2.playTogether(animatorArr);
                        } else {
                            d94Var2 = d94Var3;
                            if (i5 == i4) {
                                f = 0.0f;
                            } else {
                                f = -cn.M(36.0f);
                            }
                            float[] fArr4 = new float[1];
                            fArr4[r16] = f;
                            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(u64Var, property, fArr4);
                            float[] fArr5 = new float[1];
                            fArr5[r16] = cn.M(0.0f);
                            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(d94Var, property, fArr5);
                            Animator[] animatorArr2 = new Animator[2];
                            animatorArr2[r16] = ofFloat4;
                            animatorArr2[1] = ofFloat5;
                            animatorSet2.playTogether(animatorArr2);
                        }
                        p94Var.Q0.setDuration(220L);
                        p94Var.Q0.setInterpolator(m93.f);
                        p94Var.Q0.addListener(new v5(p94Var, u64Var, (byte) 22));
                        p94Var.Q0.start();
                        z = r16;
                        i3 = 2;
                    } else {
                        d94Var2 = d94Var3;
                        d94Var.setTranslationY(cn.M(0.0f));
                        i3 = 2;
                        if (view != null && i5 != 2) {
                            view.setTranslationY(-cn.M(40.0f));
                        }
                        if (u64Var == view2) {
                            int i7 = r16;
                            u64Var.setPadding(i7, i7, i7, p94Var.s2);
                        } else {
                            int i8 = r16;
                            if (u64Var == view3) {
                                u64Var.setPadding(cn.M(5.0f), i8, cn.M(5.0f), p94Var.s2);
                            } else if (u64Var == u64Var2) {
                                u64Var.setPadding(i8, p94Var.f1, i8, p94Var.s2);
                            }
                        }
                        if (u64Var == u64Var2) {
                            if (p94Var.r0.y.size() > 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            u84Var.O = z2;
                            if (z2) {
                                u84Var.G("", true);
                                if (u64Var2.getAdapter() != u84Var) {
                                    u64Var2.setAdapter(u84Var);
                                }
                            }
                        }
                        z = false;
                        di6Var.g1(0, 0);
                    }
                    i5++;
                    i4 = i3;
                    z3 = z;
                    d94Var3 = d94Var2;
                }
                i = i4;
                p94Var.L(z3);
            } else {
                i = 2;
            }
            q84 q84Var2 = p94Var.x1;
            if (this.Q1 == 1) {
                i2 = i;
            } else {
                i2 = 1;
            }
            q84Var2.j(i2);
            b94Var.requestFocus();
            cn.I3(b94Var);
        }
        return super.onTouchEvent(motionEvent);
    }
}
