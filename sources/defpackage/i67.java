package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.View;
public final class i67 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final float c;
    public final KeyEvent.Callback d;

    public i67(KeyEvent.Callback callback, boolean z, float f, byte b) {
        this.a = b;
        this.d = callback;
        this.b = z;
        this.c = f;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        byte b = this.a;
        boolean z = this.b;
        KeyEvent.Callback callback = this.d;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (!z) {
                    super/*android.app.Dialog*/.dismiss();
                    return;
                }
                return;
            default:
                l2a l2aVar = (l2a) callback;
                xwb xwbVar = l2aVar.e;
                l2aVar.i0 = null;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                l2aVar.j0 = f;
                for (int i = 0; i < xwbVar.getChildCount(); i++) {
                    xwbVar.getChildAt(i).invalidate();
                }
                xwbVar.invalidate();
                l2aVar.p();
                if (!z) {
                    float childCount = l2aVar.l0 * xwbVar.getChildCount();
                    float f2 = this.c;
                    float scrollX = (l2aVar.getScrollX() + f2) / (l2aVar.k0 * xwbVar.getChildCount());
                    float measuredWidth = (childCount - l2aVar.getMeasuredWidth()) / childCount;
                    if (scrollX > measuredWidth) {
                        f2 = 0.0f;
                        scrollX = measuredWidth;
                    }
                    float f3 = childCount * scrollX;
                    if (f3 - f2 < 0.0f) {
                        f3 = f2;
                    }
                    l2aVar.m0 = (l2aVar.getScrollX() + f2) - f3;
                    int i2 = (int) (f3 - f2);
                    l2aVar.n0 = i2;
                    if (i2 < 0) {
                        l2aVar.n0 = 0;
                    }
                    for (int i3 = 0; i3 < xwbVar.getChildCount(); i3++) {
                        View childAt = xwbVar.getChildAt(i3);
                        if (childAt instanceof ccb) {
                            ((ccb) childAt).setExpanded(false);
                        }
                        childAt.getLayoutParams().width = am.M(33.0f);
                    }
                    l2aVar.h0 = false;
                    l2aVar.getLayoutParams().height = am.M(36.0f);
                    xwbVar.requestLayout();
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                super.onAnimationStart(animator);
                j67 j67Var = ((k67) this.d).E;
                j67Var.setVisibility(0);
                if (this.b) {
                    float f = this.c;
                    j67Var.setScaleX(f);
                    j67Var.setScaleY(f);
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
