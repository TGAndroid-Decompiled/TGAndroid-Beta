package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.View;
public final class p47 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final float c;
    public final KeyEvent.Callback d;

    public p47(KeyEvent.Callback callback, boolean z, float f, byte b) {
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
                yy9 yy9Var = (yy9) callback;
                nve nveVar = yy9Var.e;
                yy9Var.l0 = null;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                yy9Var.m0 = f;
                for (int i = 0; i < nveVar.getChildCount(); i++) {
                    nveVar.getChildAt(i).invalidate();
                }
                nveVar.invalidate();
                yy9Var.p();
                if (!z) {
                    float childCount = yy9Var.o0 * nveVar.getChildCount();
                    float f2 = this.c;
                    float scrollX = (yy9Var.getScrollX() + f2) / (yy9Var.n0 * nveVar.getChildCount());
                    float measuredWidth = (childCount - yy9Var.getMeasuredWidth()) / childCount;
                    if (scrollX > measuredWidth) {
                        f2 = 0.0f;
                        scrollX = measuredWidth;
                    }
                    float f3 = childCount * scrollX;
                    if (f3 - f2 < 0.0f) {
                        f3 = f2;
                    }
                    yy9Var.p0 = (yy9Var.getScrollX() + f2) - f3;
                    int i2 = (int) (f3 - f2);
                    yy9Var.q0 = i2;
                    if (i2 < 0) {
                        yy9Var.q0 = 0;
                    }
                    for (int i3 = 0; i3 < nveVar.getChildCount(); i3++) {
                        View childAt = nveVar.getChildAt(i3);
                        if (childAt instanceof o6b) {
                            ((o6b) childAt).setExpanded(false);
                        }
                        childAt.getLayoutParams().width = pm.M(33.0f);
                    }
                    yy9Var.k0 = false;
                    yy9Var.getLayoutParams().height = pm.M(36.0f);
                    nveVar.requestLayout();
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
                q47 q47Var = ((r47) this.d).H;
                q47Var.setVisibility(0);
                if (this.b) {
                    float f = this.c;
                    q47Var.setScaleX(f);
                    q47Var.setScaleY(f);
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
