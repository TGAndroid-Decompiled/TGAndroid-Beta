package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class c56 extends ViewGroup {
    public AnimatorSet a;
    public boolean b;
    public final ArrayList c;
    public hp5 d;
    public int e;
    public final d56 f;

    public c56(d56 d56Var, Context context) {
        super(context);
        this.f = d56Var;
        this.c = new ArrayList();
    }

    public final void a(hp5 hp5Var) {
        d56 d56Var = this.f;
        d56Var.H.remove(hp5Var.getKey());
        d56Var.I.remove(hp5Var);
        hp5Var.setOnClickListener(null);
        AnimatorSet animatorSet = this.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.a.setupEndValues();
            this.a.cancel();
        }
        this.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.a = animatorSet2;
        animatorSet2.addListener(new v5(this, hp5Var, (byte) 28));
        this.a.setInterpolator(k93.h);
        this.a.setDuration(320L);
        this.d = hp5Var;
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
        int M = cn.M(8.0f);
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
            if (childAt instanceof hp5) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i4, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cn.M(28.0f), 1073741824));
                if (childAt != this.d && childAt.getMeasuredWidth() + i9 > i4) {
                    i6 += cn.M(34.0f);
                    i9 = 0;
                }
                if (childAt.getMeasuredWidth() + i10 > i4) {
                    i5 += cn.M(34.0f);
                    i10 = 0;
                }
                int i11 = M + i9;
                if (!this.b) {
                    hp5 hp5Var = this.d;
                    if (childAt == hp5Var) {
                        childAt.setTranslationX(M + i10);
                        childAt.setTranslationY(i5);
                    } else if (hp5Var != null) {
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
                    int v = hd9.v(6.0f, childAt.getMeasuredWidth(), i9);
                    i8 = Math.max(i8, i6);
                    i9 = v;
                }
                i10 = hd9.v(6.0f, childAt.getMeasuredWidth(), i10);
            }
            i7++;
        }
        int v2 = hd9.v(28.0f, i8, M);
        if (!this.b) {
            AnimatorSet animatorSet = this.a;
            if (animatorSet != null) {
                this.e = v2;
                animatorSet.playTogether(arrayList);
                this.a.start();
                this.b = true;
            } else {
                this.e = Math.max(v2, cn.M(28.0f) + i5 + M);
            }
        }
        d56 d56Var = this.f;
        gg4 gg4Var = d56Var.a;
        if (d56Var.I.isEmpty()) {
            min = 0.0f;
        } else {
            min = Math.min(v2, d56Var.x);
        }
        gg4Var.a(min);
        setMeasuredDimension(size, this.e);
    }
}
