package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.View;
public final class ne7 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final float c;
    public final KeyEvent.Callback d;

    public ne7(KeyEvent.Callback callback, boolean z, float f, byte b) {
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
                bda bdaVar = (bda) callback;
                z8c z8cVar = bdaVar.e;
                bdaVar.l0 = null;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                bdaVar.m0 = f;
                for (int i = 0; i < z8cVar.getChildCount(); i++) {
                    z8cVar.getChildAt(i).invalidate();
                }
                z8cVar.invalidate();
                bdaVar.p();
                if (!z) {
                    float childCount = bdaVar.o0 * z8cVar.getChildCount();
                    float f2 = this.c;
                    float scrollX = (bdaVar.getScrollX() + f2) / (bdaVar.n0 * z8cVar.getChildCount());
                    float measuredWidth = (childCount - bdaVar.getMeasuredWidth()) / childCount;
                    if (scrollX > measuredWidth) {
                        f2 = 0.0f;
                        scrollX = measuredWidth;
                    }
                    float f3 = childCount * scrollX;
                    if (f3 - f2 < 0.0f) {
                        f3 = f2;
                    }
                    bdaVar.p0 = (bdaVar.getScrollX() + f2) - f3;
                    int i2 = (int) (f3 - f2);
                    bdaVar.q0 = i2;
                    if (i2 < 0) {
                        bdaVar.q0 = 0;
                    }
                    for (int i3 = 0; i3 < z8cVar.getChildCount(); i3++) {
                        View childAt = z8cVar.getChildAt(i3);
                        if (childAt instanceof lnb) {
                            ((lnb) childAt).setExpanded(false);
                        }
                        childAt.getLayoutParams().width = cn.M(33.0f);
                    }
                    bdaVar.k0 = false;
                    bdaVar.getLayoutParams().height = cn.M(36.0f);
                    z8cVar.requestLayout();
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
                oe7 oe7Var = ((pe7) this.d).H;
                oe7Var.setVisibility(0);
                if (this.b) {
                    float f = this.c;
                    oe7Var.setScaleX(f);
                    oe7Var.setScaleY(f);
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
