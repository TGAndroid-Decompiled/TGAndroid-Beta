package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
public final class m42 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final rm4 b;
    public final int c;
    public final Object d;

    public m42(Object obj, rm4 rm4Var, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = rm4Var;
        this.c = i;
    }

    @Override
    public final boolean onPreDraw() {
        int i;
        byte b = this.a;
        int i2 = this.c;
        rm4 rm4Var = this.b;
        Object obj = this.d;
        int i3 = 2;
        int i4 = 0;
        switch (b) {
            case 0:
                o42 o42Var = (o42) obj;
                p42 p42Var = o42Var.Y;
                p42Var.getViewTreeObserver().removeOnPreDrawListener(this);
                int childCount = p42Var.K.getChildCount();
                AnimatorSet animatorSet = new AnimatorSet();
                for (int i5 = 0; i5 < childCount; i5++) {
                    View childAt = p42Var.K.getChildAt(i5);
                    if (rm4Var != null) {
                        p42Var.K.getClass();
                        if (RecyclerView.S(childAt) < i2) {
                        }
                    }
                    childAt.setAlpha(0.0f);
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, View.ALPHA, 0.0f, 1.0f);
                    ofFloat.setStartDelay((int) ((Math.min(p42Var.K.getMeasuredHeight(), Math.max(0, childAt.getTop())) / p42Var.K.getMeasuredHeight()) * 100.0f));
                    ofFloat.setDuration(200L);
                    animatorSet.playTogether(ofFloat);
                }
                animatorSet.addListener(new l42(this));
                o42Var.V.d();
                animatorSet.start();
                if (rm4Var != null && rm4Var.getParent() == null) {
                    p42Var.K.addView(rm4Var);
                    kc9 layoutManager = p42Var.K.getLayoutManager();
                    if (layoutManager != null) {
                        layoutManager.L(rm4Var);
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(rm4Var, View.ALPHA, rm4Var.getAlpha(), 0.0f);
                        ofFloat2.addListener(new l42(this, layoutManager));
                        ofFloat2.start();
                    }
                }
                return true;
            case 1:
                eh2 eh2Var = (eh2) obj;
                eh2Var.c.getViewTreeObserver().removeOnPreDrawListener(this);
                int childCount2 = eh2Var.c.getChildCount();
                AnimatorSet animatorSet2 = new AnimatorSet();
                for (int i6 = 0; i6 < childCount2; i6++) {
                    View childAt2 = eh2Var.c.getChildAt(i6);
                    if (childAt2 != rm4Var) {
                        eh2Var.c.getClass();
                        if (RecyclerView.S(childAt2) >= i2) {
                            childAt2.setAlpha(0.0f);
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(childAt2, View.ALPHA, 0.0f, 1.0f);
                            ofFloat3.setStartDelay((int) ((Math.min(eh2Var.c.getMeasuredHeight(), Math.max(0, childAt2.getTop())) / eh2Var.c.getMeasuredHeight()) * 100.0f));
                            ofFloat3.setDuration(200L);
                            animatorSet2.playTogether(ofFloat3);
                        }
                    }
                }
                if (rm4Var != null && rm4Var.getParent() == null) {
                    eh2Var.c.addView(rm4Var);
                    kc9 layoutManager2 = eh2Var.c.getLayoutManager();
                    if (layoutManager2 != null) {
                        layoutManager2.L(rm4Var);
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(rm4Var, View.ALPHA, rm4Var.getAlpha(), 0.0f);
                        ofFloat4.addListener(new n81(this, layoutManager2));
                        ofFloat4.start();
                    }
                }
                animatorSet2.start();
                return true;
            case 2:
                int i7 = 0;
                float f = 0.0f;
                zi4 zi4Var = (zi4) obj;
                zi4Var.getViewTreeObserver().removeOnPreDrawListener(this);
                eu euVar = zi4Var.b;
                int childCount3 = euVar.getChildCount();
                AnimatorSet animatorSet3 = new AnimatorSet();
                int i8 = 0;
                while (i8 < childCount3) {
                    View childAt3 = euVar.getChildAt(i8);
                    if (rm4Var != null) {
                        euVar.getClass();
                        if (RecyclerView.S(childAt3) < i2) {
                            i8++;
                            f = 0.0f;
                            i7 = 0;
                        }
                    }
                    childAt3.setAlpha(f);
                    ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(childAt3, View.ALPHA, 0.0f, 1.0f);
                    ofFloat5.setStartDelay((int) ((Math.min(euVar.getMeasuredHeight(), Math.max(i7, childAt3.getTop())) / euVar.getMeasuredHeight()) * 100.0f));
                    ofFloat5.setDuration(200L);
                    animatorSet3.playTogether(ofFloat5);
                    i8++;
                    f = 0.0f;
                    i7 = 0;
                }
                animatorSet3.addListener(new oi4(this));
                zi4Var.m0.d();
                animatorSet3.start();
                if (rm4Var != null && rm4Var.getParent() == null) {
                    euVar.addView(rm4Var);
                    kc9 layoutManager3 = euVar.getLayoutManager();
                    if (layoutManager3 != null) {
                        layoutManager3.L(rm4Var);
                        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(rm4Var, View.ALPHA, rm4Var.getAlpha(), 0.0f);
                        ofFloat6.addListener(new oi4(this, layoutManager3));
                        ofFloat6.start();
                    }
                }
                return true;
            default:
                ya9 ya9Var = (ya9) obj;
                SparseArray sparseArray = ya9Var.b;
                ub9 ub9Var = ya9Var.a;
                ub9Var.getViewTreeObserver().removeOnPreDrawListener(this);
                ya9Var.h.remove(this);
                int childCount4 = ub9Var.getChildCount();
                AnimatorSet animatorSet4 = new AnimatorSet();
                int i9 = 0;
                while (i9 < childCount4) {
                    View childAt4 = ub9Var.getChildAt(i9);
                    ub9Var.getClass();
                    int S = RecyclerView.S(childAt4);
                    if (childAt4 != rm4Var && S >= i2 - 1 && sparseArray.get(S, null) == null) {
                        sparseArray.put(S, Float.valueOf(0.0f));
                        ya9Var.d = true;
                        ub9Var.invalidate();
                        float[] fArr = new float[i3];
                        
                        fArr[0] = 0.0f;
                        fArr[1] = 1.0f;
                        ValueAnimator ofFloat7 = ValueAnimator.ofFloat(fArr);
                        i = i4;
                        ofFloat7.addUpdateListener(new ox0(this, S, (byte) 3));
                        ofFloat7.addListener(new cn(this, S, (byte) 8));
                        ofFloat7.setStartDelay((int) ((Math.min(ub9Var.getMeasuredHeight(), Math.max(i4, childAt4.getTop())) / ub9Var.getMeasuredHeight()) * 100.0f));
                        ofFloat7.setDuration(200L);
                        Animator[] animatorArr = new Animator[1];
                        animatorArr[i] = ofFloat7;
                        animatorSet4.playTogether(animatorArr);
                    } else {
                        i = i4;
                    }
                    i9++;
                    i4 = i;
                    i3 = 2;
                }
                boolean z = i4;
                ya9Var.g.add(animatorSet4);
                animatorSet4.start();
                animatorSet4.addListener(new ki8(this, animatorSet4, (byte) 8));
                return z;
        }
    }
}
