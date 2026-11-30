package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
public final class uja implements ViewTreeObserver.OnPreDrawListener {
    public final xia a;
    public final SparseBooleanArray b;
    public final pl4 c;
    public final int d;
    public final sla e;

    public uja(sla slaVar, xia xiaVar, SparseBooleanArray sparseBooleanArray, pl4 pl4Var, int i) {
        this.e = slaVar;
        this.a = xiaVar;
        this.b = sparseBooleanArray;
        this.c = pl4Var;
        this.d = i;
    }

    @Override
    public final boolean onPreDraw() {
        View childAt;
        sla slaVar = this.e;
        slaVar.getViewTreeObserver().removeOnPreDrawListener(this);
        final xia xiaVar = this.a;
        r99 adapter = xiaVar.getAdapter();
        if (adapter != slaVar.K && adapter != slaVar.N && adapter != slaVar.P && adapter != slaVar.O) {
            int childCount = xiaVar.getChildCount();
            AnimatorSet animatorSet = new AnimatorSet();
            for (int i = 0; i < childCount; i++) {
                View childAt2 = xiaVar.getChildAt(i);
                pl4 pl4Var = this.c;
                if (childAt2 != pl4Var && RecyclerView.S(childAt2) >= this.d - 1) {
                    childAt2.setAlpha(0.0f);
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt2, View.ALPHA, 0.0f, 1.0f);
                    ofFloat.setStartDelay((int) ((Math.min(xiaVar.getMeasuredHeight(), Math.max(0, childAt2.getTop())) / xiaVar.getMeasuredHeight()) * 100.0f));
                    ofFloat.setDuration(200L);
                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            xia xiaVar2 = xiaVar;
                            switch (b) {
                                case 0:
                                    if (xiaVar2.f1()) {
                                        xiaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (xiaVar2.f1()) {
                                        xiaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    if (xiaVar2.f1()) {
                                        xiaVar2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    animatorSet.playTogether(ofFloat);
                }
                if (pl4Var != null && pl4Var.getParent() == null) {
                    xiaVar.addView(pl4Var);
                    y99 layoutManager = xiaVar.getLayoutManager();
                    if (layoutManager != null) {
                        layoutManager.L(pl4Var);
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(pl4Var, View.ALPHA, pl4Var.getAlpha(), 0.0f);
                        ofFloat2.addListener(new zq9(this, layoutManager));
                        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                xia xiaVar2 = xiaVar;
                                switch (b) {
                                    case 0:
                                        if (xiaVar2.f1()) {
                                            xiaVar2.invalidate();
                                            return;
                                        }
                                        return;
                                    case 1:
                                        if (xiaVar2.f1()) {
                                            xiaVar2.invalidate();
                                            return;
                                        }
                                        return;
                                    default:
                                        if (xiaVar2.f1()) {
                                            xiaVar2.invalidate();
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
            int childCount2 = xiaVar.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                int Q = sla.Q(xiaVar.getChildAt(i2));
                if (Q != 0 && sparseBooleanArray.get(Q, false)) {
                    slaVar.S1.put(Q, Float.valueOf(0.0f));
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat3.addUpdateListener(new n34(this, Q, xiaVar));
                    ofFloat3.addListener(new cn(this, Q, (byte) 12));
                    ofFloat3.setStartDelay((int) ((Math.min(xiaVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / xiaVar.getMeasuredHeight()) * 100.0f));
                    ofFloat3.setDuration(250L);
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            xia xiaVar2 = xiaVar;
                            switch (b) {
                                case 0:
                                    if (xiaVar2.f1()) {
                                        xiaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (xiaVar2.f1()) {
                                        xiaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    if (xiaVar2.f1()) {
                                        xiaVar2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    ofFloat3.start();
                }
                xiaVar.invalidate();
            }
        }
        return true;
    }
}
