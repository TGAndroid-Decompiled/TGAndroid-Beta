package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class k06 extends ViewGroup {
    public boolean a;
    public final ArrayList b;
    public rj5 c;
    public boolean d;
    public final l06 e;

    public k06(l06 l06Var, Context context) {
        super(context);
        this.e = l06Var;
        this.b = new ArrayList();
    }

    public final void a(rj5 rj5Var, boolean z) {
        this.d = true;
        l06 l06Var = this.e;
        l06Var.Y1.k(rj5Var.getUid(), rj5Var);
        AnimatorSet animatorSet = l06Var.W1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            l06Var.W1.cancel();
        }
        this.a = false;
        if (z) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            l06Var.W1 = animatorSet2;
            animatorSet2.addListener(new j06(this, (byte) 1));
            l06Var.W1.setDuration(150L);
            l06Var.W1.setInterpolator(i63.f);
            ArrayList arrayList = this.b;
            arrayList.clear();
            arrayList.add(ObjectAnimator.ofFloat(rj5Var, View.SCALE_X, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(rj5Var, View.SCALE_Y, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(rj5Var, View.ALPHA, 0.0f, 1.0f));
        }
        addView(rj5Var);
    }

    public final void b(rj5 rj5Var) {
        this.d = false;
        l06 l06Var = this.e;
        l06Var.Y1.l(rj5Var.getUid());
        rj5Var.setOnClickListener(null);
        AnimatorSet animatorSet = l06Var.W1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            l06Var.W1.cancel();
        }
        this.a = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        l06Var.W1 = animatorSet2;
        animatorSet2.addListener(new u5(this, rj5Var, (byte) 29));
        l06Var.W1.setDuration(150L);
        this.c = rj5Var;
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
        ci9 N;
        AnimatorSet animatorSet;
        he heVar;
        int i4;
        l06 l06Var = this.e;
        he heVar2 = l06Var.O1;
        le8 le8Var = l06Var.m1;
        int childCount = getChildCount();
        int size = View.MeasureSpec.getSize(i);
        int M = size - nm.M(26.0f);
        int M2 = nm.M(10.0f);
        int M3 = nm.M(10.0f);
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            arrayList = this.b;
            if (i5 >= childCount) {
                break;
            }
            View childAt = getChildAt(i5);
            if (!(childAt instanceof rj5)) {
                heVar = heVar2;
            } else {
                heVar = heVar2;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(nm.M(32.0f), 1073741824));
                if (childAt != this.c && childAt.getMeasuredWidth() + i6 > M) {
                    M2 = y69.v(8.0f, childAt.getMeasuredHeight(), M2);
                    i6 = 0;
                }
                if (childAt.getMeasuredWidth() + i7 > M) {
                    M3 = y69.v(8.0f, childAt.getMeasuredHeight(), M3);
                    i7 = 0;
                }
                int M4 = nm.M(13.0f) + i6;
                if (!this.a) {
                    rj5 rj5Var = this.c;
                    if (childAt == rj5Var) {
                        childAt.setTranslationX(nm.M(13.0f) + i7);
                        childAt.setTranslationY(M3);
                    } else if (rj5Var != null) {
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
                    i6 = y69.v(9.0f, childAt.getMeasuredWidth(), i6);
                }
                i7 = y69.v(9.0f, childAt.getMeasuredWidth(), i7);
            }
            i5++;
            heVar2 = heVar;
        }
        he heVar3 = heVar2;
        int M5 = nm.M(42.0f) + M3;
        final int M6 = nm.M(42.0f) + M2;
        if (l06Var.f2 != null) {
            if (l06Var.Z1) {
                d = Math.min(l06Var.l2, M6);
            } else {
                d = 0;
            }
        } else {
            d = h50.d(52.0f, Math.min(l06Var.l2, M6), 0);
        }
        int i8 = l06Var.n2;
        if (l06Var.f2 == null && l06Var.Y1.m() > 0) {
            i3 = nm.M(56.0f);
        } else {
            i3 = 0;
        }
        l06Var.n2 = i3;
        if (d != l06Var.h2 || i8 != i3) {
            l06Var.h2 = d;
            if (le8Var.getAdapter() != null && le8Var.getAdapter().b() > 0 && (N = le8Var.N(0)) != null) {
                le8Var.getAdapter().g(0);
                l06Var.K1.g1(0, N.a.getTop() - le8Var.getPaddingTop());
                if (le8Var.getItemAnimator() != null) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new bg0(this, (byte) 5));
                    ofFloat.setDuration(le8Var.getItemAnimator().i()).start();
                }
            }
        }
        int min = Math.min(l06Var.l2, M6);
        int i9 = l06Var.d2;
        if (i9 != min) {
            ValueAnimator ofInt = ValueAnimator.ofInt(i9, min);
            ofInt.addUpdateListener(new od4(this, (byte) 26));
            arrayList.add(ofInt);
        }
        if (this.d) {
            if (M6 > l06Var.l2) {
                nm.h3(new Runnable(this) {
                    public final k06 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        int i10 = M6;
                        k06 k06Var = this.b;
                        switch (b) {
                            case 0:
                                l06 l06Var2 = k06Var.e;
                                l06Var2.O1.smoothScrollTo(0, i10 - l06Var2.l2);
                                return;
                            default:
                                l06 l06Var3 = k06Var.e;
                                l06Var3.O1.smoothScrollTo(0, i10 - l06Var3.l2);
                                return;
                        }
                    }
                });
            }
        } else if (heVar3.getMeasuredHeight() + heVar3.getScrollY() > M6) {
            nm.h3(new Runnable(this) {
                public final k06 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    int i10 = M6;
                    k06 k06Var = this.b;
                    switch (b) {
                        case 0:
                            l06 l06Var2 = k06Var.e;
                            l06Var2.O1.smoothScrollTo(0, i10 - l06Var2.l2);
                            return;
                        default:
                            l06 l06Var3 = k06Var.e;
                            l06Var3.O1.smoothScrollTo(0, i10 - l06Var3.l2);
                            return;
                    }
                }
            });
        }
        if (!this.a && (animatorSet = l06Var.W1) != null) {
            animatorSet.playTogether(arrayList);
            l06Var.W1.addListener(new j06(this, (byte) 0));
            l06Var.W1.start();
            this.a = true;
        }
        if (l06Var.W1 == null) {
            l06Var.d2 = min;
            l06Var.b.invalidate();
        }
        setMeasuredDimension(size, Math.max(M6, M5));
        le8Var.setTranslationY(0.0f);
    }
}
