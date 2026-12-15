package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
public final class tqa implements ViewTreeObserver.OnPreDrawListener {
    public final wpa a;
    public final SparseBooleanArray b;
    public final ro4 c;
    public final int d;
    public final tsa e;

    public tqa(tsa tsaVar, wpa wpaVar, SparseBooleanArray sparseBooleanArray, ro4 ro4Var, int i) {
        this.e = tsaVar;
        this.a = wpaVar;
        this.b = sparseBooleanArray;
        this.c = ro4Var;
        this.d = i;
    }

    @Override
    public final boolean onPreDraw() {
        View childAt;
        tsa tsaVar = this.e;
        tsaVar.getViewTreeObserver().removeOnPreDrawListener(this);
        final wpa wpaVar = this.a;
        lg9 adapter = wpaVar.getAdapter();
        if (adapter != tsaVar.K && adapter != tsaVar.N && adapter != tsaVar.P && adapter != tsaVar.O) {
            int childCount = wpaVar.getChildCount();
            AnimatorSet animatorSet = new AnimatorSet();
            for (int i = 0; i < childCount; i++) {
                View childAt2 = wpaVar.getChildAt(i);
                ro4 ro4Var = this.c;
                if (childAt2 != ro4Var && RecyclerView.T(childAt2) >= this.d - 1) {
                    childAt2.setAlpha(0.0f);
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt2, View.ALPHA, 0.0f, 1.0f);
                    ofFloat.setStartDelay((int) ((Math.min(wpaVar.getMeasuredHeight(), Math.max(0, childAt2.getTop())) / wpaVar.getMeasuredHeight()) * 100.0f));
                    ofFloat.setDuration(200L);
                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            wpa wpaVar2 = wpaVar;
                            switch (b) {
                                case 0:
                                    if (wpaVar2.g1()) {
                                        wpaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (wpaVar2.g1()) {
                                        wpaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    if (wpaVar2.g1()) {
                                        wpaVar2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    animatorSet.playTogether(ofFloat);
                }
                if (ro4Var != null && ro4Var.getParent() == null) {
                    wpaVar.addView(ro4Var);
                    sg9 layoutManager = wpaVar.getLayoutManager();
                    if (layoutManager != null) {
                        layoutManager.L(ro4Var);
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(ro4Var, View.ALPHA, ro4Var.getAlpha(), 0.0f);
                        ofFloat2.addListener(new c19(this, layoutManager));
                        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                wpa wpaVar2 = wpaVar;
                                switch (b) {
                                    case 0:
                                        if (wpaVar2.g1()) {
                                            wpaVar2.invalidate();
                                            return;
                                        }
                                        return;
                                    case 1:
                                        if (wpaVar2.g1()) {
                                            wpaVar2.invalidate();
                                            return;
                                        }
                                        return;
                                    default:
                                        if (wpaVar2.g1()) {
                                            wpaVar2.invalidate();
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
            int childCount2 = wpaVar.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                int S = tsa.S(wpaVar.getChildAt(i2));
                if (S != 0 && sparseBooleanArray.get(S, false)) {
                    tsaVar.U1.put(S, Float.valueOf(0.0f));
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat3.addUpdateListener(new f64(this, S, wpaVar, (byte) 4));
                    ofFloat3.addListener(new eo(this, S, (byte) 11));
                    ofFloat3.setStartDelay((int) ((Math.min(wpaVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / wpaVar.getMeasuredHeight()) * 100.0f));
                    ofFloat3.setDuration(250L);
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            wpa wpaVar2 = wpaVar;
                            switch (b) {
                                case 0:
                                    if (wpaVar2.g1()) {
                                        wpaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (wpaVar2.g1()) {
                                        wpaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    if (wpaVar2.g1()) {
                                        wpaVar2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    ofFloat3.start();
                }
                wpaVar.invalidate();
            }
        }
        return true;
    }
}
