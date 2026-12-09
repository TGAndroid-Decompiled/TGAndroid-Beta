package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class m44 extends EditTextBoldCursor {
    public final byte N1;
    public final o44 O1;

    public m44(o44 o44Var, Context context, int i) {
        super(context);
        this.O1 = o44Var;
        this.N1 = i;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        int i2;
        o44 o44Var;
        View view;
        ra6 ra6Var;
        ?? r16;
        e24 e24Var;
        o44 o44Var2;
        int i3;
        boolean z;
        boolean z2;
        b44 b44Var;
        float f;
        o44 o44Var3 = this.O1;
        a54 a54Var = o44Var3.H;
        m44 m44Var = o44Var3.d;
        if (!m44Var.isEnabled()) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            int i4 = 2;
            if (!a54Var.u1.z()) {
                View view2 = a54Var.E0;
                View view3 = a54Var.Q;
                f44 f44Var = a54Var.k0;
                e24 e24Var2 = a54Var.i0;
                AnimatorSet animatorSet = a54Var.N0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    a54Var.N0 = null;
                }
                boolean z3 = false;
                a54Var.J0 = false;
                a54Var.r0 = false;
                a54Var.d0 = false;
                int i5 = 0;
                while (i5 < 3) {
                    if (i5 == 0) {
                        o44Var = a54Var.W;
                        view = a54Var.J;
                        ra6Var = a54Var.R;
                        r16 = z3;
                        e24Var = view3;
                    } else if (i5 == 1) {
                        o44Var = a54Var.p0;
                        view = a54Var.q0;
                        ra6Var = a54Var.j0;
                        r16 = z3;
                        e24Var = e24Var2;
                    } else {
                        o44Var = a54Var.H0;
                        view = a54Var.C0;
                        ra6Var = a54Var.F0;
                        r16 = z3;
                        e24Var = view2;
                    }
                    if (o44Var == null) {
                        o44Var2 = o44Var3;
                        i3 = i4;
                        z = r16;
                    } else if (o44Var3 == o44Var && (b44Var = a54Var.u1) != null && b44Var.A()) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        a54Var.N0 = animatorSet2;
                        Property property = View.TRANSLATION_Y;
                        if (view != null && i5 != i4) {
                            int i6 = i4;
                            o44Var2 = o44Var3;
                            float[] fArr = new float[1];
                            fArr[r16] = -bm.M(40.0f);
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, property, fArr);
                            float[] fArr2 = new float[1];
                            fArr2[r16] = -bm.M(36.0f);
                            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(e24Var, property, fArr2);
                            float[] fArr3 = new float[1];
                            fArr3[r16] = bm.M(0.0f);
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(o44Var, property, fArr3);
                            Animator[] animatorArr = new Animator[3];
                            animatorArr[r16] = ofFloat;
                            animatorArr[1] = ofFloat2;
                            animatorArr[i6] = ofFloat3;
                            animatorSet2.playTogether(animatorArr);
                        } else {
                            o44Var2 = o44Var3;
                            if (i5 == i4) {
                                f = 0.0f;
                            } else {
                                f = -bm.M(36.0f);
                            }
                            float[] fArr4 = new float[1];
                            fArr4[r16] = f;
                            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(e24Var, property, fArr4);
                            float[] fArr5 = new float[1];
                            fArr5[r16] = bm.M(0.0f);
                            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(o44Var, property, fArr5);
                            Animator[] animatorArr2 = new Animator[2];
                            animatorArr2[r16] = ofFloat4;
                            animatorArr2[1] = ofFloat5;
                            animatorSet2.playTogether(animatorArr2);
                        }
                        a54Var.N0.setDuration(220L);
                        a54Var.N0.setInterpolator(t63.f);
                        a54Var.N0.addListener(new v5(a54Var, e24Var, (byte) 21));
                        a54Var.N0.start();
                        z = r16;
                        i3 = 2;
                    } else {
                        o44Var2 = o44Var3;
                        o44Var.setTranslationY(bm.M(0.0f));
                        i3 = 2;
                        if (view != null && i5 != 2) {
                            view.setTranslationY(-bm.M(40.0f));
                        }
                        if (e24Var == view2) {
                            int i7 = r16;
                            e24Var.setPadding(i7, i7, i7, a54Var.q2);
                        } else {
                            int i8 = r16;
                            if (e24Var == view3) {
                                e24Var.setPadding(bm.M(5.0f), i8, bm.M(5.0f), a54Var.q2);
                            } else if (e24Var == e24Var2) {
                                e24Var.setPadding(i8, a54Var.c1, i8, a54Var.q2);
                            }
                        }
                        if (e24Var == e24Var2) {
                            if (a54Var.o0.y.size() > 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            f44Var.L = z2;
                            if (z2) {
                                f44Var.G("", true);
                                if (e24Var2.getAdapter() != f44Var) {
                                    e24Var2.setAdapter(f44Var);
                                }
                            }
                        }
                        z = false;
                        ra6Var.g1(0, 0);
                    }
                    i5++;
                    i4 = i3;
                    z3 = z;
                    o44Var3 = o44Var2;
                }
                i = i4;
                a54Var.M(z3);
            } else {
                i = 2;
            }
            b44 b44Var2 = a54Var.u1;
            if (this.N1 == 1) {
                i2 = i;
            } else {
                i2 = 1;
            }
            b44Var2.j(i2);
            m44Var.requestFocus();
            bm.H3(m44Var);
        }
        return super.onTouchEvent(motionEvent);
    }
}
