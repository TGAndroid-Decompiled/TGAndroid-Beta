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
public final class o58 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final int a;
    public final int b;
    public final uh5 c;
    public final v58 d;

    public o58(v58 v58Var, int i, int i2, uh5 uh5Var) {
        this.d = v58Var;
        this.a = i;
        this.b = i2;
        this.c = uh5Var;
    }

    @Override
    public final void onGlobalLayout() {
        float f;
        int M;
        float f2;
        b6 b6Var;
        int[] iArr;
        double d;
        View view;
        AnimatorSet animatorSet;
        float f3;
        float f4;
        float f5;
        float f6;
        long j;
        v58 v58Var = this.d;
        b6 b6Var2 = v58Var.e;
        ArrayList arrayList = v58Var.a0;
        int[] iArr2 = v58Var.i0;
        g99 g99Var = v58Var.N;
        v58Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        if (!v58Var.Q && v58Var.isAttachedToWindow()) {
            v58Var.setAlpha(1.0f);
            g99Var.getAnimatedDrawable().J(0, false, false);
            g99Var.getAnimatedDrawable().L(37);
            g99Var.d();
            v58Var.o(true);
            ul.f3(new k58(this, (byte) 0), 350L);
            AnimatorSet animatorSet2 = new AnimatorSet();
            v58Var.R = animatorSet2;
            ArrayList arrayList2 = new ArrayList();
            Point point = ul.q;
            int i = point.x;
            int i2 = point.y + ul.m;
            int i3 = this.a;
            int i4 = i - i3;
            int i5 = i4 * i4;
            int i6 = this.b;
            int i7 = i2 - i6;
            int i8 = i7 * i7;
            byte b = 0;
            int i9 = i3 * i3;
            int i10 = 1;
            int i11 = i6 * i6;
            double max = Math.max(Math.max(Math.max(Math.sqrt(i8 + i5), Math.sqrt(i8 + i9)), Math.sqrt(i9 + i11)), Math.sqrt(i11 + i5));
            arrayList.clear();
            int childCount = b6Var2.getChildCount();
            int i12 = 0;
            while (i12 < childCount) {
                View childAt = b6Var2.getChildAt(i12);
                childAt.setScaleX(0.7f);
                childAt.setScaleY(0.7f);
                childAt.setAlpha(0.0f);
                ?? obj = new Object();
                childAt.getLocationInWindow(iArr2);
                int measuredWidth = i3 - ((childAt.getMeasuredWidth() / 2) + iArr2[b]);
                int measuredHeight = i6 - ((childAt.getMeasuredHeight() / 2) + iArr2[i10]);
                obj.b = ((float) Math.sqrt((measuredHeight * measuredHeight) + (measuredWidth * measuredWidth))) - ul.M(40.0f);
                if (i12 != -1) {
                    animatorSet = new AnimatorSet();
                    Property property = View.SCALE_X;
                    b6Var = b6Var2;
                    float[] fArr = new float[i10];
                    fArr[b] = 1.0f;
                    view = childAt;
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, property, fArr);
                    Property property2 = View.SCALE_Y;
                    iArr = iArr2;
                    float[] fArr2 = new float[1];
                    fArr2[b] = 1.0f;
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, property2, fArr2);
                    Animator[] animatorArr = new Animator[2];
                    animatorArr[b] = ofFloat;
                    animatorArr[1] = ofFloat2;
                    animatorSet.playTogether(animatorArr);
                    d = max;
                    animatorSet.setDuration(140L);
                    animatorSet.setInterpolator(new DecelerateInterpolator());
                } else {
                    b6Var = b6Var2;
                    iArr = iArr2;
                    d = max;
                    view = childAt;
                    animatorSet = null;
                }
                AnimatorSet animatorSet3 = new AnimatorSet();
                obj.a = animatorSet3;
                Property property3 = View.SCALE_X;
                if (i12 == -1) {
                    f3 = 1.0f;
                    f4 = 0.9f;
                } else {
                    f3 = 1.04f;
                    f4 = 0.6f;
                }
                float[] fArr3 = new float[2];
                fArr3[b] = f4;
                fArr3[1] = f3;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(view, property3, fArr3);
                Property property4 = View.SCALE_Y;
                if (i12 == -1) {
                    f5 = 1.0f;
                    f6 = 0.9f;
                } else {
                    f5 = 1.04f;
                    f6 = 0.6f;
                }
                float[] fArr4 = new float[2];
                fArr4[b] = f6;
                fArr4[1] = f5;
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(view, property4, fArr4);
                ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(view, View.ALPHA, 0.0f, 1.0f);
                Animator[] animatorArr2 = new Animator[3];
                animatorArr2[b] = ofFloat3;
                animatorArr2[1] = ofFloat4;
                animatorArr2[2] = ofFloat5;
                animatorSet3.playTogether(animatorArr2);
                obj.a.addListener(new m58(animatorSet, b));
                AnimatorSet animatorSet4 = obj.a;
                if (i12 == -1) {
                    j = 232;
                } else {
                    j = 200;
                }
                animatorSet4.setDuration(j);
                obj.a.setInterpolator(new DecelerateInterpolator());
                arrayList.add(obj);
                i12++;
                b6Var2 = b6Var;
                iArr2 = iArr;
                max = d;
                b = 0;
                i10 = 1;
            }
            final double d2 = max;
            arrayList2.add(ObjectAnimator.ofFloat(v58Var.w, View.ALPHA, 0.0f, 1.0f));
            ValueAnimator ofFloat6 = ValueAnimator.ofFloat(0.0f, 1.0f);
            arrayList2.add(ofFloat6);
            ofFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    v58 v58Var2 = o58.this.d;
                    double animatedFraction = d2 * valueAnimator.getAnimatedFraction();
                    int i13 = 0;
                    while (true) {
                        ArrayList arrayList3 = v58Var2.a0;
                        if (i13 < arrayList3.size()) {
                            r58 r58Var = (r58) arrayList3.get(i13);
                            if (r58Var.b <= animatedFraction) {
                                r58Var.a.start();
                                arrayList3.remove(i13);
                                i13--;
                            }
                            i13++;
                        } else {
                            return;
                        }
                    }
                }
            });
            n63 n63Var = n63.h;
            animatorSet2.setInterpolator(n63Var);
            animatorSet2.setDuration(500L);
            ValueAnimator ofFloat7 = ValueAnimator.ofFloat(v58Var.b0, 1.0f);
            ofFloat7.addUpdateListener(new ud6(this, (byte) 8));
            ofFloat7.addListener(new n58(this, (byte) 0));
            ofFloat7.setDuration(420L);
            ofFloat7.setInterpolator(n63Var);
            arrayList2.add(ofFloat7);
            animatorSet2.playTogether(arrayList2);
            animatorSet2.addListener(new n58(this, (byte) 1));
            animatorSet2.start();
            AnimatorSet animatorSet5 = new AnimatorSet();
            v58Var.S = animatorSet5;
            animatorSet5.setDuration(332L);
            if (!ul.Q1() && v58Var.getContext().getResources().getConfiguration().orientation == 2) {
                if (fma.q == 0) {
                    f2 = i / 2.0f;
                } else {
                    f2 = i;
                }
                f = f2 / 2.0f;
                M = ul.M(30.0f);
            } else {
                f = i / 2.0f;
                M = ul.M(29.0f);
            }
            animatorSet5.playTogether(ObjectAnimator.ofFloat(g99Var, View.TRANSLATION_X, i3 - ul.M(29.0f), f - M), ObjectAnimator.ofFloat(g99Var, View.TRANSLATION_Y, i6 - ul.M(29.0f), v58Var.M), ObjectAnimator.ofFloat(g99Var, View.SCALE_X, 0.5f, 1.0f), ObjectAnimator.ofFloat(g99Var, View.SCALE_Y, 0.5f, 1.0f));
            animatorSet5.setInterpolator(n63.g);
            animatorSet5.start();
        }
    }
}
