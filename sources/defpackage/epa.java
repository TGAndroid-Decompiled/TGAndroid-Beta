package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
public final class epa implements ViewTreeObserver.OnPreDrawListener {
    public final hoa a;
    public final SparseBooleanArray b;
    public final ao4 c;
    public final int d;
    public final era e;

    public epa(era eraVar, hoa hoaVar, SparseBooleanArray sparseBooleanArray, ao4 ao4Var, int i) {
        this.e = eraVar;
        this.a = hoaVar;
        this.b = sparseBooleanArray;
        this.c = ao4Var;
        this.d = i;
    }

    @Override
    public final boolean onPreDraw() {
        View childAt;
        era eraVar = this.e;
        eraVar.getViewTreeObserver().removeOnPreDrawListener(this);
        final hoa hoaVar = this.a;
        df9 adapter = hoaVar.getAdapter();
        if (adapter != eraVar.K && adapter != eraVar.N && adapter != eraVar.P && adapter != eraVar.O) {
            int childCount = hoaVar.getChildCount();
            AnimatorSet animatorSet = new AnimatorSet();
            for (int i = 0; i < childCount; i++) {
                View childAt2 = hoaVar.getChildAt(i);
                ao4 ao4Var = this.c;
                if (childAt2 != ao4Var && RecyclerView.S(childAt2) >= this.d - 1) {
                    childAt2.setAlpha(0.0f);
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt2, View.ALPHA, 0.0f, 1.0f);
                    ofFloat.setStartDelay((int) ((Math.min(hoaVar.getMeasuredHeight(), Math.max(0, childAt2.getTop())) / hoaVar.getMeasuredHeight()) * 100.0f));
                    ofFloat.setDuration(200L);
                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            hoa hoaVar2 = hoaVar;
                            switch (b) {
                                case 0:
                                    if (hoaVar2.g1()) {
                                        hoaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (hoaVar2.g1()) {
                                        hoaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    if (hoaVar2.g1()) {
                                        hoaVar2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    animatorSet.playTogether(ofFloat);
                }
                if (ao4Var != null && ao4Var.getParent() == null) {
                    hoaVar.addView(ao4Var);
                    kf9 layoutManager = hoaVar.getLayoutManager();
                    if (layoutManager != null) {
                        layoutManager.L(ao4Var);
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(ao4Var, View.ALPHA, ao4Var.getAlpha(), 0.0f);
                        ofFloat2.addListener(new w29(this, layoutManager));
                        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                hoa hoaVar2 = hoaVar;
                                switch (b) {
                                    case 0:
                                        if (hoaVar2.g1()) {
                                            hoaVar2.invalidate();
                                            return;
                                        }
                                        return;
                                    case 1:
                                        if (hoaVar2.g1()) {
                                            hoaVar2.invalidate();
                                            return;
                                        }
                                        return;
                                    default:
                                        if (hoaVar2.g1()) {
                                            hoaVar2.invalidate();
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
            int childCount2 = hoaVar.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                int S = era.S(hoaVar.getChildAt(i2));
                if (S != 0 && sparseBooleanArray.get(S, false)) {
                    eraVar.U1.put(S, Float.valueOf(0.0f));
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat3.addUpdateListener(new o54(this, S, hoaVar, (byte) 4));
                    ofFloat3.addListener(new co(this, S, (byte) 11));
                    ofFloat3.setStartDelay((int) ((Math.min(hoaVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / hoaVar.getMeasuredHeight()) * 100.0f));
                    ofFloat3.setDuration(250L);
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            hoa hoaVar2 = hoaVar;
                            switch (b) {
                                case 0:
                                    if (hoaVar2.g1()) {
                                        hoaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (hoaVar2.g1()) {
                                        hoaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    if (hoaVar2.g1()) {
                                        hoaVar2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    ofFloat3.start();
                }
                hoaVar.invalidate();
            }
        }
        return true;
    }
}
