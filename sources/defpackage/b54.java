package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class b54 extends EditTextBoldCursor {
    public final byte N1;
    public final d54 O1;

    public b54(d54 d54Var, Context context, int i) {
        super(context);
        this.O1 = d54Var;
        this.N1 = i;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        int i2;
        d54 d54Var;
        View view;
        ob6 ob6Var;
        ?? r16;
        eg9 eg9Var;
        d54 d54Var2;
        int i3;
        boolean z;
        boolean z2;
        q44 q44Var;
        float f;
        d54 d54Var3 = this.O1;
        p54 p54Var = d54Var3.H;
        b54 b54Var = d54Var3.d;
        if (!b54Var.isEnabled()) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            int i4 = 2;
            if (!p54Var.u1.z()) {
                eg9 eg9Var2 = p54Var.E0;
                eg9 eg9Var3 = p54Var.Q;
                u44 u44Var = p54Var.k0;
                eg9 eg9Var4 = p54Var.i0;
                AnimatorSet animatorSet = p54Var.N0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    p54Var.N0 = null;
                }
                boolean z3 = false;
                p54Var.J0 = false;
                p54Var.r0 = false;
                p54Var.d0 = false;
                int i5 = 0;
                while (i5 < 3) {
                    if (i5 == 0) {
                        d54Var = p54Var.W;
                        view = p54Var.J;
                        ob6Var = p54Var.R;
                        r16 = z3;
                        eg9Var = eg9Var3;
                    } else if (i5 == 1) {
                        d54Var = p54Var.p0;
                        view = p54Var.q0;
                        ob6Var = p54Var.j0;
                        r16 = z3;
                        eg9Var = eg9Var4;
                    } else {
                        d54Var = p54Var.H0;
                        view = p54Var.C0;
                        ob6Var = p54Var.F0;
                        r16 = z3;
                        eg9Var = eg9Var2;
                    }
                    if (d54Var == null) {
                        d54Var2 = d54Var3;
                        i3 = i4;
                        z = r16;
                    } else if (d54Var3 == d54Var && (q44Var = p54Var.u1) != null && q44Var.A()) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        p54Var.N0 = animatorSet2;
                        Property property = View.TRANSLATION_Y;
                        if (view != null && i5 != i4) {
                            int i6 = i4;
                            d54Var2 = d54Var3;
                            float[] fArr = new float[1];
                            fArr[r16] = -bm.M(40.0f);
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, property, fArr);
                            float[] fArr2 = new float[1];
                            fArr2[r16] = -bm.M(36.0f);
                            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(eg9Var, property, fArr2);
                            float[] fArr3 = new float[1];
                            fArr3[r16] = bm.M(0.0f);
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(d54Var, property, fArr3);
                            Animator[] animatorArr = new Animator[3];
                            animatorArr[r16] = ofFloat;
                            animatorArr[1] = ofFloat2;
                            animatorArr[i6] = ofFloat3;
                            animatorSet2.playTogether(animatorArr);
                        } else {
                            d54Var2 = d54Var3;
                            if (i5 == i4) {
                                f = 0.0f;
                            } else {
                                f = -bm.M(36.0f);
                            }
                            float[] fArr4 = new float[1];
                            fArr4[r16] = f;
                            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(eg9Var, property, fArr4);
                            float[] fArr5 = new float[1];
                            fArr5[r16] = bm.M(0.0f);
                            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(d54Var, property, fArr5);
                            Animator[] animatorArr2 = new Animator[2];
                            animatorArr2[r16] = ofFloat4;
                            animatorArr2[1] = ofFloat5;
                            animatorSet2.playTogether(animatorArr2);
                        }
                        p54Var.N0.setDuration(220L);
                        p54Var.N0.setInterpolator(f73.f);
                        p54Var.N0.addListener(new v5(p54Var, eg9Var, (byte) 22));
                        p54Var.N0.start();
                        z = r16;
                        i3 = 2;
                    } else {
                        d54Var2 = d54Var3;
                        d54Var.setTranslationY(bm.M(0.0f));
                        i3 = 2;
                        if (view != null && i5 != 2) {
                            view.setTranslationY(-bm.M(40.0f));
                        }
                        if (eg9Var == eg9Var2) {
                            int i7 = r16;
                            eg9Var.setPadding(i7, i7, i7, p54Var.q2);
                        } else {
                            int i8 = r16;
                            if (eg9Var == eg9Var3) {
                                eg9Var.setPadding(bm.M(5.0f), i8, bm.M(5.0f), p54Var.q2);
                            } else if (eg9Var == eg9Var4) {
                                eg9Var.setPadding(i8, p54Var.c1, i8, p54Var.q2);
                            }
                        }
                        if (eg9Var == eg9Var4) {
                            if (p54Var.o0.y.size() > 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            u44Var.L = z2;
                            if (z2) {
                                u44Var.G("", true);
                                if (eg9Var4.getAdapter() != u44Var) {
                                    eg9Var4.setAdapter(u44Var);
                                }
                            }
                        }
                        z = false;
                        ob6Var.g1(0, 0);
                    }
                    i5++;
                    i4 = i3;
                    z3 = z;
                    d54Var3 = d54Var2;
                }
                i = i4;
                p54Var.M(z3);
            } else {
                i = 2;
            }
            q44 q44Var2 = p54Var.u1;
            if (this.N1 == 1) {
                i2 = i;
            } else {
                i2 = 1;
            }
            q44Var2.j(i2);
            b54Var.requestFocus();
            bm.H3(b54Var);
        }
        return super.onTouchEvent(motionEvent);
    }
}
