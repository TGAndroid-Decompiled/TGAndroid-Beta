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
public final class h38 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final int a;
    public final int b;
    public final tj5 c;
    public final o38 d;

    public h38(o38 o38Var, int i, int i2, tj5 tj5Var) {
        this.d = o38Var;
        this.a = i;
        this.b = i2;
        this.c = tj5Var;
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
        o38 o38Var = this.d;
        b6 b6Var2 = o38Var.e;
        ArrayList arrayList = o38Var.a0;
        int[] iArr2 = o38Var.i0;
        w69 w69Var = o38Var.N;
        o38Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        if (!o38Var.Q && o38Var.isAttachedToWindow()) {
            o38Var.setAlpha(1.0f);
            w69Var.getAnimatedDrawable().I(0, false, false);
            w69Var.getAnimatedDrawable().K(37);
            w69Var.d();
            o38Var.o(true);
            gl.e3(new ja7(this, (byte) 26), 350L);
            AnimatorSet animatorSet3 = new AnimatorSet();
            o38Var.R = animatorSet3;
            ArrayList arrayList2 = new ArrayList();
            Point point = gl.q;
            int i2 = point.x;
            int i3 = point.y + gl.m;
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
                obj.b = ((float) Math.sqrt((measuredHeight * measuredHeight) + (measuredWidth * measuredWidth))) - gl.M(40.0f);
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
                obj.a.addListener(new fd5(animatorSet2, (byte) 26));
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
            arrayList2.add(ObjectAnimator.ofFloat(o38Var.w, View.ALPHA, 0.0f, 1.0f));
            ValueAnimator ofFloat6 = ValueAnimator.ofFloat(0.0f, 1.0f);
            arrayList2.add(ofFloat6);
            ofFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    o38 o38Var2 = h38.this.d;
                    double animatedFraction = max * valueAnimator.getAnimatedFraction();
                    int i15 = 0;
                    while (true) {
                        ArrayList arrayList3 = o38Var2.a0;
                        if (i15 < arrayList3.size()) {
                            k38 k38Var = (k38) arrayList3.get(i15);
                            if (k38Var.b <= animatedFraction) {
                                k38Var.a.start();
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
            q53 q53Var = q53.h;
            animatorSet7.setInterpolator(q53Var);
            animatorSet7.setDuration(500L);
            ValueAnimator ofFloat7 = ValueAnimator.ofFloat(o38Var.b0, 1.0f);
            ofFloat7.addUpdateListener(new ws7(this, (byte) 4));
            ofFloat7.addListener(new g38(this, (byte) 0));
            ofFloat7.setDuration(420L);
            ofFloat7.setInterpolator(q53Var);
            arrayList2.add(ofFloat7);
            animatorSet7.playTogether(arrayList2);
            animatorSet7.addListener(new g38(this, (byte) 1));
            animatorSet7.start();
            AnimatorSet animatorSet8 = new AnimatorSet();
            o38Var.S = animatorSet8;
            animatorSet8.setDuration(332L);
            if (!gl.P1() && o38Var.getContext().getResources().getConfiguration().orientation == 2) {
                if (wja.q == 0) {
                    f2 = i2 / 2.0f;
                } else {
                    f2 = i2;
                }
                f = f2 / 2.0f;
                M = gl.M(30.0f);
            } else {
                f = i2 / 2.0f;
                M = gl.M(29.0f);
            }
            animatorSet8.playTogether(ObjectAnimator.ofFloat(w69Var, View.TRANSLATION_X, i4 - gl.M(29.0f), f - M), ObjectAnimator.ofFloat(w69Var, View.TRANSLATION_Y, i7 - gl.M(29.0f), o38Var.M), ObjectAnimator.ofFloat(w69Var, View.SCALE_X, 0.5f, 1.0f), ObjectAnimator.ofFloat(w69Var, View.SCALE_Y, 0.5f, 1.0f));
            animatorSet8.setInterpolator(q53.g);
            animatorSet8.start();
        }
    }
}
