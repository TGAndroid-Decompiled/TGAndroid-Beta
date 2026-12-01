package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class mw5 extends ViewGroup {
    public boolean a;
    public final ArrayList b;
    public ag5 c;
    public boolean d;
    public final nw5 e;

    public mw5(nw5 nw5Var, Context context) {
        super(context);
        this.e = nw5Var;
        this.b = new ArrayList();
    }

    public final void a(ag5 ag5Var, boolean z) {
        this.d = true;
        nw5 nw5Var = this.e;
        nw5Var.V1.k(ag5Var.getUid(), ag5Var);
        AnimatorSet animatorSet = nw5Var.T1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            nw5Var.T1.cancel();
        }
        this.a = false;
        if (z) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            nw5Var.T1 = animatorSet2;
            animatorSet2.addListener(new lw5(this, (byte) 1));
            nw5Var.T1.setDuration(150L);
            nw5Var.T1.setInterpolator(q53.f);
            ArrayList arrayList = this.b;
            arrayList.clear();
            arrayList.add(ObjectAnimator.ofFloat(ag5Var, View.SCALE_X, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(ag5Var, View.SCALE_Y, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(ag5Var, View.ALPHA, 0.0f, 1.0f));
        }
        addView(ag5Var);
    }

    public final void b(ag5 ag5Var) {
        this.d = false;
        nw5 nw5Var = this.e;
        nw5Var.V1.l(ag5Var.getUid());
        ag5Var.setOnClickListener(null);
        AnimatorSet animatorSet = nw5Var.T1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            nw5Var.T1.cancel();
        }
        this.a = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        nw5Var.T1 = animatorSet2;
        animatorSet2.addListener(new v5(this, ag5Var, (byte) 27));
        nw5Var.T1.setDuration(150L);
        this.c = ag5Var;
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
        yc9 L;
        AnimatorSet animatorSet;
        xc xcVar;
        int i4;
        nw5 nw5Var = this.e;
        xc xcVar2 = nw5Var.L1;
        b1a b1aVar = nw5Var.j1;
        int childCount = getChildCount();
        int size = View.MeasureSpec.getSize(i);
        int M = size - gl.M(26.0f);
        int M2 = gl.M(10.0f);
        int M3 = gl.M(10.0f);
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            arrayList = this.b;
            if (i5 >= childCount) {
                break;
            }
            View childAt = getChildAt(i5);
            if (!(childAt instanceof ag5)) {
                xcVar = xcVar2;
            } else {
                xcVar = xcVar2;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(32.0f), 1073741824));
                if (childAt != this.c && childAt.getMeasuredWidth() + i6 > M) {
                    M2 = mm9.v(8.0f, childAt.getMeasuredHeight(), M2);
                    i6 = 0;
                }
                if (childAt.getMeasuredWidth() + i7 > M) {
                    M3 = mm9.v(8.0f, childAt.getMeasuredHeight(), M3);
                    i7 = 0;
                }
                int M4 = gl.M(13.0f) + i6;
                if (!this.a) {
                    ag5 ag5Var = this.c;
                    if (childAt == ag5Var) {
                        childAt.setTranslationX(gl.M(13.0f) + i7);
                        childAt.setTranslationY(M3);
                    } else if (ag5Var != null) {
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
                    i6 = mm9.v(9.0f, childAt.getMeasuredWidth(), i6);
                }
                i7 = mm9.v(9.0f, childAt.getMeasuredWidth(), i7);
            }
            i5++;
            xcVar2 = xcVar;
        }
        xc xcVar3 = xcVar2;
        int M5 = gl.M(42.0f) + M3;
        final int M6 = gl.M(42.0f) + M2;
        if (nw5Var.c2 != null) {
            if (nw5Var.W1) {
                d = Math.min(nw5Var.i2, M6);
            } else {
                d = 0;
            }
        } else {
            d = m00.d(52.0f, Math.min(nw5Var.i2, M6), 0);
        }
        int i8 = nw5Var.k2;
        if (nw5Var.c2 == null && nw5Var.V1.m() > 0) {
            i3 = gl.M(56.0f);
        } else {
            i3 = 0;
        }
        nw5Var.k2 = i3;
        if (d != nw5Var.e2 || i8 != i3) {
            nw5Var.e2 = d;
            if (b1aVar.getAdapter() != null && b1aVar.getAdapter().b() > 0 && (L = b1aVar.L(0)) != null) {
                b1aVar.getAdapter().g(0);
                nw5Var.H1.g1(0, L.a.getTop() - b1aVar.getPaddingTop());
                if (b1aVar.getItemAnimator() != null) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new me0(this, (byte) 6));
                    ofFloat.setDuration(b1aVar.getItemAnimator().i()).start();
                }
            }
        }
        int min = Math.min(nw5Var.i2, M6);
        int i9 = nw5Var.a2;
        if (i9 != min) {
            ValueAnimator ofInt = ValueAnimator.ofInt(i9, min);
            ofInt.addUpdateListener(new dh4(this, (byte) 17));
            arrayList.add(ofInt);
        }
        if (this.d) {
            if (M6 > nw5Var.i2) {
                gl.d3(new Runnable(this) {
                    public final mw5 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        int i10 = M6;
                        mw5 mw5Var = this.b;
                        switch (b) {
                            case 0:
                                nw5 nw5Var2 = mw5Var.e;
                                nw5Var2.L1.smoothScrollTo(0, i10 - nw5Var2.i2);
                                return;
                            default:
                                nw5 nw5Var3 = mw5Var.e;
                                nw5Var3.L1.smoothScrollTo(0, i10 - nw5Var3.i2);
                                return;
                        }
                    }
                });
            }
        } else if (xcVar3.getMeasuredHeight() + xcVar3.getScrollY() > M6) {
            gl.d3(new Runnable(this) {
                public final mw5 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    int i10 = M6;
                    mw5 mw5Var = this.b;
                    switch (b) {
                        case 0:
                            nw5 nw5Var2 = mw5Var.e;
                            nw5Var2.L1.smoothScrollTo(0, i10 - nw5Var2.i2);
                            return;
                        default:
                            nw5 nw5Var3 = mw5Var.e;
                            nw5Var3.L1.smoothScrollTo(0, i10 - nw5Var3.i2);
                            return;
                    }
                }
            });
        }
        if (!this.a && (animatorSet = nw5Var.T1) != null) {
            animatorSet.playTogether(arrayList);
            nw5Var.T1.addListener(new lw5(this, (byte) 0));
            nw5Var.T1.start();
            this.a = true;
        }
        if (nw5Var.T1 == null) {
            nw5Var.a2 = min;
            nw5Var.b.invalidate();
        }
        setMeasuredDimension(size, Math.max(M6, M5));
        b1aVar.setTranslationY(0.0f);
    }
}
