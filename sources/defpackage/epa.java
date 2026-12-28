package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
public final class epa implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final int b;
    public final KeyEvent.Callback c;

    public epa(KeyEvent.Callback callback, int i, byte b) {
        this.a = b;
        this.c = callback;
        this.b = i;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        int i = this.b;
        KeyEvent.Callback callback = this.c;
        switch (b) {
            case 0:
                uqa uqaVar = (uqa) callback;
                uqaVar.b0[i].getViewTreeObserver().removeOnPreDrawListener(this);
                uqaVar.O(i);
                return true;
            default:
                k7f k7fVar = (k7f) callback;
                sc8 sc8Var = k7fVar.m1;
                sc8Var.getViewTreeObserver().removeOnPreDrawListener(this);
                int childCount = sc8Var.getChildCount();
                AnimatorSet animatorSet = new AnimatorSet();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = sc8Var.getChildAt(i2);
                    sc8Var.getClass();
                    int U = RecyclerView.U(childAt);
                    if (U >= i) {
                        if (U == 1 && sc8Var.getAdapter() == k7fVar.n1 && (childAt instanceof id5)) {
                            childAt = ((id5) childAt).getTextView();
                        }
                        childAt.setAlpha(0.0f);
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, View.ALPHA, 0.0f, 1.0f);
                        ofFloat.setStartDelay((int) ((Math.min(sc8Var.getMeasuredHeight(), Math.max(0, childAt.getTop())) / sc8Var.getMeasuredHeight()) * 100.0f));
                        ofFloat.setDuration(200L);
                        animatorSet.playTogether(ofFloat);
                    }
                }
                animatorSet.start();
                return true;
        }
    }
}
