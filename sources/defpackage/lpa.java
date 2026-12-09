package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
public final class lpa implements ViewTreeObserver.OnPreDrawListener {
    public final ooa a;
    public final SparseBooleanArray b;
    public final bo4 c;
    public final int d;
    public final kra e;

    public lpa(kra kraVar, ooa ooaVar, SparseBooleanArray sparseBooleanArray, bo4 bo4Var, int i) {
        this.e = kraVar;
        this.a = ooaVar;
        this.b = sparseBooleanArray;
        this.c = bo4Var;
        this.d = i;
    }

    @Override
    public final boolean onPreDraw() {
        View childAt;
        kra kraVar = this.e;
        kraVar.getViewTreeObserver().removeOnPreDrawListener(this);
        final ooa ooaVar = this.a;
        mf9 adapter = ooaVar.getAdapter();
        if (adapter != kraVar.K && adapter != kraVar.N && adapter != kraVar.P && adapter != kraVar.O) {
            int childCount = ooaVar.getChildCount();
            AnimatorSet animatorSet = new AnimatorSet();
            for (int i = 0; i < childCount; i++) {
                View childAt2 = ooaVar.getChildAt(i);
                bo4 bo4Var = this.c;
                if (childAt2 != bo4Var && RecyclerView.S(childAt2) >= this.d - 1) {
                    childAt2.setAlpha(0.0f);
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt2, View.ALPHA, 0.0f, 1.0f);
                    ofFloat.setStartDelay((int) ((Math.min(ooaVar.getMeasuredHeight(), Math.max(0, childAt2.getTop())) / ooaVar.getMeasuredHeight()) * 100.0f));
                    ofFloat.setDuration(200L);
                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            ooa ooaVar2 = ooaVar;
                            switch (b) {
                                case 0:
                                    if (ooaVar2.g1()) {
                                        ooaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (ooaVar2.g1()) {
                                        ooaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    if (ooaVar2.g1()) {
                                        ooaVar2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    animatorSet.playTogether(ofFloat);
                }
                if (bo4Var != null && bo4Var.getParent() == null) {
                    ooaVar.addView(bo4Var);
                    tf9 layoutManager = ooaVar.getLayoutManager();
                    if (layoutManager != null) {
                        layoutManager.L(bo4Var);
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(bo4Var, View.ALPHA, bo4Var.getAlpha(), 0.0f);
                        ofFloat2.addListener(new h39(this, layoutManager));
                        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                ooa ooaVar2 = ooaVar;
                                switch (b) {
                                    case 0:
                                        if (ooaVar2.g1()) {
                                            ooaVar2.invalidate();
                                            return;
                                        }
                                        return;
                                    case 1:
                                        if (ooaVar2.g1()) {
                                            ooaVar2.invalidate();
                                            return;
                                        }
                                        return;
                                    default:
                                        if (ooaVar2.g1()) {
                                            ooaVar2.invalidate();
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
            int childCount2 = ooaVar.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                int S = kra.S(ooaVar.getChildAt(i2));
                if (S != 0 && sparseBooleanArray.get(S, false)) {
                    kraVar.U1.put(S, Float.valueOf(0.0f));
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat3.addUpdateListener(new q54(this, S, ooaVar, (byte) 4));
                    ofFloat3.addListener(new co(this, S, (byte) 11));
                    ofFloat3.setStartDelay((int) ((Math.min(ooaVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / ooaVar.getMeasuredHeight()) * 100.0f));
                    ofFloat3.setDuration(250L);
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            ooa ooaVar2 = ooaVar;
                            switch (b) {
                                case 0:
                                    if (ooaVar2.g1()) {
                                        ooaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (ooaVar2.g1()) {
                                        ooaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    if (ooaVar2.g1()) {
                                        ooaVar2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    ofFloat3.start();
                }
                ooaVar.invalidate();
            }
        }
        return true;
    }
}
