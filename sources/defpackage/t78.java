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
public final class t78 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final int a;
    public final int b;
    public final j66 c;
    public final a88 d;

    public t78(a88 a88Var, int i, int i2, j66 j66Var) {
        this.d = a88Var;
        this.a = i;
        this.b = i2;
        this.c = j66Var;
    }

    @Override
    public final void onGlobalLayout() {
        float f;
        int M;
        float f2;
        a6 a6Var;
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2;
        float f3;
        float f4;
        float f5;
        ObjectAnimator objectAnimator;
        int[] iArr;
        int i;
        long j;
        a88 a88Var = this.d;
        a6 a6Var2 = a88Var.e;
        ArrayList arrayList = a88Var.d0;
        int[] iArr2 = a88Var.l0;
        sa9 sa9Var = a88Var.Q;
        a88Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        if (!a88Var.T && a88Var.isAttachedToWindow()) {
            a88Var.setAlpha(1.0f);
            sa9Var.getAnimatedDrawable().J(0, false, false);
            sa9Var.getAnimatedDrawable().L(37);
            sa9Var.d();
            a88Var.o(true);
            nm.i3(new su7(this, (byte) 14), 350L);
            AnimatorSet animatorSet3 = new AnimatorSet();
            a88Var.U = animatorSet3;
            ArrayList arrayList2 = new ArrayList();
            Point point = nm.q;
            int i2 = point.x;
            int i3 = point.y + nm.m;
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
            int childCount = a6Var2.getChildCount();
            int i13 = 0;
            while (i13 < childCount) {
                View childAt = a6Var2.getChildAt(i13);
                childAt.setScaleX(0.7f);
                childAt.setScaleY(0.7f);
                childAt.setAlpha(0.0f);
                ?? obj = new Object();
                childAt.getLocationInWindow(iArr2);
                int measuredWidth = i4 - ((childAt.getMeasuredWidth() / 2) + iArr2[0]);
                int measuredHeight = i7 - ((childAt.getMeasuredHeight() / 2) + iArr2[i11]);
                obj.b = ((float) Math.sqrt((measuredHeight * measuredHeight) + (measuredWidth * measuredWidth))) - nm.M(40.0f);
                if (i13 != -1) {
                    animatorSet2 = new AnimatorSet();
                    Property property = View.SCALE_X;
                    a6Var = a6Var2;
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
                    a6Var = a6Var2;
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
                obj.a.addListener(new gx7(animatorSet2, (byte) 6));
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
                a6Var2 = a6Var;
                iArr2 = iArr;
                animatorSet3 = animatorSet5;
                i11 = 1;
            }
            AnimatorSet animatorSet7 = animatorSet3;
            arrayList2.add(ObjectAnimator.ofFloat(a88Var.w, View.ALPHA, 0.0f, 1.0f));
            ValueAnimator ofFloat6 = ValueAnimator.ofFloat(0.0f, 1.0f);
            arrayList2.add(ofFloat6);
            ofFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    a88 a88Var2 = t78.this.d;
                    double animatedFraction = max * valueAnimator.getAnimatedFraction();
                    int i15 = 0;
                    while (true) {
                        ArrayList arrayList3 = a88Var2.d0;
                        if (i15 < arrayList3.size()) {
                            w78 w78Var = (w78) arrayList3.get(i15);
                            if (w78Var.b <= animatedFraction) {
                                w78Var.a.start();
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
            h63 h63Var = h63.h;
            animatorSet7.setInterpolator(h63Var);
            animatorSet7.setDuration(500L);
            ValueAnimator ofFloat7 = ValueAnimator.ofFloat(a88Var.e0, 1.0f);
            ofFloat7.addUpdateListener(new ja6(this, (byte) 14));
            ofFloat7.addListener(new s78(this, (byte) 0));
            ofFloat7.setDuration(420L);
            ofFloat7.setInterpolator(h63Var);
            arrayList2.add(ofFloat7);
            animatorSet7.playTogether(arrayList2);
            animatorSet7.addListener(new s78(this, (byte) 1));
            animatorSet7.start();
            AnimatorSet animatorSet8 = new AnimatorSet();
            a88Var.V = animatorSet8;
            animatorSet8.setDuration(332L);
            if (!nm.S1() && a88Var.getContext().getResources().getConfiguration().orientation == 2) {
                if (fna.p == 0) {
                    f2 = i2 / 2.0f;
                } else {
                    f2 = i2;
                }
                f = f2 / 2.0f;
                M = nm.M(30.0f);
            } else {
                f = i2 / 2.0f;
                M = nm.M(29.0f);
            }
            animatorSet8.playTogether(ObjectAnimator.ofFloat(sa9Var, View.TRANSLATION_X, i4 - nm.M(29.0f), f - M), ObjectAnimator.ofFloat(sa9Var, View.TRANSLATION_Y, i7 - nm.M(29.0f), a88Var.P), ObjectAnimator.ofFloat(sa9Var, View.SCALE_X, 0.5f, 1.0f), ObjectAnimator.ofFloat(sa9Var, View.SCALE_Y, 0.5f, 1.0f));
            animatorSet8.setInterpolator(h63.g);
            animatorSet8.start();
        }
    }
}
