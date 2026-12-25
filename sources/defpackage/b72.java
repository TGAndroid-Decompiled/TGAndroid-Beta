package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
public final class b72 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final nt4 b;
    public final int c;
    public final Object d;

    public b72(Object obj, nt4 nt4Var, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = nt4Var;
        this.c = i;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        int i = this.c;
        nt4 nt4Var = this.b;
        Object obj = this.d;
        int i2 = 2;
        switch (b) {
            case 0:
                d72 d72Var = (d72) obj;
                e72 e72Var = d72Var.b0;
                e72Var.getViewTreeObserver().removeOnPreDrawListener(this);
                int childCount = e72Var.N.getChildCount();
                AnimatorSet animatorSet = new AnimatorSet();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = e72Var.N.getChildAt(i3);
                    if (nt4Var != null) {
                        e72Var.N.getClass();
                        if (RecyclerView.U(childAt) < i) {
                        }
                    }
                    childAt.setAlpha(0.0f);
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, View.ALPHA, 0.0f, 1.0f);
                    ofFloat.setStartDelay((int) ((Math.min(e72Var.N.getMeasuredHeight(), Math.max(0, childAt.getTop())) / e72Var.N.getMeasuredHeight()) * 100.0f));
                    ofFloat.setDuration(200L);
                    animatorSet.playTogether(ofFloat);
                }
                animatorSet.addListener(new a72(this));
                d72Var.Y.d();
                animatorSet.start();
                if (nt4Var != null && nt4Var.getParent() == null) {
                    e72Var.N.addView(nt4Var);
                    go9 layoutManager = e72Var.N.getLayoutManager();
                    if (layoutManager != null) {
                        layoutManager.L(nt4Var);
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(nt4Var, View.ALPHA, nt4Var.getAlpha(), 0.0f);
                        ofFloat2.addListener(new a72(this, layoutManager));
                        ofFloat2.start();
                    }
                }
                return true;
            case 1:
                ok2 ok2Var = (ok2) obj;
                ok2Var.c.getViewTreeObserver().removeOnPreDrawListener(this);
                int childCount2 = ok2Var.c.getChildCount();
                AnimatorSet animatorSet2 = new AnimatorSet();
                for (int i4 = 0; i4 < childCount2; i4++) {
                    View childAt2 = ok2Var.c.getChildAt(i4);
                    if (childAt2 != nt4Var) {
                        ok2Var.c.getClass();
                        if (RecyclerView.U(childAt2) >= i) {
                            childAt2.setAlpha(0.0f);
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(childAt2, View.ALPHA, 0.0f, 1.0f);
                            ofFloat3.setStartDelay((int) ((Math.min(ok2Var.c.getMeasuredHeight(), Math.max(0, childAt2.getTop())) / ok2Var.c.getMeasuredHeight()) * 100.0f));
                            ofFloat3.setDuration(200L);
                            animatorSet2.playTogether(ofFloat3);
                        }
                    }
                }
                if (nt4Var != null && nt4Var.getParent() == null) {
                    ok2Var.c.addView(nt4Var);
                    go9 layoutManager2 = ok2Var.c.getLayoutManager();
                    if (layoutManager2 != null) {
                        layoutManager2.L(nt4Var);
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(nt4Var, View.ALPHA, nt4Var.getAlpha(), 0.0f);
                        ofFloat4.addListener(new xi2(this, layoutManager2));
                        ofFloat4.start();
                    }
                }
                animatorSet2.start();
                return true;
            case 2:
                float f = 0.0f;
                vp4 vp4Var = (vp4) obj;
                vp4Var.getViewTreeObserver().removeOnPreDrawListener(this);
                ew ewVar = vp4Var.b;
                int childCount3 = ewVar.getChildCount();
                AnimatorSet animatorSet3 = new AnimatorSet();
                int i5 = 0;
                while (i5 < childCount3) {
                    View childAt3 = ewVar.getChildAt(i5);
                    if (nt4Var != null) {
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
                animatorSet3.addListener(new jp4(this));
                vp4Var.p0.d();
                animatorSet3.start();
                if (nt4Var != null && nt4Var.getParent() == null) {
                    ewVar.addView(nt4Var);
                    go9 layoutManager3 = ewVar.getLayoutManager();
                    if (layoutManager3 != null) {
                        layoutManager3.L(nt4Var);
                        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(nt4Var, View.ALPHA, nt4Var.getAlpha(), 0.0f);
                        ofFloat6.addListener(new jp4(this, layoutManager3));
                        ofFloat6.start();
                    }
                }
                return true;
            default:
                zm9 zm9Var = (zm9) obj;
                SparseArray sparseArray = zm9Var.b;
                un9 un9Var = zm9Var.a;
                un9Var.getViewTreeObserver().removeOnPreDrawListener(this);
                zm9Var.h.remove(this);
                int childCount4 = un9Var.getChildCount();
                AnimatorSet animatorSet4 = new AnimatorSet();
                int i6 = 0;
                while (i6 < childCount4) {
                    View childAt4 = un9Var.getChildAt(i6);
                    un9Var.getClass();
                    int U = RecyclerView.U(childAt4);
                    if (childAt4 != nt4Var && U >= i - 1 && sparseArray.get(U, null) == null) {
                        sparseArray.put(U, Float.valueOf(0.0f));
                        zm9Var.d = true;
                        un9Var.invalidate();
                        float[] fArr = new float[i2];
                        
                        fArr[0] = 0.0f;
                        fArr[1] = 1.0f;
                        ValueAnimator ofFloat7 = ValueAnimator.ofFloat(fArr);
                        ofFloat7.addUpdateListener(new xz0(this, U, i2));
                        ofFloat7.addListener(new fp(this, U, (byte) 8));
                        ofFloat7.setStartDelay((int) ((Math.min(un9Var.getMeasuredHeight(), Math.max(0, childAt4.getTop())) / un9Var.getMeasuredHeight()) * 100.0f));
                        ofFloat7.setDuration(200L);
                        animatorSet4.playTogether(ofFloat7);
                    }
                    i6++;
                    i2 = 2;
                }
                zm9Var.g.add(animatorSet4);
                animatorSet4.start();
                animatorSet4.addListener(new fg8(this, animatorSet4, (byte) 10));
                return false;
        }
    }
}
