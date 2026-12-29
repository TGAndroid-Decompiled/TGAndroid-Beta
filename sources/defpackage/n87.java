package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.View;
public final class n87 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final float c;
    public final KeyEvent.Callback d;

    public n87(KeyEvent.Callback callback, boolean z, float f, byte b) {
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
                w4a w4aVar = (w4a) callback;
                mme mmeVar = w4aVar.e;
                w4aVar.l0 = null;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                w4aVar.m0 = f;
                for (int i = 0; i < mmeVar.getChildCount(); i++) {
                    mmeVar.getChildAt(i).invalidate();
                }
                mmeVar.invalidate();
                w4aVar.p();
                if (!z) {
                    float childCount = w4aVar.o0 * mmeVar.getChildCount();
                    float f2 = this.c;
                    float scrollX = (w4aVar.getScrollX() + f2) / (w4aVar.n0 * mmeVar.getChildCount());
                    float measuredWidth = (childCount - w4aVar.getMeasuredWidth()) / childCount;
                    if (scrollX > measuredWidth) {
                        f2 = 0.0f;
                        scrollX = measuredWidth;
                    }
                    float f3 = childCount * scrollX;
                    if (f3 - f2 < 0.0f) {
                        f3 = f2;
                    }
                    w4aVar.p0 = (w4aVar.getScrollX() + f2) - f3;
                    int i2 = (int) (f3 - f2);
                    w4aVar.q0 = i2;
                    if (i2 < 0) {
                        w4aVar.q0 = 0;
                    }
                    for (int i3 = 0; i3 < mmeVar.getChildCount(); i3++) {
                        View childAt = mmeVar.getChildAt(i3);
                        if (childAt instanceof pdb) {
                            ((pdb) childAt).setExpanded(false);
                        }
                        childAt.getLayoutParams().width = nm.M(33.0f);
                    }
                    w4aVar.k0 = false;
                    w4aVar.getLayoutParams().height = nm.M(36.0f);
                    mmeVar.requestLayout();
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
                o87 o87Var = ((p87) this.d).H;
                o87Var.setVisibility(0);
                if (this.b) {
                    float f = this.c;
                    o87Var.setScaleX(f);
                    o87Var.setScaleY(f);
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
