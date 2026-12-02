package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
public final class vma implements ViewTreeObserver.OnPreDrawListener {
    public final yla a;
    public final SparseBooleanArray b;
    public final ln4 c;
    public final int d;
    public final uoa e;

    public vma(uoa uoaVar, yla ylaVar, SparseBooleanArray sparseBooleanArray, ln4 ln4Var, int i) {
        this.e = uoaVar;
        this.a = ylaVar;
        this.b = sparseBooleanArray;
        this.c = ln4Var;
        this.d = i;
    }

    @Override
    public final boolean onPreDraw() {
        View childAt;
        uoa uoaVar = this.e;
        uoaVar.getViewTreeObserver().removeOnPreDrawListener(this);
        final yla ylaVar = this.a;
        sc9 adapter = ylaVar.getAdapter();
        if (adapter != uoaVar.K && adapter != uoaVar.N && adapter != uoaVar.P && adapter != uoaVar.O) {
            int childCount = ylaVar.getChildCount();
            AnimatorSet animatorSet = new AnimatorSet();
            for (int i = 0; i < childCount; i++) {
                View childAt2 = ylaVar.getChildAt(i);
                ln4 ln4Var = this.c;
                if (childAt2 != ln4Var && RecyclerView.S(childAt2) >= this.d - 1) {
                    childAt2.setAlpha(0.0f);
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt2, View.ALPHA, 0.0f, 1.0f);
                    ofFloat.setStartDelay((int) ((Math.min(ylaVar.getMeasuredHeight(), Math.max(0, childAt2.getTop())) / ylaVar.getMeasuredHeight()) * 100.0f));
                    ofFloat.setDuration(200L);
                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            yla ylaVar2 = ylaVar;
                            switch (b) {
                                case 0:
                                    if (ylaVar2.g1()) {
                                        ylaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (ylaVar2.g1()) {
                                        ylaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    if (ylaVar2.g1()) {
                                        ylaVar2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    animatorSet.playTogether(ofFloat);
                }
                if (ln4Var != null && ln4Var.getParent() == null) {
                    ylaVar.addView(ln4Var);
                    ad9 layoutManager = ylaVar.getLayoutManager();
                    if (layoutManager != null) {
                        layoutManager.L(ln4Var);
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(ln4Var, View.ALPHA, ln4Var.getAlpha(), 0.0f);
                        ofFloat2.addListener(new rb9(this, layoutManager));
                        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                yla ylaVar2 = ylaVar;
                                switch (b) {
                                    case 0:
                                        if (ylaVar2.g1()) {
                                            ylaVar2.invalidate();
                                            return;
                                        }
                                        return;
                                    case 1:
                                        if (ylaVar2.g1()) {
                                            ylaVar2.invalidate();
                                            return;
                                        }
                                        return;
                                    default:
                                        if (ylaVar2.g1()) {
                                            ylaVar2.invalidate();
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
            int childCount2 = ylaVar.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                int Q = uoa.Q(ylaVar.getChildAt(i2));
                if (Q != 0 && sparseBooleanArray.get(Q, false)) {
                    uoaVar.S1.put(Q, Float.valueOf(0.0f));
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat3.addUpdateListener(new h54(this, Q, ylaVar));
                    ofFloat3.addListener(new pn(this, Q, (byte) 11));
                    ofFloat3.setStartDelay((int) ((Math.min(ylaVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / ylaVar.getMeasuredHeight()) * 100.0f));
                    ofFloat3.setDuration(250L);
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            yla ylaVar2 = ylaVar;
                            switch (b) {
                                case 0:
                                    if (ylaVar2.g1()) {
                                        ylaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (ylaVar2.g1()) {
                                        ylaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    if (ylaVar2.g1()) {
                                        ylaVar2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    ofFloat3.start();
                }
                ylaVar.invalidate();
            }
        }
        return true;
    }
}
