package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class g66 extends ViewGroup {
    public boolean a;
    public final ArrayList b;
    public hp5 c;
    public boolean d;
    public final h66 e;

    public g66(h66 h66Var, Context context) {
        super(context);
        this.e = h66Var;
        this.b = new ArrayList();
    }

    public final void a(hp5 hp5Var, boolean z) {
        this.d = true;
        h66 h66Var = this.e;
        h66Var.Y1.k(hp5Var.getUid(), hp5Var);
        AnimatorSet animatorSet = h66Var.W1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            h66Var.W1.cancel();
        }
        this.a = false;
        if (z) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            h66Var.W1 = animatorSet2;
            animatorSet2.addListener(new f66(this, (byte) 1));
            h66Var.W1.setDuration(150L);
            h66Var.W1.setInterpolator(k93.f);
            ArrayList arrayList = this.b;
            arrayList.clear();
            arrayList.add(ObjectAnimator.ofFloat(hp5Var, View.SCALE_X, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(hp5Var, View.SCALE_Y, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(hp5Var, View.ALPHA, 0.0f, 1.0f));
        }
        addView(hp5Var);
    }

    public final void b(hp5 hp5Var) {
        this.d = false;
        h66 h66Var = this.e;
        h66Var.Y1.l(hp5Var.getUid());
        hp5Var.setOnClickListener(null);
        AnimatorSet animatorSet = h66Var.W1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            h66Var.W1.cancel();
        }
        this.a = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        h66Var.W1 = animatorSet2;
        animatorSet2.addListener(new v5(this, hp5Var, (byte) 29));
        h66Var.W1.setDuration(150L);
        this.c = hp5Var;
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
        vo9 N;
        AnimatorSet animatorSet;
        le leVar;
        int i4;
        h66 h66Var = this.e;
        le leVar2 = h66Var.O1;
        bda bdaVar = h66Var.m1;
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
            if (!(childAt instanceof hp5)) {
                leVar = leVar2;
            } else {
                leVar = leVar2;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cn.M(32.0f), 1073741824));
                if (childAt != this.c && childAt.getMeasuredWidth() + i6 > M) {
                    M2 = hd9.v(8.0f, childAt.getMeasuredHeight(), M2);
                    i6 = 0;
                }
                if (childAt.getMeasuredWidth() + i7 > M) {
                    M3 = hd9.v(8.0f, childAt.getMeasuredHeight(), M3);
                    i7 = 0;
                }
                int M4 = cn.M(13.0f) + i6;
                if (!this.a) {
                    hp5 hp5Var = this.c;
                    if (childAt == hp5Var) {
                        childAt.setTranslationX(cn.M(13.0f) + i7);
                        childAt.setTranslationY(M3);
                    } else if (hp5Var != null) {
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
                    i6 = hd9.v(9.0f, childAt.getMeasuredWidth(), i6);
                }
                i7 = hd9.v(9.0f, childAt.getMeasuredWidth(), i7);
            }
            i5++;
            leVar2 = leVar;
        }
        le leVar3 = leVar2;
        int M5 = cn.M(42.0f) + M3;
        final int M6 = cn.M(42.0f) + M2;
        if (h66Var.f2 != null) {
            if (h66Var.Z1) {
                d = Math.min(h66Var.l2, M6);
            } else {
                d = 0;
            }
        } else {
            d = y50.d(52.0f, Math.min(h66Var.l2, M6), 0);
        }
        int i8 = h66Var.n2;
        if (h66Var.f2 == null && h66Var.Y1.m() > 0) {
            i3 = cn.M(56.0f);
        } else {
            i3 = 0;
        }
        h66Var.n2 = i3;
        if (d != h66Var.h2 || i8 != i3) {
            h66Var.h2 = d;
            if (bdaVar.getAdapter() != null && bdaVar.getAdapter().b() > 0 && (N = bdaVar.N(0)) != null) {
                bdaVar.getAdapter().g(0);
                h66Var.K1.g1(0, N.a.getTop() - bdaVar.getPaddingTop());
                if (bdaVar.getItemAnimator() != null) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new xg0(this, (byte) 5));
                    ofFloat.setDuration(bdaVar.getItemAnimator().i()).start();
                }
            }
        }
        int min = Math.min(h66Var.l2, M6);
        int i9 = h66Var.d2;
        if (i9 != min) {
            ValueAnimator ofInt = ValueAnimator.ofInt(i9, min);
            ofInt.addUpdateListener(new lh4(this, (byte) 26));
            arrayList.add(ofInt);
        }
        if (this.d) {
            if (M6 > h66Var.l2) {
                cn.g3(new Runnable(this) {
                    public final g66 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        int i10 = M6;
                        g66 g66Var = this.b;
                        switch (b) {
                            case 0:
                                h66 h66Var2 = g66Var.e;
                                h66Var2.O1.smoothScrollTo(0, i10 - h66Var2.l2);
                                return;
                            default:
                                h66 h66Var3 = g66Var.e;
                                h66Var3.O1.smoothScrollTo(0, i10 - h66Var3.l2);
                                return;
                        }
                    }
                });
            }
        } else if (leVar3.getMeasuredHeight() + leVar3.getScrollY() > M6) {
            cn.g3(new Runnable(this) {
                public final g66 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    int i10 = M6;
                    g66 g66Var = this.b;
                    switch (b) {
                        case 0:
                            h66 h66Var2 = g66Var.e;
                            h66Var2.O1.smoothScrollTo(0, i10 - h66Var2.l2);
                            return;
                        default:
                            h66 h66Var3 = g66Var.e;
                            h66Var3.O1.smoothScrollTo(0, i10 - h66Var3.l2);
                            return;
                    }
                }
            });
        }
        if (!this.a && (animatorSet = h66Var.W1) != null) {
            animatorSet.playTogether(arrayList);
            h66Var.W1.addListener(new f66(this, (byte) 0));
            h66Var.W1.start();
            this.a = true;
        }
        if (h66Var.W1 == null) {
            h66Var.d2 = min;
            h66Var.b.invalidate();
        }
        setMeasuredDimension(size, Math.max(M6, M5));
        bdaVar.setTranslationY(0.0f);
    }
}
