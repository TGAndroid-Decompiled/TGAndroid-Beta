package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
public final class i52 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final bo4 b;
    public final int c;
    public final Object d;

    public i52(Object obj, bo4 bo4Var, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = bo4Var;
        this.c = i;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        int i = this.c;
        bo4 bo4Var = this.b;
        Object obj = this.d;
        int i2 = 2;
        switch (b) {
            case 0:
                k52 k52Var = (k52) obj;
                l52 l52Var = k52Var.Y;
                l52Var.getViewTreeObserver().removeOnPreDrawListener(this);
                int childCount = l52Var.K.getChildCount();
                AnimatorSet animatorSet = new AnimatorSet();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = l52Var.K.getChildAt(i3);
                    if (bo4Var != null) {
                        l52Var.K.getClass();
                        if (RecyclerView.S(childAt) < i) {
                        }
                    }
                    childAt.setAlpha(0.0f);
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, View.ALPHA, 0.0f, 1.0f);
                    ofFloat.setStartDelay((int) ((Math.min(l52Var.K.getMeasuredHeight(), Math.max(0, childAt.getTop())) / l52Var.K.getMeasuredHeight()) * 100.0f));
                    ofFloat.setDuration(200L);
                    animatorSet.playTogether(ofFloat);
                }
                animatorSet.addListener(new h52(this));
                k52Var.V.d();
                animatorSet.start();
                if (bo4Var != null && bo4Var.getParent() == null) {
                    l52Var.K.addView(bo4Var);
                    tf9 layoutManager = l52Var.K.getLayoutManager();
                    if (layoutManager != null) {
                        layoutManager.L(bo4Var);
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(bo4Var, View.ALPHA, bo4Var.getAlpha(), 0.0f);
                        ofFloat2.addListener(new h52(this, layoutManager));
                        ofFloat2.start();
                    }
                }
                return true;
            case 1:
                ai2 ai2Var = (ai2) obj;
                ai2Var.c.getViewTreeObserver().removeOnPreDrawListener(this);
                int childCount2 = ai2Var.c.getChildCount();
                AnimatorSet animatorSet2 = new AnimatorSet();
                for (int i4 = 0; i4 < childCount2; i4++) {
                    View childAt2 = ai2Var.c.getChildAt(i4);
                    if (childAt2 != bo4Var) {
                        ai2Var.c.getClass();
                        if (RecyclerView.S(childAt2) >= i) {
                            childAt2.setAlpha(0.0f);
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(childAt2, View.ALPHA, 0.0f, 1.0f);
                            ofFloat3.setStartDelay((int) ((Math.min(ai2Var.c.getMeasuredHeight(), Math.max(0, childAt2.getTop())) / ai2Var.c.getMeasuredHeight()) * 100.0f));
                            ofFloat3.setDuration(200L);
                            animatorSet2.playTogether(ofFloat3);
                        }
                    }
                }
                if (bo4Var != null && bo4Var.getParent() == null) {
                    ai2Var.c.addView(bo4Var);
                    tf9 layoutManager2 = ai2Var.c.getLayoutManager();
                    if (layoutManager2 != null) {
                        layoutManager2.L(bo4Var);
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(bo4Var, View.ALPHA, bo4Var.getAlpha(), 0.0f);
                        ofFloat4.addListener(new l91(this, layoutManager2));
                        ofFloat4.start();
                    }
                }
                animatorSet2.start();
                return true;
            case 2:
                float f = 0.0f;
                kk4 kk4Var = (kk4) obj;
                kk4Var.getViewTreeObserver().removeOnPreDrawListener(this);
                cv cvVar = kk4Var.b;
                int childCount3 = cvVar.getChildCount();
                AnimatorSet animatorSet3 = new AnimatorSet();
                int i5 = 0;
                while (i5 < childCount3) {
                    View childAt3 = cvVar.getChildAt(i5);
                    if (bo4Var != null) {
                        cvVar.getClass();
                        if (RecyclerView.S(childAt3) < i) {
                            i5++;
                            f = 0.0f;
                        }
                    }
                    childAt3.setAlpha(f);
                    ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(childAt3, View.ALPHA, 0.0f, 1.0f);
                    ofFloat5.setStartDelay((int) ((Math.min(cvVar.getMeasuredHeight(), Math.max(0, childAt3.getTop())) / cvVar.getMeasuredHeight()) * 100.0f));
                    ofFloat5.setDuration(200L);
                    animatorSet3.playTogether(ofFloat5);
                    i5++;
                    f = 0.0f;
                }
                animatorSet3.addListener(new zj4(this));
                kk4Var.m0.d();
                animatorSet3.start();
                if (bo4Var != null && bo4Var.getParent() == null) {
                    cvVar.addView(bo4Var);
                    tf9 layoutManager3 = cvVar.getLayoutManager();
                    if (layoutManager3 != null) {
                        layoutManager3.L(bo4Var);
                        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(bo4Var, View.ALPHA, bo4Var.getAlpha(), 0.0f);
                        ofFloat6.addListener(new zj4(this, layoutManager3));
                        ofFloat6.start();
                    }
                }
                return true;
            default:
                le9 le9Var = (le9) obj;
                SparseArray sparseArray = le9Var.b;
                hf9 hf9Var = le9Var.a;
                hf9Var.getViewTreeObserver().removeOnPreDrawListener(this);
                le9Var.h.remove(this);
                int childCount4 = hf9Var.getChildCount();
                AnimatorSet animatorSet4 = new AnimatorSet();
                int i6 = 0;
                while (i6 < childCount4) {
                    View childAt4 = hf9Var.getChildAt(i6);
                    hf9Var.getClass();
                    int S = RecyclerView.S(childAt4);
                    if (childAt4 != bo4Var && S >= i - 1 && sparseArray.get(S, null) == null) {
                        sparseArray.put(S, Float.valueOf(0.0f));
                        le9Var.d = true;
                        hf9Var.invalidate();
                        float[] fArr = new float[i2];
                        
                        fArr[0] = 0.0f;
                        fArr[1] = 1.0f;
                        ValueAnimator ofFloat7 = ValueAnimator.ofFloat(fArr);
                        ofFloat7.addUpdateListener(new ly0(this, S, (byte) 3));
                        ofFloat7.addListener(new co(this, S, (byte) 8));
                        ofFloat7.setStartDelay((int) ((Math.min(hf9Var.getMeasuredHeight(), Math.max(0, childAt4.getTop())) / hf9Var.getMeasuredHeight()) * 100.0f));
                        ofFloat7.setDuration(200L);
                        animatorSet4.playTogether(ofFloat7);
                    }
                    i6++;
                    i2 = 2;
                }
                le9Var.g.add(animatorSet4);
                animatorSet4.start();
                animatorSet4.addListener(new qj8(this, animatorSet4, (byte) 9));
                return false;
        }
    }
}
