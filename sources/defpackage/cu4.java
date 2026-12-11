package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class cu4 extends ViewGroup {
    public AnimatorSet a;
    public boolean b;
    public final ArrayList c;
    public li5 d;
    public final ArrayList e;
    public int f;
    public int h;
    public int n;
    public final du4 r;

    public cu4(du4 du4Var, Context context) {
        super(context);
        this.r = du4Var;
        this.c = new ArrayList();
        this.e = new ArrayList();
        this.f = -1;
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
        int E;
        byte b;
        int i3;
        byte b2;
        int childCount = getChildCount();
        int size = View.MeasureSpec.getSize(i);
        int M = size - am.M(26.0f);
        int M2 = am.M(10.0f);
        int M3 = am.M(10.0f);
        byte b3 = 0;
        if (!this.b) {
            this.n = 0;
        }
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            arrayList = this.c;
            if (i4 >= childCount) {
                break;
            }
            View childAt = getChildAt(i4);
            if (!(childAt instanceof li5)) {
                b2 = b3;
            } else {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(am.M(32.0f), 1073741824));
                ArrayList arrayList2 = this.e;
                boolean contains = arrayList2.contains(childAt);
                if (!contains) {
                    b2 = b3;
                    if (childAt.getMeasuredWidth() + i5 > M) {
                        M2 = gp9.w(8.0f, childAt.getMeasuredHeight(), M2);
                        i5 = b2;
                    }
                } else {
                    b2 = b3;
                }
                if (childAt.getMeasuredWidth() + i6 > M) {
                    M3 = gp9.w(8.0f, childAt.getMeasuredHeight(), M3);
                    i6 = b2;
                }
                int M4 = am.M(13.0f) + i5;
                if (!this.b) {
                    if (contains) {
                        childAt.setTranslationX(am.M(13.0f) + i6);
                        childAt.setTranslationY(M3);
                    } else if (!arrayList2.isEmpty()) {
                        float f = M4;
                        if (childAt.getTranslationX() != f) {
                            float[] fArr = new float[1];
                            fArr[b2] = f;
                            arrayList.add(ObjectAnimator.ofFloat(childAt, View.TRANSLATION_X, fArr));
                        }
                        float f2 = M2;
                        if (childAt.getTranslationY() != f2) {
                            float[] fArr2 = new float[1];
                            fArr2[b2] = f2;
                            arrayList.add(ObjectAnimator.ofFloat(childAt, View.TRANSLATION_Y, fArr2));
                        }
                        this.n = Math.max(this.n, M2);
                    } else {
                        childAt.setTranslationX(M4);
                        childAt.setTranslationY(M2);
                        this.n = Math.max(this.n, M2);
                    }
                }
                if (!contains) {
                    i5 = gp9.w(9.0f, childAt.getMeasuredWidth(), i5);
                }
                i6 = gp9.w(9.0f, childAt.getMeasuredWidth(), i6);
            }
            i4++;
            b3 = b2;
        }
        byte b4 = b3;
        if (am.R1()) {
            E = am.M(372.0f) / 3;
        } else {
            Point point = am.q;
            E = zr8.E(158.0f, Math.min(point.x, point.y), 3);
        }
        if (M - i5 < E) {
            M2 += am.M(40.0f);
        }
        if (M - i6 < E) {
            M3 += am.M(40.0f);
        }
        boolean z = this.b;
        du4 du4Var = this.r;
        if (!z) {
            int M5 = am.M(42.0f) + M3;
            du4Var.n = M2;
            if (this.a != null) {
                this.h = am.M(42.0f) + M2;
                this.a.playTogether(arrayList);
                b = b4;
                this.a.addListener(new bu4(this, b));
                this.f = ru7.f(du4Var.a).p(null, this.f, true);
                this.a.start();
                this.b = true;
            } else {
                b = b4;
                this.h = M5;
            }
        } else {
            b = b4;
        }
        int i7 = this.n;
        if (i7 > 0) {
            i3 = am.M(40.0f) + i7;
        } else {
            i3 = b;
        }
        du4Var.e = i3;
        setMeasuredDimension(size, this.h);
        au4 au4Var = du4Var.f;
        if (au4Var != null) {
            au4Var.a(du4Var.e);
        }
    }
}
