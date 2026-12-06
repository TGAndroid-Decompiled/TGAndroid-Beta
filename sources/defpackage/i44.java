package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class i44 extends EditTextBoldCursor {
    public final byte N1;
    public final k44 O1;

    public i44(k44 k44Var, Context context, int i) {
        super(context);
        this.O1 = k44Var;
        this.N1 = i;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        int i2;
        k44 k44Var;
        View view;
        l96 l96Var;
        ?? r16;
        ce9 ce9Var;
        k44 k44Var2;
        int i3;
        boolean z;
        boolean z2;
        x34 x34Var;
        float f;
        k44 k44Var3 = this.O1;
        w44 w44Var = k44Var3.H;
        i44 i44Var = k44Var3.d;
        if (!i44Var.isEnabled()) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            int i4 = 2;
            if (!w44Var.u1.z()) {
                ce9 ce9Var2 = w44Var.E0;
                ce9 ce9Var3 = w44Var.Q;
                b44 b44Var = w44Var.k0;
                ce9 ce9Var4 = w44Var.i0;
                AnimatorSet animatorSet = w44Var.N0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    w44Var.N0 = null;
                }
                boolean z3 = false;
                w44Var.J0 = false;
                w44Var.r0 = false;
                w44Var.d0 = false;
                int i5 = 0;
                while (i5 < 3) {
                    if (i5 == 0) {
                        k44Var = w44Var.W;
                        view = w44Var.J;
                        l96Var = w44Var.R;
                        r16 = z3;
                        ce9Var = ce9Var3;
                    } else if (i5 == 1) {
                        k44Var = w44Var.p0;
                        view = w44Var.q0;
                        l96Var = w44Var.j0;
                        r16 = z3;
                        ce9Var = ce9Var4;
                    } else {
                        k44Var = w44Var.H0;
                        view = w44Var.C0;
                        l96Var = w44Var.F0;
                        r16 = z3;
                        ce9Var = ce9Var2;
                    }
                    if (k44Var == null) {
                        k44Var2 = k44Var3;
                        i3 = i4;
                        z = r16;
                    } else if (k44Var3 == k44Var && (x34Var = w44Var.u1) != null && x34Var.A()) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        w44Var.N0 = animatorSet2;
                        Property property = View.TRANSLATION_Y;
                        if (view != null && i5 != i4) {
                            int i6 = i4;
                            k44Var2 = k44Var3;
                            float[] fArr = new float[1];
                            fArr[r16] = -ul.M(40.0f);
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, property, fArr);
                            float[] fArr2 = new float[1];
                            fArr2[r16] = -ul.M(36.0f);
                            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(ce9Var, property, fArr2);
                            float[] fArr3 = new float[1];
                            fArr3[r16] = ul.M(0.0f);
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(k44Var, property, fArr3);
                            Animator[] animatorArr = new Animator[3];
                            animatorArr[r16] = ofFloat;
                            animatorArr[1] = ofFloat2;
                            animatorArr[i6] = ofFloat3;
                            animatorSet2.playTogether(animatorArr);
                        } else {
                            k44Var2 = k44Var3;
                            if (i5 == i4) {
                                f = 0.0f;
                            } else {
                                f = -ul.M(36.0f);
                            }
                            float[] fArr4 = new float[1];
                            fArr4[r16] = f;
                            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(ce9Var, property, fArr4);
                            float[] fArr5 = new float[1];
                            fArr5[r16] = ul.M(0.0f);
                            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(k44Var, property, fArr5);
                            Animator[] animatorArr2 = new Animator[2];
                            animatorArr2[r16] = ofFloat4;
                            animatorArr2[1] = ofFloat5;
                            animatorSet2.playTogether(animatorArr2);
                        }
                        w44Var.N0.setDuration(220L);
                        w44Var.N0.setInterpolator(n63.f);
                        w44Var.N0.addListener(new v5(w44Var, ce9Var, (byte) 21));
                        w44Var.N0.start();
                        z = r16;
                        i3 = 2;
                    } else {
                        k44Var2 = k44Var3;
                        k44Var.setTranslationY(ul.M(0.0f));
                        i3 = 2;
                        if (view != null && i5 != 2) {
                            view.setTranslationY(-ul.M(40.0f));
                        }
                        if (ce9Var == ce9Var2) {
                            int i7 = r16;
                            ce9Var.setPadding(i7, i7, i7, w44Var.q2);
                        } else {
                            int i8 = r16;
                            if (ce9Var == ce9Var3) {
                                ce9Var.setPadding(ul.M(5.0f), i8, ul.M(5.0f), w44Var.q2);
                            } else if (ce9Var == ce9Var4) {
                                ce9Var.setPadding(i8, w44Var.c1, i8, w44Var.q2);
                            }
                        }
                        if (ce9Var == ce9Var4) {
                            if (w44Var.o0.y.size() > 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            b44Var.L = z2;
                            if (z2) {
                                b44Var.G("", true);
                                if (ce9Var4.getAdapter() != b44Var) {
                                    ce9Var4.setAdapter(b44Var);
                                }
                            }
                        }
                        z = false;
                        l96Var.g1(0, 0);
                    }
                    i5++;
                    i4 = i3;
                    z3 = z;
                    k44Var3 = k44Var2;
                }
                i = i4;
                w44Var.M(z3);
            } else {
                i = 2;
            }
            x34 x34Var2 = w44Var.u1;
            if (this.N1 == 1) {
                i2 = i;
            } else {
                i2 = 1;
            }
            x34Var2.j(i2);
            i44Var.requestFocus();
            ul.G3(i44Var);
        }
        return super.onTouchEvent(motionEvent);
    }
}
