package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class m24 extends EditTextBoldCursor {
    public final byte N1;
    public final o24 O1;

    public m24(o24 o24Var, Context context, int i) {
        super(context);
        this.O1 = o24Var;
        this.N1 = i;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        int i2;
        o24 o24Var;
        View view;
        e76 e76Var;
        ?? r16;
        d04 d04Var;
        o24 o24Var2;
        int i3;
        boolean z;
        boolean z2;
        b24 b24Var;
        float f;
        o24 o24Var3 = this.O1;
        a34 a34Var = o24Var3.H;
        m24 m24Var = o24Var3.d;
        if (!m24Var.isEnabled()) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            int i4 = 2;
            if (!a34Var.u1.z()) {
                View view2 = a34Var.E0;
                View view3 = a34Var.Q;
                f24 f24Var = a34Var.k0;
                d04 d04Var2 = a34Var.i0;
                AnimatorSet animatorSet = a34Var.N0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    a34Var.N0 = null;
                }
                boolean z3 = false;
                a34Var.J0 = false;
                a34Var.r0 = false;
                a34Var.d0 = false;
                int i5 = 0;
                while (i5 < 3) {
                    if (i5 == 0) {
                        o24Var = a34Var.W;
                        view = a34Var.J;
                        e76Var = a34Var.R;
                        r16 = z3;
                        d04Var = view3;
                    } else if (i5 == 1) {
                        o24Var = a34Var.p0;
                        view = a34Var.q0;
                        e76Var = a34Var.j0;
                        r16 = z3;
                        d04Var = d04Var2;
                    } else {
                        o24Var = a34Var.H0;
                        view = a34Var.C0;
                        e76Var = a34Var.F0;
                        r16 = z3;
                        d04Var = view2;
                    }
                    if (o24Var == null) {
                        o24Var2 = o24Var3;
                        i3 = i4;
                        z = r16;
                    } else if (o24Var3 == o24Var && (b24Var = a34Var.u1) != null && b24Var.A()) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        a34Var.N0 = animatorSet2;
                        Property property = View.TRANSLATION_Y;
                        if (view != null && i5 != i4) {
                            int i6 = i4;
                            o24Var2 = o24Var3;
                            float[] fArr = new float[1];
                            fArr[r16] = -hl.M(40.0f);
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, property, fArr);
                            float[] fArr2 = new float[1];
                            fArr2[r16] = -hl.M(36.0f);
                            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(d04Var, property, fArr2);
                            float[] fArr3 = new float[1];
                            fArr3[r16] = hl.M(0.0f);
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(o24Var, property, fArr3);
                            Animator[] animatorArr = new Animator[3];
                            animatorArr[r16] = ofFloat;
                            animatorArr[1] = ofFloat2;
                            animatorArr[i6] = ofFloat3;
                            animatorSet2.playTogether(animatorArr);
                        } else {
                            o24Var2 = o24Var3;
                            if (i5 == i4) {
                                f = 0.0f;
                            } else {
                                f = -hl.M(36.0f);
                            }
                            float[] fArr4 = new float[1];
                            fArr4[r16] = f;
                            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(d04Var, property, fArr4);
                            float[] fArr5 = new float[1];
                            fArr5[r16] = hl.M(0.0f);
                            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(o24Var, property, fArr5);
                            Animator[] animatorArr2 = new Animator[2];
                            animatorArr2[r16] = ofFloat4;
                            animatorArr2[1] = ofFloat5;
                            animatorSet2.playTogether(animatorArr2);
                        }
                        a34Var.N0.setDuration(220L);
                        a34Var.N0.setInterpolator(v43.f);
                        a34Var.N0.addListener(new v5(a34Var, d04Var, (byte) 20));
                        a34Var.N0.start();
                        z = r16;
                        i3 = 2;
                    } else {
                        o24Var2 = o24Var3;
                        o24Var.setTranslationY(hl.M(0.0f));
                        i3 = 2;
                        if (view != null && i5 != 2) {
                            view.setTranslationY(-hl.M(40.0f));
                        }
                        if (d04Var == view2) {
                            int i7 = r16;
                            d04Var.setPadding(i7, i7, i7, a34Var.q2);
                        } else {
                            int i8 = r16;
                            if (d04Var == view3) {
                                d04Var.setPadding(hl.M(5.0f), i8, hl.M(5.0f), a34Var.q2);
                            } else if (d04Var == d04Var2) {
                                d04Var.setPadding(i8, a34Var.c1, i8, a34Var.q2);
                            }
                        }
                        if (d04Var == d04Var2) {
                            if (a34Var.o0.y.size() > 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            f24Var.L = z2;
                            if (z2) {
                                f24Var.G("", true);
                                if (d04Var2.getAdapter() != f24Var) {
                                    d04Var2.setAdapter(f24Var);
                                }
                            }
                        }
                        z = false;
                        e76Var.g1(0, 0);
                    }
                    i5++;
                    i4 = i3;
                    z3 = z;
                    o24Var3 = o24Var2;
                }
                i = i4;
                a34Var.L(z3);
            } else {
                i = 2;
            }
            b24 b24Var2 = a34Var.u1;
            if (this.N1 == 1) {
                i2 = i;
            } else {
                i2 = 1;
            }
            b24Var2.j(i2);
            m24Var.requestFocus();
            hl.F3(m24Var);
        }
        return super.onTouchEvent(motionEvent);
    }
}
