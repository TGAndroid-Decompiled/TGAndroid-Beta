package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class j06 extends ViewGroup {
    public boolean a;
    public final ArrayList b;
    public pj5 c;
    public boolean d;
    public final k06 e;

    public j06(k06 k06Var, Context context) {
        super(context);
        this.e = k06Var;
        this.b = new ArrayList();
    }

    public final void a(pj5 pj5Var, boolean z) {
        this.d = true;
        k06 k06Var = this.e;
        k06Var.Y1.k(pj5Var.getUid(), pj5Var);
        AnimatorSet animatorSet = k06Var.W1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            k06Var.W1.cancel();
        }
        this.a = false;
        if (z) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            k06Var.W1 = animatorSet2;
            animatorSet2.addListener(new i06(this, (byte) 1));
            k06Var.W1.setDuration(150L);
            k06Var.W1.setInterpolator(h63.f);
            ArrayList arrayList = this.b;
            arrayList.clear();
            arrayList.add(ObjectAnimator.ofFloat(pj5Var, View.SCALE_X, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(pj5Var, View.SCALE_Y, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(pj5Var, View.ALPHA, 0.0f, 1.0f));
        }
        addView(pj5Var);
    }

    public final void b(pj5 pj5Var) {
        this.d = false;
        k06 k06Var = this.e;
        k06Var.Y1.l(pj5Var.getUid());
        pj5Var.setOnClickListener(null);
        AnimatorSet animatorSet = k06Var.W1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            k06Var.W1.cancel();
        }
        this.a = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        k06Var.W1 = animatorSet2;
        animatorSet2.addListener(new u5(this, pj5Var, (byte) 29));
        k06Var.W1.setDuration(150L);
        this.c = pj5Var;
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
        kg9 N;
        AnimatorSet animatorSet;
        he heVar;
        int i4;
        k06 k06Var = this.e;
        he heVar2 = k06Var.O1;
        sc8 sc8Var = k06Var.m1;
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
            if (!(childAt instanceof pj5)) {
                heVar = heVar2;
            } else {
                heVar = heVar2;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(nm.M(32.0f), 1073741824));
                if (childAt != this.c && childAt.getMeasuredWidth() + i6 > M) {
                    M2 = g59.v(8.0f, childAt.getMeasuredHeight(), M2);
                    i6 = 0;
                }
                if (childAt.getMeasuredWidth() + i7 > M) {
                    M3 = g59.v(8.0f, childAt.getMeasuredHeight(), M3);
                    i7 = 0;
                }
                int M4 = nm.M(13.0f) + i6;
                if (!this.a) {
                    pj5 pj5Var = this.c;
                    if (childAt == pj5Var) {
                        childAt.setTranslationX(nm.M(13.0f) + i7);
                        childAt.setTranslationY(M3);
                    } else if (pj5Var != null) {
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
                    i6 = g59.v(9.0f, childAt.getMeasuredWidth(), i6);
                }
                i7 = g59.v(9.0f, childAt.getMeasuredWidth(), i7);
            }
            i5++;
            heVar2 = heVar;
        }
        he heVar3 = heVar2;
        int M5 = nm.M(42.0f) + M3;
        final int M6 = nm.M(42.0f) + M2;
        if (k06Var.f2 != null) {
            if (k06Var.Z1) {
                d = Math.min(k06Var.l2, M6);
            } else {
                d = 0;
            }
        } else {
            d = h50.d(52.0f, Math.min(k06Var.l2, M6), 0);
        }
        int i8 = k06Var.n2;
        if (k06Var.f2 == null && k06Var.Y1.m() > 0) {
            i3 = nm.M(56.0f);
        } else {
            i3 = 0;
        }
        k06Var.n2 = i3;
        if (d != k06Var.h2 || i8 != i3) {
            k06Var.h2 = d;
            if (sc8Var.getAdapter() != null && sc8Var.getAdapter().b() > 0 && (N = sc8Var.N(0)) != null) {
                sc8Var.getAdapter().g(0);
                k06Var.K1.g1(0, N.a.getTop() - sc8Var.getPaddingTop());
                if (sc8Var.getItemAnimator() != null) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new bg0(this, (byte) 5));
                    ofFloat.setDuration(sc8Var.getItemAnimator().i()).start();
                }
            }
        }
        int min = Math.min(k06Var.l2, M6);
        int i9 = k06Var.d2;
        if (i9 != min) {
            ValueAnimator ofInt = ValueAnimator.ofInt(i9, min);
            ofInt.addUpdateListener(new nd4(this, (byte) 26));
            arrayList.add(ofInt);
        }
        if (this.d) {
            if (M6 > k06Var.l2) {
                nm.h3(new Runnable(this) {
                    public final j06 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        int i10 = M6;
                        j06 j06Var = this.b;
                        switch (b) {
                            case 0:
                                k06 k06Var2 = j06Var.e;
                                k06Var2.O1.smoothScrollTo(0, i10 - k06Var2.l2);
                                return;
                            default:
                                k06 k06Var3 = j06Var.e;
                                k06Var3.O1.smoothScrollTo(0, i10 - k06Var3.l2);
                                return;
                        }
                    }
                });
            }
        } else if (heVar3.getMeasuredHeight() + heVar3.getScrollY() > M6) {
            nm.h3(new Runnable(this) {
                public final j06 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    int i10 = M6;
                    j06 j06Var = this.b;
                    switch (b) {
                        case 0:
                            k06 k06Var2 = j06Var.e;
                            k06Var2.O1.smoothScrollTo(0, i10 - k06Var2.l2);
                            return;
                        default:
                            k06 k06Var3 = j06Var.e;
                            k06Var3.O1.smoothScrollTo(0, i10 - k06Var3.l2);
                            return;
                    }
                }
            });
        }
        if (!this.a && (animatorSet = k06Var.W1) != null) {
            animatorSet.playTogether(arrayList);
            k06Var.W1.addListener(new i06(this, (byte) 0));
            k06Var.W1.start();
            this.a = true;
        }
        if (k06Var.W1 == null) {
            k06Var.d2 = min;
            k06Var.b.invalidate();
        }
        setMeasuredDimension(size, Math.max(M6, M5));
        sc8Var.setTranslationY(0.0f);
    }
}
