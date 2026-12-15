package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.View;
public final class j77 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final float c;
    public final KeyEvent.Callback d;

    public j77(KeyEvent.Callback callback, boolean z, float f, byte b) {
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
                x3a x3aVar = (x3a) callback;
                uyb uybVar = x3aVar.e;
                x3aVar.i0 = null;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                x3aVar.j0 = f;
                for (int i = 0; i < uybVar.getChildCount(); i++) {
                    uybVar.getChildAt(i).invalidate();
                }
                uybVar.invalidate();
                x3aVar.p();
                if (!z) {
                    float childCount = x3aVar.l0 * uybVar.getChildCount();
                    float f2 = this.c;
                    float scrollX = (x3aVar.getScrollX() + f2) / (x3aVar.k0 * uybVar.getChildCount());
                    float measuredWidth = (childCount - x3aVar.getMeasuredWidth()) / childCount;
                    if (scrollX > measuredWidth) {
                        f2 = 0.0f;
                        scrollX = measuredWidth;
                    }
                    float f3 = childCount * scrollX;
                    if (f3 - f2 < 0.0f) {
                        f3 = f2;
                    }
                    x3aVar.m0 = (x3aVar.getScrollX() + f2) - f3;
                    int i2 = (int) (f3 - f2);
                    x3aVar.n0 = i2;
                    if (i2 < 0) {
                        x3aVar.n0 = 0;
                    }
                    for (int i3 = 0; i3 < uybVar.getChildCount(); i3++) {
                        View childAt = uybVar.getChildAt(i3);
                        if (childAt instanceof vdb) {
                            ((vdb) childAt).setExpanded(false);
                        }
                        childAt.getLayoutParams().width = bm.M(33.0f);
                    }
                    x3aVar.h0 = false;
                    x3aVar.getLayoutParams().height = bm.M(36.0f);
                    uybVar.requestLayout();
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
                k77 k77Var = ((l77) this.d).E;
                k77Var.setVisibility(0);
                if (this.b) {
                    float f = this.c;
                    k77Var.setScaleX(f);
                    k77Var.setScaleY(f);
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
