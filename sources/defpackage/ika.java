package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
public final class ika implements ViewTreeObserver.OnPreDrawListener {
    public final yja a;
    public final SparseBooleanArray b;
    public final zm4 c;
    public final int d;
    public final tla e;

    public ika(tla tlaVar, yja yjaVar, SparseBooleanArray sparseBooleanArray, zm4 zm4Var, int i) {
        this.e = tlaVar;
        this.a = yjaVar;
        this.b = sparseBooleanArray;
        this.c = zm4Var;
        this.d = i;
    }

    @Override
    public final boolean onPreDraw() {
        View childAt;
        tla tlaVar = this.e;
        tlaVar.getViewTreeObserver().removeOnPreDrawListener(this);
        final yja yjaVar = this.a;
        vb9 adapter = yjaVar.getAdapter();
        if (adapter != tlaVar.n && adapter != tlaVar.s && adapter != tlaVar.x && adapter != tlaVar.w) {
            int childCount = yjaVar.getChildCount();
            AnimatorSet animatorSet = new AnimatorSet();
            for (int i = 0; i < childCount; i++) {
                View childAt2 = yjaVar.getChildAt(i);
                zm4 zm4Var = this.c;
                if (childAt2 != zm4Var && RecyclerView.U(childAt2) >= this.d - 1) {
                    childAt2.setAlpha(0.0f);
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt2, View.ALPHA, 0.0f, 1.0f);
                    ofFloat.setStartDelay((int) ((Math.min(yjaVar.getMeasuredHeight(), Math.max(0, childAt2.getTop())) / yjaVar.getMeasuredHeight()) * 100.0f));
                    ofFloat.setDuration(200L);
                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            yja yjaVar2 = yjaVar;
                            switch (b) {
                                case 0:
                                    if (yjaVar2.h1()) {
                                        yjaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (yjaVar2.h1()) {
                                        yjaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    if (yjaVar2.h1()) {
                                        yjaVar2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    animatorSet.playTogether(ofFloat);
                }
                if (zm4Var != null && zm4Var.getParent() == null) {
                    yjaVar.addView(zm4Var);
                    cc9 layoutManager = yjaVar.getLayoutManager();
                    if (layoutManager != null) {
                        layoutManager.L(zm4Var);
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(zm4Var, View.ALPHA, zm4Var.getAlpha(), 0.0f);
                        ofFloat2.addListener(new bt8(this, layoutManager));
                        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                yja yjaVar2 = yjaVar;
                                switch (b) {
                                    case 0:
                                        if (yjaVar2.h1()) {
                                            yjaVar2.invalidate();
                                            return;
                                        }
                                        return;
                                    case 1:
                                        if (yjaVar2.h1()) {
                                            yjaVar2.invalidate();
                                            return;
                                        }
                                        return;
                                    default:
                                        if (yjaVar2.h1()) {
                                            yjaVar2.invalidate();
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
            int childCount2 = yjaVar.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                int S = tla.S(yjaVar.getChildAt(i2));
                if (S != 0 && sparseBooleanArray.get(S, false)) {
                    tlaVar.F1.put(S, Float.valueOf(0.0f));
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat3.addUpdateListener(new m44(this, S, yjaVar, (byte) 4));
                    ofFloat3.addListener(new so(this, S, (byte) 11));
                    ofFloat3.setStartDelay((int) ((Math.min(yjaVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / yjaVar.getMeasuredHeight()) * 100.0f));
                    ofFloat3.setDuration(250L);
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            yja yjaVar2 = yjaVar;
                            switch (b) {
                                case 0:
                                    if (yjaVar2.h1()) {
                                        yjaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (yjaVar2.h1()) {
                                        yjaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    if (yjaVar2.h1()) {
                                        yjaVar2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    ofFloat3.start();
                }
                yjaVar.invalidate();
            }
        }
        return true;
    }
}
