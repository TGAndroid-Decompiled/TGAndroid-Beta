package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
public final class d0b implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final int b;
    public final KeyEvent.Callback c;

    public d0b(KeyEvent.Callback callback, int i, byte b) {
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
                a2b a2bVar = (a2b) callback;
                a2bVar.b0[i].getViewTreeObserver().removeOnPreDrawListener(this);
                a2bVar.O(i);
                return true;
            default:
                rxc rxcVar = (rxc) callback;
                bea beaVar = rxcVar.m1;
                beaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                int childCount = beaVar.getChildCount();
                AnimatorSet animatorSet = new AnimatorSet();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = beaVar.getChildAt(i2);
                    beaVar.getClass();
                    int U = RecyclerView.U(childAt);
                    if (U >= i) {
                        if (U == 1 && beaVar.getAdapter() == rxcVar.n1 && (childAt instanceof vh5)) {
                            childAt = ((vh5) childAt).getTextView();
                        }
                        childAt.setAlpha(0.0f);
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, View.ALPHA, 0.0f, 1.0f);
                        ofFloat.setStartDelay((int) ((Math.min(beaVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / beaVar.getMeasuredHeight()) * 100.0f));
                        ofFloat.setDuration(200L);
                        animatorSet.playTogether(ofFloat);
                    }
                }
                animatorSet.start();
                return true;
        }
    }
}
