package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.View;
public final class g47 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final float c;
    public final KeyEvent.Callback d;

    public g47(KeyEvent.Callback callback, boolean z, float f, byte b) {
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
                qz9 qz9Var = (qz9) callback;
                qtb qtbVar = qz9Var.e;
                qz9Var.i0 = null;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                qz9Var.j0 = f;
                for (int i = 0; i < qtbVar.getChildCount(); i++) {
                    qtbVar.getChildAt(i).invalidate();
                }
                qtbVar.invalidate();
                qz9Var.p();
                if (!z) {
                    float childCount = qz9Var.l0 * qtbVar.getChildCount();
                    float f2 = this.c;
                    float scrollX = (qz9Var.getScrollX() + f2) / (qz9Var.k0 * qtbVar.getChildCount());
                    float measuredWidth = (childCount - qz9Var.getMeasuredWidth()) / childCount;
                    if (scrollX > measuredWidth) {
                        f2 = 0.0f;
                        scrollX = measuredWidth;
                    }
                    float f3 = childCount * scrollX;
                    if (f3 - f2 < 0.0f) {
                        f3 = f2;
                    }
                    qz9Var.m0 = (qz9Var.getScrollX() + f2) - f3;
                    int i2 = (int) (f3 - f2);
                    qz9Var.n0 = i2;
                    if (i2 < 0) {
                        qz9Var.n0 = 0;
                    }
                    for (int i3 = 0; i3 < qtbVar.getChildCount(); i3++) {
                        View childAt = qtbVar.getChildAt(i3);
                        if (childAt instanceof v8b) {
                            ((v8b) childAt).setExpanded(false);
                        }
                        childAt.getLayoutParams().width = gl.M(33.0f);
                    }
                    qz9Var.h0 = false;
                    qz9Var.getLayoutParams().height = gl.M(36.0f);
                    qtbVar.requestLayout();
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
                h47 h47Var = ((i47) this.d).E;
                h47Var.setVisibility(0);
                if (this.b) {
                    float f = this.c;
                    h47Var.setScaleX(f);
                    h47Var.setScaleY(f);
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
