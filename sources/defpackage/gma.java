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
    public final sm4 c;
    public final int d;
    public final eoa e;

    public gma(eoa eoaVar, jla jlaVar, SparseBooleanArray sparseBooleanArray, sm4 sm4Var, int i) {
        this.e = eoaVar;
        this.a = jlaVar;
        this.b = sparseBooleanArray;
        this.c = sm4Var;
        this.d = i;
    }

    @Override
    public final boolean onPreDraw() {
        View childAt;
        eoa eoaVar = this.e;
        eoaVar.getViewTreeObserver().removeOnPreDrawListener(this);
        final jla jlaVar = this.a;
        bc9 adapter = jlaVar.getAdapter();
        if (adapter != eoaVar.K && adapter != eoaVar.N && adapter != eoaVar.P && adapter != eoaVar.O) {
            int childCount = jlaVar.getChildCount();
            AnimatorSet animatorSet = new AnimatorSet();
            for (int i = 0; i < childCount; i++) {
                View childAt2 = jlaVar.getChildAt(i);
                sm4 sm4Var = this.c;
                if (childAt2 != sm4Var && RecyclerView.S(childAt2) >= this.d - 1) {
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
                if (sm4Var != null && sm4Var.getParent() == null) {
                    jlaVar.addView(sm4Var);
                    jc9 layoutManager = jlaVar.getLayoutManager();
                    if (layoutManager != null) {
                        layoutManager.L(sm4Var);
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(sm4Var, View.ALPHA, sm4Var.getAlpha(), 0.0f);
                        ofFloat2.addListener(new ya9(this, layoutManager));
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
                int Q = eoa.Q(jlaVar.getChildAt(i2));
                if (Q != 0 && sparseBooleanArray.get(Q, false)) {
                    eoaVar.S1.put(Q, Float.valueOf(0.0f));
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat3.addUpdateListener(new n44(this, Q, jlaVar));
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
