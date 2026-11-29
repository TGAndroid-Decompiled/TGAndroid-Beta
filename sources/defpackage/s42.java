package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
public final class s42 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final xl4 b;
    public final int c;
    public final Object d;

    public s42(Object obj, xl4 xl4Var, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = xl4Var;
        this.c = i;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        int i = this.c;
        xl4 xl4Var = this.b;
        Object obj = this.d;
        int i2 = 2;
        switch (b) {
            case 0:
                u42 u42Var = (u42) obj;
                v42 v42Var = u42Var.Y;
                v42Var.getViewTreeObserver().removeOnPreDrawListener(this);
                int childCount = v42Var.r.getChildCount();
                AnimatorSet animatorSet = new AnimatorSet();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = v42Var.r.getChildAt(i3);
                    if (xl4Var != null) {
                        v42Var.r.getClass();
                        if (RecyclerView.S(childAt) < i) {
                        }
                    }
                    childAt.setAlpha(0.0f);
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, View.ALPHA, 0.0f, 1.0f);
                    ofFloat.setStartDelay((int) ((Math.min(v42Var.r.getMeasuredHeight(), Math.max(0, childAt.getTop())) / v42Var.r.getMeasuredHeight()) * 100.0f));
                    ofFloat.setDuration(200L);
                    animatorSet.playTogether(ofFloat);
                }
                animatorSet.addListener(new r42(this));
                u42Var.V.d();
                animatorSet.start();
                if (xl4Var != null && xl4Var.getParent() == null) {
                    v42Var.r.addView(xl4Var);
                    ia9 layoutManager = v42Var.r.getLayoutManager();
                    if (layoutManager != null) {
                        layoutManager.L(xl4Var);
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(xl4Var, View.ALPHA, xl4Var.getAlpha(), 0.0f);
                        ofFloat2.addListener(new r42(this, layoutManager));
                        ofFloat2.start();
                    }
                }
                return true;
            case 1:
                hh2 hh2Var = (hh2) obj;
                hh2Var.c.getViewTreeObserver().removeOnPreDrawListener(this);
                int childCount2 = hh2Var.c.getChildCount();
                AnimatorSet animatorSet2 = new AnimatorSet();
                for (int i4 = 0; i4 < childCount2; i4++) {
                    View childAt2 = hh2Var.c.getChildAt(i4);
                    if (childAt2 != xl4Var) {
                        hh2Var.c.getClass();
                        if (RecyclerView.S(childAt2) >= i) {
                            childAt2.setAlpha(0.0f);
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(childAt2, View.ALPHA, 0.0f, 1.0f);
                            ofFloat3.setStartDelay((int) ((Math.min(hh2Var.c.getMeasuredHeight(), Math.max(0, childAt2.getTop())) / hh2Var.c.getMeasuredHeight()) * 100.0f));
                            ofFloat3.setDuration(200L);
                            animatorSet2.playTogether(ofFloat3);
                        }
                    }
                }
                if (xl4Var != null && xl4Var.getParent() == null) {
                    hh2Var.c.addView(xl4Var);
                    ia9 layoutManager2 = hh2Var.c.getLayoutManager();
                    if (layoutManager2 != null) {
                        layoutManager2.L(xl4Var);
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(xl4Var, View.ALPHA, xl4Var.getAlpha(), 0.0f);
                        ofFloat4.addListener(new c91(this, layoutManager2));
                        ofFloat4.start();
                    }
                }
                animatorSet2.start();
                return true;
            case 2:
                float f = 0.0f;
                fi4 fi4Var = (fi4) obj;
                fi4Var.getViewTreeObserver().removeOnPreDrawListener(this);
                fv fvVar = fi4Var.b;
                int childCount3 = fvVar.getChildCount();
                AnimatorSet animatorSet3 = new AnimatorSet();
                int i5 = 0;
                while (i5 < childCount3) {
                    View childAt3 = fvVar.getChildAt(i5);
                    if (xl4Var != null) {
                        fvVar.getClass();
                        if (RecyclerView.S(childAt3) < i) {
                            i5++;
                            f = 0.0f;
                        }
                    }
                    childAt3.setAlpha(f);
                    ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(childAt3, View.ALPHA, 0.0f, 1.0f);
                    ofFloat5.setStartDelay((int) ((Math.min(fvVar.getMeasuredHeight(), Math.max(0, childAt3.getTop())) / fvVar.getMeasuredHeight()) * 100.0f));
                    ofFloat5.setDuration(200L);
                    animatorSet3.playTogether(ofFloat5);
                    i5++;
                    f = 0.0f;
                }
                animatorSet3.addListener(new th4(this));
                fi4Var.m0.d();
                animatorSet3.start();
                if (xl4Var != null && xl4Var.getParent() == null) {
                    fvVar.addView(xl4Var);
                    ia9 layoutManager3 = fvVar.getLayoutManager();
                    if (layoutManager3 != null) {
                        layoutManager3.L(xl4Var);
                        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(xl4Var, View.ALPHA, xl4Var.getAlpha(), 0.0f);
                        ofFloat6.addListener(new th4(this, layoutManager3));
                        ofFloat6.start();
                    }
                }
                return true;
            default:
                x89 x89Var = (x89) obj;
                SparseArray sparseArray = x89Var.b;
                u99 u99Var = x89Var.a;
                u99Var.getViewTreeObserver().removeOnPreDrawListener(this);
                x89Var.h.remove(this);
                int childCount4 = u99Var.getChildCount();
                AnimatorSet animatorSet4 = new AnimatorSet();
                int i6 = 0;
                while (i6 < childCount4) {
                    View childAt4 = u99Var.getChildAt(i6);
                    u99Var.getClass();
                    int S = RecyclerView.S(childAt4);
                    if (childAt4 != xl4Var && S >= i - 1 && sparseArray.get(S, null) == null) {
                        sparseArray.put(S, Float.valueOf(0.0f));
                        x89Var.d = true;
                        u99Var.invalidate();
                        float[] fArr = new float[i2];
                        
                        fArr[0] = 0.0f;
                        fArr[1] = 1.0f;
                        ValueAnimator ofFloat7 = ValueAnimator.ofFloat(fArr);
                        ofFloat7.addUpdateListener(new cy0(this, S, (byte) 3));
                        ofFloat7.addListener(new eo(this, S, (byte) 9));
                        ofFloat7.setStartDelay((int) ((Math.min(u99Var.getMeasuredHeight(), Math.max(0, childAt4.getTop())) / u99Var.getMeasuredHeight()) * 100.0f));
                        ofFloat7.setDuration(200L);
                        animatorSet4.playTogether(ofFloat7);
                    }
                    i6++;
                    i2 = 2;
                }
                x89Var.g.add(animatorSet4);
                animatorSet4.start();
                animatorSet4.addListener(new gg8(this, animatorSet4, (byte) 8));
                return false;
        }
    }
}
