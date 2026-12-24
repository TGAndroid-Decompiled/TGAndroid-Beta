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
public final class g98 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final int a;
    public final int b;
    public final ek5 c;
    public final n98 d;

    public g98(n98 n98Var, int i, int i2, ek5 ek5Var) {
        this.d = n98Var;
        this.a = i;
        this.b = i2;
        this.c = ek5Var;
    }

    @Override
    public final void onGlobalLayout() {
        float f;
        int M;
        float f2;
        b6 b6Var;
        fd9 fd9Var;
        AnimatorSet animatorSet;
        float f3;
        float f4;
        float f5;
        ObjectAnimator objectAnimator;
        int[] iArr;
        int i;
        long j;
        n98 n98Var = this.d;
        b6 b6Var2 = n98Var.e;
        ArrayList arrayList = n98Var.a0;
        int[] iArr2 = n98Var.i0;
        fd9 fd9Var2 = n98Var.N;
        n98Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        if (!n98Var.Q && n98Var.isAttachedToWindow()) {
            n98Var.setAlpha(1.0f);
            fd9Var2.getAnimatedDrawable().J(0, false, false);
            fd9Var2.getAnimatedDrawable().L(37);
            fd9Var2.d();
            n98Var.o(true);
            bm.h3(new a58(this, (byte) 4), 350L);
            AnimatorSet animatorSet2 = new AnimatorSet();
            n98Var.R = animatorSet2;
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
            fd9 fd9Var3 = fd9Var2;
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
                    fd9Var = fd9Var3;
                    animatorSet.setDuration(140L);
                    animatorSet.setInterpolator(new DecelerateInterpolator());
                } else {
                    b6Var = b6Var2;
                    fd9Var = fd9Var3;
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
                fd9 fd9Var4 = fd9Var;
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
                obj.a.addListener(new t58(animatorSet, (byte) 3));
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
                fd9Var3 = fd9Var4;
                i11 = 1;
            }
            ArrayList arrayList4 = arrayList2;
            fd9 fd9Var5 = fd9Var3;
            arrayList4.add(ObjectAnimator.ofFloat(n98Var.w, View.ALPHA, 0.0f, 1.0f));
            ValueAnimator ofFloat6 = ValueAnimator.ofFloat(0.0f, 1.0f);
            arrayList4.add(ofFloat6);
            ofFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    n98 n98Var2 = g98.this.d;
                    double animatedFraction = max * valueAnimator.getAnimatedFraction();
                    int i16 = 0;
                    while (true) {
                        ArrayList arrayList5 = n98Var2.a0;
                        if (i16 < arrayList5.size()) {
                            j98 j98Var = (j98) arrayList5.get(i16);
                            if (j98Var.b <= animatedFraction) {
                                j98Var.a.start();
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
            a73 a73Var = a73.h;
            animatorSet2.setInterpolator(a73Var);
            animatorSet2.setDuration(500L);
            ValueAnimator ofFloat7 = ValueAnimator.ofFloat(n98Var.b0, 1.0f);
            ofFloat7.addUpdateListener(new hg6(this, (byte) 11));
            ofFloat7.addListener(new f98(this, (byte) 0));
            ofFloat7.setDuration(420L);
            ofFloat7.setInterpolator(a73Var);
            arrayList4.add(ofFloat7);
            animatorSet2.playTogether(arrayList4);
            animatorSet2.addListener(new f98(this, (byte) 1));
            animatorSet2.start();
            AnimatorSet animatorSet5 = new AnimatorSet();
            n98Var.S = animatorSet5;
            animatorSet5.setDuration(332L);
            if (!bm.S1() && n98Var.getContext().getResources().getConfiguration().orientation == 2) {
                if (hqa.p == 0) {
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
            animatorSet5.playTogether(ObjectAnimator.ofFloat(fd9Var5, View.TRANSLATION_X, i4 - bm.M(29.0f), f - M), ObjectAnimator.ofFloat(fd9Var5, View.TRANSLATION_Y, i7 - bm.M(29.0f), n98Var.M), ObjectAnimator.ofFloat(fd9Var5, View.SCALE_X, 0.5f, 1.0f), ObjectAnimator.ofFloat(fd9Var5, View.SCALE_Y, 0.5f, 1.0f));
            animatorSet5.setInterpolator(a73.g);
            animatorSet5.start();
        }
    }
}
