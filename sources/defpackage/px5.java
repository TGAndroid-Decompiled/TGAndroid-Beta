package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class px5 extends ViewGroup {
    public boolean a;
    public final ArrayList b;
    public ch5 c;
    public boolean d;
    public final qx5 e;

    public px5(qx5 qx5Var, Context context) {
        super(context);
        this.e = qx5Var;
        this.b = new ArrayList();
    }

    public final void a(ch5 ch5Var, boolean z) {
        this.d = true;
        qx5 qx5Var = this.e;
        qx5Var.V1.k(ch5Var.getUid(), ch5Var);
        AnimatorSet animatorSet = qx5Var.T1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            qx5Var.T1.cancel();
        }
        this.a = false;
        if (z) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            qx5Var.T1 = animatorSet2;
            animatorSet2.addListener(new ox5(this, (byte) 1));
            qx5Var.T1.setDuration(150L);
            qx5Var.T1.setInterpolator(j63.f);
            ArrayList arrayList = this.b;
            arrayList.clear();
            arrayList.add(ObjectAnimator.ofFloat(ch5Var, View.SCALE_X, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(ch5Var, View.SCALE_Y, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(ch5Var, View.ALPHA, 0.0f, 1.0f));
        }
        addView(ch5Var);
    }

    public final void b(ch5 ch5Var) {
        this.d = false;
        qx5 qx5Var = this.e;
        qx5Var.V1.l(ch5Var.getUid());
        ch5Var.setOnClickListener(null);
        AnimatorSet animatorSet = qx5Var.T1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            qx5Var.T1.cancel();
        }
        this.a = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        qx5Var.T1 = animatorSet2;
        animatorSet2.addListener(new v5(this, ch5Var, (byte) 27));
        qx5Var.T1.setDuration(150L);
        this.c = ch5Var;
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
        ue9 L;
        AnimatorSet animatorSet;
        gd gdVar;
        int i4;
        qx5 qx5Var = this.e;
        gd gdVar2 = qx5Var.L1;
        y2a y2aVar = qx5Var.j1;
        int childCount = getChildCount();
        int size = View.MeasureSpec.getSize(i);
        int M = size - pl.M(26.0f);
        int M2 = pl.M(10.0f);
        int M3 = pl.M(10.0f);
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            arrayList = this.b;
            if (i5 >= childCount) {
                break;
            }
            View childAt = getChildAt(i5);
            if (!(childAt instanceof ch5)) {
                gdVar = gdVar2;
            } else {
                gdVar = gdVar2;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pl.M(32.0f), 1073741824));
                if (childAt != this.c && childAt.getMeasuredWidth() + i6 > M) {
                    M2 = io9.v(8.0f, childAt.getMeasuredHeight(), M2);
                    i6 = 0;
                }
                if (childAt.getMeasuredWidth() + i7 > M) {
                    M3 = io9.v(8.0f, childAt.getMeasuredHeight(), M3);
                    i7 = 0;
                }
                int M4 = pl.M(13.0f) + i6;
                if (!this.a) {
                    ch5 ch5Var = this.c;
                    if (childAt == ch5Var) {
                        childAt.setTranslationX(pl.M(13.0f) + i7);
                        childAt.setTranslationY(M3);
                    } else if (ch5Var != null) {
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
                    i6 = io9.v(9.0f, childAt.getMeasuredWidth(), i6);
                }
                i7 = io9.v(9.0f, childAt.getMeasuredWidth(), i7);
            }
            i5++;
            gdVar2 = gdVar;
        }
        gd gdVar3 = gdVar2;
        int M5 = pl.M(42.0f) + M3;
        final int M6 = pl.M(42.0f) + M2;
        if (qx5Var.c2 != null) {
            if (qx5Var.W1) {
                d = Math.min(qx5Var.i2, M6);
            } else {
                d = 0;
            }
        } else {
            d = a10.d(52.0f, Math.min(qx5Var.i2, M6), 0);
        }
        int i8 = qx5Var.k2;
        if (qx5Var.c2 == null && qx5Var.V1.m() > 0) {
            i3 = pl.M(56.0f);
        } else {
            i3 = 0;
        }
        qx5Var.k2 = i3;
        if (d != qx5Var.e2 || i8 != i3) {
            qx5Var.e2 = d;
            if (y2aVar.getAdapter() != null && y2aVar.getAdapter().b() > 0 && (L = y2aVar.L(0)) != null) {
                y2aVar.getAdapter().g(0);
                qx5Var.H1.g1(0, L.a.getTop() - y2aVar.getPaddingTop());
                if (y2aVar.getItemAnimator() != null) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new af0(this, (byte) 6));
                    ofFloat.setDuration(y2aVar.getItemAnimator().i()).start();
                }
            }
        }
        int min = Math.min(qx5Var.i2, M6);
        int i9 = qx5Var.a2;
        if (i9 != min) {
            ValueAnimator ofInt = ValueAnimator.ofInt(i9, min);
            ofInt.addUpdateListener(new zb4(this, (byte) 21));
            arrayList.add(ofInt);
        }
        if (this.d) {
            if (M6 > qx5Var.i2) {
                pl.e3(new Runnable(this) {
                    public final px5 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        int i10 = M6;
                        px5 px5Var = this.b;
                        switch (b) {
                            case 0:
                                qx5 qx5Var2 = px5Var.e;
                                qx5Var2.L1.smoothScrollTo(0, i10 - qx5Var2.i2);
                                return;
                            default:
                                qx5 qx5Var3 = px5Var.e;
                                qx5Var3.L1.smoothScrollTo(0, i10 - qx5Var3.i2);
                                return;
                        }
                    }
                });
            }
        } else if (gdVar3.getMeasuredHeight() + gdVar3.getScrollY() > M6) {
            pl.e3(new Runnable(this) {
                public final px5 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    int i10 = M6;
                    px5 px5Var = this.b;
                    switch (b) {
                        case 0:
                            qx5 qx5Var2 = px5Var.e;
                            qx5Var2.L1.smoothScrollTo(0, i10 - qx5Var2.i2);
                            return;
                        default:
                            qx5 qx5Var3 = px5Var.e;
                            qx5Var3.L1.smoothScrollTo(0, i10 - qx5Var3.i2);
                            return;
                    }
                }
            });
        }
        if (!this.a && (animatorSet = qx5Var.T1) != null) {
            animatorSet.playTogether(arrayList);
            qx5Var.T1.addListener(new ox5(this, (byte) 0));
            qx5Var.T1.start();
            this.a = true;
        }
        if (qx5Var.T1 == null) {
            qx5Var.a2 = min;
            qx5Var.b.invalidate();
        }
        setMeasuredDimension(size, Math.max(M6, M5));
        y2aVar.setTranslationY(0.0f);
    }
}
