package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
public final class eoa implements ViewTreeObserver.OnPreDrawListener {
    public final hna a;
    public final SparseBooleanArray b;
    public final vn4 c;
    public final int d;
    public final bqa e;

    public eoa(bqa bqaVar, hna hnaVar, SparseBooleanArray sparseBooleanArray, vn4 vn4Var, int i) {
        this.e = bqaVar;
        this.a = hnaVar;
        this.b = sparseBooleanArray;
        this.c = vn4Var;
        this.d = i;
    }

    @Override
    public final boolean onPreDraw() {
        View childAt;
        bqa bqaVar = this.e;
        bqaVar.getViewTreeObserver().removeOnPreDrawListener(this);
        final hna hnaVar = this.a;
        yd9 adapter = hnaVar.getAdapter();
        if (adapter != bqaVar.K && adapter != bqaVar.N && adapter != bqaVar.P && adapter != bqaVar.O) {
            int childCount = hnaVar.getChildCount();
            AnimatorSet animatorSet = new AnimatorSet();
            for (int i = 0; i < childCount; i++) {
                View childAt2 = hnaVar.getChildAt(i);
                vn4 vn4Var = this.c;
                if (childAt2 != vn4Var && RecyclerView.S(childAt2) >= this.d - 1) {
                    childAt2.setAlpha(0.0f);
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt2, View.ALPHA, 0.0f, 1.0f);
                    ofFloat.setStartDelay((int) ((Math.min(hnaVar.getMeasuredHeight(), Math.max(0, childAt2.getTop())) / hnaVar.getMeasuredHeight()) * 100.0f));
                    ofFloat.setDuration(200L);
                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            hna hnaVar2 = hnaVar;
                            switch (b) {
                                case 0:
                                    if (hnaVar2.f1()) {
                                        hnaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (hnaVar2.f1()) {
                                        hnaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    if (hnaVar2.f1()) {
                                        hnaVar2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    animatorSet.playTogether(ofFloat);
                }
                if (vn4Var != null && vn4Var.getParent() == null) {
                    hnaVar.addView(vn4Var);
                    fe9 layoutManager = hnaVar.getLayoutManager();
                    if (layoutManager != null) {
                        layoutManager.L(vn4Var);
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(vn4Var, View.ALPHA, vn4Var.getAlpha(), 0.0f);
                        ofFloat2.addListener(new x49(this, layoutManager));
                        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                hna hnaVar2 = hnaVar;
                                switch (b) {
                                    case 0:
                                        if (hnaVar2.f1()) {
                                            hnaVar2.invalidate();
                                            return;
                                        }
                                        return;
                                    case 1:
                                        if (hnaVar2.f1()) {
                                            hnaVar2.invalidate();
                                            return;
                                        }
                                        return;
                                    default:
                                        if (hnaVar2.f1()) {
                                            hnaVar2.invalidate();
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
            int childCount2 = hnaVar.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                int S = bqa.S(hnaVar.getChildAt(i2));
                if (S != 0 && sparseBooleanArray.get(S, false)) {
                    bqaVar.U1.put(S, Float.valueOf(0.0f));
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat3.addUpdateListener(new i54(this, S, hnaVar));
                    ofFloat3.addListener(new qn(this, S, (byte) 11));
                    ofFloat3.setStartDelay((int) ((Math.min(hnaVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / hnaVar.getMeasuredHeight()) * 100.0f));
                    ofFloat3.setDuration(250L);
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            hna hnaVar2 = hnaVar;
                            switch (b) {
                                case 0:
                                    if (hnaVar2.f1()) {
                                        hnaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (hnaVar2.f1()) {
                                        hnaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    if (hnaVar2.f1()) {
                                        hnaVar2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    ofFloat3.start();
                }
                hnaVar.invalidate();
            }
        }
        return true;
    }
}
