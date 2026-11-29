package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
public final class bka implements ViewTreeObserver.OnPreDrawListener {
    public final eja a;
    public final SparseBooleanArray b;
    public final xl4 c;
    public final int d;
    public final zla e;

    public bka(zla zlaVar, eja ejaVar, SparseBooleanArray sparseBooleanArray, xl4 xl4Var, int i) {
        this.e = zlaVar;
        this.a = ejaVar;
        this.b = sparseBooleanArray;
        this.c = xl4Var;
        this.d = i;
    }

    @Override
    public final boolean onPreDraw() {
        View childAt;
        zla zlaVar = this.e;
        zlaVar.getViewTreeObserver().removeOnPreDrawListener(this);
        final eja ejaVar = this.a;
        aa9 adapter = ejaVar.getAdapter();
        if (adapter != zlaVar.K && adapter != zlaVar.N && adapter != zlaVar.P && adapter != zlaVar.O) {
            int childCount = ejaVar.getChildCount();
            AnimatorSet animatorSet = new AnimatorSet();
            for (int i = 0; i < childCount; i++) {
                View childAt2 = ejaVar.getChildAt(i);
                xl4 xl4Var = this.c;
                if (childAt2 != xl4Var && RecyclerView.S(childAt2) >= this.d - 1) {
                    childAt2.setAlpha(0.0f);
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt2, View.ALPHA, 0.0f, 1.0f);
                    ofFloat.setStartDelay((int) ((Math.min(ejaVar.getMeasuredHeight(), Math.max(0, childAt2.getTop())) / ejaVar.getMeasuredHeight()) * 100.0f));
                    ofFloat.setDuration(200L);
                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            eja ejaVar2 = ejaVar;
                            switch (b) {
                                case 0:
                                    if (ejaVar2.e1()) {
                                        ejaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (ejaVar2.e1()) {
                                        ejaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    if (ejaVar2.e1()) {
                                        ejaVar2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    animatorSet.playTogether(ofFloat);
                }
                if (xl4Var != null && xl4Var.getParent() == null) {
                    ejaVar.addView(xl4Var);
                    ia9 layoutManager = ejaVar.getLayoutManager();
                    if (layoutManager != null) {
                        layoutManager.L(xl4Var);
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(xl4Var, View.ALPHA, xl4Var.getAlpha(), 0.0f);
                        ofFloat2.addListener(new z89(this, layoutManager));
                        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                eja ejaVar2 = ejaVar;
                                switch (b) {
                                    case 0:
                                        if (ejaVar2.e1()) {
                                            ejaVar2.invalidate();
                                            return;
                                        }
                                        return;
                                    case 1:
                                        if (ejaVar2.e1()) {
                                            ejaVar2.invalidate();
                                            return;
                                        }
                                        return;
                                    default:
                                        if (ejaVar2.e1()) {
                                            ejaVar2.invalidate();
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
            int childCount2 = ejaVar.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                int Q = zla.Q(ejaVar.getChildAt(i2));
                if (Q != 0 && sparseBooleanArray.get(Q, false)) {
                    zlaVar.S1.put(Q, Float.valueOf(0.0f));
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat3.addUpdateListener(new j44(this, Q, ejaVar));
                    ofFloat3.addListener(new eo(this, Q, (byte) 12));
                    ofFloat3.setStartDelay((int) ((Math.min(ejaVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / ejaVar.getMeasuredHeight()) * 100.0f));
                    ofFloat3.setDuration(250L);
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            eja ejaVar2 = ejaVar;
                            switch (b) {
                                case 0:
                                    if (ejaVar2.e1()) {
                                        ejaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (ejaVar2.e1()) {
                                        ejaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    if (ejaVar2.e1()) {
                                        ejaVar2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    ofFloat3.start();
                }
                ejaVar.invalidate();
            }
        }
        return true;
    }
}
