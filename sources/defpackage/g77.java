package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.View;
public final class g77 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final float c;
    public final KeyEvent.Callback d;

    public g77(KeyEvent.Callback callback, boolean z, float f, byte b) {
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
                u3a u3aVar = (u3a) callback;
                qyb qybVar = u3aVar.e;
                u3aVar.i0 = null;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                u3aVar.j0 = f;
                for (int i = 0; i < qybVar.getChildCount(); i++) {
                    qybVar.getChildAt(i).invalidate();
                }
                qybVar.invalidate();
                u3aVar.p();
                if (!z) {
                    float childCount = u3aVar.l0 * qybVar.getChildCount();
                    float f2 = this.c;
                    float scrollX = (u3aVar.getScrollX() + f2) / (u3aVar.k0 * qybVar.getChildCount());
                    float measuredWidth = (childCount - u3aVar.getMeasuredWidth()) / childCount;
                    if (scrollX > measuredWidth) {
                        f2 = 0.0f;
                        scrollX = measuredWidth;
                    }
                    float f3 = childCount * scrollX;
                    if (f3 - f2 < 0.0f) {
                        f3 = f2;
                    }
                    u3aVar.m0 = (u3aVar.getScrollX() + f2) - f3;
                    int i2 = (int) (f3 - f2);
                    u3aVar.n0 = i2;
                    if (i2 < 0) {
                        u3aVar.n0 = 0;
                    }
                    for (int i3 = 0; i3 < qybVar.getChildCount(); i3++) {
                        View childAt = qybVar.getChildAt(i3);
                        if (childAt instanceof sdb) {
                            ((sdb) childAt).setExpanded(false);
                        }
                        childAt.getLayoutParams().width = bm.M(33.0f);
                    }
                    u3aVar.h0 = false;
                    u3aVar.getLayoutParams().height = bm.M(36.0f);
                    qybVar.requestLayout();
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
                h77 h77Var = ((i77) this.d).E;
                h77Var.setVisibility(0);
                if (this.b) {
                    float f = this.c;
                    h77Var.setScaleX(f);
                    h77Var.setScaleY(f);
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
