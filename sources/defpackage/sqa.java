package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
public final class sqa implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final int b;
    public final KeyEvent.Callback c;

    public sqa(KeyEvent.Callback callback, int i, byte b) {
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
                rsa rsaVar = (rsa) callback;
                rsaVar.n0[i].getViewTreeObserver().removeOnPreDrawListener(this);
                rsaVar.P(i);
                return true;
            default:
                gmc gmcVar = (gmc) callback;
                xc9 xc9Var = gmcVar.j1;
                xc9Var.getViewTreeObserver().removeOnPreDrawListener(this);
                int childCount = xc9Var.getChildCount();
                AnimatorSet animatorSet = new AnimatorSet();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = xc9Var.getChildAt(i2);
                    xc9Var.getClass();
                    int T = RecyclerView.T(childAt);
                    if (T >= i) {
                        if (T == 1 && xc9Var.getAdapter() == gmcVar.k1 && (childAt instanceof vb5)) {
                            childAt = ((vb5) childAt).getTextView();
                        }
                        childAt.setAlpha(0.0f);
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, View.ALPHA, 0.0f, 1.0f);
                        ofFloat.setStartDelay((int) ((Math.min(xc9Var.getMeasuredHeight(), Math.max(0, childAt.getTop())) / xc9Var.getMeasuredHeight()) * 100.0f));
                        ofFloat.setDuration(200L);
                        animatorSet.playTogether(ofFloat);
                    }
                }
                animatorSet.start();
                return true;
        }
    }
}
