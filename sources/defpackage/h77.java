package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.View;
public final class h77 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final float c;
    public final KeyEvent.Callback d;

    public h77(KeyEvent.Callback callback, boolean z, float f, byte b) {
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
                b3a b3aVar = (b3a) callback;
                oje ojeVar = b3aVar.e;
                b3aVar.l0 = null;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                b3aVar.m0 = f;
                for (int i = 0; i < ojeVar.getChildCount(); i++) {
                    ojeVar.getChildAt(i).invalidate();
                }
                ojeVar.invalidate();
                b3aVar.p();
                if (!z) {
                    float childCount = b3aVar.o0 * ojeVar.getChildCount();
                    float f2 = this.c;
                    float scrollX = (b3aVar.getScrollX() + f2) / (b3aVar.n0 * ojeVar.getChildCount());
                    float measuredWidth = (childCount - b3aVar.getMeasuredWidth()) / childCount;
                    if (scrollX > measuredWidth) {
                        f2 = 0.0f;
                        scrollX = measuredWidth;
                    }
                    float f3 = childCount * scrollX;
                    if (f3 - f2 < 0.0f) {
                        f3 = f2;
                    }
                    b3aVar.p0 = (b3aVar.getScrollX() + f2) - f3;
                    int i2 = (int) (f3 - f2);
                    b3aVar.q0 = i2;
                    if (i2 < 0) {
                        b3aVar.q0 = 0;
                    }
                    for (int i3 = 0; i3 < ojeVar.getChildCount(); i3++) {
                        View childAt = ojeVar.getChildAt(i3);
                        if (childAt instanceof wbb) {
                            ((wbb) childAt).setExpanded(false);
                        }
                        childAt.getLayoutParams().width = nm.M(33.0f);
                    }
                    b3aVar.k0 = false;
                    b3aVar.getLayoutParams().height = nm.M(36.0f);
                    ojeVar.requestLayout();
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
                i77 i77Var = ((j77) this.d).H;
                i77Var.setVisibility(0);
                if (this.b) {
                    float f = this.c;
                    i77Var.setScaleX(f);
                    i77Var.setScaleY(f);
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
