package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
public final class qoa implements ViewTreeObserver.OnPreDrawListener {
    public final tna a;
    public final SparseBooleanArray b;
    public final wn4 c;
    public final int d;
    public final oqa e;

    public qoa(oqa oqaVar, tna tnaVar, SparseBooleanArray sparseBooleanArray, wn4 wn4Var, int i) {
        this.e = oqaVar;
        this.a = tnaVar;
        this.b = sparseBooleanArray;
        this.c = wn4Var;
        this.d = i;
    }

    @Override
    public final boolean onPreDraw() {
        View childAt;
        oqa oqaVar = this.e;
        oqaVar.getViewTreeObserver().removeOnPreDrawListener(this);
        final tna tnaVar = this.a;
        ie9 adapter = tnaVar.getAdapter();
        if (adapter != oqaVar.K && adapter != oqaVar.N && adapter != oqaVar.P && adapter != oqaVar.O) {
            int childCount = tnaVar.getChildCount();
            AnimatorSet animatorSet = new AnimatorSet();
            for (int i = 0; i < childCount; i++) {
                View childAt2 = tnaVar.getChildAt(i);
                wn4 wn4Var = this.c;
                if (childAt2 != wn4Var && RecyclerView.S(childAt2) >= this.d - 1) {
                    childAt2.setAlpha(0.0f);
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt2, View.ALPHA, 0.0f, 1.0f);
                    ofFloat.setStartDelay((int) ((Math.min(tnaVar.getMeasuredHeight(), Math.max(0, childAt2.getTop())) / tnaVar.getMeasuredHeight()) * 100.0f));
                    ofFloat.setDuration(200L);
                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            tna tnaVar2 = tnaVar;
                            switch (b) {
                                case 0:
                                    if (tnaVar2.g1()) {
                                        tnaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (tnaVar2.g1()) {
                                        tnaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    if (tnaVar2.g1()) {
                                        tnaVar2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    animatorSet.playTogether(ofFloat);
                }
                if (wn4Var != null && wn4Var.getParent() == null) {
                    tnaVar.addView(wn4Var);
                    pe9 layoutManager = tnaVar.getLayoutManager();
                    if (layoutManager != null) {
                        layoutManager.L(wn4Var);
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(wn4Var, View.ALPHA, wn4Var.getAlpha(), 0.0f);
                        ofFloat2.addListener(new g59(this, layoutManager));
                        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                tna tnaVar2 = tnaVar;
                                switch (b) {
                                    case 0:
                                        if (tnaVar2.g1()) {
                                            tnaVar2.invalidate();
                                            return;
                                        }
                                        return;
                                    case 1:
                                        if (tnaVar2.g1()) {
                                            tnaVar2.invalidate();
                                            return;
                                        }
                                        return;
                                    default:
                                        if (tnaVar2.g1()) {
                                            tnaVar2.invalidate();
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
            int childCount2 = tnaVar.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                int S = oqa.S(tnaVar.getChildAt(i2));
                if (S != 0 && sparseBooleanArray.get(S, false)) {
                    oqaVar.U1.put(S, Float.valueOf(0.0f));
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat3.addUpdateListener(new m54(this, S, tnaVar));
                    ofFloat3.addListener(new vn(this, S, (byte) 11));
                    ofFloat3.setStartDelay((int) ((Math.min(tnaVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / tnaVar.getMeasuredHeight()) * 100.0f));
                    ofFloat3.setDuration(250L);
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            tna tnaVar2 = tnaVar;
                            switch (b) {
                                case 0:
                                    if (tnaVar2.g1()) {
                                        tnaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (tnaVar2.g1()) {
                                        tnaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    if (tnaVar2.g1()) {
                                        tnaVar2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    ofFloat3.start();
                }
                tnaVar.invalidate();
            }
        }
        return true;
    }
}
