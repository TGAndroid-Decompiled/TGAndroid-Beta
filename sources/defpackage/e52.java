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
    public final ro4 b;
    public final int c;
    public final Object d;

    public e52(Object obj, ro4 ro4Var, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = ro4Var;
        this.c = i;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        int i = this.c;
        ro4 ro4Var = this.b;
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
                    if (ro4Var != null) {
                        h52Var.K.getClass();
                        if (RecyclerView.T(childAt) < i) {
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
                if (ro4Var != null && ro4Var.getParent() == null) {
                    h52Var.K.addView(ro4Var);
                    qg9 layoutManager = h52Var.K.getLayoutManager();
                    if (layoutManager != null) {
                        layoutManager.L(ro4Var);
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(ro4Var, View.ALPHA, ro4Var.getAlpha(), 0.0f);
                        ofFloat2.addListener(new d52(this, layoutManager));
                        ofFloat2.start();
                    }
                }
                return true;
            case 1:
                ji2 ji2Var = (ji2) obj;
                ji2Var.c.getViewTreeObserver().removeOnPreDrawListener(this);
                int childCount2 = ji2Var.c.getChildCount();
                AnimatorSet animatorSet2 = new AnimatorSet();
                for (int i4 = 0; i4 < childCount2; i4++) {
                    View childAt2 = ji2Var.c.getChildAt(i4);
                    if (childAt2 != ro4Var) {
                        ji2Var.c.getClass();
                        if (RecyclerView.T(childAt2) >= i) {
                            childAt2.setAlpha(0.0f);
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(childAt2, View.ALPHA, 0.0f, 1.0f);
                            ofFloat3.setStartDelay((int) ((Math.min(ji2Var.c.getMeasuredHeight(), Math.max(0, childAt2.getTop())) / ji2Var.c.getMeasuredHeight()) * 100.0f));
                            ofFloat3.setDuration(200L);
                            animatorSet2.playTogether(ofFloat3);
                        }
                    }
                }
                if (ro4Var != null && ro4Var.getParent() == null) {
                    ji2Var.c.addView(ro4Var);
                    qg9 layoutManager2 = ji2Var.c.getLayoutManager();
                    if (layoutManager2 != null) {
                        layoutManager2.L(ro4Var);
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(ro4Var, View.ALPHA, ro4Var.getAlpha(), 0.0f);
                        ofFloat4.addListener(new o91(this, layoutManager2));
                        ofFloat4.start();
                    }
                }
                animatorSet2.start();
                return true;
            case 2:
                float f = 0.0f;
                zk4 zk4Var = (zk4) obj;
                zk4Var.getViewTreeObserver().removeOnPreDrawListener(this);
                cv cvVar = zk4Var.b;
                int childCount3 = cvVar.getChildCount();
                AnimatorSet animatorSet3 = new AnimatorSet();
                int i5 = 0;
                while (i5 < childCount3) {
                    View childAt3 = cvVar.getChildAt(i5);
                    if (ro4Var != null) {
                        cvVar.getClass();
                        if (RecyclerView.T(childAt3) < i) {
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
                animatorSet3.addListener(new ok4(this));
                zk4Var.m0.d();
                animatorSet3.start();
                if (ro4Var != null && ro4Var.getParent() == null) {
                    cvVar.addView(ro4Var);
                    qg9 layoutManager3 = cvVar.getLayoutManager();
                    if (layoutManager3 != null) {
                        layoutManager3.L(ro4Var);
                        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(ro4Var, View.ALPHA, ro4Var.getAlpha(), 0.0f);
                        ofFloat6.addListener(new ok4(this, layoutManager3));
                        ofFloat6.start();
                    }
                }
                return true;
            default:
                if9 if9Var = (if9) obj;
                SparseArray sparseArray = if9Var.b;
                eg9 eg9Var = if9Var.a;
                eg9Var.getViewTreeObserver().removeOnPreDrawListener(this);
                if9Var.h.remove(this);
                int childCount4 = eg9Var.getChildCount();
                AnimatorSet animatorSet4 = new AnimatorSet();
                int i6 = 0;
                while (i6 < childCount4) {
                    View childAt4 = eg9Var.getChildAt(i6);
                    eg9Var.getClass();
                    int T = RecyclerView.T(childAt4);
                    if (childAt4 != ro4Var && T >= i - 1 && sparseArray.get(T, null) == null) {
                        sparseArray.put(T, Float.valueOf(0.0f));
                        if9Var.d = true;
                        eg9Var.invalidate();
                        float[] fArr = new float[i2];
                        
                        fArr[0] = 0.0f;
                        fArr[1] = 1.0f;
                        ValueAnimator ofFloat7 = ValueAnimator.ofFloat(fArr);
                        ofFloat7.addUpdateListener(new ly0(this, T, (byte) 3));
                        ofFloat7.addListener(new eo(this, T, (byte) 8));
                        ofFloat7.setStartDelay((int) ((Math.min(eg9Var.getMeasuredHeight(), Math.max(0, childAt4.getTop())) / eg9Var.getMeasuredHeight()) * 100.0f));
                        ofFloat7.setDuration(200L);
                        animatorSet4.playTogether(ofFloat7);
                    }
                    i6++;
                    i2 = 2;
                }
                if9Var.g.add(animatorSet4);
                animatorSet4.start();
                animatorSet4.addListener(new a98(this, animatorSet4, (byte) 10));
                return false;
        }
    }
}
