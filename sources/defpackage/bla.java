package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
public final class bla implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final int b;
    public final KeyEvent.Callback c;

    public bla(KeyEvent.Callback callback, int i, byte b) {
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
                yma ymaVar = (yma) callback;
                ymaVar.n0[i].getViewTreeObserver().removeOnPreDrawListener(this);
                ymaVar.N(i);
                return true;
            default:
                vfc vfcVar = (vfc) callback;
                yz9 yz9Var = vfcVar.n1;
                yz9Var.getViewTreeObserver().removeOnPreDrawListener(this);
                int childCount = yz9Var.getChildCount();
                AnimatorSet animatorSet = new AnimatorSet();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = yz9Var.getChildAt(i2);
                    yz9Var.getClass();
                    int S = RecyclerView.S(childAt);
                    if (S >= i) {
                        if (S == 1 && yz9Var.getAdapter() == vfcVar.o1 && (childAt instanceof p75)) {
                            childAt = ((p75) childAt).getTextView();
                        }
                        childAt.setAlpha(0.0f);
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, View.ALPHA, 0.0f, 1.0f);
                        ofFloat.setStartDelay((int) ((Math.min(yz9Var.getMeasuredHeight(), Math.max(0, childAt.getTop())) / yz9Var.getMeasuredHeight()) * 100.0f));
                        ofFloat.setDuration(200L);
                        animatorSet.playTogether(ofFloat);
                    }
                }
                animatorSet.start();
                return true;
        }
    }
}
