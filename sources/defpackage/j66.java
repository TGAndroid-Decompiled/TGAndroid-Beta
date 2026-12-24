package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class j66 extends ViewGroup {
    public boolean a;
    public final ArrayList b;
    public lp5 c;
    public boolean d;
    public final k66 e;

    public j66(k66 k66Var, Context context) {
        super(context);
        this.e = k66Var;
        this.b = new ArrayList();
    }

    public final void a(lp5 lp5Var, boolean z) {
        this.d = true;
        k66 k66Var = this.e;
        k66Var.Y1.k(lp5Var.getUid(), lp5Var);
        AnimatorSet animatorSet = k66Var.W1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            k66Var.W1.cancel();
        }
        this.a = false;
        if (z) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            k66Var.W1 = animatorSet2;
            animatorSet2.addListener(new i66(this, (byte) 1));
            k66Var.W1.setDuration(150L);
            k66Var.W1.setInterpolator(m93.f);
            ArrayList arrayList = this.b;
            arrayList.clear();
            arrayList.add(ObjectAnimator.ofFloat(lp5Var, View.SCALE_X, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(lp5Var, View.SCALE_Y, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(lp5Var, View.ALPHA, 0.0f, 1.0f));
        }
        addView(lp5Var);
    }

    public final void b(lp5 lp5Var) {
        this.d = false;
        k66 k66Var = this.e;
        k66Var.Y1.l(lp5Var.getUid());
        lp5Var.setOnClickListener(null);
        AnimatorSet animatorSet = k66Var.W1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            k66Var.W1.cancel();
        }
        this.a = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        k66Var.W1 = animatorSet2;
        animatorSet2.addListener(new v5(this, lp5Var, (byte) 29));
        k66Var.W1.setDuration(150L);
        this.c = lp5Var;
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
        vp9 N;
        AnimatorSet animatorSet;
        le leVar;
        int i4;
        k66 k66Var = this.e;
        le leVar2 = k66Var.O1;
        bea beaVar = k66Var.m1;
        int childCount = getChildCount();
        int size = View.MeasureSpec.getSize(i);
        int M = size - cn.M(26.0f);
        int M2 = cn.M(10.0f);
        int M3 = cn.M(10.0f);
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            arrayList = this.b;
            if (i5 >= childCount) {
                break;
            }
            View childAt = getChildAt(i5);
            if (!(childAt instanceof lp5)) {
                leVar = leVar2;
            } else {
                leVar = leVar2;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cn.M(32.0f), 1073741824));
                if (childAt != this.c && childAt.getMeasuredWidth() + i6 > M) {
                    M2 = dg9.w(8.0f, childAt.getMeasuredHeight(), M2);
                    i6 = 0;
                }
                if (childAt.getMeasuredWidth() + i7 > M) {
                    M3 = dg9.w(8.0f, childAt.getMeasuredHeight(), M3);
                    i7 = 0;
                }
                int M4 = cn.M(13.0f) + i6;
                if (!this.a) {
                    lp5 lp5Var = this.c;
                    if (childAt == lp5Var) {
                        childAt.setTranslationX(cn.M(13.0f) + i7);
                        childAt.setTranslationY(M3);
                    } else if (lp5Var != null) {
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
                    i6 = dg9.w(9.0f, childAt.getMeasuredWidth(), i6);
                }
                i7 = dg9.w(9.0f, childAt.getMeasuredWidth(), i7);
            }
            i5++;
            leVar2 = leVar;
        }
        le leVar3 = leVar2;
        int M5 = cn.M(42.0f) + M3;
        final int M6 = cn.M(42.0f) + M2;
        if (k66Var.f2 != null) {
            if (k66Var.Z1) {
                d = Math.min(k66Var.l2, M6);
            } else {
                d = 0;
            }
        } else {
            d = y50.d(52.0f, Math.min(k66Var.l2, M6), 0);
        }
        int i8 = k66Var.n2;
        if (k66Var.f2 == null && k66Var.Y1.m() > 0) {
            i3 = cn.M(56.0f);
        } else {
            i3 = 0;
        }
        k66Var.n2 = i3;
        if (d != k66Var.h2 || i8 != i3) {
            k66Var.h2 = d;
            if (beaVar.getAdapter() != null && beaVar.getAdapter().b() > 0 && (N = beaVar.N(0)) != null) {
                beaVar.getAdapter().g(0);
                k66Var.K1.g1(0, N.a.getTop() - beaVar.getPaddingTop());
                if (beaVar.getItemAnimator() != null) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new xg0(this, (byte) 5));
                    ofFloat.setDuration(beaVar.getItemAnimator().i()).start();
                }
            }
        }
        int min = Math.min(k66Var.l2, M6);
        int i9 = k66Var.d2;
        if (i9 != min) {
            ValueAnimator ofInt = ValueAnimator.ofInt(i9, min);
            ofInt.addUpdateListener(new nh4(this, (byte) 25));
            arrayList.add(ofInt);
        }
        if (this.d) {
            if (M6 > k66Var.l2) {
                cn.g3(new Runnable(this) {
                    public final j66 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        int i10 = M6;
                        j66 j66Var = this.b;
                        switch (b) {
                            case 0:
                                k66 k66Var2 = j66Var.e;
                                k66Var2.O1.smoothScrollTo(0, i10 - k66Var2.l2);
                                return;
                            default:
                                k66 k66Var3 = j66Var.e;
                                k66Var3.O1.smoothScrollTo(0, i10 - k66Var3.l2);
                                return;
                        }
                    }
                });
            }
        } else if (leVar3.getMeasuredHeight() + leVar3.getScrollY() > M6) {
            cn.g3(new Runnable(this) {
                public final j66 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    int i10 = M6;
                    j66 j66Var = this.b;
                    switch (b) {
                        case 0:
                            k66 k66Var2 = j66Var.e;
                            k66Var2.O1.smoothScrollTo(0, i10 - k66Var2.l2);
                            return;
                        default:
                            k66 k66Var3 = j66Var.e;
                            k66Var3.O1.smoothScrollTo(0, i10 - k66Var3.l2);
                            return;
                    }
                }
            });
        }
        if (!this.a && (animatorSet = k66Var.W1) != null) {
            animatorSet.playTogether(arrayList);
            k66Var.W1.addListener(new i66(this, (byte) 0));
            k66Var.W1.start();
            this.a = true;
        }
        if (k66Var.W1 == null) {
            k66Var.d2 = min;
            k66Var.b.invalidate();
        }
        setMeasuredDimension(size, Math.max(M6, M5));
        beaVar.setTranslationY(0.0f);
    }
}
