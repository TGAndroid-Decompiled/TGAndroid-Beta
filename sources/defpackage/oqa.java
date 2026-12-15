package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
public final class oqa implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final int b;
    public final KeyEvent.Callback c;

    public oqa(KeyEvent.Callback callback, int i, byte b) {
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
                nsa nsaVar = (nsa) callback;
                nsaVar.n0[i].getViewTreeObserver().removeOnPreDrawListener(this);
                nsaVar.P(i);
                return true;
            default:
                xlc xlcVar = (xlc) callback;
                tc9 tc9Var = xlcVar.j1;
                tc9Var.getViewTreeObserver().removeOnPreDrawListener(this);
                int childCount = tc9Var.getChildCount();
                AnimatorSet animatorSet = new AnimatorSet();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = tc9Var.getChildAt(i2);
                    tc9Var.getClass();
                    int T = RecyclerView.T(childAt);
                    if (T >= i) {
                        if (T == 1 && tc9Var.getAdapter() == xlcVar.k1 && (childAt instanceof sb5)) {
                            childAt = ((sb5) childAt).getTextView();
                        }
                        childAt.setAlpha(0.0f);
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, View.ALPHA, 0.0f, 1.0f);
                        ofFloat.setStartDelay((int) ((Math.min(tc9Var.getMeasuredHeight(), Math.max(0, childAt.getTop())) / tc9Var.getMeasuredHeight()) * 100.0f));
                        ofFloat.setDuration(200L);
                        animatorSet.playTogether(ofFloat);
                    }
                }
                animatorSet.start();
                return true;
        }
    }
}
