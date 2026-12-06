package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
public final class roa implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final int b;
    public final KeyEvent.Callback c;

    public roa(KeyEvent.Callback callback, int i, byte b) {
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
                oqa oqaVar = (oqa) callback;
                oqaVar.n0[i].getViewTreeObserver().removeOnPreDrawListener(this);
                oqaVar.P(i);
                return true;
            default:
                ujc ujcVar = (ujc) callback;
                j3a j3aVar = ujcVar.j1;
                j3aVar.getViewTreeObserver().removeOnPreDrawListener(this);
                int childCount = j3aVar.getChildCount();
                AnimatorSet animatorSet = new AnimatorSet();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = j3aVar.getChildAt(i2);
                    j3aVar.getClass();
                    int S = RecyclerView.S(childAt);
                    if (S >= i) {
                        if (S == 1 && j3aVar.getAdapter() == ujcVar.k1 && (childAt instanceof w95)) {
                            childAt = ((w95) childAt).getTextView();
                        }
                        childAt.setAlpha(0.0f);
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, View.ALPHA, 0.0f, 1.0f);
                        ofFloat.setStartDelay((int) ((Math.min(j3aVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / j3aVar.getMeasuredHeight()) * 100.0f));
                        ofFloat.setDuration(200L);
                        animatorSet.playTogether(ofFloat);
                    }
                }
                animatorSet.start();
                return true;
        }
    }
}
