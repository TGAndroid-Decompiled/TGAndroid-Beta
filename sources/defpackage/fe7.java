package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.View;
public final class fe7 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final float c;
    public final KeyEvent.Callback d;

    public fe7(KeyEvent.Callback callback, boolean z, float f, byte b) {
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
                tca tcaVar = (tca) callback;
                csd csdVar = tcaVar.e;
                tcaVar.l0 = null;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                tcaVar.m0 = f;
                for (int i = 0; i < csdVar.getChildCount(); i++) {
                    csdVar.getChildAt(i).invalidate();
                }
                csdVar.invalidate();
                tcaVar.p();
                if (!z) {
                    float childCount = tcaVar.o0 * csdVar.getChildCount();
                    float f2 = this.c;
                    float scrollX = (tcaVar.getScrollX() + f2) / (tcaVar.n0 * csdVar.getChildCount());
                    float measuredWidth = (childCount - tcaVar.getMeasuredWidth()) / childCount;
                    if (scrollX > measuredWidth) {
                        f2 = 0.0f;
                        scrollX = measuredWidth;
                    }
                    float f3 = childCount * scrollX;
                    if (f3 - f2 < 0.0f) {
                        f3 = f2;
                    }
                    tcaVar.p0 = (tcaVar.getScrollX() + f2) - f3;
                    int i2 = (int) (f3 - f2);
                    tcaVar.q0 = i2;
                    if (i2 < 0) {
                        tcaVar.q0 = 0;
                    }
                    for (int i3 = 0; i3 < csdVar.getChildCount(); i3++) {
                        View childAt = csdVar.getChildAt(i3);
                        if (childAt instanceof enb) {
                            ((enb) childAt).setExpanded(false);
                        }
                        childAt.getLayoutParams().width = an.M(33.0f);
                    }
                    tcaVar.k0 = false;
                    tcaVar.getLayoutParams().height = an.M(36.0f);
                    csdVar.requestLayout();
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
                ge7 ge7Var = ((he7) this.d).H;
                ge7Var.setVisibility(0);
                if (this.b) {
                    float f = this.c;
                    ge7Var.setScaleX(f);
                    ge7Var.setScaleY(f);
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
