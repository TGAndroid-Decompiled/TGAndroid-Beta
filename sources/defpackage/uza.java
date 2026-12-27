package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
public final class uza implements ViewTreeObserver.OnPreDrawListener {
    public final bza a;
    public final SparseBooleanArray b;
    public final it4 c;
    public final int d;
    public final s1b e;

    public uza(s1b s1bVar, bza bzaVar, SparseBooleanArray sparseBooleanArray, it4 it4Var, int i) {
        this.e = s1bVar;
        this.a = bzaVar;
        this.b = sparseBooleanArray;
        this.c = it4Var;
        this.d = i;
    }

    @Override
    public final boolean onPreDraw() {
        View childAt;
        s1b s1bVar = this.e;
        s1bVar.getViewTreeObserver().removeOnPreDrawListener(this);
        final bza bzaVar = this.a;
        to9 adapter = bzaVar.getAdapter();
        if (adapter != s1bVar.n && adapter != s1bVar.s && adapter != s1bVar.x && adapter != s1bVar.w) {
            int childCount = bzaVar.getChildCount();
            AnimatorSet animatorSet = new AnimatorSet();
            for (int i = 0; i < childCount; i++) {
                View childAt2 = bzaVar.getChildAt(i);
                it4 it4Var = this.c;
                if (childAt2 != it4Var && RecyclerView.U(childAt2) >= this.d - 1) {
                    childAt2.setAlpha(0.0f);
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt2, View.ALPHA, 0.0f, 1.0f);
                    ofFloat.setStartDelay((int) ((Math.min(bzaVar.getMeasuredHeight(), Math.max(0, childAt2.getTop())) / bzaVar.getMeasuredHeight()) * 100.0f));
                    ofFloat.setDuration(200L);
                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            bza bzaVar2 = bzaVar;
                            switch (b) {
                                case 0:
                                    if (bzaVar2.h1()) {
                                        bzaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (bzaVar2.h1()) {
                                        bzaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    if (bzaVar2.h1()) {
                                        bzaVar2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    animatorSet.playTogether(ofFloat);
                }
                if (it4Var != null && it4Var.getParent() == null) {
                    bzaVar.addView(it4Var);
                    ap9 layoutManager = bzaVar.getLayoutManager();
                    if (layoutManager != null) {
                        layoutManager.L(it4Var);
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(it4Var, View.ALPHA, it4Var.getAlpha(), 0.0f);
                        ofFloat2.addListener(new e59(this, layoutManager));
                        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                bza bzaVar2 = bzaVar;
                                switch (b) {
                                    case 0:
                                        if (bzaVar2.h1()) {
                                            bzaVar2.invalidate();
                                            return;
                                        }
                                        return;
                                    case 1:
                                        if (bzaVar2.h1()) {
                                            bzaVar2.invalidate();
                                            return;
                                        }
                                        return;
                                    default:
                                        if (bzaVar2.h1()) {
                                            bzaVar2.invalidate();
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
            int childCount2 = bzaVar.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                int R = s1b.R(bzaVar.getChildAt(i2));
                if (R != 0 && sparseBooleanArray.get(R, false)) {
                    s1bVar.F1.put(R, Float.valueOf(0.0f));
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat3.addUpdateListener(new z94(this, R, bzaVar, (byte) 4));
                    ofFloat3.addListener(new dp(this, R, (byte) 11));
                    ofFloat3.setStartDelay((int) ((Math.min(bzaVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / bzaVar.getMeasuredHeight()) * 100.0f));
                    ofFloat3.setDuration(250L);
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            bza bzaVar2 = bzaVar;
                            switch (b) {
                                case 0:
                                    if (bzaVar2.h1()) {
                                        bzaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (bzaVar2.h1()) {
                                        bzaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    if (bzaVar2.h1()) {
                                        bzaVar2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    ofFloat3.start();
                }
                bzaVar.invalidate();
            }
        }
        return true;
    }
}
