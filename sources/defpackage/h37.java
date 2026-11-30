package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.View;
public final class h37 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final float c;
    public final KeyEvent.Callback d;

    public h37(KeyEvent.Callback callback, boolean z, float f, byte b) {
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
                oy9 oy9Var = (oy9) callback;
                lsb lsbVar = oy9Var.e;
                oy9Var.i0 = null;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                oy9Var.j0 = f;
                for (int i = 0; i < lsbVar.getChildCount(); i++) {
                    lsbVar.getChildAt(i).invalidate();
                }
                lsbVar.invalidate();
                oy9Var.p();
                if (!z) {
                    float childCount = oy9Var.l0 * lsbVar.getChildCount();
                    float f2 = this.c;
                    float scrollX = (oy9Var.getScrollX() + f2) / (oy9Var.k0 * lsbVar.getChildCount());
                    float measuredWidth = (childCount - oy9Var.getMeasuredWidth()) / childCount;
                    if (scrollX > measuredWidth) {
                        f2 = 0.0f;
                        scrollX = measuredWidth;
                    }
                    float f3 = childCount * scrollX;
                    if (f3 - f2 < 0.0f) {
                        f3 = f2;
                    }
                    oy9Var.m0 = (oy9Var.getScrollX() + f2) - f3;
                    int i2 = (int) (f3 - f2);
                    oy9Var.n0 = i2;
                    if (i2 < 0) {
                        oy9Var.n0 = 0;
                    }
                    for (int i3 = 0; i3 < lsbVar.getChildCount(); i3++) {
                        View childAt = lsbVar.getChildAt(i3);
                        if (childAt instanceof q7b) {
                            ((q7b) childAt).setExpanded(false);
                        }
                        childAt.getLayoutParams().width = hl.M(33.0f);
                    }
                    oy9Var.h0 = false;
                    oy9Var.getLayoutParams().height = hl.M(36.0f);
                    lsbVar.requestLayout();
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
                i37 i37Var = ((j37) this.d).E;
                i37Var.setVisibility(0);
                if (this.b) {
                    float f = this.c;
                    i37Var.setScaleX(f);
                    i37Var.setScaleY(f);
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
