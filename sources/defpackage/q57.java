package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.View;
public final class q57 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final float c;
    public final KeyEvent.Callback d;

    public q57(KeyEvent.Callback callback, boolean z, float f, byte b) {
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
                z1a z1aVar = (z1a) callback;
                gwb gwbVar = z1aVar.e;
                z1aVar.i0 = null;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                z1aVar.j0 = f;
                for (int i = 0; i < gwbVar.getChildCount(); i++) {
                    gwbVar.getChildAt(i).invalidate();
                }
                gwbVar.invalidate();
                z1aVar.p();
                if (!z) {
                    float childCount = z1aVar.l0 * gwbVar.getChildCount();
                    float f2 = this.c;
                    float scrollX = (z1aVar.getScrollX() + f2) / (z1aVar.k0 * gwbVar.getChildCount());
                    float measuredWidth = (childCount - z1aVar.getMeasuredWidth()) / childCount;
                    if (scrollX > measuredWidth) {
                        f2 = 0.0f;
                        scrollX = measuredWidth;
                    }
                    float f3 = childCount * scrollX;
                    if (f3 - f2 < 0.0f) {
                        f3 = f2;
                    }
                    z1aVar.m0 = (z1aVar.getScrollX() + f2) - f3;
                    int i2 = (int) (f3 - f2);
                    z1aVar.n0 = i2;
                    if (i2 < 0) {
                        z1aVar.n0 = 0;
                    }
                    for (int i3 = 0; i3 < gwbVar.getChildCount(); i3++) {
                        View childAt = gwbVar.getChildAt(i3);
                        if (childAt instanceof lbb) {
                            ((lbb) childAt).setExpanded(false);
                        }
                        childAt.getLayoutParams().width = ul.M(33.0f);
                    }
                    z1aVar.h0 = false;
                    z1aVar.getLayoutParams().height = ul.M(36.0f);
                    gwbVar.requestLayout();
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
                r57 r57Var = ((s57) this.d).E;
                r57Var.setVisibility(0);
                if (this.b) {
                    float f = this.c;
                    r57Var.setScaleX(f);
                    r57Var.setScaleY(f);
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
