package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
public final class dma implements ViewTreeObserver.OnPreDrawListener {
    public final gla a;
    public final SparseBooleanArray b;
    public final rm4 c;
    public final int d;
    public final coa e;

    public dma(coa coaVar, gla glaVar, SparseBooleanArray sparseBooleanArray, rm4 rm4Var, int i) {
        this.e = coaVar;
        this.a = glaVar;
        this.b = sparseBooleanArray;
        this.c = rm4Var;
        this.d = i;
    }

    @Override
    public final boolean onPreDraw() {
        View childAt;
        coa coaVar = this.e;
        coaVar.getViewTreeObserver().removeOnPreDrawListener(this);
        final gla glaVar = this.a;
        yb9 adapter = glaVar.getAdapter();
        if (adapter != coaVar.K && adapter != coaVar.N && adapter != coaVar.P && adapter != coaVar.O) {
            int childCount = glaVar.getChildCount();
            AnimatorSet animatorSet = new AnimatorSet();
            for (int i = 0; i < childCount; i++) {
                View childAt2 = glaVar.getChildAt(i);
                rm4 rm4Var = this.c;
                if (childAt2 != rm4Var && RecyclerView.S(childAt2) >= this.d - 1) {
                    childAt2.setAlpha(0.0f);
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt2, View.ALPHA, 0.0f, 1.0f);
                    ofFloat.setStartDelay((int) ((Math.min(glaVar.getMeasuredHeight(), Math.max(0, childAt2.getTop())) / glaVar.getMeasuredHeight()) * 100.0f));
                    ofFloat.setDuration(200L);
                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            gla glaVar2 = glaVar;
                            switch (b) {
                                case 0:
                                    if (glaVar2.g1()) {
                                        glaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (glaVar2.g1()) {
                                        glaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    if (glaVar2.g1()) {
                                        glaVar2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    animatorSet.playTogether(ofFloat);
                }
                if (rm4Var != null && rm4Var.getParent() == null) {
                    glaVar.addView(rm4Var);
                    gc9 layoutManager = glaVar.getLayoutManager();
                    if (layoutManager != null) {
                        layoutManager.L(rm4Var);
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(rm4Var, View.ALPHA, rm4Var.getAlpha(), 0.0f);
                        ofFloat2.addListener(new va9(this, layoutManager));
                        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                gla glaVar2 = glaVar;
                                switch (b) {
                                    case 0:
                                        if (glaVar2.g1()) {
                                            glaVar2.invalidate();
                                            return;
                                        }
                                        return;
                                    case 1:
                                        if (glaVar2.g1()) {
                                            glaVar2.invalidate();
                                            return;
                                        }
                                        return;
                                    default:
                                        if (glaVar2.g1()) {
                                            glaVar2.invalidate();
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
            int childCount2 = glaVar.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                int Q = coa.Q(glaVar.getChildAt(i2));
                if (Q != 0 && sparseBooleanArray.get(Q, false)) {
                    coaVar.S1.put(Q, Float.valueOf(0.0f));
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat3.addUpdateListener(new m44(this, Q, glaVar));
                    ofFloat3.addListener(new cn(this, Q, (byte) 11));
                    ofFloat3.setStartDelay((int) ((Math.min(glaVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / glaVar.getMeasuredHeight()) * 100.0f));
                    ofFloat3.setDuration(250L);
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            gla glaVar2 = glaVar;
                            switch (b) {
                                case 0:
                                    if (glaVar2.g1()) {
                                        glaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (glaVar2.g1()) {
                                        glaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    if (glaVar2.g1()) {
                                        glaVar2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    ofFloat3.start();
                }
                glaVar.invalidate();
            }
        }
        return true;
    }
}
