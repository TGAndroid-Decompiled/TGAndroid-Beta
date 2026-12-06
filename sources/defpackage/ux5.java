package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class ux5 extends ViewGroup {
    public boolean a;
    public final ArrayList b;
    public ih5 c;
    public boolean d;
    public final vx5 e;

    public ux5(vx5 vx5Var, Context context) {
        super(context);
        this.e = vx5Var;
        this.b = new ArrayList();
    }

    public final void a(ih5 ih5Var, boolean z) {
        this.d = true;
        vx5 vx5Var = this.e;
        vx5Var.V1.k(ih5Var.getUid(), ih5Var);
        AnimatorSet animatorSet = vx5Var.T1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            vx5Var.T1.cancel();
        }
        this.a = false;
        if (z) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            vx5Var.T1 = animatorSet2;
            animatorSet2.addListener(new tx5(this, (byte) 1));
            vx5Var.T1.setDuration(150L);
            vx5Var.T1.setInterpolator(n63.f);
            ArrayList arrayList = this.b;
            arrayList.clear();
            arrayList.add(ObjectAnimator.ofFloat(ih5Var, View.SCALE_X, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(ih5Var, View.SCALE_Y, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(ih5Var, View.ALPHA, 0.0f, 1.0f));
        }
        addView(ih5Var);
    }

    public final void b(ih5 ih5Var) {
        this.d = false;
        vx5 vx5Var = this.e;
        vx5Var.V1.l(ih5Var.getUid());
        ih5Var.setOnClickListener(null);
        AnimatorSet animatorSet = vx5Var.T1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            vx5Var.T1.cancel();
        }
        this.a = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        vx5Var.T1 = animatorSet2;
        animatorSet2.addListener(new v5(this, ih5Var, (byte) 28));
        vx5Var.T1.setDuration(150L);
        this.c = ih5Var;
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
        ef9 L;
        AnimatorSet animatorSet;
        kd kdVar;
        int i4;
        vx5 vx5Var = this.e;
        kd kdVar2 = vx5Var.L1;
        j3a j3aVar = vx5Var.j1;
        int childCount = getChildCount();
        int size = View.MeasureSpec.getSize(i);
        int M = size - ul.M(26.0f);
        int M2 = ul.M(10.0f);
        int M3 = ul.M(10.0f);
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            arrayList = this.b;
            if (i5 >= childCount) {
                break;
            }
            View childAt = getChildAt(i5);
            if (!(childAt instanceof ih5)) {
                kdVar = kdVar2;
            } else {
                kdVar = kdVar2;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ul.M(32.0f), 1073741824));
                if (childAt != this.c && childAt.getMeasuredWidth() + i6 > M) {
                    M2 = to9.w(8.0f, childAt.getMeasuredHeight(), M2);
                    i6 = 0;
                }
                if (childAt.getMeasuredWidth() + i7 > M) {
                    M3 = to9.w(8.0f, childAt.getMeasuredHeight(), M3);
                    i7 = 0;
                }
                int M4 = ul.M(13.0f) + i6;
                if (!this.a) {
                    ih5 ih5Var = this.c;
                    if (childAt == ih5Var) {
                        childAt.setTranslationX(ul.M(13.0f) + i7);
                        childAt.setTranslationY(M3);
                    } else if (ih5Var != null) {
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
                    i6 = to9.w(9.0f, childAt.getMeasuredWidth(), i6);
                }
                i7 = to9.w(9.0f, childAt.getMeasuredWidth(), i7);
            }
            i5++;
            kdVar2 = kdVar;
        }
        kd kdVar3 = kdVar2;
        int M5 = ul.M(42.0f) + M3;
        final int M6 = ul.M(42.0f) + M2;
        if (vx5Var.c2 != null) {
            if (vx5Var.W1) {
                d = Math.min(vx5Var.i2, M6);
            } else {
                d = 0;
            }
        } else {
            d = f10.d(52.0f, Math.min(vx5Var.i2, M6), 0);
        }
        int i8 = vx5Var.k2;
        if (vx5Var.c2 == null && vx5Var.V1.m() > 0) {
            i3 = ul.M(56.0f);
        } else {
            i3 = 0;
        }
        vx5Var.k2 = i3;
        if (d != vx5Var.e2 || i8 != i3) {
            vx5Var.e2 = d;
            if (j3aVar.getAdapter() != null && j3aVar.getAdapter().b() > 0 && (L = j3aVar.L(0)) != null) {
                j3aVar.getAdapter().g(0);
                vx5Var.H1.g1(0, L.a.getTop() - j3aVar.getPaddingTop());
                if (j3aVar.getItemAnimator() != null) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new ff0(this, (byte) 6));
                    ofFloat.setDuration(j3aVar.getItemAnimator().i()).start();
                }
            }
        }
        int min = Math.min(vx5Var.i2, M6);
        int i9 = vx5Var.a2;
        if (i9 != min) {
            ValueAnimator ofInt = ValueAnimator.ofInt(i9, min);
            ofInt.addUpdateListener(new dc4(this, (byte) 21));
            arrayList.add(ofInt);
        }
        if (this.d) {
            if (M6 > vx5Var.i2) {
                ul.e3(new Runnable(this) {
                    public final ux5 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        int i10 = M6;
                        ux5 ux5Var = this.b;
                        switch (b) {
                            case 0:
                                vx5 vx5Var2 = ux5Var.e;
                                vx5Var2.L1.smoothScrollTo(0, i10 - vx5Var2.i2);
                                return;
                            default:
                                vx5 vx5Var3 = ux5Var.e;
                                vx5Var3.L1.smoothScrollTo(0, i10 - vx5Var3.i2);
                                return;
                        }
                    }
                });
            }
        } else if (kdVar3.getMeasuredHeight() + kdVar3.getScrollY() > M6) {
            ul.e3(new Runnable(this) {
                public final ux5 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    int i10 = M6;
                    ux5 ux5Var = this.b;
                    switch (b) {
                        case 0:
                            vx5 vx5Var2 = ux5Var.e;
                            vx5Var2.L1.smoothScrollTo(0, i10 - vx5Var2.i2);
                            return;
                        default:
                            vx5 vx5Var3 = ux5Var.e;
                            vx5Var3.L1.smoothScrollTo(0, i10 - vx5Var3.i2);
                            return;
                    }
                }
            });
        }
        if (!this.a && (animatorSet = vx5Var.T1) != null) {
            animatorSet.playTogether(arrayList);
            vx5Var.T1.addListener(new tx5(this, (byte) 0));
            vx5Var.T1.start();
            this.a = true;
        }
        if (vx5Var.T1 == null) {
            vx5Var.a2 = min;
            vx5Var.b.invalidate();
        }
        setMeasuredDimension(size, Math.max(M6, M5));
        j3aVar.setTranslationY(0.0f);
    }
}
