package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
public final class uma implements ViewTreeObserver.OnPreDrawListener {
    public final xla a;
    public final SparseBooleanArray b;
    public final kn4 c;
    public final int d;
    public final toa e;

    public uma(toa toaVar, xla xlaVar, SparseBooleanArray sparseBooleanArray, kn4 kn4Var, int i) {
        this.e = toaVar;
        this.a = xlaVar;
        this.b = sparseBooleanArray;
        this.c = kn4Var;
        this.d = i;
    }

    @Override
    public final boolean onPreDraw() {
        View childAt;
        toa toaVar = this.e;
        toaVar.getViewTreeObserver().removeOnPreDrawListener(this);
        final xla xlaVar = this.a;
        rc9 adapter = xlaVar.getAdapter();
        if (adapter != toaVar.K && adapter != toaVar.N && adapter != toaVar.P && adapter != toaVar.O) {
            int childCount = xlaVar.getChildCount();
            AnimatorSet animatorSet = new AnimatorSet();
            for (int i = 0; i < childCount; i++) {
                View childAt2 = xlaVar.getChildAt(i);
                kn4 kn4Var = this.c;
                if (childAt2 != kn4Var && RecyclerView.S(childAt2) >= this.d - 1) {
                    childAt2.setAlpha(0.0f);
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt2, View.ALPHA, 0.0f, 1.0f);
                    ofFloat.setStartDelay((int) ((Math.min(xlaVar.getMeasuredHeight(), Math.max(0, childAt2.getTop())) / xlaVar.getMeasuredHeight()) * 100.0f));
                    ofFloat.setDuration(200L);
                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            xla xlaVar2 = xlaVar;
                            switch (b) {
                                case 0:
                                    if (xlaVar2.g1()) {
                                        xlaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (xlaVar2.g1()) {
                                        xlaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    if (xlaVar2.g1()) {
                                        xlaVar2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    animatorSet.playTogether(ofFloat);
                }
                if (kn4Var != null && kn4Var.getParent() == null) {
                    xlaVar.addView(kn4Var);
                    zc9 layoutManager = xlaVar.getLayoutManager();
                    if (layoutManager != null) {
                        layoutManager.L(kn4Var);
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(kn4Var, View.ALPHA, kn4Var.getAlpha(), 0.0f);
                        ofFloat2.addListener(new qb9(this, layoutManager));
                        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                xla xlaVar2 = xlaVar;
                                switch (b) {
                                    case 0:
                                        if (xlaVar2.g1()) {
                                            xlaVar2.invalidate();
                                            return;
                                        }
                                        return;
                                    case 1:
                                        if (xlaVar2.g1()) {
                                            xlaVar2.invalidate();
                                            return;
                                        }
                                        return;
                                    default:
                                        if (xlaVar2.g1()) {
                                            xlaVar2.invalidate();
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
            int childCount2 = xlaVar.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                int Q = toa.Q(xlaVar.getChildAt(i2));
                if (Q != 0 && sparseBooleanArray.get(Q, false)) {
                    toaVar.S1.put(Q, Float.valueOf(0.0f));
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat3.addUpdateListener(new h54(this, Q, xlaVar));
                    ofFloat3.addListener(new pn(this, Q, (byte) 11));
                    ofFloat3.setStartDelay((int) ((Math.min(xlaVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / xlaVar.getMeasuredHeight()) * 100.0f));
                    ofFloat3.setDuration(250L);
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            xla xlaVar2 = xlaVar;
                            switch (b) {
                                case 0:
                                    if (xlaVar2.g1()) {
                                        xlaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (xlaVar2.g1()) {
                                        xlaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    if (xlaVar2.g1()) {
                                        xlaVar2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    ofFloat3.start();
                }
                xlaVar.invalidate();
            }
        }
        return true;
    }
}
