package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
public final class hma implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final int b;
    public final KeyEvent.Callback c;

    public hma(KeyEvent.Callback callback, int i, byte b) {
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
                foa foaVar = (foa) callback;
                foaVar.n0[i].getViewTreeObserver().removeOnPreDrawListener(this);
                foaVar.N(i);
                return true;
            default:
                dhc dhcVar = (dhc) callback;
                c1a c1aVar = dhcVar.j1;
                c1aVar.getViewTreeObserver().removeOnPreDrawListener(this);
                int childCount = c1aVar.getChildCount();
                AnimatorSet animatorSet = new AnimatorSet();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = c1aVar.getChildAt(i2);
                    c1aVar.getClass();
                    int S = RecyclerView.S(childAt);
                    if (S >= i) {
                        if (S == 1 && c1aVar.getAdapter() == dhcVar.k1 && (childAt instanceof m85)) {
                            childAt = ((m85) childAt).getTextView();
                        }
                        childAt.setAlpha(0.0f);
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, View.ALPHA, 0.0f, 1.0f);
                        ofFloat.setStartDelay((int) ((Math.min(c1aVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / c1aVar.getMeasuredHeight()) * 100.0f));
                        ofFloat.setDuration(200L);
                        animatorSet.playTogether(ofFloat);
                    }
                }
                animatorSet.start();
                return true;
        }
    }
}
