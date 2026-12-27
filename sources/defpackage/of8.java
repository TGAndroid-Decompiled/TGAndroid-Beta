package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Point;
import android.util.Property;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.DecelerateInterpolator;
import java.util.ArrayList;
public final class of8 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final int a;
    public final int b;
    public final hc6 c;
    public final vf8 d;

    public of8(vf8 vf8Var, int i, int i2, hc6 hc6Var) {
        this.d = vf8Var;
        this.a = i;
        this.b = i2;
        this.c = hc6Var;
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
        vf8 vf8Var = this.d;
        b6 b6Var2 = vf8Var.e;
        ArrayList arrayList = vf8Var.d0;
        int[] iArr2 = vf8Var.l0;
        tj9 tj9Var = vf8Var.Q;
        vf8Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        if (!vf8Var.T && vf8Var.isAttachedToWindow()) {
            vf8Var.setAlpha(1.0f);
            tj9Var.getAnimatedDrawable().J(0, false, false);
            tj9Var.getAnimatedDrawable().L(37);
            tj9Var.d();
            vf8Var.o(true);
            an.i3(new s28(this, (byte) 12), 350L);
            AnimatorSet animatorSet2 = new AnimatorSet();
            vf8Var.U = animatorSet2;
            ArrayList arrayList2 = new ArrayList();
            Point point = an.q;
            int i = point.x;
            int i2 = point.y + an.m;
            int i3 = this.a;
            int i4 = i - i3;
            int i5 = i4 * i4;
            int i6 = this.b;
            int i7 = i2 - i6;
            int i8 = i7 * i7;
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
                int measuredWidth = i3 - ((childAt.getMeasuredWidth() / 2) + iArr2[0]);
                int measuredHeight = i6 - ((childAt.getMeasuredHeight() / 2) + iArr2[i10]);
                obj.b = ((float) Math.sqrt((measuredHeight * measuredHeight) + (measuredWidth * measuredWidth))) - an.M(40.0f);
                if (i12 != -1) {
                    animatorSet = new AnimatorSet();
                    Property property = View.SCALE_X;
                    b6Var = b6Var2;
                    float[] fArr = new float[i10];
                    fArr[0] = 1.0f;
                    view = childAt;
                    iArr = iArr2;
                    animatorSet.playTogether(ObjectAnimator.ofFloat(view, property, fArr), ObjectAnimator.ofFloat(view, View.SCALE_Y, 1.0f));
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
                Property property2 = View.SCALE_X;
                if (i12 == -1) {
                    f3 = 1.0f;
                    f4 = 0.9f;
                } else {
                    f3 = 1.04f;
                    f4 = 0.6f;
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, property2, f4, f3);
                Property property3 = View.SCALE_Y;
                if (i12 == -1) {
                    f5 = 1.0f;
                    f6 = 0.9f;
                } else {
                    f5 = 1.04f;
                    f6 = 0.6f;
                }
                animatorSet3.playTogether(ofFloat, ObjectAnimator.ofFloat(view, property3, f6, f5), ObjectAnimator.ofFloat(view, View.ALPHA, 0.0f, 1.0f));
                obj.a.addListener(new j58(animatorSet, (byte) 5));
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
                i10 = 1;
            }
            final double d2 = max;
            arrayList2.add(ObjectAnimator.ofFloat(vf8Var.w, View.ALPHA, 0.0f, 1.0f));
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            arrayList2.add(ofFloat2);
            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    vf8 vf8Var2 = of8.this.d;
                    double animatedFraction = d2 * valueAnimator.getAnimatedFraction();
                    int i13 = 0;
                    while (true) {
                        ArrayList arrayList3 = vf8Var2.d0;
                        if (i13 < arrayList3.size()) {
                            rf8 rf8Var = (rf8) arrayList3.get(i13);
                            if (rf8Var.b <= animatedFraction) {
                                rf8Var.a.start();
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
            d93 d93Var = d93.h;
            animatorSet2.setInterpolator(d93Var);
            animatorSet2.setDuration(500L);
            ValueAnimator ofFloat3 = ValueAnimator.ofFloat(vf8Var.e0, 1.0f);
            ofFloat3.addUpdateListener(new lg6(this, (byte) 14));
            ofFloat3.addListener(new nf8(this, (byte) 0));
            ofFloat3.setDuration(420L);
            ofFloat3.setInterpolator(d93Var);
            arrayList2.add(ofFloat3);
            animatorSet2.playTogether(arrayList2);
            animatorSet2.addListener(new nf8(this, (byte) 1));
            animatorSet2.start();
            AnimatorSet animatorSet5 = new AnimatorSet();
            vf8Var.V = animatorSet5;
            animatorSet5.setDuration(332L);
            if (!an.S1() && vf8Var.getContext().getResources().getConfiguration().orientation == 2) {
                if (pxa.p == 0) {
                    f2 = i / 2.0f;
                } else {
                    f2 = i;
                }
                f = f2 / 2.0f;
                M = an.M(30.0f);
            } else {
                f = i / 2.0f;
                M = an.M(29.0f);
            }
            animatorSet5.playTogether(ObjectAnimator.ofFloat(tj9Var, View.TRANSLATION_X, i3 - an.M(29.0f), f - M), ObjectAnimator.ofFloat(tj9Var, View.TRANSLATION_Y, i6 - an.M(29.0f), vf8Var.P), ObjectAnimator.ofFloat(tj9Var, View.SCALE_X, 0.5f, 1.0f), ObjectAnimator.ofFloat(tj9Var, View.SCALE_Y, 0.5f, 1.0f));
            animatorSet5.setInterpolator(d93.g);
            animatorSet5.start();
        }
    }
}
