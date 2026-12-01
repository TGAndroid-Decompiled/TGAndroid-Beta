package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.View;
public final class f47 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final float c;
    public final KeyEvent.Callback d;

    public f47(KeyEvent.Callback callback, boolean z, float f, byte b) {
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
                rz9 rz9Var = (rz9) callback;
                stb stbVar = rz9Var.e;
                rz9Var.i0 = null;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                rz9Var.j0 = f;
                for (int i = 0; i < stbVar.getChildCount(); i++) {
                    stbVar.getChildAt(i).invalidate();
                }
                stbVar.invalidate();
                rz9Var.p();
                if (!z) {
                    float childCount = rz9Var.l0 * stbVar.getChildCount();
                    float f2 = this.c;
                    float scrollX = (rz9Var.getScrollX() + f2) / (rz9Var.k0 * stbVar.getChildCount());
                    float measuredWidth = (childCount - rz9Var.getMeasuredWidth()) / childCount;
                    if (scrollX > measuredWidth) {
                        f2 = 0.0f;
                        scrollX = measuredWidth;
                    }
                    float f3 = childCount * scrollX;
                    if (f3 - f2 < 0.0f) {
                        f3 = f2;
                    }
                    rz9Var.m0 = (rz9Var.getScrollX() + f2) - f3;
                    int i2 = (int) (f3 - f2);
                    rz9Var.n0 = i2;
                    if (i2 < 0) {
                        rz9Var.n0 = 0;
                    }
                    for (int i3 = 0; i3 < stbVar.getChildCount(); i3++) {
                        View childAt = stbVar.getChildAt(i3);
                        if (childAt instanceof w8b) {
                            ((w8b) childAt).setExpanded(false);
                        }
                        childAt.getLayoutParams().width = gl.M(33.0f);
                    }
                    rz9Var.h0 = false;
                    rz9Var.getLayoutParams().height = gl.M(36.0f);
                    stbVar.requestLayout();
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
                g47 g47Var = ((h47) this.d).E;
                g47Var.setVisibility(0);
                if (this.b) {
                    float f = this.c;
                    g47Var.setScaleX(f);
                    g47Var.setScaleY(f);
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
