package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class nv5 extends ViewGroup {
    public boolean a;
    public final ArrayList b;
    public bf5 c;
    public boolean d;
    public final ov5 e;

    public nv5(ov5 ov5Var, Context context) {
        super(context);
        this.e = ov5Var;
        this.b = new ArrayList();
    }

    public final void a(bf5 bf5Var, boolean z) {
        this.d = true;
        ov5 ov5Var = this.e;
        ov5Var.Z1.k(bf5Var.getUid(), bf5Var);
        AnimatorSet animatorSet = ov5Var.X1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            ov5Var.X1.cancel();
        }
        this.a = false;
        if (z) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            ov5Var.X1 = animatorSet2;
            animatorSet2.addListener(new mv5(this, (byte) 1));
            ov5Var.X1.setDuration(150L);
            ov5Var.X1.setInterpolator(v43.f);
            ArrayList arrayList = this.b;
            arrayList.clear();
            arrayList.add(ObjectAnimator.ofFloat(bf5Var, View.SCALE_X, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(bf5Var, View.SCALE_Y, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(bf5Var, View.ALPHA, 0.0f, 1.0f));
        }
        addView(bf5Var);
    }

    public final void b(bf5 bf5Var) {
        this.d = false;
        ov5 ov5Var = this.e;
        ov5Var.Z1.l(bf5Var.getUid());
        bf5Var.setOnClickListener(null);
        AnimatorSet animatorSet = ov5Var.X1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            ov5Var.X1.cancel();
        }
        this.a = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        ov5Var.X1 = animatorSet2;
        animatorSet2.addListener(new v5(this, bf5Var, (byte) 27));
        ov5Var.X1.setDuration(150L);
        this.c = bf5Var;
        ArrayList arrayList = this.b;
        arrayList.clear();
        arrayList.add(ObjectAnimator.ofFloat(this.c, View.SCALE_X, 1.0f, 0.01f));
        arrayList.add(ObjectAnimator.ofFloat(this.c, View.SCALE_Y, 1.0f, 0.01f));
        arrayList.add(ObjectAnimator.ofFloat(this.c, View.ALPHA, 1.0f, 0.0f));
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
        int d;
        int i3;
        ub9 L;
        AnimatorSet animatorSet;
        yc ycVar;
        int i4;
        ov5 ov5Var = this.e;
        yc ycVar2 = ov5Var.P1;
        yz9 yz9Var = ov5Var.n1;
        int childCount = getChildCount();
        int size = View.MeasureSpec.getSize(i);
        int M = size - hl.M(26.0f);
        int M2 = hl.M(10.0f);
        int M3 = hl.M(10.0f);
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            arrayList = this.b;
            if (i5 >= childCount) {
                break;
            }
            View childAt = getChildAt(i5);
            if (!(childAt instanceof bf5)) {
                ycVar = ycVar2;
            } else {
                ycVar = ycVar2;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(hl.M(32.0f), 1073741824));
                if (childAt != this.c && childAt.getMeasuredWidth() + i6 > M) {
                    M2 = jl9.v(8.0f, childAt.getMeasuredHeight(), M2);
                    i6 = 0;
                }
                if (childAt.getMeasuredWidth() + i7 > M) {
                    M3 = jl9.v(8.0f, childAt.getMeasuredHeight(), M3);
                    i7 = 0;
                }
                int M4 = hl.M(13.0f) + i6;
                if (!this.a) {
                    bf5 bf5Var = this.c;
                    if (childAt == bf5Var) {
                        childAt.setTranslationX(hl.M(13.0f) + i7);
                        childAt.setTranslationY(M3);
                    } else if (bf5Var != null) {
                        float f = M4;
                        if (childAt.getTranslationX() != f) {
                            i4 = 1;
                            arrayList.add(ObjectAnimator.ofFloat(childAt, View.TRANSLATION_X, f));
                        } else {
                            i4 = 1;
                        }
                        float f2 = M2;
                        if (childAt.getTranslationY() != f2) {
                            float[] fArr = new float[i4];
                            fArr[0] = f2;
                            arrayList.add(ObjectAnimator.ofFloat(childAt, View.TRANSLATION_Y, fArr));
                        }
                    } else {
                        childAt.setTranslationX(M4);
                        childAt.setTranslationY(M2);
                    }
                }
                if (childAt != this.c) {
                    i6 = jl9.v(9.0f, childAt.getMeasuredWidth(), i6);
                }
                i7 = jl9.v(9.0f, childAt.getMeasuredWidth(), i7);
            }
            i5++;
            ycVar2 = ycVar;
        }
        yc ycVar3 = ycVar2;
        int M5 = hl.M(42.0f) + M3;
        final int M6 = hl.M(42.0f) + M2;
        if (ov5Var.g2 != null) {
            if (ov5Var.a2) {
                d = Math.min(ov5Var.m2, M6);
            } else {
                d = 0;
            }
        } else {
            d = b00.d(52.0f, Math.min(ov5Var.m2, M6), 0);
        }
        int i8 = ov5Var.o2;
        if (ov5Var.g2 == null && ov5Var.Z1.m() > 0) {
            i3 = hl.M(56.0f);
        } else {
            i3 = 0;
        }
        ov5Var.o2 = i3;
        if (d != ov5Var.i2 || i8 != i3) {
            ov5Var.i2 = d;
            if (yz9Var.getAdapter() != null && yz9Var.getAdapter().b() > 0 && (L = yz9Var.L(0)) != null) {
                yz9Var.getAdapter().g(0);
                ov5Var.L1.g1(0, L.a.getTop() - yz9Var.getPaddingTop());
                if (yz9Var.getItemAnimator() != null) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new ce0(this, (byte) 6));
                    ofFloat.setDuration(yz9Var.getItemAnimator().i()).start();
                }
            }
        }
        int min = Math.min(ov5Var.m2, M6);
        int i9 = ov5Var.e2;
        if (i9 != min) {
            ValueAnimator ofInt = ValueAnimator.ofInt(i9, min);
            ofInt.addUpdateListener(new gi4(this, (byte) 14));
            arrayList.add(ofInt);
        }
        if (this.d) {
            if (M6 > ov5Var.m2) {
                hl.d3(new Runnable(this) {
                    public final nv5 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        int i10 = M6;
                        nv5 nv5Var = this.b;
                        switch (b) {
                            case 0:
                                ov5 ov5Var2 = nv5Var.e;
                                ov5Var2.P1.smoothScrollTo(0, i10 - ov5Var2.m2);
                                return;
                            default:
                                ov5 ov5Var3 = nv5Var.e;
                                ov5Var3.P1.smoothScrollTo(0, i10 - ov5Var3.m2);
                                return;
                        }
                    }
                });
            }
        } else if (ycVar3.getMeasuredHeight() + ycVar3.getScrollY() > M6) {
            hl.d3(new Runnable(this) {
                public final nv5 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    int i10 = M6;
                    nv5 nv5Var = this.b;
                    switch (b) {
                        case 0:
                            ov5 ov5Var2 = nv5Var.e;
                            ov5Var2.P1.smoothScrollTo(0, i10 - ov5Var2.m2);
                            return;
                        default:
                            ov5 ov5Var3 = nv5Var.e;
                            ov5Var3.P1.smoothScrollTo(0, i10 - ov5Var3.m2);
                            return;
                    }
                }
            });
        }
        if (!this.a && (animatorSet = ov5Var.X1) != null) {
            animatorSet.playTogether(arrayList);
            ov5Var.X1.addListener(new mv5(this, (byte) 0));
            ov5Var.X1.start();
            this.a = true;
        }
        if (ov5Var.X1 == null) {
            ov5Var.e2 = min;
            ov5Var.b.invalidate();
        }
        setMeasuredDimension(size, Math.max(M6, M5));
        yz9Var.setTranslationY(0.0f);
    }
}
