package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class tz5 extends ViewGroup {
    public boolean a;
    public final ArrayList b;
    public gj5 c;
    public boolean d;
    public final uz5 e;

    public tz5(uz5 uz5Var, Context context) {
        super(context);
        this.e = uz5Var;
        this.b = new ArrayList();
    }

    public final void a(gj5 gj5Var, boolean z) {
        this.d = true;
        uz5 uz5Var = this.e;
        uz5Var.V1.k(gj5Var.getUid(), gj5Var);
        AnimatorSet animatorSet = uz5Var.T1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            uz5Var.T1.cancel();
        }
        this.a = false;
        if (z) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            uz5Var.T1 = animatorSet2;
            animatorSet2.addListener(new sz5(this, (byte) 1));
            uz5Var.T1.setDuration(150L);
            uz5Var.T1.setInterpolator(f73.f);
            ArrayList arrayList = this.b;
            arrayList.clear();
            arrayList.add(ObjectAnimator.ofFloat(gj5Var, View.SCALE_X, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(gj5Var, View.SCALE_Y, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(gj5Var, View.ALPHA, 0.0f, 1.0f));
        }
        addView(gj5Var);
    }

    public final void b(gj5 gj5Var) {
        this.d = false;
        uz5 uz5Var = this.e;
        uz5Var.V1.l(gj5Var.getUid());
        gj5Var.setOnClickListener(null);
        AnimatorSet animatorSet = uz5Var.T1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            uz5Var.T1.cancel();
        }
        this.a = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        uz5Var.T1 = animatorSet2;
        animatorSet2.addListener(new v5(this, gj5Var, (byte) 29));
        uz5Var.T1.setDuration(150L);
        this.c = gj5Var;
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
        bh9 M;
        AnimatorSet animatorSet;
        jd jdVar;
        int i4;
        uz5 uz5Var = this.e;
        jd jdVar2 = uz5Var.L1;
        tc9 tc9Var = uz5Var.j1;
        int childCount = getChildCount();
        int size = View.MeasureSpec.getSize(i);
        int M2 = size - bm.M(26.0f);
        int M3 = bm.M(10.0f);
        int M4 = bm.M(10.0f);
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            arrayList = this.b;
            if (i5 >= childCount) {
                break;
            }
            View childAt = getChildAt(i5);
            if (!(childAt instanceof gj5)) {
                jdVar = jdVar2;
            } else {
                jdVar = jdVar2;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(32.0f), 1073741824));
                if (childAt != this.c && childAt.getMeasuredWidth() + i6 > M2) {
                    M3 = ms9.v(8.0f, childAt.getMeasuredHeight(), M3);
                    i6 = 0;
                }
                if (childAt.getMeasuredWidth() + i7 > M2) {
                    M4 = ms9.v(8.0f, childAt.getMeasuredHeight(), M4);
                    i7 = 0;
                }
                int M5 = bm.M(13.0f) + i6;
                if (!this.a) {
                    gj5 gj5Var = this.c;
                    if (childAt == gj5Var) {
                        childAt.setTranslationX(bm.M(13.0f) + i7);
                        childAt.setTranslationY(M4);
                    } else if (gj5Var != null) {
                        float f = M5;
                        if (childAt.getTranslationX() != f) {
                            i4 = 1;
                            arrayList.add(ObjectAnimator.ofFloat(childAt, View.TRANSLATION_X, f));
                        } else {
                            i4 = 1;
                        }
                        float f2 = M3;
                        if (childAt.getTranslationY() != f2) {
                            float[] fArr = new float[i4];
                            fArr[0] = f2;
                            arrayList.add(ObjectAnimator.ofFloat(childAt, View.TRANSLATION_Y, fArr));
                        }
                    } else {
                        childAt.setTranslationX(M5);
                        childAt.setTranslationY(M3);
                    }
                }
                if (childAt != this.c) {
                    i6 = ms9.v(9.0f, childAt.getMeasuredWidth(), i6);
                }
                i7 = ms9.v(9.0f, childAt.getMeasuredWidth(), i7);
            }
            i5++;
            jdVar2 = jdVar;
        }
        jd jdVar3 = jdVar2;
        int M6 = bm.M(42.0f) + M4;
        final int M7 = bm.M(42.0f) + M3;
        if (uz5Var.c2 != null) {
            if (uz5Var.W1) {
                d = Math.min(uz5Var.i2, M7);
            } else {
                d = 0;
            }
        } else {
            d = o40.d(52.0f, Math.min(uz5Var.i2, M7), 0);
        }
        int i8 = uz5Var.k2;
        if (uz5Var.c2 == null && uz5Var.V1.m() > 0) {
            i3 = bm.M(56.0f);
        } else {
            i3 = 0;
        }
        uz5Var.k2 = i3;
        if (d != uz5Var.e2 || i8 != i3) {
            uz5Var.e2 = d;
            if (tc9Var.getAdapter() != null && tc9Var.getAdapter().b() > 0 && (M = tc9Var.M(0)) != null) {
                tc9Var.getAdapter().g(0);
                uz5Var.H1.g1(0, M.a.getTop() - tc9Var.getPaddingTop());
                if (tc9Var.getItemAnimator() != null) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new lf0(this, (byte) 6));
                    ofFloat.setDuration(tc9Var.getItemAnimator().i()).start();
                }
            }
        }
        int min = Math.min(uz5Var.i2, M7);
        int i9 = uz5Var.a2;
        if (i9 != min) {
            ValueAnimator ofInt = ValueAnimator.ofInt(i9, min);
            ofInt.addUpdateListener(new kd4(this, (byte) 23));
            arrayList.add(ofInt);
        }
        if (this.d) {
            if (M7 > uz5Var.i2) {
                bm.f3(new Runnable(this) {
                    public final tz5 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        int i10 = M7;
                        tz5 tz5Var = this.b;
                        switch (b) {
                            case 0:
                                uz5 uz5Var2 = tz5Var.e;
                                uz5Var2.L1.smoothScrollTo(0, i10 - uz5Var2.i2);
                                return;
                            default:
                                uz5 uz5Var3 = tz5Var.e;
                                uz5Var3.L1.smoothScrollTo(0, i10 - uz5Var3.i2);
                                return;
                        }
                    }
                });
            }
        } else if (jdVar3.getMeasuredHeight() + jdVar3.getScrollY() > M7) {
            bm.f3(new Runnable(this) {
                public final tz5 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    int i10 = M7;
                    tz5 tz5Var = this.b;
                    switch (b) {
                        case 0:
                            uz5 uz5Var2 = tz5Var.e;
                            uz5Var2.L1.smoothScrollTo(0, i10 - uz5Var2.i2);
                            return;
                        default:
                            uz5 uz5Var3 = tz5Var.e;
                            uz5Var3.L1.smoothScrollTo(0, i10 - uz5Var3.i2);
                            return;
                    }
                }
            });
        }
        if (!this.a && (animatorSet = uz5Var.T1) != null) {
            animatorSet.playTogether(arrayList);
            uz5Var.T1.addListener(new sz5(this, (byte) 0));
            uz5Var.T1.start();
            this.a = true;
        }
        if (uz5Var.T1 == null) {
            uz5Var.a2 = min;
            uz5Var.b.invalidate();
        }
        setMeasuredDimension(size, Math.max(M7, M6));
        tc9Var.setTranslationY(0.0f);
    }
}
