package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
public final class rqa implements ViewTreeObserver.OnPreDrawListener {
    public final upa a;
    public final SparseBooleanArray b;
    public final ro4 c;
    public final int d;
    public final rsa e;

    public rqa(rsa rsaVar, upa upaVar, SparseBooleanArray sparseBooleanArray, ro4 ro4Var, int i) {
        this.e = rsaVar;
        this.a = upaVar;
        this.b = sparseBooleanArray;
        this.c = ro4Var;
        this.d = i;
    }

    @Override
    public final boolean onPreDraw() {
        View childAt;
        rsa rsaVar = this.e;
        rsaVar.getViewTreeObserver().removeOnPreDrawListener(this);
        final upa upaVar = this.a;
        jg9 adapter = upaVar.getAdapter();
        if (adapter != rsaVar.K && adapter != rsaVar.N && adapter != rsaVar.P && adapter != rsaVar.O) {
            int childCount = upaVar.getChildCount();
            AnimatorSet animatorSet = new AnimatorSet();
            for (int i = 0; i < childCount; i++) {
                View childAt2 = upaVar.getChildAt(i);
                ro4 ro4Var = this.c;
                if (childAt2 != ro4Var && RecyclerView.T(childAt2) >= this.d - 1) {
                    childAt2.setAlpha(0.0f);
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt2, View.ALPHA, 0.0f, 1.0f);
                    ofFloat.setStartDelay((int) ((Math.min(upaVar.getMeasuredHeight(), Math.max(0, childAt2.getTop())) / upaVar.getMeasuredHeight()) * 100.0f));
                    ofFloat.setDuration(200L);
                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            upa upaVar2 = upaVar;
                            switch (b) {
                                case 0:
                                    if (upaVar2.g1()) {
                                        upaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (upaVar2.g1()) {
                                        upaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    if (upaVar2.g1()) {
                                        upaVar2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    animatorSet.playTogether(ofFloat);
                }
                if (ro4Var != null && ro4Var.getParent() == null) {
                    upaVar.addView(ro4Var);
                    qg9 layoutManager = upaVar.getLayoutManager();
                    if (layoutManager != null) {
                        layoutManager.L(ro4Var);
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(ro4Var, View.ALPHA, ro4Var.getAlpha(), 0.0f);
                        ofFloat2.addListener(new a19(this, layoutManager));
                        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                upa upaVar2 = upaVar;
                                switch (b) {
                                    case 0:
                                        if (upaVar2.g1()) {
                                            upaVar2.invalidate();
                                            return;
                                        }
                                        return;
                                    case 1:
                                        if (upaVar2.g1()) {
                                            upaVar2.invalidate();
                                            return;
                                        }
                                        return;
                                    default:
                                        if (upaVar2.g1()) {
                                            upaVar2.invalidate();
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
            int childCount2 = upaVar.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                int S = rsa.S(upaVar.getChildAt(i2));
                if (S != 0 && sparseBooleanArray.get(S, false)) {
                    rsaVar.U1.put(S, Float.valueOf(0.0f));
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat3.addUpdateListener(new f64(this, S, upaVar, (byte) 4));
                    ofFloat3.addListener(new eo(this, S, (byte) 11));
                    ofFloat3.setStartDelay((int) ((Math.min(upaVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / upaVar.getMeasuredHeight()) * 100.0f));
                    ofFloat3.setDuration(250L);
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            upa upaVar2 = upaVar;
                            switch (b) {
                                case 0:
                                    if (upaVar2.g1()) {
                                        upaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (upaVar2.g1()) {
                                        upaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    if (upaVar2.g1()) {
                                        upaVar2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    ofFloat3.start();
                }
                upaVar.invalidate();
            }
        }
        return true;
    }
}
