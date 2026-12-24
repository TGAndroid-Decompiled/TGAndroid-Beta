package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
public final class lsa implements ViewTreeObserver.OnPreDrawListener {
    public final tra a;
    public final SparseBooleanArray b;
    public final po4 c;
    public final int d;
    public final kua e;

    public lsa(kua kuaVar, tra traVar, SparseBooleanArray sparseBooleanArray, po4 po4Var, int i) {
        this.e = kuaVar;
        this.a = traVar;
        this.b = sparseBooleanArray;
        this.c = po4Var;
        this.d = i;
    }

    @Override
    public final boolean onPreDraw() {
        View childAt;
        kua kuaVar = this.e;
        kuaVar.getViewTreeObserver().removeOnPreDrawListener(this);
        final tra traVar = this.a;
        gi9 adapter = traVar.getAdapter();
        if (adapter != kuaVar.n && adapter != kuaVar.s && adapter != kuaVar.x && adapter != kuaVar.w) {
            int childCount = traVar.getChildCount();
            AnimatorSet animatorSet = new AnimatorSet();
            for (int i = 0; i < childCount; i++) {
                View childAt2 = traVar.getChildAt(i);
                po4 po4Var = this.c;
                if (childAt2 != po4Var && RecyclerView.U(childAt2) >= this.d - 1) {
                    childAt2.setAlpha(0.0f);
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt2, View.ALPHA, 0.0f, 1.0f);
                    ofFloat.setStartDelay((int) ((Math.min(traVar.getMeasuredHeight(), Math.max(0, childAt2.getTop())) / traVar.getMeasuredHeight()) * 100.0f));
                    ofFloat.setDuration(200L);
                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            tra traVar2 = traVar;
                            switch (b) {
                                case 0:
                                    if (traVar2.h1()) {
                                        traVar2.invalidate();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (traVar2.h1()) {
                                        traVar2.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    if (traVar2.h1()) {
                                        traVar2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    animatorSet.playTogether(ofFloat);
                }
                if (po4Var != null && po4Var.getParent() == null) {
                    traVar.addView(po4Var);
                    ni9 layoutManager = traVar.getLayoutManager();
                    if (layoutManager != null) {
                        layoutManager.L(po4Var);
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(po4Var, View.ALPHA, po4Var.getAlpha(), 0.0f);
                        ofFloat2.addListener(new o29(this, layoutManager));
                        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                tra traVar2 = traVar;
                                switch (b) {
                                    case 0:
                                        if (traVar2.h1()) {
                                            traVar2.invalidate();
                                            return;
                                        }
                                        return;
                                    case 1:
                                        if (traVar2.h1()) {
                                            traVar2.invalidate();
                                            return;
                                        }
                                        return;
                                    default:
                                        if (traVar2.h1()) {
                                            traVar2.invalidate();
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
            int childCount2 = traVar.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                int R = kua.R(traVar.getChildAt(i2));
                if (R != 0 && sparseBooleanArray.get(R, false)) {
                    kuaVar.C1.put(R, Float.valueOf(0.0f));
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat3.addUpdateListener(new d64(this, R, traVar, (byte) 4));
                    ofFloat3.addListener(new eo(this, R, (byte) 11));
                    ofFloat3.setStartDelay((int) ((Math.min(traVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / traVar.getMeasuredHeight()) * 100.0f));
                    ofFloat3.setDuration(250L);
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            tra traVar2 = traVar;
                            switch (b) {
                                case 0:
                                    if (traVar2.h1()) {
                                        traVar2.invalidate();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (traVar2.h1()) {
                                        traVar2.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    if (traVar2.h1()) {
                                        traVar2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    ofFloat3.start();
                }
                traVar.invalidate();
            }
        }
        return true;
    }
}
