package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.View;
public final class f27 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final float c;
    public final KeyEvent.Callback d;

    public f27(KeyEvent.Callback callback, boolean z, float f, byte b) {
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
                hx9 hx9Var = (hx9) callback;
                drb drbVar = hx9Var.e;
                hx9Var.i0 = null;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                hx9Var.j0 = f;
                for (int i = 0; i < drbVar.getChildCount(); i++) {
                    drbVar.getChildAt(i).invalidate();
                }
                drbVar.invalidate();
                hx9Var.p();
                if (!z) {
                    float childCount = hx9Var.l0 * drbVar.getChildCount();
                    float f2 = this.c;
                    float scrollX = (hx9Var.getScrollX() + f2) / (hx9Var.k0 * drbVar.getChildCount());
                    float measuredWidth = (childCount - hx9Var.getMeasuredWidth()) / childCount;
                    if (scrollX > measuredWidth) {
                        f2 = 0.0f;
                        scrollX = measuredWidth;
                    }
                    float f3 = childCount * scrollX;
                    if (f3 - f2 < 0.0f) {
                        f3 = f2;
                    }
                    hx9Var.m0 = (hx9Var.getScrollX() + f2) - f3;
                    int i2 = (int) (f3 - f2);
                    hx9Var.n0 = i2;
                    if (i2 < 0) {
                        hx9Var.n0 = 0;
                    }
                    for (int i3 = 0; i3 < drbVar.getChildCount(); i3++) {
                        View childAt = drbVar.getChildAt(i3);
                        if (childAt instanceof k6b) {
                            ((k6b) childAt).setExpanded(false);
                        }
                        childAt.getLayoutParams().width = gl.M(33.0f);
                    }
                    hx9Var.h0 = false;
                    hx9Var.getLayoutParams().height = gl.M(36.0f);
                    drbVar.requestLayout();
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
                g27 g27Var = ((h27) this.d).E;
                g27Var.setVisibility(0);
                if (this.b) {
                    float f = this.c;
                    g27Var.setScaleX(f);
                    g27Var.setScaleY(f);
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
