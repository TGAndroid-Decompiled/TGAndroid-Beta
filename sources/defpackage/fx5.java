package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class fx5 extends ViewGroup {
    public boolean a;
    public final ArrayList b;
    public tg5 c;
    public boolean d;
    public final gx5 e;

    public fx5(gx5 gx5Var, Context context) {
        super(context);
        this.e = gx5Var;
        this.b = new ArrayList();
    }

    public final void a(tg5 tg5Var, boolean z) {
        this.d = true;
        gx5 gx5Var = this.e;
        gx5Var.V1.k(tg5Var.getUid(), tg5Var);
        AnimatorSet animatorSet = gx5Var.T1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            gx5Var.T1.cancel();
        }
        this.a = false;
        if (z) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            gx5Var.T1 = animatorSet2;
            animatorSet2.addListener(new ex5(this, (byte) 1));
            gx5Var.T1.setDuration(150L);
            gx5Var.T1.setInterpolator(j63.f);
            ArrayList arrayList = this.b;
            arrayList.clear();
            arrayList.add(ObjectAnimator.ofFloat(tg5Var, View.SCALE_X, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(tg5Var, View.SCALE_Y, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(tg5Var, View.ALPHA, 0.0f, 1.0f));
        }
        addView(tg5Var);
    }

    public final void b(tg5 tg5Var) {
        this.d = false;
        gx5 gx5Var = this.e;
        gx5Var.V1.l(tg5Var.getUid());
        tg5Var.setOnClickListener(null);
        AnimatorSet animatorSet = gx5Var.T1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            gx5Var.T1.cancel();
        }
        this.a = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        gx5Var.T1 = animatorSet2;
        animatorSet2.addListener(new v5(this, tg5Var, (byte) 27));
        gx5Var.T1.setDuration(150L);
        this.c = tg5Var;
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
        od9 L;
        AnimatorSet animatorSet;
        fd fdVar;
        int i4;
        gx5 gx5Var = this.e;
        fd fdVar2 = gx5Var.L1;
        r1a r1aVar = gx5Var.j1;
        int childCount = getChildCount();
        int size = View.MeasureSpec.getSize(i);
        int M = size - ol.M(26.0f);
        int M2 = ol.M(10.0f);
        int M3 = ol.M(10.0f);
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            arrayList = this.b;
            if (i5 >= childCount) {
                break;
            }
            View childAt = getChildAt(i5);
            if (!(childAt instanceof tg5)) {
                fdVar = fdVar2;
            } else {
                fdVar = fdVar2;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ol.M(32.0f), 1073741824));
                if (childAt != this.c && childAt.getMeasuredWidth() + i6 > M) {
                    M2 = cn9.w(8.0f, childAt.getMeasuredHeight(), M2);
                    i6 = 0;
                }
                if (childAt.getMeasuredWidth() + i7 > M) {
                    M3 = cn9.w(8.0f, childAt.getMeasuredHeight(), M3);
                    i7 = 0;
                }
                int M4 = ol.M(13.0f) + i6;
                if (!this.a) {
                    tg5 tg5Var = this.c;
                    if (childAt == tg5Var) {
                        childAt.setTranslationX(ol.M(13.0f) + i7);
                        childAt.setTranslationY(M3);
                    } else if (tg5Var != null) {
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
                    i6 = cn9.w(9.0f, childAt.getMeasuredWidth(), i6);
                }
                i7 = cn9.w(9.0f, childAt.getMeasuredWidth(), i7);
            }
            i5++;
            fdVar2 = fdVar;
        }
        fd fdVar3 = fdVar2;
        int M5 = ol.M(42.0f) + M3;
        final int M6 = ol.M(42.0f) + M2;
        if (gx5Var.c2 != null) {
            if (gx5Var.W1) {
                d = Math.min(gx5Var.i2, M6);
            } else {
                d = 0;
            }
        } else {
            d = z00.d(52.0f, Math.min(gx5Var.i2, M6), 0);
        }
        int i8 = gx5Var.k2;
        if (gx5Var.c2 == null && gx5Var.V1.m() > 0) {
            i3 = ol.M(56.0f);
        } else {
            i3 = 0;
        }
        gx5Var.k2 = i3;
        if (d != gx5Var.e2 || i8 != i3) {
            gx5Var.e2 = d;
            if (r1aVar.getAdapter() != null && r1aVar.getAdapter().b() > 0 && (L = r1aVar.L(0)) != null) {
                r1aVar.getAdapter().g(0);
                gx5Var.H1.g1(0, L.a.getTop() - r1aVar.getPaddingTop());
                if (r1aVar.getItemAnimator() != null) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new ze0(this, (byte) 6));
                    ofFloat.setDuration(r1aVar.getItemAnimator().i()).start();
                }
            }
        }
        int min = Math.min(gx5Var.i2, M6);
        int i9 = gx5Var.a2;
        if (i9 != min) {
            ValueAnimator ofInt = ValueAnimator.ofInt(i9, min);
            ofInt.addUpdateListener(new xh4(this, (byte) 17));
            arrayList.add(ofInt);
        }
        if (this.d) {
            if (M6 > gx5Var.i2) {
                ol.d3(new Runnable(this) {
                    public final fx5 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        int i10 = M6;
                        fx5 fx5Var = this.b;
                        switch (b) {
                            case 0:
                                gx5 gx5Var2 = fx5Var.e;
                                gx5Var2.L1.smoothScrollTo(0, i10 - gx5Var2.i2);
                                return;
                            default:
                                gx5 gx5Var3 = fx5Var.e;
                                gx5Var3.L1.smoothScrollTo(0, i10 - gx5Var3.i2);
                                return;
                        }
                    }
                });
            }
        } else if (fdVar3.getMeasuredHeight() + fdVar3.getScrollY() > M6) {
            ol.d3(new Runnable(this) {
                public final fx5 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    int i10 = M6;
                    fx5 fx5Var = this.b;
                    switch (b) {
                        case 0:
                            gx5 gx5Var2 = fx5Var.e;
                            gx5Var2.L1.smoothScrollTo(0, i10 - gx5Var2.i2);
                            return;
                        default:
                            gx5 gx5Var3 = fx5Var.e;
                            gx5Var3.L1.smoothScrollTo(0, i10 - gx5Var3.i2);
                            return;
                    }
                }
            });
        }
        if (!this.a && (animatorSet = gx5Var.T1) != null) {
            animatorSet.playTogether(arrayList);
            gx5Var.T1.addListener(new ex5(this, (byte) 0));
            gx5Var.T1.start();
            this.a = true;
        }
        if (gx5Var.T1 == null) {
            gx5Var.a2 = min;
            gx5Var.b.invalidate();
        }
        setMeasuredDimension(size, Math.max(M6, M5));
        r1aVar.setTranslationY(0.0f);
    }
}
