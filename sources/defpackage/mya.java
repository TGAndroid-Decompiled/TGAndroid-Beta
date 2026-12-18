package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
public final class mya implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final int b;
    public final KeyEvent.Callback c;

    public mya(KeyEvent.Callback callback, int i, byte b) {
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
                m0b m0bVar = (m0b) callback;
                m0bVar.b0[i].getViewTreeObserver().removeOnPreDrawListener(this);
                m0bVar.N(i);
                return true;
            default:
                fvc fvcVar = (fvc) callback;
                mca mcaVar = fvcVar.m1;
                mcaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                int childCount = mcaVar.getChildCount();
                AnimatorSet animatorSet = new AnimatorSet();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = mcaVar.getChildAt(i2);
                    mcaVar.getClass();
                    int U = RecyclerView.U(childAt);
                    if (U >= i) {
                        if (U == 1 && mcaVar.getAdapter() == fvcVar.n1 && (childAt instanceof og5)) {
                            childAt = ((og5) childAt).getTextView();
                        }
                        childAt.setAlpha(0.0f);
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, View.ALPHA, 0.0f, 1.0f);
                        ofFloat.setStartDelay((int) ((Math.min(mcaVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / mcaVar.getMeasuredHeight()) * 100.0f));
                        ofFloat.setDuration(200L);
                        animatorSet.playTogether(ofFloat);
                    }
                }
                animatorSet.start();
                return true;
        }
    }
}
