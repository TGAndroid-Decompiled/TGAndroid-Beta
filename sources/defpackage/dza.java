package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
public final class dza implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final int b;
    public final KeyEvent.Callback c;

    public dza(KeyEvent.Callback callback, int i, byte b) {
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
                a1b a1bVar = (a1b) callback;
                a1bVar.b0[i].getViewTreeObserver().removeOnPreDrawListener(this);
                a1bVar.O(i);
                return true;
            default:
                jwc jwcVar = (jwc) callback;
                bda bdaVar = jwcVar.m1;
                bdaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                int childCount = bdaVar.getChildCount();
                AnimatorSet animatorSet = new AnimatorSet();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = bdaVar.getChildAt(i2);
                    bdaVar.getClass();
                    int U = RecyclerView.U(childAt);
                    if (U >= i) {
                        if (U == 1 && bdaVar.getAdapter() == jwcVar.n1 && (childAt instanceof rh5)) {
                            childAt = ((rh5) childAt).getTextView();
                        }
                        childAt.setAlpha(0.0f);
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, View.ALPHA, 0.0f, 1.0f);
                        ofFloat.setStartDelay((int) ((Math.min(bdaVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / bdaVar.getMeasuredHeight()) * 100.0f));
                        ofFloat.setDuration(200L);
                        animatorSet.playTogether(ofFloat);
                    }
                }
                animatorSet.start();
                return true;
        }
    }
}
