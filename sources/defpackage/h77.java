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
                v3a v3aVar = (v3a) callback;
                syb sybVar = v3aVar.e;
                v3aVar.i0 = null;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                v3aVar.j0 = f;
                for (int i = 0; i < sybVar.getChildCount(); i++) {
                    sybVar.getChildAt(i).invalidate();
                }
                sybVar.invalidate();
                v3aVar.p();
                if (!z) {
                    float childCount = v3aVar.l0 * sybVar.getChildCount();
                    float f2 = this.c;
                    float scrollX = (v3aVar.getScrollX() + f2) / (v3aVar.k0 * sybVar.getChildCount());
                    float measuredWidth = (childCount - v3aVar.getMeasuredWidth()) / childCount;
                    if (scrollX > measuredWidth) {
                        f2 = 0.0f;
                        scrollX = measuredWidth;
                    }
                    float f3 = childCount * scrollX;
                    if (f3 - f2 < 0.0f) {
                        f3 = f2;
                    }
                    v3aVar.m0 = (v3aVar.getScrollX() + f2) - f3;
                    int i2 = (int) (f3 - f2);
                    v3aVar.n0 = i2;
                    if (i2 < 0) {
                        v3aVar.n0 = 0;
                    }
                    for (int i3 = 0; i3 < sybVar.getChildCount(); i3++) {
                        View childAt = sybVar.getChildAt(i3);
                        if (childAt instanceof tdb) {
                            ((tdb) childAt).setExpanded(false);
                        }
                        childAt.getLayoutParams().width = bm.M(33.0f);
                    }
                    v3aVar.h0 = false;
                    v3aVar.getLayoutParams().height = bm.M(36.0f);
                    sybVar.requestLayout();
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
                i77 i77Var = ((j77) this.d).E;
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
