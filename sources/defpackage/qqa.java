package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
public final class qqa implements ViewTreeObserver.OnPreDrawListener {
    public final tpa a;
    public final SparseBooleanArray b;
    public final qo4 c;
    public final int d;
    public final qsa e;

    public qqa(qsa qsaVar, tpa tpaVar, SparseBooleanArray sparseBooleanArray, qo4 qo4Var, int i) {
        this.e = qsaVar;
        this.a = tpaVar;
        this.b = sparseBooleanArray;
        this.c = qo4Var;
        this.d = i;
    }

    @Override
    public final boolean onPreDraw() {
        View childAt;
        qsa qsaVar = this.e;
        qsaVar.getViewTreeObserver().removeOnPreDrawListener(this);
        final tpa tpaVar = this.a;
        ig9 adapter = tpaVar.getAdapter();
        if (adapter != qsaVar.K && adapter != qsaVar.N && adapter != qsaVar.P && adapter != qsaVar.O) {
            int childCount = tpaVar.getChildCount();
            AnimatorSet animatorSet = new AnimatorSet();
            for (int i = 0; i < childCount; i++) {
                View childAt2 = tpaVar.getChildAt(i);
                qo4 qo4Var = this.c;
                if (childAt2 != qo4Var && RecyclerView.T(childAt2) >= this.d - 1) {
                    childAt2.setAlpha(0.0f);
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt2, View.ALPHA, 0.0f, 1.0f);
                    ofFloat.setStartDelay((int) ((Math.min(tpaVar.getMeasuredHeight(), Math.max(0, childAt2.getTop())) / tpaVar.getMeasuredHeight()) * 100.0f));
                    ofFloat.setDuration(200L);
                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            tpa tpaVar2 = tpaVar;
                            switch (b) {
                                case 0:
                                    if (tpaVar2.g1()) {
                                        tpaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (tpaVar2.g1()) {
                                        tpaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    if (tpaVar2.g1()) {
                                        tpaVar2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    animatorSet.playTogether(ofFloat);
                }
                if (qo4Var != null && qo4Var.getParent() == null) {
                    tpaVar.addView(qo4Var);
                    pg9 layoutManager = tpaVar.getLayoutManager();
                    if (layoutManager != null) {
                        layoutManager.L(qo4Var);
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(qo4Var, View.ALPHA, qo4Var.getAlpha(), 0.0f);
                        ofFloat2.addListener(new z09(this, layoutManager));
                        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                tpa tpaVar2 = tpaVar;
                                switch (b) {
                                    case 0:
                                        if (tpaVar2.g1()) {
                                            tpaVar2.invalidate();
                                            return;
                                        }
                                        return;
                                    case 1:
                                        if (tpaVar2.g1()) {
                                            tpaVar2.invalidate();
                                            return;
                                        }
                                        return;
                                    default:
                                        if (tpaVar2.g1()) {
                                            tpaVar2.invalidate();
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
            int childCount2 = tpaVar.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                int S = qsa.S(tpaVar.getChildAt(i2));
                if (S != 0 && sparseBooleanArray.get(S, false)) {
                    qsaVar.U1.put(S, Float.valueOf(0.0f));
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat3.addUpdateListener(new e64(this, S, tpaVar, (byte) 4));
                    ofFloat3.addListener(new eo(this, S, (byte) 11));
                    ofFloat3.setStartDelay((int) ((Math.min(tpaVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / tpaVar.getMeasuredHeight()) * 100.0f));
                    ofFloat3.setDuration(250L);
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            tpa tpaVar2 = tpaVar;
                            switch (b) {
                                case 0:
                                    if (tpaVar2.g1()) {
                                        tpaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (tpaVar2.g1()) {
                                        tpaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    if (tpaVar2.g1()) {
                                        tpaVar2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    ofFloat3.start();
                }
                tpaVar.invalidate();
            }
        }
        return true;
    }
}
