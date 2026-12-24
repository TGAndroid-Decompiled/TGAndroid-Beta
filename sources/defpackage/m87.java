package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.View;
public final class m87 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final float c;
    public final KeyEvent.Callback d;

    public m87(KeyEvent.Callback callback, boolean z, float f, byte b) {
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
                r5a r5aVar = (r5a) callback;
                d1c d1cVar = r5aVar.e;
                r5aVar.i0 = null;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                r5aVar.j0 = f;
                for (int i = 0; i < d1cVar.getChildCount(); i++) {
                    d1cVar.getChildAt(i).invalidate();
                }
                d1cVar.invalidate();
                r5aVar.p();
                if (!z) {
                    float childCount = r5aVar.l0 * d1cVar.getChildCount();
                    float f2 = this.c;
                    float scrollX = (r5aVar.getScrollX() + f2) / (r5aVar.k0 * d1cVar.getChildCount());
                    float measuredWidth = (childCount - r5aVar.getMeasuredWidth()) / childCount;
                    if (scrollX > measuredWidth) {
                        f2 = 0.0f;
                        scrollX = measuredWidth;
                    }
                    float f3 = childCount * scrollX;
                    if (f3 - f2 < 0.0f) {
                        f3 = f2;
                    }
                    r5aVar.m0 = (r5aVar.getScrollX() + f2) - f3;
                    int i2 = (int) (f3 - f2);
                    r5aVar.n0 = i2;
                    if (i2 < 0) {
                        r5aVar.n0 = 0;
                    }
                    for (int i3 = 0; i3 < d1cVar.getChildCount(); i3++) {
                        View childAt = d1cVar.getChildAt(i3);
                        if (childAt instanceof qfb) {
                            ((qfb) childAt).setExpanded(false);
                        }
                        childAt.getLayoutParams().width = bm.M(33.0f);
                    }
                    r5aVar.h0 = false;
                    r5aVar.getLayoutParams().height = bm.M(36.0f);
                    d1cVar.requestLayout();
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
                n87 n87Var = ((o87) this.d).E;
                n87Var.setVisibility(0);
                if (this.b) {
                    float f = this.c;
                    n87Var.setScaleX(f);
                    n87Var.setScaleY(f);
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
