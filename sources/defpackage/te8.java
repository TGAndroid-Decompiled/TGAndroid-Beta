package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Point;
import android.util.Property;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.DecelerateInterpolator;
import java.util.ArrayList;
public final class te8 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final int a;
    public final int b;
    public final mc6 c;
    public final af8 d;

    public te8(af8 af8Var, int i, int i2, mc6 mc6Var) {
        this.d = af8Var;
        this.a = i;
        this.b = i2;
        this.c = mc6Var;
    }

    @Override
    public final void onGlobalLayout() {
        float f;
        int M;
        float f2;
        b6 b6Var;
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2;
        float f3;
        float f4;
        float f5;
        ObjectAnimator objectAnimator;
        int[] iArr;
        int i;
        long j;
        af8 af8Var = this.d;
        b6 b6Var2 = af8Var.e;
        ArrayList arrayList = af8Var.d0;
        int[] iArr2 = af8Var.l0;
        yi9 yi9Var = af8Var.Q;
        af8Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        if (!af8Var.T && af8Var.isAttachedToWindow()) {
            af8Var.setAlpha(1.0f);
            yi9Var.getAnimatedDrawable().J(0, false, false);
            yi9Var.getAnimatedDrawable().L(37);
            yi9Var.d();
            af8Var.o(true);
            cn.h3(new p18(this, (byte) 14), 350L);
            AnimatorSet animatorSet3 = new AnimatorSet();
            af8Var.U = animatorSet3;
            ArrayList arrayList2 = new ArrayList();
            Point point = cn.q;
            int i2 = point.x;
            int i3 = point.y + cn.m;
            int i4 = this.a;
            int i5 = i2 - i4;
            int i6 = i5 * i5;
            int i7 = this.b;
            int i8 = i3 - i7;
            int i9 = i8 * i8;
            double sqrt = Math.sqrt(i9 + i6);
            int i10 = i4 * i4;
            int i11 = 1;
            double sqrt2 = Math.sqrt(i9 + i10);
            int i12 = i7 * i7;
            final double max = Math.max(Math.max(Math.max(sqrt, sqrt2), Math.sqrt(i12 + i10)), Math.sqrt(i12 + i6));
            arrayList.clear();
            int childCount = b6Var2.getChildCount();
            int i13 = 0;
            while (i13 < childCount) {
                View childAt = b6Var2.getChildAt(i13);
                childAt.setScaleX(0.7f);
                childAt.setScaleY(0.7f);
                childAt.setAlpha(0.0f);
                ?? obj = new Object();
                childAt.getLocationInWindow(iArr2);
                int measuredWidth = i4 - ((childAt.getMeasuredWidth() / 2) + iArr2[0]);
                int measuredHeight = i7 - ((childAt.getMeasuredHeight() / 2) + iArr2[i11]);
                obj.b = ((float) Math.sqrt((measuredHeight * measuredHeight) + (measuredWidth * measuredWidth))) - cn.M(40.0f);
                if (i13 != -1) {
                    animatorSet2 = new AnimatorSet();
                    Property property = View.SCALE_X;
                    b6Var = b6Var2;
                    int i14 = i11;
                    float[] fArr = new float[i14];
                    fArr[0] = 1.0f;
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, property, fArr);
                    Property property2 = View.SCALE_Y;
                    float[] fArr2 = new float[i14];
                    fArr2[0] = 1.0f;
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(childAt, property2, fArr2);
                    Animator[] animatorArr = new Animator[2];
                    animatorArr[0] = ofFloat;
                    animatorArr[i14] = ofFloat2;
                    animatorSet2.playTogether(animatorArr);
                    animatorSet = animatorSet3;
                    animatorSet2.setDuration(140L);
                    animatorSet2.setInterpolator(new DecelerateInterpolator());
                } else {
                    b6Var = b6Var2;
                    animatorSet = animatorSet3;
                    animatorSet2 = null;
                }
                AnimatorSet animatorSet4 = new AnimatorSet();
                obj.a = animatorSet4;
                Property property3 = View.SCALE_X;
                float f6 = 0.6f;
                if (i13 == -1) {
                    f4 = 1.0f;
                    f3 = 0.9f;
                } else {
                    f3 = 0.6f;
                    f4 = 1.04f;
                }
                AnimatorSet animatorSet5 = animatorSet;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(childAt, property3, f3, f4);
                Property property4 = View.SCALE_Y;
                if (i13 == -1) {
                    f5 = 1.0f;
                    f6 = 0.9f;
                    objectAnimator = ofFloat3;
                    i = 2;
                    iArr = iArr2;
                } else {
                    f5 = 1.04f;
                    objectAnimator = ofFloat3;
                    iArr = iArr2;
                    i = 2;
                }
                float[] fArr3 = new float[i];
                fArr3[0] = f6;
                fArr3[1] = f5;
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(childAt, property4, fArr3);
                float[] fArr4 = new float[i];
                
                fArr4[0] = 0.0f;
                fArr4[1] = 1.0f;
                ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(childAt, View.ALPHA, fArr4);
                Animator[] animatorArr2 = new Animator[3];
                animatorArr2[0] = objectAnimator;
                animatorArr2[1] = ofFloat4;
                animatorArr2[i] = ofFloat5;
                animatorSet4.playTogether(animatorArr2);
                obj.a.addListener(new a58(animatorSet2, (byte) 5));
                AnimatorSet animatorSet6 = obj.a;
                if (i13 == -1) {
                    j = 232;
                } else {
                    j = 200;
                }
                animatorSet6.setDuration(j);
                obj.a.setInterpolator(new DecelerateInterpolator());
                arrayList.add(obj);
                i13++;
                b6Var2 = b6Var;
                iArr2 = iArr;
                animatorSet3 = animatorSet5;
                i11 = 1;
            }
            AnimatorSet animatorSet7 = animatorSet3;
            arrayList2.add(ObjectAnimator.ofFloat(af8Var.w, View.ALPHA, 0.0f, 1.0f));
            ValueAnimator ofFloat6 = ValueAnimator.ofFloat(0.0f, 1.0f);
            arrayList2.add(ofFloat6);
            ofFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    af8 af8Var2 = te8.this.d;
                    double animatedFraction = max * valueAnimator.getAnimatedFraction();
                    int i15 = 0;
                    while (true) {
                        ArrayList arrayList3 = af8Var2.d0;
                        if (i15 < arrayList3.size()) {
                            we8 we8Var = (we8) arrayList3.get(i15);
                            if (we8Var.b <= animatedFraction) {
                                we8Var.a.start();
                                arrayList3.remove(i15);
                                i15--;
                            }
                            i15++;
                        } else {
                            return;
                        }
                    }
                }
            });
            k93 k93Var = k93.h;
            animatorSet7.setInterpolator(k93Var);
            animatorSet7.setDuration(500L);
            ValueAnimator ofFloat7 = ValueAnimator.ofFloat(af8Var.e0, 1.0f);
            ofFloat7.addUpdateListener(new qg6(this, (byte) 14));
            ofFloat7.addListener(new se8(this, (byte) 0));
            ofFloat7.setDuration(420L);
            ofFloat7.setInterpolator(k93Var);
            arrayList2.add(ofFloat7);
            animatorSet7.playTogether(arrayList2);
            animatorSet7.addListener(new se8(this, (byte) 1));
            animatorSet7.start();
            AnimatorSet animatorSet8 = new AnimatorSet();
            af8Var.V = animatorSet8;
            animatorSet8.setDuration(332L);
            if (!cn.S1() && af8Var.getContext().getResources().getConfiguration().orientation == 2) {
                if (xwa.p == 0) {
                    f2 = i2 / 2.0f;
                } else {
                    f2 = i2;
                }
                f = f2 / 2.0f;
                M = cn.M(30.0f);
            } else {
                f = i2 / 2.0f;
                M = cn.M(29.0f);
            }
            animatorSet8.playTogether(ObjectAnimator.ofFloat(yi9Var, View.TRANSLATION_X, i4 - cn.M(29.0f), f - M), ObjectAnimator.ofFloat(yi9Var, View.TRANSLATION_Y, i7 - cn.M(29.0f), af8Var.P), ObjectAnimator.ofFloat(yi9Var, View.SCALE_X, 0.5f, 1.0f), ObjectAnimator.ofFloat(yi9Var, View.SCALE_Y, 0.5f, 1.0f));
            animatorSet8.setInterpolator(k93.g);
            animatorSet8.start();
        }
    }
}
