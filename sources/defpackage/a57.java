package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.View;
public final class a57 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final float c;
    public final KeyEvent.Callback d;

    public a57(KeyEvent.Callback callback, boolean z, float f, byte b) {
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
                h0a h0aVar = (h0a) callback;
                kub kubVar = h0aVar.e;
                h0aVar.i0 = null;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                h0aVar.j0 = f;
                for (int i = 0; i < kubVar.getChildCount(); i++) {
                    kubVar.getChildAt(i).invalidate();
                }
                kubVar.invalidate();
                h0aVar.p();
                if (!z) {
                    float childCount = h0aVar.l0 * kubVar.getChildCount();
                    float f2 = this.c;
                    float scrollX = (h0aVar.getScrollX() + f2) / (h0aVar.k0 * kubVar.getChildCount());
                    float measuredWidth = (childCount - h0aVar.getMeasuredWidth()) / childCount;
                    if (scrollX > measuredWidth) {
                        f2 = 0.0f;
                        scrollX = measuredWidth;
                    }
                    float f3 = childCount * scrollX;
                    if (f3 - f2 < 0.0f) {
                        f3 = f2;
                    }
                    h0aVar.m0 = (h0aVar.getScrollX() + f2) - f3;
                    int i2 = (int) (f3 - f2);
                    h0aVar.n0 = i2;
                    if (i2 < 0) {
                        h0aVar.n0 = 0;
                    }
                    for (int i3 = 0; i3 < kubVar.getChildCount(); i3++) {
                        View childAt = kubVar.getChildAt(i3);
                        if (childAt instanceof p9b) {
                            ((p9b) childAt).setExpanded(false);
                        }
                        childAt.getLayoutParams().width = pl.M(33.0f);
                    }
                    h0aVar.h0 = false;
                    h0aVar.getLayoutParams().height = pl.M(36.0f);
                    kubVar.requestLayout();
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
                b57 b57Var = ((c57) this.d).E;
                b57Var.setVisibility(0);
                if (this.b) {
                    float f = this.c;
                    b57Var.setScaleX(f);
                    b57Var.setScaleY(f);
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
