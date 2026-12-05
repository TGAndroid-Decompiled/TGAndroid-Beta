package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class lw5 extends ViewGroup {
    public AnimatorSet a;
    public boolean b;
    public final ArrayList c;
    public ch5 d;
    public int e;
    public final mw5 f;

    public lw5(mw5 mw5Var, Context context) {
        super(context);
        this.f = mw5Var;
        this.c = new ArrayList();
    }

    public final void a(ch5 ch5Var) {
        mw5 mw5Var = this.f;
        mw5Var.E.remove(ch5Var.getKey());
        mw5Var.F.remove(ch5Var);
        ch5Var.setOnClickListener(null);
        AnimatorSet animatorSet = this.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.a.setupEndValues();
            this.a.cancel();
        }
        this.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.a = animatorSet2;
        animatorSet2.addListener(new v5(this, ch5Var, (byte) 26));
        this.a.setInterpolator(j63.h);
        this.a.setDuration(320L);
        this.d = ch5Var;
        ArrayList arrayList = this.c;
        arrayList.clear();
        arrayList.add(ObjectAnimator.ofFloat(this.d, View.SCALE_X, 1.0f, 0.75f));
        arrayList.add(ObjectAnimator.ofFloat(this.d, View.SCALE_Y, 1.0f, 0.75f));
        arrayList.add(ObjectAnimator.ofFloat(this.d, View.ALPHA, 1.0f, 0.0f));
        requestLayout();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            childAt.layout(0, 0, childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ArrayList arrayList;
        float min;
        int i3;
        int childCount = getChildCount();
        int size = View.MeasureSpec.getSize(i);
        int M = pl.M(8.0f);
        int i4 = size - (M << 1);
        int i5 = M;
        int i6 = i5;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        while (true) {
            arrayList = this.c;
            if (i7 >= childCount) {
                break;
            }
            View childAt = getChildAt(i7);
            if (childAt instanceof ch5) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i4, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pl.M(28.0f), 1073741824));
                if (childAt != this.d && childAt.getMeasuredWidth() + i9 > i4) {
                    i6 += pl.M(34.0f);
                    i9 = 0;
                }
                if (childAt.getMeasuredWidth() + i10 > i4) {
                    i5 += pl.M(34.0f);
                    i10 = 0;
                }
                int i11 = M + i9;
                if (!this.b) {
                    ch5 ch5Var = this.d;
                    if (childAt == ch5Var) {
                        childAt.setTranslationX(M + i10);
                        childAt.setTranslationY(i5);
                    } else if (ch5Var != null) {
                        float f = i11;
                        if (childAt.getTranslationX() != f) {
                            i3 = 1;
                            arrayList.add(ObjectAnimator.ofFloat(childAt, View.TRANSLATION_X, f));
                        } else {
                            i3 = 1;
                        }
                        float f2 = i6;
                        if (childAt.getTranslationY() != f2) {
                            float[] fArr = new float[i3];
                            fArr[0] = f2;
                            arrayList.add(ObjectAnimator.ofFloat(childAt, View.TRANSLATION_Y, fArr));
                        }
                    } else {
                        childAt.setTranslationX(i11);
                        childAt.setTranslationY(i6);
                    }
                }
                if (childAt != this.d) {
                    int v = io9.v(6.0f, childAt.getMeasuredWidth(), i9);
                    i8 = Math.max(i8, i6);
                    i9 = v;
                }
                i10 = io9.v(6.0f, childAt.getMeasuredWidth(), i10);
            }
            i7++;
        }
        int v2 = io9.v(28.0f, i8, M);
        if (!this.b) {
            AnimatorSet animatorSet = this.a;
            if (animatorSet != null) {
                this.e = v2;
                animatorSet.playTogether(arrayList);
                this.a.start();
                this.b = true;
            } else {
                this.e = Math.max(v2, pl.M(28.0f) + i5 + M);
            }
        }
        mw5 mw5Var = this.f;
        ta4 ta4Var = mw5Var.a;
        if (mw5Var.F.isEmpty()) {
            min = 0.0f;
        } else {
            min = Math.min(v2, mw5Var.x);
        }
        ta4Var.a(min);
        setMeasuredDimension(size, this.e);
    }
}
