package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
public final class nqa implements ViewTreeObserver.OnPreDrawListener {
    public final qpa a;
    public final SparseBooleanArray b;
    public final oo4 c;
    public final int d;
    public final nsa e;

    public nqa(nsa nsaVar, qpa qpaVar, SparseBooleanArray sparseBooleanArray, oo4 oo4Var, int i) {
        this.e = nsaVar;
        this.a = qpaVar;
        this.b = sparseBooleanArray;
        this.c = oo4Var;
        this.d = i;
    }

    @Override
    public final boolean onPreDraw() {
        View childAt;
        nsa nsaVar = this.e;
        nsaVar.getViewTreeObserver().removeOnPreDrawListener(this);
        final qpa qpaVar = this.a;
        fg9 adapter = qpaVar.getAdapter();
        if (adapter != nsaVar.K && adapter != nsaVar.N && adapter != nsaVar.P && adapter != nsaVar.O) {
            int childCount = qpaVar.getChildCount();
            AnimatorSet animatorSet = new AnimatorSet();
            for (int i = 0; i < childCount; i++) {
                View childAt2 = qpaVar.getChildAt(i);
                oo4 oo4Var = this.c;
                if (childAt2 != oo4Var && RecyclerView.T(childAt2) >= this.d - 1) {
                    childAt2.setAlpha(0.0f);
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt2, View.ALPHA, 0.0f, 1.0f);
                    ofFloat.setStartDelay((int) ((Math.min(qpaVar.getMeasuredHeight(), Math.max(0, childAt2.getTop())) / qpaVar.getMeasuredHeight()) * 100.0f));
                    ofFloat.setDuration(200L);
                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            qpa qpaVar2 = qpaVar;
                            switch (b) {
                                case 0:
                                    if (qpaVar2.g1()) {
                                        qpaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (qpaVar2.g1()) {
                                        qpaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    if (qpaVar2.g1()) {
                                        qpaVar2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    animatorSet.playTogether(ofFloat);
                }
                if (oo4Var != null && oo4Var.getParent() == null) {
                    qpaVar.addView(oo4Var);
                    mg9 layoutManager = qpaVar.getLayoutManager();
                    if (layoutManager != null) {
                        layoutManager.L(oo4Var);
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(oo4Var, View.ALPHA, oo4Var.getAlpha(), 0.0f);
                        ofFloat2.addListener(new w09(this, layoutManager));
                        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                qpa qpaVar2 = qpaVar;
                                switch (b) {
                                    case 0:
                                        if (qpaVar2.g1()) {
                                            qpaVar2.invalidate();
                                            return;
                                        }
                                        return;
                                    case 1:
                                        if (qpaVar2.g1()) {
                                            qpaVar2.invalidate();
                                            return;
                                        }
                                        return;
                                    default:
                                        if (qpaVar2.g1()) {
                                            qpaVar2.invalidate();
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
            int childCount2 = qpaVar.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                int S = nsa.S(qpaVar.getChildAt(i2));
                if (S != 0 && sparseBooleanArray.get(S, false)) {
                    nsaVar.U1.put(S, Float.valueOf(0.0f));
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat3.addUpdateListener(new c64(this, S, qpaVar, (byte) 4));
                    ofFloat3.addListener(new eo(this, S, (byte) 11));
                    ofFloat3.setStartDelay((int) ((Math.min(qpaVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / qpaVar.getMeasuredHeight()) * 100.0f));
                    ofFloat3.setDuration(250L);
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            qpa qpaVar2 = qpaVar;
                            switch (b) {
                                case 0:
                                    if (qpaVar2.g1()) {
                                        qpaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (qpaVar2.g1()) {
                                        qpaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    if (qpaVar2.g1()) {
                                        qpaVar2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    ofFloat3.start();
                }
                qpaVar.invalidate();
            }
        }
        return true;
    }
}
