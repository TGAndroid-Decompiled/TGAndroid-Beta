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
public final class u68 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final int a;
    public final int b;
    public final ui5 c;
    public final b78 d;

    public u68(b78 b78Var, int i, int i2, ui5 ui5Var) {
        this.d = b78Var;
        this.a = i;
        this.b = i2;
        this.c = ui5Var;
    }

    @Override
    public final void onGlobalLayout() {
        float f;
        int M;
        float f2;
        b6 b6Var;
        la9 la9Var;
        AnimatorSet animatorSet;
        float f3;
        float f4;
        float f5;
        ObjectAnimator objectAnimator;
        int[] iArr;
        int i;
        long j;
        b78 b78Var = this.d;
        b6 b6Var2 = b78Var.e;
        ArrayList arrayList = b78Var.a0;
        int[] iArr2 = b78Var.i0;
        la9 la9Var2 = b78Var.N;
        b78Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        if (!b78Var.Q && b78Var.isAttachedToWindow()) {
            b78Var.setAlpha(1.0f);
            la9Var2.getAnimatedDrawable().J(0, false, false);
            la9Var2.getAnimatedDrawable().L(37);
            la9Var2.d();
            b78Var.o(true);
            bm.g3(new o28(this, (byte) 4), 350L);
            AnimatorSet animatorSet2 = new AnimatorSet();
            b78Var.R = animatorSet2;
            ArrayList arrayList2 = new ArrayList();
            Point point = bm.q;
            int i2 = point.x;
            int i3 = point.y + bm.m;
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
            la9 la9Var3 = la9Var2;
            final double max = Math.max(Math.max(Math.max(sqrt, sqrt2), Math.sqrt(i10 + i12)), Math.sqrt(i12 + i6));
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
                int i14 = (measuredHeight * measuredHeight) + (measuredWidth * measuredWidth);
                ArrayList arrayList3 = arrayList2;
                obj.b = ((float) Math.sqrt(i14)) - bm.M(40.0f);
                if (i13 != -1) {
                    animatorSet = new AnimatorSet();
                    Property property = View.SCALE_X;
                    b6Var = b6Var2;
                    int i15 = i11;
                    float[] fArr = new float[i15];
                    fArr[0] = 1.0f;
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, property, fArr);
                    Property property2 = View.SCALE_Y;
                    float[] fArr2 = new float[i15];
                    fArr2[0] = 1.0f;
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(childAt, property2, fArr2);
                    Animator[] animatorArr = new Animator[2];
                    animatorArr[0] = ofFloat;
                    animatorArr[i15] = ofFloat2;
                    animatorSet.playTogether(animatorArr);
                    la9Var = la9Var3;
                    animatorSet.setDuration(140L);
                    animatorSet.setInterpolator(new DecelerateInterpolator());
                } else {
                    b6Var = b6Var2;
                    la9Var = la9Var3;
                    animatorSet = null;
                }
                AnimatorSet animatorSet3 = new AnimatorSet();
                obj.a = animatorSet3;
                Property property3 = View.SCALE_X;
                float f6 = 0.6f;
                if (i13 == -1) {
                    f4 = 1.0f;
                    f3 = 0.9f;
                } else {
                    f3 = 0.6f;
                    f4 = 1.04f;
                }
                la9 la9Var4 = la9Var;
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
                animatorSet3.playTogether(animatorArr2);
                obj.a.addListener(new v48(animatorSet, i));
                AnimatorSet animatorSet4 = obj.a;
                if (i13 == -1) {
                    j = 232;
                } else {
                    j = 200;
                }
                animatorSet4.setDuration(j);
                obj.a.setInterpolator(new DecelerateInterpolator());
                arrayList.add(obj);
                i13++;
                arrayList2 = arrayList3;
                b6Var2 = b6Var;
                iArr2 = iArr;
                la9Var3 = la9Var4;
                i11 = 1;
            }
            ArrayList arrayList4 = arrayList2;
            la9 la9Var5 = la9Var3;
            arrayList4.add(ObjectAnimator.ofFloat(b78Var.w, View.ALPHA, 0.0f, 1.0f));
            ValueAnimator ofFloat6 = ValueAnimator.ofFloat(0.0f, 1.0f);
            arrayList4.add(ofFloat6);
            ofFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    b78 b78Var2 = u68.this.d;
                    double animatedFraction = max * valueAnimator.getAnimatedFraction();
                    int i16 = 0;
                    while (true) {
                        ArrayList arrayList5 = b78Var2.a0;
                        if (i16 < arrayList5.size()) {
                            x68 x68Var = (x68) arrayList5.get(i16);
                            if (x68Var.b <= animatedFraction) {
                                x68Var.a.start();
                                arrayList5.remove(i16);
                                i16--;
                            }
                            i16++;
                        } else {
                            return;
                        }
                    }
                }
            });
            t63 t63Var = t63.h;
            animatorSet2.setInterpolator(t63Var);
            animatorSet2.setDuration(500L);
            ValueAnimator ofFloat7 = ValueAnimator.ofFloat(b78Var.b0, 1.0f);
            ofFloat7.addUpdateListener(new oe6(this, (byte) 12));
            ofFloat7.addListener(new t68(this, (byte) 0));
            ofFloat7.setDuration(420L);
            ofFloat7.setInterpolator(t63Var);
            arrayList4.add(ofFloat7);
            animatorSet2.playTogether(arrayList4);
            animatorSet2.addListener(new t68(this, (byte) 1));
            animatorSet2.start();
            AnimatorSet animatorSet5 = new AnimatorSet();
            b78Var.S = animatorSet5;
            animatorSet5.setDuration(332L);
            if (!bm.R1() && b78Var.getContext().getResources().getConfiguration().orientation == 2) {
                if (bna.q == 0) {
                    f2 = i2 / 2.0f;
                } else {
                    f2 = i2;
                }
                f = f2 / 2.0f;
                M = bm.M(30.0f);
            } else {
                f = i2 / 2.0f;
                M = bm.M(29.0f);
            }
            animatorSet5.playTogether(ObjectAnimator.ofFloat(la9Var5, View.TRANSLATION_X, i4 - bm.M(29.0f), f - M), ObjectAnimator.ofFloat(la9Var5, View.TRANSLATION_Y, i7 - bm.M(29.0f), b78Var.M), ObjectAnimator.ofFloat(la9Var5, View.SCALE_X, 0.5f, 1.0f), ObjectAnimator.ofFloat(la9Var5, View.SCALE_Y, 0.5f, 1.0f));
            animatorSet5.setInterpolator(t63.g);
            animatorSet5.start();
        }
    }
}
