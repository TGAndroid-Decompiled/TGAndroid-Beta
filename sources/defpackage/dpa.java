package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
public final class dpa implements ViewTreeObserver.OnPreDrawListener {
    public final roa a;
    public final SparseBooleanArray b;
    public final kp4 c;
    public final int d;
    public final uqa e;

    public dpa(uqa uqaVar, roa roaVar, SparseBooleanArray sparseBooleanArray, kp4 kp4Var, int i) {
        this.e = uqaVar;
        this.a = roaVar;
        this.b = sparseBooleanArray;
        this.c = kp4Var;
        this.d = i;
    }

    @Override
    public final boolean onPreDraw() {
        View childAt;
        uqa uqaVar = this.e;
        uqaVar.getViewTreeObserver().removeOnPreDrawListener(this);
        final roa roaVar = this.a;
        of9 adapter = roaVar.getAdapter();
        if (adapter != uqaVar.n && adapter != uqaVar.s && adapter != uqaVar.x && adapter != uqaVar.w) {
            int childCount = roaVar.getChildCount();
            AnimatorSet animatorSet = new AnimatorSet();
            for (int i = 0; i < childCount; i++) {
                View childAt2 = roaVar.getChildAt(i);
                kp4 kp4Var = this.c;
                if (childAt2 != kp4Var && RecyclerView.U(childAt2) >= this.d - 1) {
                    childAt2.setAlpha(0.0f);
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt2, View.ALPHA, 0.0f, 1.0f);
                    ofFloat.setStartDelay((int) ((Math.min(roaVar.getMeasuredHeight(), Math.max(0, childAt2.getTop())) / roaVar.getMeasuredHeight()) * 100.0f));
                    ofFloat.setDuration(200L);
                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            roa roaVar2 = roaVar;
                            switch (b) {
                                case 0:
                                    if (roaVar2.h1()) {
                                        roaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (roaVar2.h1()) {
                                        roaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    if (roaVar2.h1()) {
                                        roaVar2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    animatorSet.playTogether(ofFloat);
                }
                if (kp4Var != null && kp4Var.getParent() == null) {
                    roaVar.addView(kp4Var);
                    vf9 layoutManager = roaVar.getLayoutManager();
                    if (layoutManager != null) {
                        layoutManager.L(kp4Var);
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(kp4Var, View.ALPHA, kp4Var.getAlpha(), 0.0f);
                        ofFloat2.addListener(new kw8(this, layoutManager));
                        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                roa roaVar2 = roaVar;
                                switch (b) {
                                    case 0:
                                        if (roaVar2.h1()) {
                                            roaVar2.invalidate();
                                            return;
                                        }
                                        return;
                                    case 1:
                                        if (roaVar2.h1()) {
                                            roaVar2.invalidate();
                                            return;
                                        }
                                        return;
                                    default:
                                        if (roaVar2.h1()) {
                                            roaVar2.invalidate();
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
            int childCount2 = roaVar.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                int S = uqa.S(roaVar.getChildAt(i2));
                if (S != 0 && sparseBooleanArray.get(S, false)) {
                    uqaVar.F1.put(S, Float.valueOf(0.0f));
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat3.addUpdateListener(new j64(this, S, roaVar, (byte) 4));
                    ofFloat3.addListener(new qo(this, S, (byte) 11));
                    ofFloat3.setStartDelay((int) ((Math.min(roaVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / roaVar.getMeasuredHeight()) * 100.0f));
                    ofFloat3.setDuration(250L);
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            roa roaVar2 = roaVar;
                            switch (b) {
                                case 0:
                                    if (roaVar2.h1()) {
                                        roaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (roaVar2.h1()) {
                                        roaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    if (roaVar2.h1()) {
                                        roaVar2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    ofFloat3.start();
                }
                roaVar.invalidate();
            }
        }
        return true;
    }
}
