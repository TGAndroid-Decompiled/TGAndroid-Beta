package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.View;
public final class u67 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final float c;
    public final KeyEvent.Callback d;

    public u67(KeyEvent.Callback callback, boolean z, float f, byte b) {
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
                u2a u2aVar = (u2a) callback;
                bxb bxbVar = u2aVar.e;
                u2aVar.i0 = null;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                u2aVar.j0 = f;
                for (int i = 0; i < bxbVar.getChildCount(); i++) {
                    bxbVar.getChildAt(i).invalidate();
                }
                bxbVar.invalidate();
                u2aVar.p();
                if (!z) {
                    float childCount = u2aVar.l0 * bxbVar.getChildCount();
                    float f2 = this.c;
                    float scrollX = (u2aVar.getScrollX() + f2) / (u2aVar.k0 * bxbVar.getChildCount());
                    float measuredWidth = (childCount - u2aVar.getMeasuredWidth()) / childCount;
                    if (scrollX > measuredWidth) {
                        f2 = 0.0f;
                        scrollX = measuredWidth;
                    }
                    float f3 = childCount * scrollX;
                    if (f3 - f2 < 0.0f) {
                        f3 = f2;
                    }
                    u2aVar.m0 = (u2aVar.getScrollX() + f2) - f3;
                    int i2 = (int) (f3 - f2);
                    u2aVar.n0 = i2;
                    if (i2 < 0) {
                        u2aVar.n0 = 0;
                    }
                    for (int i3 = 0; i3 < bxbVar.getChildCount(); i3++) {
                        View childAt = bxbVar.getChildAt(i3);
                        if (childAt instanceof gcb) {
                            ((gcb) childAt).setExpanded(false);
                        }
                        childAt.getLayoutParams().width = bm.M(33.0f);
                    }
                    u2aVar.h0 = false;
                    u2aVar.getLayoutParams().height = bm.M(36.0f);
                    bxbVar.requestLayout();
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
                v67 v67Var = ((w67) this.d).E;
                v67Var.setVisibility(0);
                if (this.b) {
                    float f = this.c;
                    v67Var.setScaleX(f);
                    v67Var.setScaleY(f);
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
