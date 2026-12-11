package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
public final class e52 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final ao4 b;
    public final int c;
    public final Object d;

    public e52(Object obj, ao4 ao4Var, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = ao4Var;
        this.c = i;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        int i = this.c;
        ao4 ao4Var = this.b;
        Object obj = this.d;
        int i2 = 2;
        switch (b) {
            case 0:
                g52 g52Var = (g52) obj;
                h52 h52Var = g52Var.Y;
                h52Var.getViewTreeObserver().removeOnPreDrawListener(this);
                int childCount = h52Var.K.getChildCount();
                AnimatorSet animatorSet = new AnimatorSet();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = h52Var.K.getChildAt(i3);
                    if (ao4Var != null) {
                        h52Var.K.getClass();
                        if (RecyclerView.S(childAt) < i) {
                        }
                    }
                    childAt.setAlpha(0.0f);
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, View.ALPHA, 0.0f, 1.0f);
                    ofFloat.setStartDelay((int) ((Math.min(h52Var.K.getMeasuredHeight(), Math.max(0, childAt.getTop())) / h52Var.K.getMeasuredHeight()) * 100.0f));
                    ofFloat.setDuration(200L);
                    animatorSet.playTogether(ofFloat);
                }
                animatorSet.addListener(new d52(this));
                g52Var.V.d();
                animatorSet.start();
                if (ao4Var != null && ao4Var.getParent() == null) {
                    h52Var.K.addView(ao4Var);
                    kf9 layoutManager = h52Var.K.getLayoutManager();
                    if (layoutManager != null) {
                        layoutManager.L(ao4Var);
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(ao4Var, View.ALPHA, ao4Var.getAlpha(), 0.0f);
                        ofFloat2.addListener(new d52(this, layoutManager));
                        ofFloat2.start();
                    }
                }
                return true;
            case 1:
                zh2 zh2Var = (zh2) obj;
                zh2Var.c.getViewTreeObserver().removeOnPreDrawListener(this);
                int childCount2 = zh2Var.c.getChildCount();
                AnimatorSet animatorSet2 = new AnimatorSet();
                for (int i4 = 0; i4 < childCount2; i4++) {
                    View childAt2 = zh2Var.c.getChildAt(i4);
                    if (childAt2 != ao4Var) {
                        zh2Var.c.getClass();
                        if (RecyclerView.S(childAt2) >= i) {
                            childAt2.setAlpha(0.0f);
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(childAt2, View.ALPHA, 0.0f, 1.0f);
                            ofFloat3.setStartDelay((int) ((Math.min(zh2Var.c.getMeasuredHeight(), Math.max(0, childAt2.getTop())) / zh2Var.c.getMeasuredHeight()) * 100.0f));
                            ofFloat3.setDuration(200L);
                            animatorSet2.playTogether(ofFloat3);
                        }
                    }
                }
                if (ao4Var != null && ao4Var.getParent() == null) {
                    zh2Var.c.addView(ao4Var);
                    kf9 layoutManager2 = zh2Var.c.getLayoutManager();
                    if (layoutManager2 != null) {
                        layoutManager2.L(ao4Var);
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(ao4Var, View.ALPHA, ao4Var.getAlpha(), 0.0f);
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
                bv bvVar = kk4Var.b;
                int childCount3 = bvVar.getChildCount();
                AnimatorSet animatorSet3 = new AnimatorSet();
                int i5 = 0;
                while (i5 < childCount3) {
                    View childAt3 = bvVar.getChildAt(i5);
                    if (ao4Var != null) {
                        bvVar.getClass();
                        if (RecyclerView.S(childAt3) < i) {
                            i5++;
                            f = 0.0f;
                        }
                    }
                    childAt3.setAlpha(f);
                    ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(childAt3, View.ALPHA, 0.0f, 1.0f);
                    ofFloat5.setStartDelay((int) ((Math.min(bvVar.getMeasuredHeight(), Math.max(0, childAt3.getTop())) / bvVar.getMeasuredHeight()) * 100.0f));
                    ofFloat5.setDuration(200L);
                    animatorSet3.playTogether(ofFloat5);
                    i5++;
                    f = 0.0f;
                }
                animatorSet3.addListener(new zj4(this));
                kk4Var.m0.d();
                animatorSet3.start();
                if (ao4Var != null && ao4Var.getParent() == null) {
                    bvVar.addView(ao4Var);
                    kf9 layoutManager3 = bvVar.getLayoutManager();
                    if (layoutManager3 != null) {
                        layoutManager3.L(ao4Var);
                        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(ao4Var, View.ALPHA, ao4Var.getAlpha(), 0.0f);
                        ofFloat6.addListener(new zj4(this, layoutManager3));
                        ofFloat6.start();
                    }
                }
                return true;
            default:
                ce9 ce9Var = (ce9) obj;
                SparseArray sparseArray = ce9Var.b;
                ye9 ye9Var = ce9Var.a;
                ye9Var.getViewTreeObserver().removeOnPreDrawListener(this);
                ce9Var.h.remove(this);
                int childCount4 = ye9Var.getChildCount();
                AnimatorSet animatorSet4 = new AnimatorSet();
                int i6 = 0;
                while (i6 < childCount4) {
                    View childAt4 = ye9Var.getChildAt(i6);
                    ye9Var.getClass();
                    int S = RecyclerView.S(childAt4);
                    if (childAt4 != ao4Var && S >= i - 1 && sparseArray.get(S, null) == null) {
                        sparseArray.put(S, Float.valueOf(0.0f));
                        ce9Var.d = true;
                        ye9Var.invalidate();
                        float[] fArr = new float[i2];
                        
                        fArr[0] = 0.0f;
                        fArr[1] = 1.0f;
                        ValueAnimator ofFloat7 = ValueAnimator.ofFloat(fArr);
                        ofFloat7.addUpdateListener(new ly0(this, S, (byte) 3));
                        ofFloat7.addListener(new co(this, S, (byte) 8));
                        ofFloat7.setStartDelay((int) ((Math.min(ye9Var.getMeasuredHeight(), Math.max(0, childAt4.getTop())) / ye9Var.getMeasuredHeight()) * 100.0f));
                        ofFloat7.setDuration(200L);
                        animatorSet4.playTogether(ofFloat7);
                    }
                    i6++;
                    i2 = 2;
                }
                ce9Var.g.add(animatorSet4);
                animatorSet4.start();
                animatorSet4.addListener(new hj8(this, animatorSet4, (byte) 9));
                return false;
        }
    }
}
