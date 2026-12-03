package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class nt4 extends ViewGroup {
    public AnimatorSet a;
    public boolean b;
    public final ArrayList c;
    public vg5 d;
    public final ArrayList e;
    public int f;
    public int h;
    public int n;
    public final ot4 r;

    public nt4(ot4 ot4Var, Context context) {
        super(context);
        this.r = ot4Var;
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
        int D;
        byte b;
        int i3;
        byte b2;
        int childCount = getChildCount();
        int size = View.MeasureSpec.getSize(i);
        int M = size - pl.M(26.0f);
        int M2 = pl.M(10.0f);
        int M3 = pl.M(10.0f);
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
            if (!(childAt instanceof vg5)) {
                b2 = b3;
            } else {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pl.M(32.0f), 1073741824));
                ArrayList arrayList2 = this.e;
                boolean contains = arrayList2.contains(childAt);
                if (!contains) {
                    b2 = b3;
                    if (childAt.getMeasuredWidth() + i5 > M) {
                        M2 = ep9.v(8.0f, childAt.getMeasuredHeight(), M2);
                        i5 = b2;
                    }
                } else {
                    b2 = b3;
                }
                if (childAt.getMeasuredWidth() + i6 > M) {
                    M3 = ep9.v(8.0f, childAt.getMeasuredHeight(), M3);
                    i6 = b2;
                }
                int M4 = pl.M(13.0f) + i5;
                if (!this.b) {
                    if (contains) {
                        childAt.setTranslationX(pl.M(13.0f) + i6);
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
                    i5 = ep9.v(9.0f, childAt.getMeasuredWidth(), i5);
                }
                i6 = ep9.v(9.0f, childAt.getMeasuredWidth(), i6);
            }
            i4++;
            b3 = b2;
        }
        byte b4 = b3;
        if (pl.Q1()) {
            D = pl.M(372.0f) / 3;
        } else {
            Point point = pl.q;
            D = op8.D(158.0f, Math.min(point.x, point.y), 3);
        }
        if (M - i5 < D) {
            M2 += pl.M(40.0f);
        }
        if (M - i6 < D) {
            M3 += pl.M(40.0f);
        }
        boolean z = this.b;
        ot4 ot4Var = this.r;
        if (!z) {
            int M5 = pl.M(42.0f) + M3;
            ot4Var.n = M2;
            if (this.a != null) {
                this.h = pl.M(42.0f) + M2;
                this.a.playTogether(arrayList);
                b = b4;
                this.a.addListener(new mt4(this, b));
                this.f = es7.f(ot4Var.a).p(null, this.f, true);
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
            i3 = pl.M(40.0f) + i7;
        } else {
            i3 = b;
        }
        ot4Var.e = i3;
        setMeasuredDimension(size, this.h);
        lt4 lt4Var = ot4Var.f;
        if (lt4Var != null) {
            lt4Var.a(ot4Var.e);
        }
    }
}
