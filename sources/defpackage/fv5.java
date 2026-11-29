package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class fv5 extends ViewGroup {
    public boolean a;
    public final ArrayList b;
    public te5 c;
    public boolean d;
    public final gv5 e;

    public fv5(gv5 gv5Var, Context context) {
        super(context);
        this.e = gv5Var;
        this.b = new ArrayList();
    }

    public final void a(te5 te5Var, boolean z) {
        this.d = true;
        gv5 gv5Var = this.e;
        gv5Var.Z1.k(te5Var.getUid(), te5Var);
        AnimatorSet animatorSet = gv5Var.X1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            gv5Var.X1.cancel();
        }
        this.a = false;
        if (z) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            gv5Var.X1 = animatorSet2;
            animatorSet2.addListener(new ev5(this, (byte) 1));
            gv5Var.X1.setDuration(150L);
            gv5Var.X1.setInterpolator(r53.f);
            ArrayList arrayList = this.b;
            arrayList.clear();
            arrayList.add(ObjectAnimator.ofFloat(te5Var, View.SCALE_X, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(te5Var, View.SCALE_Y, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(te5Var, View.ALPHA, 0.0f, 1.0f));
        }
        addView(te5Var);
    }

    public final void b(te5 te5Var) {
        this.d = false;
        gv5 gv5Var = this.e;
        gv5Var.Z1.l(te5Var.getUid());
        te5Var.setOnClickListener(null);
        AnimatorSet animatorSet = gv5Var.X1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            gv5Var.X1.cancel();
        }
        this.a = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        gv5Var.X1 = animatorSet2;
        animatorSet2.addListener(new v5(this, te5Var, (byte) 27));
        gv5Var.X1.setDuration(150L);
        this.c = te5Var;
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
        xa9 L;
        AnimatorSet animatorSet;
        yd ydVar;
        int i4;
        gv5 gv5Var = this.e;
        yd ydVar2 = gv5Var.P1;
        az9 az9Var = gv5Var.n1;
        int childCount = getChildCount();
        int size = View.MeasureSpec.getSize(i);
        int L2 = size - hm.L(26.0f);
        int L3 = hm.L(10.0f);
        int L4 = hm.L(10.0f);
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            arrayList = this.b;
            if (i5 >= childCount) {
                break;
            }
            View childAt = getChildAt(i5);
            if (!(childAt instanceof te5)) {
                ydVar = ydVar2;
            } else {
                ydVar = ydVar2;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(hm.L(32.0f), 1073741824));
                if (childAt != this.c && childAt.getMeasuredWidth() + i6 > L2) {
                    L3 = mk9.w(8.0f, childAt.getMeasuredHeight(), L3);
                    i6 = 0;
                }
                if (childAt.getMeasuredWidth() + i7 > L2) {
                    L4 = mk9.w(8.0f, childAt.getMeasuredHeight(), L4);
                    i7 = 0;
                }
                int L5 = hm.L(13.0f) + i6;
                if (!this.a) {
                    te5 te5Var = this.c;
                    if (childAt == te5Var) {
                        childAt.setTranslationX(hm.L(13.0f) + i7);
                        childAt.setTranslationY(L4);
                    } else if (te5Var != null) {
                        float f = L5;
                        if (childAt.getTranslationX() != f) {
                            i4 = 1;
                            arrayList.add(ObjectAnimator.ofFloat(childAt, View.TRANSLATION_X, f));
                        } else {
                            i4 = 1;
                        }
                        float f2 = L3;
                        if (childAt.getTranslationY() != f2) {
                            float[] fArr = new float[i4];
                            fArr[0] = f2;
                            arrayList.add(ObjectAnimator.ofFloat(childAt, View.TRANSLATION_Y, fArr));
                        }
                    } else {
                        childAt.setTranslationX(L5);
                        childAt.setTranslationY(L3);
                    }
                }
                if (childAt != this.c) {
                    i6 = mk9.w(9.0f, childAt.getMeasuredWidth(), i6);
                }
                i7 = mk9.w(9.0f, childAt.getMeasuredWidth(), i7);
            }
            i5++;
            ydVar2 = ydVar;
        }
        yd ydVar3 = ydVar2;
        int L6 = hm.L(42.0f) + L4;
        final int L7 = hm.L(42.0f) + L3;
        if (gv5Var.g2 != null) {
            if (gv5Var.a2) {
                d = Math.min(gv5Var.m2, L7);
            } else {
                d = 0;
            }
        } else {
            d = b10.d(52.0f, Math.min(gv5Var.m2, L7), 0);
        }
        int i8 = gv5Var.o2;
        if (gv5Var.g2 == null && gv5Var.Z1.m() > 0) {
            i3 = hm.L(56.0f);
        } else {
            i3 = 0;
        }
        gv5Var.o2 = i3;
        if (d != gv5Var.i2 || i8 != i3) {
            gv5Var.i2 = d;
            if (az9Var.getAdapter() != null && az9Var.getAdapter().b() > 0 && (L = az9Var.L(0)) != null) {
                az9Var.getAdapter().g(0);
                gv5Var.L1.g1(0, L.a.getTop() - az9Var.getPaddingTop());
                if (az9Var.getItemAnimator() != null) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new cf0(this, (byte) 6));
                    ofFloat.setDuration(az9Var.getItemAnimator().i()).start();
                }
            }
        }
        int min = Math.min(gv5Var.m2, L7);
        int i9 = gv5Var.e2;
        if (i9 != min) {
            ValueAnimator ofInt = ValueAnimator.ofInt(i9, min);
            ofInt.addUpdateListener(new ah4(this, (byte) 15));
            arrayList.add(ofInt);
        }
        if (this.d) {
            if (L7 > gv5Var.m2) {
                hm.c3(new Runnable(this) {
                    public final fv5 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        int i10 = L7;
                        fv5 fv5Var = this.b;
                        switch (b) {
                            case 0:
                                gv5 gv5Var2 = fv5Var.e;
                                gv5Var2.P1.smoothScrollTo(0, i10 - gv5Var2.m2);
                                return;
                            default:
                                gv5 gv5Var3 = fv5Var.e;
                                gv5Var3.P1.smoothScrollTo(0, i10 - gv5Var3.m2);
                                return;
                        }
                    }
                });
            }
        } else if (ydVar3.getMeasuredHeight() + ydVar3.getScrollY() > L7) {
            hm.c3(new Runnable(this) {
                public final fv5 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    int i10 = L7;
                    fv5 fv5Var = this.b;
                    switch (b) {
                        case 0:
                            gv5 gv5Var2 = fv5Var.e;
                            gv5Var2.P1.smoothScrollTo(0, i10 - gv5Var2.m2);
                            return;
                        default:
                            gv5 gv5Var3 = fv5Var.e;
                            gv5Var3.P1.smoothScrollTo(0, i10 - gv5Var3.m2);
                            return;
                    }
                }
            });
        }
        if (!this.a && (animatorSet = gv5Var.X1) != null) {
            animatorSet.playTogether(arrayList);
            gv5Var.X1.addListener(new ev5(this, (byte) 0));
            gv5Var.X1.start();
            this.a = true;
        }
        if (gv5Var.X1 == null) {
            gv5Var.e2 = min;
            gv5Var.b.invalidate();
        }
        setMeasuredDimension(size, Math.max(L7, L6));
        az9Var.setTranslationY(0.0f);
    }
}
