package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
public final class cza implements ViewTreeObserver.OnPreDrawListener {
    public final kya a;
    public final SparseBooleanArray b;
    public final nt4 c;
    public final int d;
    public final a1b e;

    public cza(a1b a1bVar, kya kyaVar, SparseBooleanArray sparseBooleanArray, nt4 nt4Var, int i) {
        this.e = a1bVar;
        this.a = kyaVar;
        this.b = sparseBooleanArray;
        this.c = nt4Var;
        this.d = i;
    }

    @Override
    public final boolean onPreDraw() {
        View childAt;
        a1b a1bVar = this.e;
        a1bVar.getViewTreeObserver().removeOnPreDrawListener(this);
        final kya kyaVar = this.a;
        zn9 adapter = kyaVar.getAdapter();
        if (adapter != a1bVar.n && adapter != a1bVar.s && adapter != a1bVar.x && adapter != a1bVar.w) {
            int childCount = kyaVar.getChildCount();
            AnimatorSet animatorSet = new AnimatorSet();
            for (int i = 0; i < childCount; i++) {
                View childAt2 = kyaVar.getChildAt(i);
                nt4 nt4Var = this.c;
                if (childAt2 != nt4Var && RecyclerView.U(childAt2) >= this.d - 1) {
                    childAt2.setAlpha(0.0f);
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt2, View.ALPHA, 0.0f, 1.0f);
                    ofFloat.setStartDelay((int) ((Math.min(kyaVar.getMeasuredHeight(), Math.max(0, childAt2.getTop())) / kyaVar.getMeasuredHeight()) * 100.0f));
                    ofFloat.setDuration(200L);
                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            kya kyaVar2 = kyaVar;
                            switch (b) {
                                case 0:
                                    if (kyaVar2.h1()) {
                                        kyaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (kyaVar2.h1()) {
                                        kyaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    if (kyaVar2.h1()) {
                                        kyaVar2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    animatorSet.playTogether(ofFloat);
                }
                if (nt4Var != null && nt4Var.getParent() == null) {
                    kyaVar.addView(nt4Var);
                    go9 layoutManager = kyaVar.getLayoutManager();
                    if (layoutManager != null) {
                        layoutManager.L(nt4Var);
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(nt4Var, View.ALPHA, nt4Var.getAlpha(), 0.0f);
                        ofFloat2.addListener(new k49(this, layoutManager));
                        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                kya kyaVar2 = kyaVar;
                                switch (b) {
                                    case 0:
                                        if (kyaVar2.h1()) {
                                            kyaVar2.invalidate();
                                            return;
                                        }
                                        return;
                                    case 1:
                                        if (kyaVar2.h1()) {
                                            kyaVar2.invalidate();
                                            return;
                                        }
                                        return;
                                    default:
                                        if (kyaVar2.h1()) {
                                            kyaVar2.invalidate();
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
            int childCount2 = kyaVar.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                int R = a1b.R(kyaVar.getChildAt(i2));
                if (R != 0 && sparseBooleanArray.get(R, false)) {
                    a1bVar.F1.put(R, Float.valueOf(0.0f));
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat3.addUpdateListener(new da4(this, R, kyaVar, (byte) 4));
                    ofFloat3.addListener(new fp(this, R, (byte) 11));
                    ofFloat3.setStartDelay((int) ((Math.min(kyaVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / kyaVar.getMeasuredHeight()) * 100.0f));
                    ofFloat3.setDuration(250L);
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            kya kyaVar2 = kyaVar;
                            switch (b) {
                                case 0:
                                    if (kyaVar2.h1()) {
                                        kyaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (kyaVar2.h1()) {
                                        kyaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    if (kyaVar2.h1()) {
                                        kyaVar2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    ofFloat3.start();
                }
                kyaVar.invalidate();
            }
        }
        return true;
    }
}
