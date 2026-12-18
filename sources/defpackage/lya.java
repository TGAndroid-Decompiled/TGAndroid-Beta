package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
public final class lya implements ViewTreeObserver.OnPreDrawListener {
    public final txa a;
    public final SparseBooleanArray b;
    public final js4 c;
    public final int d;
    public final m0b e;

    public lya(m0b m0bVar, txa txaVar, SparseBooleanArray sparseBooleanArray, js4 js4Var, int i) {
        this.e = m0bVar;
        this.a = txaVar;
        this.b = sparseBooleanArray;
        this.c = js4Var;
        this.d = i;
    }

    @Override
    public final boolean onPreDraw() {
        View childAt;
        m0b m0bVar = this.e;
        m0bVar.getViewTreeObserver().removeOnPreDrawListener(this);
        final txa txaVar = this.a;
        gn9 adapter = txaVar.getAdapter();
        if (adapter != m0bVar.n && adapter != m0bVar.s && adapter != m0bVar.x && adapter != m0bVar.w) {
            int childCount = txaVar.getChildCount();
            AnimatorSet animatorSet = new AnimatorSet();
            for (int i = 0; i < childCount; i++) {
                View childAt2 = txaVar.getChildAt(i);
                js4 js4Var = this.c;
                if (childAt2 != js4Var && RecyclerView.U(childAt2) >= this.d - 1) {
                    childAt2.setAlpha(0.0f);
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt2, View.ALPHA, 0.0f, 1.0f);
                    ofFloat.setStartDelay((int) ((Math.min(txaVar.getMeasuredHeight(), Math.max(0, childAt2.getTop())) / txaVar.getMeasuredHeight()) * 100.0f));
                    ofFloat.setDuration(200L);
                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            txa txaVar2 = txaVar;
                            switch (b) {
                                case 0:
                                    if (txaVar2.g1()) {
                                        txaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (txaVar2.g1()) {
                                        txaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    if (txaVar2.g1()) {
                                        txaVar2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    animatorSet.playTogether(ofFloat);
                }
                if (js4Var != null && js4Var.getParent() == null) {
                    txaVar.addView(js4Var);
                    nn9 layoutManager = txaVar.getLayoutManager();
                    if (layoutManager != null) {
                        layoutManager.L(js4Var);
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(js4Var, View.ALPHA, js4Var.getAlpha(), 0.0f);
                        ofFloat2.addListener(new t79(this, layoutManager));
                        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                txa txaVar2 = txaVar;
                                switch (b) {
                                    case 0:
                                        if (txaVar2.g1()) {
                                            txaVar2.invalidate();
                                            return;
                                        }
                                        return;
                                    case 1:
                                        if (txaVar2.g1()) {
                                            txaVar2.invalidate();
                                            return;
                                        }
                                        return;
                                    default:
                                        if (txaVar2.g1()) {
                                            txaVar2.invalidate();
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
            int childCount2 = txaVar.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                int Q = m0b.Q(txaVar.getChildAt(i2));
                if (Q != 0 && sparseBooleanArray.get(Q, false)) {
                    m0bVar.D1.put(Q, Float.valueOf(0.0f));
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat3.addUpdateListener(new y84(this, Q, txaVar, (byte) 4));
                    ofFloat3.addListener(new fo(this, Q, (byte) 11));
                    ofFloat3.setStartDelay((int) ((Math.min(txaVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / txaVar.getMeasuredHeight()) * 100.0f));
                    ofFloat3.setDuration(250L);
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            txa txaVar2 = txaVar;
                            switch (b) {
                                case 0:
                                    if (txaVar2.g1()) {
                                        txaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (txaVar2.g1()) {
                                        txaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    if (txaVar2.g1()) {
                                        txaVar2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    ofFloat3.start();
                }
                txaVar.invalidate();
            }
        }
        return true;
    }
}
