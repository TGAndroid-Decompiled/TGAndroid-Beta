package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class ku5 extends ViewGroup {
    public boolean a;
    public final ArrayList b;
    public xd5 c;
    public boolean d;
    public final lu5 e;

    public ku5(lu5 lu5Var, Context context) {
        super(context);
        this.e = lu5Var;
        this.b = new ArrayList();
    }

    public final void a(xd5 xd5Var, boolean z) {
        this.d = true;
        lu5 lu5Var = this.e;
        lu5Var.Z1.k(xd5Var.getUid(), xd5Var);
        AnimatorSet animatorSet = lu5Var.X1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            lu5Var.X1.cancel();
        }
        this.a = false;
        if (z) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            lu5Var.X1 = animatorSet2;
            animatorSet2.addListener(new ju5(this, (byte) 1));
            lu5Var.X1.setDuration(150L);
            lu5Var.X1.setInterpolator(t43.f);
            ArrayList arrayList = this.b;
            arrayList.clear();
            arrayList.add(ObjectAnimator.ofFloat(xd5Var, View.SCALE_X, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(xd5Var, View.SCALE_Y, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(xd5Var, View.ALPHA, 0.0f, 1.0f));
        }
        addView(xd5Var);
    }

    public final void b(xd5 xd5Var) {
        this.d = false;
        lu5 lu5Var = this.e;
        lu5Var.Z1.l(xd5Var.getUid());
        xd5Var.setOnClickListener(null);
        AnimatorSet animatorSet = lu5Var.X1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            lu5Var.X1.cancel();
        }
        this.a = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        lu5Var.X1 = animatorSet2;
        animatorSet2.addListener(new v5(this, xd5Var, (byte) 27));
        lu5Var.X1.setDuration(150L);
        this.c = xd5Var;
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
        na9 L;
        AnimatorSet animatorSet;
        xc xcVar;
        int i4;
        lu5 lu5Var = this.e;
        xc xcVar2 = lu5Var.P1;
        ry9 ry9Var = lu5Var.n1;
        int childCount = getChildCount();
        int size = View.MeasureSpec.getSize(i);
        int M = size - gl.M(26.0f);
        int M2 = gl.M(10.0f);
        int M3 = gl.M(10.0f);
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            arrayList = this.b;
            if (i5 >= childCount) {
                break;
            }
            View childAt = getChildAt(i5);
            if (!(childAt instanceof xd5)) {
                xcVar = xcVar2;
            } else {
                xcVar = xcVar2;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(32.0f), 1073741824));
                if (childAt != this.c && childAt.getMeasuredWidth() + i6 > M) {
                    M2 = ck9.w(8.0f, childAt.getMeasuredHeight(), M2);
                    i6 = 0;
                }
                if (childAt.getMeasuredWidth() + i7 > M) {
                    M3 = ck9.w(8.0f, childAt.getMeasuredHeight(), M3);
                    i7 = 0;
                }
                int M4 = gl.M(13.0f) + i6;
                if (!this.a) {
                    xd5 xd5Var = this.c;
                    if (childAt == xd5Var) {
                        childAt.setTranslationX(gl.M(13.0f) + i7);
                        childAt.setTranslationY(M3);
                    } else if (xd5Var != null) {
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
                    i6 = ck9.w(9.0f, childAt.getMeasuredWidth(), i6);
                }
                i7 = ck9.w(9.0f, childAt.getMeasuredWidth(), i7);
            }
            i5++;
            xcVar2 = xcVar;
        }
        xc xcVar3 = xcVar2;
        int M5 = gl.M(42.0f) + M3;
        final int M6 = gl.M(42.0f) + M2;
        if (lu5Var.g2 != null) {
            if (lu5Var.a2) {
                d = Math.min(lu5Var.m2, M6);
            } else {
                d = 0;
            }
        } else {
            d = b00.d(52.0f, Math.min(lu5Var.m2, M6), 0);
        }
        int i8 = lu5Var.o2;
        if (lu5Var.g2 == null && lu5Var.Z1.m() > 0) {
            i3 = gl.M(56.0f);
        } else {
            i3 = 0;
        }
        lu5Var.o2 = i3;
        if (d != lu5Var.i2 || i8 != i3) {
            lu5Var.i2 = d;
            if (ry9Var.getAdapter() != null && ry9Var.getAdapter().b() > 0 && (L = ry9Var.L(0)) != null) {
                ry9Var.getAdapter().g(0);
                lu5Var.L1.g1(0, L.a.getTop() - ry9Var.getPaddingTop());
                if (ry9Var.getItemAnimator() != null) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new ce0(this, (byte) 6));
                    ofFloat.setDuration(ry9Var.getItemAnimator().i()).start();
                }
            }
        }
        int min = Math.min(lu5Var.m2, M6);
        int i9 = lu5Var.e2;
        if (i9 != min) {
            ValueAnimator ofInt = ValueAnimator.ofInt(i9, min);
            ofInt.addUpdateListener(new zh4(this, (byte) 14));
            arrayList.add(ofInt);
        }
        if (this.d) {
            if (M6 > lu5Var.m2) {
                gl.d3(new Runnable(this) {
                    public final ku5 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        int i10 = M6;
                        ku5 ku5Var = this.b;
                        switch (b) {
                            case 0:
                                lu5 lu5Var2 = ku5Var.e;
                                lu5Var2.P1.smoothScrollTo(0, i10 - lu5Var2.m2);
                                return;
                            default:
                                lu5 lu5Var3 = ku5Var.e;
                                lu5Var3.P1.smoothScrollTo(0, i10 - lu5Var3.m2);
                                return;
                        }
                    }
                });
            }
        } else if (xcVar3.getMeasuredHeight() + xcVar3.getScrollY() > M6) {
            gl.d3(new Runnable(this) {
                public final ku5 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    int i10 = M6;
                    ku5 ku5Var = this.b;
                    switch (b) {
                        case 0:
                            lu5 lu5Var2 = ku5Var.e;
                            lu5Var2.P1.smoothScrollTo(0, i10 - lu5Var2.m2);
                            return;
                        default:
                            lu5 lu5Var3 = ku5Var.e;
                            lu5Var3.P1.smoothScrollTo(0, i10 - lu5Var3.m2);
                            return;
                    }
                }
            });
        }
        if (!this.a && (animatorSet = lu5Var.X1) != null) {
            animatorSet.playTogether(arrayList);
            lu5Var.X1.addListener(new ju5(this, (byte) 0));
            lu5Var.X1.start();
            this.a = true;
        }
        if (lu5Var.X1 == null) {
            lu5Var.e2 = min;
            lu5Var.b.invalidate();
        }
        setMeasuredDimension(size, Math.max(M6, M5));
        ry9Var.setTranslationY(0.0f);
    }
}
