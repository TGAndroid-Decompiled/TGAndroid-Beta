package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class a54 extends EditTextBoldCursor {
    public final byte N1;
    public final c54 O1;

    public a54(c54 c54Var, Context context, int i) {
        super(context);
        this.O1 = c54Var;
        this.N1 = i;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        int i2;
        c54 c54Var;
        View view;
        nb6 nb6Var;
        ?? r16;
        dg9 dg9Var;
        c54 c54Var2;
        int i3;
        boolean z;
        boolean z2;
        p44 p44Var;
        float f;
        c54 c54Var3 = this.O1;
        o54 o54Var = c54Var3.H;
        a54 a54Var = c54Var3.d;
        if (!a54Var.isEnabled()) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            int i4 = 2;
            if (!o54Var.u1.z()) {
                dg9 dg9Var2 = o54Var.E0;
                dg9 dg9Var3 = o54Var.Q;
                t44 t44Var = o54Var.k0;
                dg9 dg9Var4 = o54Var.i0;
                AnimatorSet animatorSet = o54Var.N0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    o54Var.N0 = null;
                }
                boolean z3 = false;
                o54Var.J0 = false;
                o54Var.r0 = false;
                o54Var.d0 = false;
                int i5 = 0;
                while (i5 < 3) {
                    if (i5 == 0) {
                        c54Var = o54Var.W;
                        view = o54Var.J;
                        nb6Var = o54Var.R;
                        r16 = z3;
                        dg9Var = dg9Var3;
                    } else if (i5 == 1) {
                        c54Var = o54Var.p0;
                        view = o54Var.q0;
                        nb6Var = o54Var.j0;
                        r16 = z3;
                        dg9Var = dg9Var4;
                    } else {
                        c54Var = o54Var.H0;
                        view = o54Var.C0;
                        nb6Var = o54Var.F0;
                        r16 = z3;
                        dg9Var = dg9Var2;
                    }
                    if (c54Var == null) {
                        c54Var2 = c54Var3;
                        i3 = i4;
                        z = r16;
                    } else if (c54Var3 == c54Var && (p44Var = o54Var.u1) != null && p44Var.A()) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        o54Var.N0 = animatorSet2;
                        Property property = View.TRANSLATION_Y;
                        if (view != null && i5 != i4) {
                            int i6 = i4;
                            c54Var2 = c54Var3;
                            float[] fArr = new float[1];
                            fArr[r16] = -bm.M(40.0f);
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, property, fArr);
                            float[] fArr2 = new float[1];
                            fArr2[r16] = -bm.M(36.0f);
                            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(dg9Var, property, fArr2);
                            float[] fArr3 = new float[1];
                            fArr3[r16] = bm.M(0.0f);
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(c54Var, property, fArr3);
                            Animator[] animatorArr = new Animator[3];
                            animatorArr[r16] = ofFloat;
                            animatorArr[1] = ofFloat2;
                            animatorArr[i6] = ofFloat3;
                            animatorSet2.playTogether(animatorArr);
                        } else {
                            c54Var2 = c54Var3;
                            if (i5 == i4) {
                                f = 0.0f;
                            } else {
                                f = -bm.M(36.0f);
                            }
                            float[] fArr4 = new float[1];
                            fArr4[r16] = f;
                            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(dg9Var, property, fArr4);
                            float[] fArr5 = new float[1];
                            fArr5[r16] = bm.M(0.0f);
                            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(c54Var, property, fArr5);
                            Animator[] animatorArr2 = new Animator[2];
                            animatorArr2[r16] = ofFloat4;
                            animatorArr2[1] = ofFloat5;
                            animatorSet2.playTogether(animatorArr2);
                        }
                        o54Var.N0.setDuration(220L);
                        o54Var.N0.setInterpolator(f73.f);
                        o54Var.N0.addListener(new v5(o54Var, dg9Var, (byte) 22));
                        o54Var.N0.start();
                        z = r16;
                        i3 = 2;
                    } else {
                        c54Var2 = c54Var3;
                        c54Var.setTranslationY(bm.M(0.0f));
                        i3 = 2;
                        if (view != null && i5 != 2) {
                            view.setTranslationY(-bm.M(40.0f));
                        }
                        if (dg9Var == dg9Var2) {
                            int i7 = r16;
                            dg9Var.setPadding(i7, i7, i7, o54Var.q2);
                        } else {
                            int i8 = r16;
                            if (dg9Var == dg9Var3) {
                                dg9Var.setPadding(bm.M(5.0f), i8, bm.M(5.0f), o54Var.q2);
                            } else if (dg9Var == dg9Var4) {
                                dg9Var.setPadding(i8, o54Var.c1, i8, o54Var.q2);
                            }
                        }
                        if (dg9Var == dg9Var4) {
                            if (o54Var.o0.y.size() > 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            t44Var.L = z2;
                            if (z2) {
                                t44Var.G("", true);
                                if (dg9Var4.getAdapter() != t44Var) {
                                    dg9Var4.setAdapter(t44Var);
                                }
                            }
                        }
                        z = false;
                        nb6Var.g1(0, 0);
                    }
                    i5++;
                    i4 = i3;
                    z3 = z;
                    c54Var3 = c54Var2;
                }
                i = i4;
                o54Var.M(z3);
            } else {
                i = 2;
            }
            p44 p44Var2 = o54Var.u1;
            if (this.N1 == 1) {
                i2 = i;
            } else {
                i2 = 1;
            }
            p44Var2.j(i2);
            a54Var.requestFocus();
            bm.H3(a54Var);
        }
        return super.onTouchEvent(motionEvent);
    }
}
