package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class f34 extends EditTextBoldCursor {
    public final byte N1;
    public final h34 O1;

    public f34(h34 h34Var, Context context, int i) {
        super(context);
        this.O1 = h34Var;
        this.N1 = i;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        int i2;
        h34 h34Var;
        View view;
        v66 v66Var;
        ?? r16;
        u99 u99Var;
        h34 h34Var2;
        int i3;
        boolean z;
        boolean z2;
        u24 u24Var;
        float f;
        h34 h34Var3 = this.O1;
        t34 t34Var = h34Var3.H;
        f34 f34Var = h34Var3.d;
        if (!f34Var.isEnabled()) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            int i4 = 2;
            if (!t34Var.u1.z()) {
                u99 u99Var2 = t34Var.E0;
                u99 u99Var3 = t34Var.Q;
                y24 y24Var = t34Var.k0;
                u99 u99Var4 = t34Var.i0;
                AnimatorSet animatorSet = t34Var.N0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    t34Var.N0 = null;
                }
                boolean z3 = false;
                t34Var.J0 = false;
                t34Var.r0 = false;
                t34Var.d0 = false;
                int i5 = 0;
                while (i5 < 3) {
                    if (i5 == 0) {
                        h34Var = t34Var.W;
                        view = t34Var.J;
                        v66Var = t34Var.R;
                        r16 = z3;
                        u99Var = u99Var3;
                    } else if (i5 == 1) {
                        h34Var = t34Var.p0;
                        view = t34Var.q0;
                        v66Var = t34Var.j0;
                        r16 = z3;
                        u99Var = u99Var4;
                    } else {
                        h34Var = t34Var.H0;
                        view = t34Var.C0;
                        v66Var = t34Var.F0;
                        r16 = z3;
                        u99Var = u99Var2;
                    }
                    if (h34Var == null) {
                        h34Var2 = h34Var3;
                        i3 = i4;
                        z = r16;
                    } else if (h34Var3 == h34Var && (u24Var = t34Var.u1) != null && u24Var.A()) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        t34Var.N0 = animatorSet2;
                        Property property = View.TRANSLATION_Y;
                        if (view != null && i5 != i4) {
                            int i6 = i4;
                            h34Var2 = h34Var3;
                            float[] fArr = new float[1];
                            fArr[r16] = -hm.L(40.0f);
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, property, fArr);
                            float[] fArr2 = new float[1];
                            fArr2[r16] = -hm.L(36.0f);
                            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(u99Var, property, fArr2);
                            float[] fArr3 = new float[1];
                            fArr3[r16] = hm.L(0.0f);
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
                                f = -hm.L(36.0f);
                            }
                            float[] fArr4 = new float[1];
                            fArr4[r16] = f;
                            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(u99Var, property, fArr4);
                            float[] fArr5 = new float[1];
                            fArr5[r16] = hm.L(0.0f);
                            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(h34Var, property, fArr5);
                            Animator[] animatorArr2 = new Animator[2];
                            animatorArr2[r16] = ofFloat4;
                            animatorArr2[1] = ofFloat5;
                            animatorSet2.playTogether(animatorArr2);
                        }
                        t34Var.N0.setDuration(220L);
                        t34Var.N0.setInterpolator(r53.f);
                        t34Var.N0.addListener(new v5(t34Var, u99Var, (byte) 20));
                        t34Var.N0.start();
                        z = r16;
                        i3 = 2;
                    } else {
                        h34Var2 = h34Var3;
                        h34Var.setTranslationY(hm.L(0.0f));
                        i3 = 2;
                        if (view != null && i5 != 2) {
                            view.setTranslationY(-hm.L(40.0f));
                        }
                        if (u99Var == u99Var2) {
                            int i7 = r16;
                            u99Var.setPadding(i7, i7, i7, t34Var.q2);
                        } else {
                            int i8 = r16;
                            if (u99Var == u99Var3) {
                                u99Var.setPadding(hm.L(5.0f), i8, hm.L(5.0f), t34Var.q2);
                            } else if (u99Var == u99Var4) {
                                u99Var.setPadding(i8, t34Var.c1, i8, t34Var.q2);
                            }
                        }
                        if (u99Var == u99Var4) {
                            if (t34Var.o0.y.size() > 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            y24Var.L = z2;
                            if (z2) {
                                y24Var.G("", true);
                                if (u99Var4.getAdapter() != y24Var) {
                                    u99Var4.setAdapter(y24Var);
                                }
                            }
                        }
                        z = false;
                        v66Var.g1(0, 0);
                    }
                    i5++;
                    i4 = i3;
                    z3 = z;
                    h34Var3 = h34Var2;
                }
                i = i4;
                t34Var.L(z3);
            } else {
                i = 2;
            }
            u24 u24Var2 = t34Var.u1;
            if (this.N1 == 1) {
                i2 = i;
            } else {
                i2 = 1;
            }
            u24Var2.j(i2);
            f34Var.requestFocus();
            hm.E3(f34Var);
        }
        return super.onTouchEvent(motionEvent);
    }
}
