package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
public final class c0b implements ViewTreeObserver.OnPreDrawListener {
    public final kza a;
    public final SparseBooleanArray b;
    public final pt4 c;
    public final int d;
    public final a2b e;

    public c0b(a2b a2bVar, kza kzaVar, SparseBooleanArray sparseBooleanArray, pt4 pt4Var, int i) {
        this.e = a2bVar;
        this.a = kzaVar;
        this.b = sparseBooleanArray;
        this.c = pt4Var;
        this.d = i;
    }

    @Override
    public final boolean onPreDraw() {
        View childAt;
        a2b a2bVar = this.e;
        a2bVar.getViewTreeObserver().removeOnPreDrawListener(this);
        final kza kzaVar = this.a;
        zo9 adapter = kzaVar.getAdapter();
        if (adapter != a2bVar.n && adapter != a2bVar.s && adapter != a2bVar.x && adapter != a2bVar.w) {
            int childCount = kzaVar.getChildCount();
            AnimatorSet animatorSet = new AnimatorSet();
            for (int i = 0; i < childCount; i++) {
                View childAt2 = kzaVar.getChildAt(i);
                pt4 pt4Var = this.c;
                if (childAt2 != pt4Var && RecyclerView.U(childAt2) >= this.d - 1) {
                    childAt2.setAlpha(0.0f);
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt2, View.ALPHA, 0.0f, 1.0f);
                    ofFloat.setStartDelay((int) ((Math.min(kzaVar.getMeasuredHeight(), Math.max(0, childAt2.getTop())) / kzaVar.getMeasuredHeight()) * 100.0f));
                    ofFloat.setDuration(200L);
                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            kza kzaVar2 = kzaVar;
                            switch (b) {
                                case 0:
                                    if (kzaVar2.h1()) {
                                        kzaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (kzaVar2.h1()) {
                                        kzaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    if (kzaVar2.h1()) {
                                        kzaVar2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    animatorSet.playTogether(ofFloat);
                }
                if (pt4Var != null && pt4Var.getParent() == null) {
                    kzaVar.addView(pt4Var);
                    gp9 layoutManager = kzaVar.getLayoutManager();
                    if (layoutManager != null) {
                        layoutManager.L(pt4Var);
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(pt4Var, View.ALPHA, pt4Var.getAlpha(), 0.0f);
                        ofFloat2.addListener(new j59(this, layoutManager));
                        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                kza kzaVar2 = kzaVar;
                                switch (b) {
                                    case 0:
                                        if (kzaVar2.h1()) {
                                            kzaVar2.invalidate();
                                            return;
                                        }
                                        return;
                                    case 1:
                                        if (kzaVar2.h1()) {
                                            kzaVar2.invalidate();
                                            return;
                                        }
                                        return;
                                    default:
                                        if (kzaVar2.h1()) {
                                            kzaVar2.invalidate();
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
            int childCount2 = kzaVar.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                int R = a2b.R(kzaVar.getChildAt(i2));
                if (R != 0 && sparseBooleanArray.get(R, false)) {
                    a2bVar.F1.put(R, Float.valueOf(0.0f));
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat3.addUpdateListener(new fa4(this, R, kzaVar, (byte) 4));
                    ofFloat3.addListener(new fp(this, R, (byte) 11));
                    ofFloat3.setStartDelay((int) ((Math.min(kzaVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / kzaVar.getMeasuredHeight()) * 100.0f));
                    ofFloat3.setDuration(250L);
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            kza kzaVar2 = kzaVar;
                            switch (b) {
                                case 0:
                                    if (kzaVar2.h1()) {
                                        kzaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (kzaVar2.h1()) {
                                        kzaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    if (kzaVar2.h1()) {
                                        kzaVar2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    ofFloat3.start();
                }
                kzaVar.invalidate();
            }
        }
        return true;
    }
}
