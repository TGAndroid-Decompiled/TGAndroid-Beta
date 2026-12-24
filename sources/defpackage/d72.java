package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
public final class d72 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final pt4 b;
    public final int c;
    public final Object d;

    public d72(Object obj, pt4 pt4Var, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = pt4Var;
        this.c = i;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        int i = this.c;
        pt4 pt4Var = this.b;
        Object obj = this.d;
        int i2 = 2;
        switch (b) {
            case 0:
                f72 f72Var = (f72) obj;
                g72 g72Var = f72Var.b0;
                g72Var.getViewTreeObserver().removeOnPreDrawListener(this);
                int childCount = g72Var.N.getChildCount();
                AnimatorSet animatorSet = new AnimatorSet();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = g72Var.N.getChildAt(i3);
                    if (pt4Var != null) {
                        g72Var.N.getClass();
                        if (RecyclerView.U(childAt) < i) {
                        }
                    }
                    childAt.setAlpha(0.0f);
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, View.ALPHA, 0.0f, 1.0f);
                    ofFloat.setStartDelay((int) ((Math.min(g72Var.N.getMeasuredHeight(), Math.max(0, childAt.getTop())) / g72Var.N.getMeasuredHeight()) * 100.0f));
                    ofFloat.setDuration(200L);
                    animatorSet.playTogether(ofFloat);
                }
                animatorSet.addListener(new c72(this));
                f72Var.Y.d();
                animatorSet.start();
                if (pt4Var != null && pt4Var.getParent() == null) {
                    g72Var.N.addView(pt4Var);
                    gp9 layoutManager = g72Var.N.getLayoutManager();
                    if (layoutManager != null) {
                        layoutManager.L(pt4Var);
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(pt4Var, View.ALPHA, pt4Var.getAlpha(), 0.0f);
                        ofFloat2.addListener(new c72(this, layoutManager));
                        ofFloat2.start();
                    }
                }
                return true;
            case 1:
                qk2 qk2Var = (qk2) obj;
                qk2Var.c.getViewTreeObserver().removeOnPreDrawListener(this);
                int childCount2 = qk2Var.c.getChildCount();
                AnimatorSet animatorSet2 = new AnimatorSet();
                for (int i4 = 0; i4 < childCount2; i4++) {
                    View childAt2 = qk2Var.c.getChildAt(i4);
                    if (childAt2 != pt4Var) {
                        qk2Var.c.getClass();
                        if (RecyclerView.U(childAt2) >= i) {
                            childAt2.setAlpha(0.0f);
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(childAt2, View.ALPHA, 0.0f, 1.0f);
                            ofFloat3.setStartDelay((int) ((Math.min(qk2Var.c.getMeasuredHeight(), Math.max(0, childAt2.getTop())) / qk2Var.c.getMeasuredHeight()) * 100.0f));
                            ofFloat3.setDuration(200L);
                            animatorSet2.playTogether(ofFloat3);
                        }
                    }
                }
                if (pt4Var != null && pt4Var.getParent() == null) {
                    qk2Var.c.addView(pt4Var);
                    gp9 layoutManager2 = qk2Var.c.getLayoutManager();
                    if (layoutManager2 != null) {
                        layoutManager2.L(pt4Var);
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(pt4Var, View.ALPHA, pt4Var.getAlpha(), 0.0f);
                        ofFloat4.addListener(new zi2(this, layoutManager2));
                        ofFloat4.start();
                    }
                }
                animatorSet2.start();
                return true;
            case 2:
                float f = 0.0f;
                xp4 xp4Var = (xp4) obj;
                xp4Var.getViewTreeObserver().removeOnPreDrawListener(this);
                ew ewVar = xp4Var.b;
                int childCount3 = ewVar.getChildCount();
                AnimatorSet animatorSet3 = new AnimatorSet();
                int i5 = 0;
                while (i5 < childCount3) {
                    View childAt3 = ewVar.getChildAt(i5);
                    if (pt4Var != null) {
                        ewVar.getClass();
                        if (RecyclerView.U(childAt3) < i) {
                            i5++;
                            f = 0.0f;
                        }
                    }
                    childAt3.setAlpha(f);
                    ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(childAt3, View.ALPHA, 0.0f, 1.0f);
                    ofFloat5.setStartDelay((int) ((Math.min(ewVar.getMeasuredHeight(), Math.max(0, childAt3.getTop())) / ewVar.getMeasuredHeight()) * 100.0f));
                    ofFloat5.setDuration(200L);
                    animatorSet3.playTogether(ofFloat5);
                    i5++;
                    f = 0.0f;
                }
                animatorSet3.addListener(new lp4(this));
                xp4Var.p0.d();
                animatorSet3.start();
                if (pt4Var != null && pt4Var.getParent() == null) {
                    ewVar.addView(pt4Var);
                    gp9 layoutManager3 = ewVar.getLayoutManager();
                    if (layoutManager3 != null) {
                        layoutManager3.L(pt4Var);
                        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(pt4Var, View.ALPHA, pt4Var.getAlpha(), 0.0f);
                        ofFloat6.addListener(new lp4(this, layoutManager3));
                        ofFloat6.start();
                    }
                }
                return true;
            default:
                zn9 zn9Var = (zn9) obj;
                SparseArray sparseArray = zn9Var.b;
                uo9 uo9Var = zn9Var.a;
                uo9Var.getViewTreeObserver().removeOnPreDrawListener(this);
                zn9Var.h.remove(this);
                int childCount4 = uo9Var.getChildCount();
                AnimatorSet animatorSet4 = new AnimatorSet();
                int i6 = 0;
                while (i6 < childCount4) {
                    View childAt4 = uo9Var.getChildAt(i6);
                    uo9Var.getClass();
                    int U = RecyclerView.U(childAt4);
                    if (childAt4 != pt4Var && U >= i - 1 && sparseArray.get(U, null) == null) {
                        sparseArray.put(U, Float.valueOf(0.0f));
                        zn9Var.d = true;
                        uo9Var.invalidate();
                        float[] fArr = new float[i2];
                        
                        fArr[0] = 0.0f;
                        fArr[1] = 1.0f;
                        ValueAnimator ofFloat7 = ValueAnimator.ofFloat(fArr);
                        ofFloat7.addUpdateListener(new yz0(this, U, i2));
                        ofFloat7.addListener(new fp(this, U, (byte) 8));
                        ofFloat7.setStartDelay((int) ((Math.min(uo9Var.getMeasuredHeight(), Math.max(0, childAt4.getTop())) / uo9Var.getMeasuredHeight()) * 100.0f));
                        ofFloat7.setDuration(200L);
                        animatorSet4.playTogether(ofFloat7);
                    }
                    i6++;
                    i2 = 2;
                }
                zn9Var.g.add(animatorSet4);
                animatorSet4.start();
                animatorSet4.addListener(new fh8(this, animatorSet4, (byte) 10));
                return false;
        }
    }
}
