package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.View;
public final class d77 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final float c;
    public final KeyEvent.Callback d;

    public d77(KeyEvent.Callback callback, boolean z, float f, byte b) {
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
                r3a r3aVar = (r3a) callback;
                jyb jybVar = r3aVar.e;
                r3aVar.i0 = null;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                r3aVar.j0 = f;
                for (int i = 0; i < jybVar.getChildCount(); i++) {
                    jybVar.getChildAt(i).invalidate();
                }
                jybVar.invalidate();
                r3aVar.p();
                if (!z) {
                    float childCount = r3aVar.l0 * jybVar.getChildCount();
                    float f2 = this.c;
                    float scrollX = (r3aVar.getScrollX() + f2) / (r3aVar.k0 * jybVar.getChildCount());
                    float measuredWidth = (childCount - r3aVar.getMeasuredWidth()) / childCount;
                    if (scrollX > measuredWidth) {
                        f2 = 0.0f;
                        scrollX = measuredWidth;
                    }
                    float f3 = childCount * scrollX;
                    if (f3 - f2 < 0.0f) {
                        f3 = f2;
                    }
                    r3aVar.m0 = (r3aVar.getScrollX() + f2) - f3;
                    int i2 = (int) (f3 - f2);
                    r3aVar.n0 = i2;
                    if (i2 < 0) {
                        r3aVar.n0 = 0;
                    }
                    for (int i3 = 0; i3 < jybVar.getChildCount(); i3++) {
                        View childAt = jybVar.getChildAt(i3);
                        if (childAt instanceof pdb) {
                            ((pdb) childAt).setExpanded(false);
                        }
                        childAt.getLayoutParams().width = bm.M(33.0f);
                    }
                    r3aVar.h0 = false;
                    r3aVar.getLayoutParams().height = bm.M(36.0f);
                    jybVar.requestLayout();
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
                e77 e77Var = ((f77) this.d).E;
                e77Var.setVisibility(0);
                if (this.b) {
                    float f = this.c;
                    e77Var.setScaleX(f);
                    e77Var.setScaleY(f);
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
