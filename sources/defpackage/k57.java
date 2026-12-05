package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.View;
public final class k57 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final float c;
    public final KeyEvent.Callback d;

    public k57(KeyEvent.Callback callback, boolean z, float f, byte b) {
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
                o1a o1aVar = (o1a) callback;
                zvb zvbVar = o1aVar.e;
                o1aVar.i0 = null;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                o1aVar.j0 = f;
                for (int i = 0; i < zvbVar.getChildCount(); i++) {
                    zvbVar.getChildAt(i).invalidate();
                }
                zvbVar.invalidate();
                o1aVar.p();
                if (!z) {
                    float childCount = o1aVar.l0 * zvbVar.getChildCount();
                    float f2 = this.c;
                    float scrollX = (o1aVar.getScrollX() + f2) / (o1aVar.k0 * zvbVar.getChildCount());
                    float measuredWidth = (childCount - o1aVar.getMeasuredWidth()) / childCount;
                    if (scrollX > measuredWidth) {
                        f2 = 0.0f;
                        scrollX = measuredWidth;
                    }
                    float f3 = childCount * scrollX;
                    if (f3 - f2 < 0.0f) {
                        f3 = f2;
                    }
                    o1aVar.m0 = (o1aVar.getScrollX() + f2) - f3;
                    int i2 = (int) (f3 - f2);
                    o1aVar.n0 = i2;
                    if (i2 < 0) {
                        o1aVar.n0 = 0;
                    }
                    for (int i3 = 0; i3 < zvbVar.getChildCount(); i3++) {
                        View childAt = zvbVar.getChildAt(i3);
                        if (childAt instanceof cbb) {
                            ((cbb) childAt).setExpanded(false);
                        }
                        childAt.getLayoutParams().width = pl.M(33.0f);
                    }
                    o1aVar.h0 = false;
                    o1aVar.getLayoutParams().height = pl.M(36.0f);
                    zvbVar.requestLayout();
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
                l57 l57Var = ((m57) this.d).E;
                l57Var.setVisibility(0);
                if (this.b) {
                    float f = this.c;
                    l57Var.setScaleX(f);
                    l57Var.setScaleY(f);
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
