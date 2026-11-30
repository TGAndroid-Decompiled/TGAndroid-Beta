package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
public final class ala implements ViewTreeObserver.OnPreDrawListener {
    public final dka a;
    public final SparseBooleanArray b;
    public final ul4 c;
    public final int d;
    public final yma e;

    public ala(yma ymaVar, dka dkaVar, SparseBooleanArray sparseBooleanArray, ul4 ul4Var, int i) {
        this.e = ymaVar;
        this.a = dkaVar;
        this.b = sparseBooleanArray;
        this.c = ul4Var;
        this.d = i;
    }

    @Override
    public final boolean onPreDraw() {
        View childAt;
        yma ymaVar = this.e;
        ymaVar.getViewTreeObserver().removeOnPreDrawListener(this);
        final dka dkaVar = this.a;
        xa9 adapter = dkaVar.getAdapter();
        if (adapter != ymaVar.K && adapter != ymaVar.N && adapter != ymaVar.P && adapter != ymaVar.O) {
            int childCount = dkaVar.getChildCount();
            AnimatorSet animatorSet = new AnimatorSet();
            for (int i = 0; i < childCount; i++) {
                View childAt2 = dkaVar.getChildAt(i);
                ul4 ul4Var = this.c;
                if (childAt2 != ul4Var && RecyclerView.S(childAt2) >= this.d - 1) {
                    childAt2.setAlpha(0.0f);
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt2, View.ALPHA, 0.0f, 1.0f);
                    ofFloat.setStartDelay((int) ((Math.min(dkaVar.getMeasuredHeight(), Math.max(0, childAt2.getTop())) / dkaVar.getMeasuredHeight()) * 100.0f));
                    ofFloat.setDuration(200L);
                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            dka dkaVar2 = dkaVar;
                            switch (b) {
                                case 0:
                                    if (dkaVar2.f1()) {
                                        dkaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (dkaVar2.f1()) {
                                        dkaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    if (dkaVar2.f1()) {
                                        dkaVar2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    animatorSet.playTogether(ofFloat);
                }
                if (ul4Var != null && ul4Var.getParent() == null) {
                    dkaVar.addView(ul4Var);
                    fb9 layoutManager = dkaVar.getLayoutManager();
                    if (layoutManager != null) {
                        layoutManager.L(ul4Var);
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(ul4Var, View.ALPHA, ul4Var.getAlpha(), 0.0f);
                        ofFloat2.addListener(new gs9(this, layoutManager));
                        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                dka dkaVar2 = dkaVar;
                                switch (b) {
                                    case 0:
                                        if (dkaVar2.f1()) {
                                            dkaVar2.invalidate();
                                            return;
                                        }
                                        return;
                                    case 1:
                                        if (dkaVar2.f1()) {
                                            dkaVar2.invalidate();
                                            return;
                                        }
                                        return;
                                    default:
                                        if (dkaVar2.f1()) {
                                            dkaVar2.invalidate();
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
            int childCount2 = dkaVar.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                int Q = yma.Q(dkaVar.getChildAt(i2));
                if (Q != 0 && sparseBooleanArray.get(Q, false)) {
                    ymaVar.S1.put(Q, Float.valueOf(0.0f));
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat3.addUpdateListener(new q34(this, Q, dkaVar));
                    ofFloat3.addListener(new dn(this, Q, (byte) 12));
                    ofFloat3.setStartDelay((int) ((Math.min(dkaVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / dkaVar.getMeasuredHeight()) * 100.0f));
                    ofFloat3.setDuration(250L);
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            dka dkaVar2 = dkaVar;
                            switch (b) {
                                case 0:
                                    if (dkaVar2.f1()) {
                                        dkaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (dkaVar2.f1()) {
                                        dkaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    if (dkaVar2.f1()) {
                                        dkaVar2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    ofFloat3.start();
                }
                dkaVar.invalidate();
            }
        }
        return true;
    }
}
