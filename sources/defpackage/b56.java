package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class b56 extends ViewGroup {
    public boolean a;
    public final ArrayList b;
    public eo5 c;
    public boolean d;
    public final c56 e;

    public b56(c56 c56Var, Context context) {
        super(context);
        this.e = c56Var;
        this.b = new ArrayList();
    }

    public final void a(eo5 eo5Var, boolean z) {
        this.d = true;
        c56 c56Var = this.e;
        c56Var.Y1.k(eo5Var.getUid(), eo5Var);
        AnimatorSet animatorSet = c56Var.W1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            c56Var.W1.cancel();
        }
        this.a = false;
        if (z) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            c56Var.W1 = animatorSet2;
            animatorSet2.addListener(new a56(this, (byte) 1));
            c56Var.W1.setDuration(150L);
            c56Var.W1.setInterpolator(i83.f);
            ArrayList arrayList = this.b;
            arrayList.clear();
            arrayList.add(ObjectAnimator.ofFloat(eo5Var, View.SCALE_X, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(eo5Var, View.SCALE_Y, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(eo5Var, View.ALPHA, 0.0f, 1.0f));
        }
        addView(eo5Var);
    }

    public final void b(eo5 eo5Var) {
        this.d = false;
        c56 c56Var = this.e;
        c56Var.Y1.l(eo5Var.getUid());
        eo5Var.setOnClickListener(null);
        AnimatorSet animatorSet = c56Var.W1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            c56Var.W1.cancel();
        }
        this.a = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        c56Var.W1 = animatorSet2;
        animatorSet2.addListener(new v5(this, eo5Var, (byte) 29));
        c56Var.W1.setDuration(150L);
        this.c = eo5Var;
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
        co9 N;
        AnimatorSet animatorSet;
        kd kdVar;
        int i4;
        c56 c56Var = this.e;
        kd kdVar2 = c56Var.O1;
        mca mcaVar = c56Var.m1;
        int childCount = getChildCount();
        int size = View.MeasureSpec.getSize(i);
        int M = size - cm.M(26.0f);
        int M2 = cm.M(10.0f);
        int M3 = cm.M(10.0f);
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            arrayList = this.b;
            if (i5 >= childCount) {
                break;
            }
            View childAt = getChildAt(i5);
            if (!(childAt instanceof eo5)) {
                kdVar = kdVar2;
            } else {
                kdVar = kdVar2;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cm.M(32.0f), 1073741824));
                if (childAt != this.c && childAt.getMeasuredWidth() + i6 > M) {
                    M2 = le9.w(8.0f, childAt.getMeasuredHeight(), M2);
                    i6 = 0;
                }
                if (childAt.getMeasuredWidth() + i7 > M) {
                    M3 = le9.w(8.0f, childAt.getMeasuredHeight(), M3);
                    i7 = 0;
                }
                int M4 = cm.M(13.0f) + i6;
                if (!this.a) {
                    eo5 eo5Var = this.c;
                    if (childAt == eo5Var) {
                        childAt.setTranslationX(cm.M(13.0f) + i7);
                        childAt.setTranslationY(M3);
                    } else if (eo5Var != null) {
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
                    i6 = le9.w(9.0f, childAt.getMeasuredWidth(), i6);
                }
                i7 = le9.w(9.0f, childAt.getMeasuredWidth(), i7);
            }
            i5++;
            kdVar2 = kdVar;
        }
        kd kdVar3 = kdVar2;
        int M5 = cm.M(42.0f) + M3;
        final int M6 = cm.M(42.0f) + M2;
        if (c56Var.f2 != null) {
            if (c56Var.Z1) {
                d = Math.min(c56Var.l2, M6);
            } else {
                d = 0;
            }
        } else {
            d = y40.d(52.0f, Math.min(c56Var.l2, M6), 0);
        }
        int i8 = c56Var.n2;
        if (c56Var.f2 == null && c56Var.Y1.m() > 0) {
            i3 = cm.M(56.0f);
        } else {
            i3 = 0;
        }
        c56Var.n2 = i3;
        if (d != c56Var.h2 || i8 != i3) {
            c56Var.h2 = d;
            if (mcaVar.getAdapter() != null && mcaVar.getAdapter().b() > 0 && (N = mcaVar.N(0)) != null) {
                mcaVar.getAdapter().g(0);
                c56Var.K1.g1(0, N.a.getTop() - mcaVar.getPaddingTop());
                if (mcaVar.getItemAnimator() != null) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new wf0(this, (byte) 5));
                    ofFloat.setDuration(mcaVar.getItemAnimator().i()).start();
                }
            }
        }
        int min = Math.min(c56Var.l2, M6);
        int i9 = c56Var.d2;
        if (i9 != min) {
            ValueAnimator ofInt = ValueAnimator.ofInt(i9, min);
            ofInt.addUpdateListener(new kg4(this, (byte) 24));
            arrayList.add(ofInt);
        }
        if (this.d) {
            if (M6 > c56Var.l2) {
                cm.f3(new Runnable(this) {
                    public final b56 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        int i10 = M6;
                        b56 b56Var = this.b;
                        switch (b) {
                            case 0:
                                c56 c56Var2 = b56Var.e;
                                c56Var2.O1.smoothScrollTo(0, i10 - c56Var2.l2);
                                return;
                            default:
                                c56 c56Var3 = b56Var.e;
                                c56Var3.O1.smoothScrollTo(0, i10 - c56Var3.l2);
                                return;
                        }
                    }
                });
            }
        } else if (kdVar3.getMeasuredHeight() + kdVar3.getScrollY() > M6) {
            cm.f3(new Runnable(this) {
                public final b56 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    int i10 = M6;
                    b56 b56Var = this.b;
                    switch (b) {
                        case 0:
                            c56 c56Var2 = b56Var.e;
                            c56Var2.O1.smoothScrollTo(0, i10 - c56Var2.l2);
                            return;
                        default:
                            c56 c56Var3 = b56Var.e;
                            c56Var3.O1.smoothScrollTo(0, i10 - c56Var3.l2);
                            return;
                    }
                }
            });
        }
        if (!this.a && (animatorSet = c56Var.W1) != null) {
            animatorSet.playTogether(arrayList);
            c56Var.W1.addListener(new a56(this, (byte) 0));
            c56Var.W1.start();
            this.a = true;
        }
        if (c56Var.W1 == null) {
            c56Var.d2 = min;
            c56Var.b.invalidate();
        }
        setMeasuredDimension(size, Math.max(M6, M5));
        mcaVar.setTranslationY(0.0f);
    }
}
