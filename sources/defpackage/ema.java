package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
public final class ema implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final int b;
    public final KeyEvent.Callback c;

    public ema(KeyEvent.Callback callback, int i, byte b) {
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
                coa coaVar = (coa) callback;
                coaVar.n0[i].getViewTreeObserver().removeOnPreDrawListener(this);
                coaVar.N(i);
                return true;
            default:
                xgc xgcVar = (xgc) callback;
                y0a y0aVar = xgcVar.j1;
                y0aVar.getViewTreeObserver().removeOnPreDrawListener(this);
                int childCount = y0aVar.getChildCount();
                AnimatorSet animatorSet = new AnimatorSet();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = y0aVar.getChildAt(i2);
                    y0aVar.getClass();
                    int S = RecyclerView.S(childAt);
                    if (S >= i) {
                        if (S == 1 && y0aVar.getAdapter() == xgcVar.k1 && (childAt instanceof m85)) {
                            childAt = ((m85) childAt).getTextView();
                        }
                        childAt.setAlpha(0.0f);
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, View.ALPHA, 0.0f, 1.0f);
                        ofFloat.setStartDelay((int) ((Math.min(y0aVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / y0aVar.getMeasuredHeight()) * 100.0f));
                        ofFloat.setDuration(200L);
                        animatorSet.playTogether(ofFloat);
                    }
                }
                animatorSet.start();
                return true;
        }
    }
}
