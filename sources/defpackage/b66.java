package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class b66 extends ViewGroup {
    public boolean a;
    public final ArrayList b;
    public cp5 c;
    public boolean d;
    public final c66 e;

    public b66(c66 c66Var, Context context) {
        super(context);
        this.e = c66Var;
        this.b = new ArrayList();
    }

    public final void a(cp5 cp5Var, boolean z) {
        this.d = true;
        c66 c66Var = this.e;
        c66Var.Y1.k(cp5Var.getUid(), cp5Var);
        AnimatorSet animatorSet = c66Var.W1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            c66Var.W1.cancel();
        }
        this.a = false;
        if (z) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            c66Var.W1 = animatorSet2;
            animatorSet2.addListener(new a66(this, (byte) 1));
            c66Var.W1.setDuration(150L);
            c66Var.W1.setInterpolator(d93.f);
            ArrayList arrayList = this.b;
            arrayList.clear();
            arrayList.add(ObjectAnimator.ofFloat(cp5Var, View.SCALE_X, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(cp5Var, View.SCALE_Y, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(cp5Var, View.ALPHA, 0.0f, 1.0f));
        }
        addView(cp5Var);
    }

    public final void b(cp5 cp5Var) {
        this.d = false;
        c66 c66Var = this.e;
        c66Var.Y1.l(cp5Var.getUid());
        cp5Var.setOnClickListener(null);
        AnimatorSet animatorSet = c66Var.W1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            c66Var.W1.cancel();
        }
        this.a = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        c66Var.W1 = animatorSet2;
        animatorSet2.addListener(new v5(this, cp5Var, (byte) 29));
        c66Var.W1.setDuration(150L);
        this.c = cp5Var;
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
        pp9 N;
        AnimatorSet animatorSet;
        le leVar;
        int i4;
        c66 c66Var = this.e;
        le leVar2 = c66Var.O1;
        tda tdaVar = c66Var.m1;
        int childCount = getChildCount();
        int size = View.MeasureSpec.getSize(i);
        int M = size - an.M(26.0f);
        int M2 = an.M(10.0f);
        int M3 = an.M(10.0f);
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            arrayList = this.b;
            if (i5 >= childCount) {
                break;
            }
            View childAt = getChildAt(i5);
            if (!(childAt instanceof cp5)) {
                leVar = leVar2;
            } else {
                leVar = leVar2;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(an.M(32.0f), 1073741824));
                if (childAt != this.c && childAt.getMeasuredWidth() + i6 > M) {
                    M2 = de9.v(8.0f, childAt.getMeasuredHeight(), M2);
                    i6 = 0;
                }
                if (childAt.getMeasuredWidth() + i7 > M) {
                    M3 = de9.v(8.0f, childAt.getMeasuredHeight(), M3);
                    i7 = 0;
                }
                int M4 = an.M(13.0f) + i6;
                if (!this.a) {
                    cp5 cp5Var = this.c;
                    if (childAt == cp5Var) {
                        childAt.setTranslationX(an.M(13.0f) + i7);
                        childAt.setTranslationY(M3);
                    } else if (cp5Var != null) {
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
                    i6 = de9.v(9.0f, childAt.getMeasuredWidth(), i6);
                }
                i7 = de9.v(9.0f, childAt.getMeasuredWidth(), i7);
            }
            i5++;
            leVar2 = leVar;
        }
        le leVar3 = leVar2;
        int M5 = an.M(42.0f) + M3;
        final int M6 = an.M(42.0f) + M2;
        if (c66Var.f2 != null) {
            if (c66Var.Z1) {
                d = Math.min(c66Var.l2, M6);
            } else {
                d = 0;
            }
        } else {
            d = w50.d(52.0f, Math.min(c66Var.l2, M6), 0);
        }
        int i8 = c66Var.n2;
        if (c66Var.f2 == null && c66Var.Y1.m() > 0) {
            i3 = an.M(56.0f);
        } else {
            i3 = 0;
        }
        c66Var.n2 = i3;
        if (d != c66Var.h2 || i8 != i3) {
            c66Var.h2 = d;
            if (tdaVar.getAdapter() != null && tdaVar.getAdapter().b() > 0 && (N = tdaVar.N(0)) != null) {
                tdaVar.getAdapter().g(0);
                c66Var.K1.g1(0, N.a.getTop() - tdaVar.getPaddingTop());
                if (tdaVar.getItemAnimator() != null) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new ug0(this, (byte) 5));
                    ofFloat.setDuration(tdaVar.getItemAnimator().i()).start();
                }
            }
        }
        int min = Math.min(c66Var.l2, M6);
        int i9 = c66Var.d2;
        if (i9 != min) {
            ValueAnimator ofInt = ValueAnimator.ofInt(i9, min);
            ofInt.addUpdateListener(new gh4(this, (byte) 26));
            arrayList.add(ofInt);
        }
        if (this.d) {
            if (M6 > c66Var.l2) {
                an.h3(new Runnable(this) {
                    public final b66 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        int i10 = M6;
                        b66 b66Var = this.b;
                        switch (b) {
                            case 0:
                                c66 c66Var2 = b66Var.e;
                                c66Var2.O1.smoothScrollTo(0, i10 - c66Var2.l2);
                                return;
                            default:
                                c66 c66Var3 = b66Var.e;
                                c66Var3.O1.smoothScrollTo(0, i10 - c66Var3.l2);
                                return;
                        }
                    }
                });
            }
        } else if (leVar3.getMeasuredHeight() + leVar3.getScrollY() > M6) {
            an.h3(new Runnable(this) {
                public final b66 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    int i10 = M6;
                    b66 b66Var = this.b;
                    switch (b) {
                        case 0:
                            c66 c66Var2 = b66Var.e;
                            c66Var2.O1.smoothScrollTo(0, i10 - c66Var2.l2);
                            return;
                        default:
                            c66 c66Var3 = b66Var.e;
                            c66Var3.O1.smoothScrollTo(0, i10 - c66Var3.l2);
                            return;
                    }
                }
            });
        }
        if (!this.a && (animatorSet = c66Var.W1) != null) {
            animatorSet.playTogether(arrayList);
            c66Var.W1.addListener(new a66(this, (byte) 0));
            c66Var.W1.start();
            this.a = true;
        }
        if (c66Var.W1 == null) {
            c66Var.d2 = min;
            c66Var.b.invalidate();
        }
        setMeasuredDimension(size, Math.max(M6, M5));
        tdaVar.setTranslationY(0.0f);
    }
}
