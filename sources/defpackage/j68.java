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
public final class j68 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final int a;
    public final int b;
    public final ti5 c;
    public final q68 d;

    public j68(q68 q68Var, int i, int i2, ti5 ti5Var) {
        this.d = q68Var;
        this.a = i;
        this.b = i2;
        this.c = ti5Var;
    }

    @Override
    public final void onGlobalLayout() {
        float f;
        int M;
        float f2;
        b6 b6Var;
        int i;
        AnimatorSet animatorSet;
        float f3;
        float f4;
        float f5;
        ObjectAnimator objectAnimator;
        int[] iArr;
        int i2;
        long j;
        q68 q68Var = this.d;
        b6 b6Var2 = q68Var.e;
        ArrayList arrayList = q68Var.a0;
        int[] iArr2 = q68Var.i0;
        ca9 ca9Var = q68Var.N;
        q68Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        if (!q68Var.Q && q68Var.isAttachedToWindow()) {
            q68Var.setAlpha(1.0f);
            ca9Var.getAnimatedDrawable().J(0, false, false);
            ca9Var.getAnimatedDrawable().L(37);
            ca9Var.d();
            q68Var.o(true);
            am.g3(new w48(this, (byte) 2), 350L);
            AnimatorSet animatorSet2 = new AnimatorSet();
            q68Var.R = animatorSet2;
            ArrayList arrayList2 = new ArrayList();
            Point point = am.q;
            int i3 = point.x;
            int i4 = point.y + am.m;
            int i5 = this.a;
            int i6 = i3 - i5;
            int i7 = i6 * i6;
            int i8 = this.b;
            int i9 = i4 - i8;
            int i10 = i9 * i9;
            int i11 = 2;
            double sqrt = Math.sqrt(i10 + i7);
            int i12 = i5 * i5;
            int i13 = 1;
            double sqrt2 = Math.sqrt(i10 + i12);
            int i14 = i8 * i8;
            final double max = Math.max(Math.max(Math.max(sqrt, sqrt2), Math.sqrt(i14 + i12)), Math.sqrt(i14 + i7));
            arrayList.clear();
            int childCount = b6Var2.getChildCount();
            int i15 = 0;
            while (i15 < childCount) {
                View childAt = b6Var2.getChildAt(i15);
                childAt.setScaleX(0.7f);
                childAt.setScaleY(0.7f);
                childAt.setAlpha(0.0f);
                ?? obj = new Object();
                childAt.getLocationInWindow(iArr2);
                int measuredWidth = i5 - ((childAt.getMeasuredWidth() / 2) + iArr2[0]);
                int measuredHeight = i8 - ((childAt.getMeasuredHeight() / 2) + iArr2[i13]);
                obj.b = ((float) Math.sqrt((measuredHeight * measuredHeight) + (measuredWidth * measuredWidth))) - am.M(40.0f);
                if (i15 != -1) {
                    animatorSet = new AnimatorSet();
                    Property property = View.SCALE_X;
                    b6Var = b6Var2;
                    int i16 = i13;
                    float[] fArr = new float[i16];
                    fArr[0] = 1.0f;
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, property, fArr);
                    Property property2 = View.SCALE_Y;
                    float[] fArr2 = new float[i16];
                    fArr2[0] = 1.0f;
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(childAt, property2, fArr2);
                    Animator[] animatorArr = new Animator[i11];
                    animatorArr[0] = ofFloat;
                    animatorArr[i16] = ofFloat2;
                    animatorSet.playTogether(animatorArr);
                    i = i3;
                    animatorSet.setDuration(140L);
                    animatorSet.setInterpolator(new DecelerateInterpolator());
                } else {
                    b6Var = b6Var2;
                    i = i3;
                    animatorSet = null;
                }
                AnimatorSet animatorSet3 = new AnimatorSet();
                obj.a = animatorSet3;
                Property property3 = View.SCALE_X;
                float f6 = 0.6f;
                if (i15 == -1) {
                    f4 = 1.0f;
                    f3 = 0.9f;
                } else {
                    f3 = 0.6f;
                    f4 = 1.04f;
                }
                int i17 = i;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(childAt, property3, f3, f4);
                Property property4 = View.SCALE_Y;
                if (i15 == -1) {
                    f5 = 1.0f;
                    f6 = 0.9f;
                    objectAnimator = ofFloat3;
                    i2 = 2;
                    iArr = iArr2;
                } else {
                    f5 = 1.04f;
                    objectAnimator = ofFloat3;
                    iArr = iArr2;
                    i2 = 2;
                }
                float[] fArr3 = new float[i2];
                fArr3[0] = f6;
                fArr3[1] = f5;
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(childAt, property4, fArr3);
                float[] fArr4 = new float[i2];
                
                fArr4[0] = 0.0f;
                fArr4[1] = 1.0f;
                ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(childAt, View.ALPHA, fArr4);
                Animator[] animatorArr2 = new Animator[3];
                animatorArr2[0] = objectAnimator;
                animatorArr2[1] = ofFloat4;
                animatorArr2[i2] = ofFloat5;
                animatorSet3.playTogether(animatorArr2);
                obj.a.addListener(new j48(animatorSet, i2));
                AnimatorSet animatorSet4 = obj.a;
                if (i15 == -1) {
                    j = 232;
                } else {
                    j = 200;
                }
                animatorSet4.setDuration(j);
                obj.a.setInterpolator(new DecelerateInterpolator());
                arrayList.add(obj);
                i15++;
                b6Var2 = b6Var;
                iArr2 = iArr;
                i3 = i17;
                i11 = 2;
                i13 = 1;
            }
            int i18 = i3;
            arrayList2.add(ObjectAnimator.ofFloat(q68Var.w, View.ALPHA, 0.0f, 1.0f));
            ValueAnimator ofFloat6 = ValueAnimator.ofFloat(0.0f, 1.0f);
            arrayList2.add(ofFloat6);
            ofFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    q68 q68Var2 = j68.this.d;
                    double animatedFraction = max * valueAnimator.getAnimatedFraction();
                    int i19 = 0;
                    while (true) {
                        ArrayList arrayList3 = q68Var2.a0;
                        if (i19 < arrayList3.size()) {
                            m68 m68Var = (m68) arrayList3.get(i19);
                            if (m68Var.b <= animatedFraction) {
                                m68Var.a.start();
                                arrayList3.remove(i19);
                                i19--;
                            }
                            i19++;
                        } else {
                            return;
                        }
                    }
                }
            });
            r63 r63Var = r63.h;
            animatorSet2.setInterpolator(r63Var);
            animatorSet2.setDuration(500L);
            ValueAnimator ofFloat7 = ValueAnimator.ofFloat(q68Var.b0, 1.0f);
            ofFloat7.addUpdateListener(new ue6(this, (byte) 10));
            ofFloat7.addListener(new i68(this, (byte) 0));
            ofFloat7.setDuration(420L);
            ofFloat7.setInterpolator(r63Var);
            arrayList2.add(ofFloat7);
            animatorSet2.playTogether(arrayList2);
            animatorSet2.addListener(new i68(this, (byte) 1));
            animatorSet2.start();
            AnimatorSet animatorSet5 = new AnimatorSet();
            q68Var.S = animatorSet5;
            animatorSet5.setDuration(332L);
            if (!am.R1() && q68Var.getContext().getResources().getConfiguration().orientation == 2) {
                if (uma.q == 0) {
                    f2 = i18 / 2.0f;
                } else {
                    f2 = i18;
                }
                f = f2 / 2.0f;
                M = am.M(30.0f);
            } else {
                f = i18 / 2.0f;
                M = am.M(29.0f);
            }
            animatorSet5.playTogether(ObjectAnimator.ofFloat(ca9Var, View.TRANSLATION_X, i5 - am.M(29.0f), f - M), ObjectAnimator.ofFloat(ca9Var, View.TRANSLATION_Y, i8 - am.M(29.0f), q68Var.M), ObjectAnimator.ofFloat(ca9Var, View.SCALE_X, 0.5f, 1.0f), ObjectAnimator.ofFloat(ca9Var, View.SCALE_Y, 0.5f, 1.0f));
            animatorSet5.setInterpolator(r63.g);
            animatorSet5.start();
        }
    }
}
