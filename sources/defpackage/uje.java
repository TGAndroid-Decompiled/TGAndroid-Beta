package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
public final class uje extends AnimatorListenerAdapter {
    public final byte a;
    public final vje b;

    public uje(vje vjeVar, byte b) {
        this.a = b;
        this.b = vjeVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vje vjeVar = this.b;
        switch (b) {
            case 0:
                if (vjeVar.H == animator) {
                    vjeVar.H = null;
                    Bitmap bitmap = vjeVar.n;
                    if (bitmap != null) {
                        bitmap.recycle();
                        vjeVar.n = null;
                    }
                    if (vjeVar.w >= 0) {
                        vjeVar.w = -1;
                        vjeVar.requestLayout();
                    }
                    vjeVar.invalidate();
                    return;
                }
                return;
            default:
                if (vjeVar.h == animator) {
                    vjeVar.h = null;
                    ule uleVar = vjeVar.a;
                    if (uleVar.J != null) {
                        uleVar.J = null;
                        vf0 vf0Var = uleVar.b;
                        if (vf0Var != null) {
                            vf0Var.dispose();
                            uleVar.b = null;
                        }
                        uleVar.d = null;
                        uleVar.h = false;
                        uleVar.invalidate();
                    }
                    if (vjeVar.w >= 0) {
                        vjeVar.w = -1;
                        vjeVar.requestLayout();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
