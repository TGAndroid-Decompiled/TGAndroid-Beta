package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
public final class uqa implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final int b;
    public final KeyEvent.Callback c;

    public uqa(KeyEvent.Callback callback, int i, byte b) {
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
                tsa tsaVar = (tsa) callback;
                tsaVar.n0[i].getViewTreeObserver().removeOnPreDrawListener(this);
                tsaVar.P(i);
                return true;
            default:
                jmc jmcVar = (jmc) callback;
                zc9 zc9Var = jmcVar.j1;
                zc9Var.getViewTreeObserver().removeOnPreDrawListener(this);
                int childCount = zc9Var.getChildCount();
                AnimatorSet animatorSet = new AnimatorSet();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = zc9Var.getChildAt(i2);
                    zc9Var.getClass();
                    int T = RecyclerView.T(childAt);
                    if (T >= i) {
                        if (T == 1 && zc9Var.getAdapter() == jmcVar.k1 && (childAt instanceof yb5)) {
                            childAt = ((yb5) childAt).getTextView();
                        }
                        childAt.setAlpha(0.0f);
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, View.ALPHA, 0.0f, 1.0f);
                        ofFloat.setStartDelay((int) ((Math.min(zc9Var.getMeasuredHeight(), Math.max(0, childAt.getTop())) / zc9Var.getMeasuredHeight()) * 100.0f));
                        ofFloat.setDuration(200L);
                        animatorSet.playTogether(ofFloat);
                    }
                }
                animatorSet.start();
                return true;
        }
    }
}
