package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
public final class gma implements ViewTreeObserver.OnPreDrawListener {
    public final jla a;
    public final SparseBooleanArray b;
    public final rm4 c;
    public final int d;
    public final foa e;

    public gma(foa foaVar, jla jlaVar, SparseBooleanArray sparseBooleanArray, rm4 rm4Var, int i) {
        this.e = foaVar;
        this.a = jlaVar;
        this.b = sparseBooleanArray;
        this.c = rm4Var;
        this.d = i;
    }

    @Override
    public final boolean onPreDraw() {
        View childAt;
        foa foaVar = this.e;
        foaVar.getViewTreeObserver().removeOnPreDrawListener(this);
        final jla jlaVar = this.a;
        cc9 adapter = jlaVar.getAdapter();
        if (adapter != foaVar.K && adapter != foaVar.N && adapter != foaVar.P && adapter != foaVar.O) {
            int childCount = jlaVar.getChildCount();
            AnimatorSet animatorSet = new AnimatorSet();
            for (int i = 0; i < childCount; i++) {
                View childAt2 = jlaVar.getChildAt(i);
                rm4 rm4Var = this.c;
                if (childAt2 != rm4Var && RecyclerView.S(childAt2) >= this.d - 1) {
                    childAt2.setAlpha(0.0f);
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt2, View.ALPHA, 0.0f, 1.0f);
                    ofFloat.setStartDelay((int) ((Math.min(jlaVar.getMeasuredHeight(), Math.max(0, childAt2.getTop())) / jlaVar.getMeasuredHeight()) * 100.0f));
                    ofFloat.setDuration(200L);
                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            jla jlaVar2 = jlaVar;
                            switch (b) {
                                case 0:
                                    if (jlaVar2.g1()) {
                                        jlaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (jlaVar2.g1()) {
                                        jlaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    if (jlaVar2.g1()) {
                                        jlaVar2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    animatorSet.playTogether(ofFloat);
                }
                if (rm4Var != null && rm4Var.getParent() == null) {
                    jlaVar.addView(rm4Var);
                    kc9 layoutManager = jlaVar.getLayoutManager();
                    if (layoutManager != null) {
                        layoutManager.L(rm4Var);
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(rm4Var, View.ALPHA, rm4Var.getAlpha(), 0.0f);
                        ofFloat2.addListener(new za9(this, layoutManager));
                        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                jla jlaVar2 = jlaVar;
                                switch (b) {
                                    case 0:
                                        if (jlaVar2.g1()) {
                                            jlaVar2.invalidate();
                                            return;
                                        }
                                        return;
                                    case 1:
                                        if (jlaVar2.g1()) {
                                            jlaVar2.invalidate();
                                            return;
                                        }
                                        return;
                                    default:
                                        if (jlaVar2.g1()) {
                                            jlaVar2.invalidate();
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                        ofFloat2.start();
                    }
                }
            }
            animatorSet.start();
            return true;
        }
        SparseBooleanArray sparseBooleanArray = this.b;
        if (sparseBooleanArray != null) {
            int childCount2 = jlaVar.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                int Q = foa.Q(jlaVar.getChildAt(i2));
                if (Q != 0 && sparseBooleanArray.get(Q, false)) {
                    foaVar.S1.put(Q, Float.valueOf(0.0f));
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat3.addUpdateListener(new m44(this, Q, jlaVar));
                    ofFloat3.addListener(new cn(this, Q, (byte) 11));
                    ofFloat3.setStartDelay((int) ((Math.min(jlaVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / jlaVar.getMeasuredHeight()) * 100.0f));
                    ofFloat3.setDuration(250L);
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            jla jlaVar2 = jlaVar;
                            switch (b) {
                                case 0:
                                    if (jlaVar2.g1()) {
                                        jlaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (jlaVar2.g1()) {
                                        jlaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    if (jlaVar2.g1()) {
                                        jlaVar2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    ofFloat3.start();
                }
                jlaVar.invalidate();
            }
        }
        return true;
    }
}
