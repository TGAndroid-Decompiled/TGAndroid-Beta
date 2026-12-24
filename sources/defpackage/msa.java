package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
public final class msa implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final int b;
    public final KeyEvent.Callback c;

    public msa(KeyEvent.Callback callback, int i, byte b) {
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
                kua kuaVar = (kua) callback;
                kuaVar.V[i].getViewTreeObserver().removeOnPreDrawListener(this);
                kuaVar.O(i);
                return true;
            default:
                jpc jpcVar = (jpc) callback;
                r6a r6aVar = jpcVar.j1;
                r6aVar.getViewTreeObserver().removeOnPreDrawListener(this);
                int childCount = r6aVar.getChildCount();
                AnimatorSet animatorSet = new AnimatorSet();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = r6aVar.getChildAt(i2);
                    r6aVar.getClass();
                    int U = RecyclerView.U(childAt);
                    if (U >= i) {
                        if (U == 1 && r6aVar.getAdapter() == jpcVar.k1 && (childAt instanceof ec5)) {
                            childAt = ((ec5) childAt).getTextView();
                        }
                        childAt.setAlpha(0.0f);
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, View.ALPHA, 0.0f, 1.0f);
                        ofFloat.setStartDelay((int) ((Math.min(r6aVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / r6aVar.getMeasuredHeight()) * 100.0f));
                        ofFloat.setDuration(200L);
                        animatorSet.playTogether(ofFloat);
                    }
                }
                animatorSet.start();
                return true;
        }
    }
}
