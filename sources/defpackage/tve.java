package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
public final class tve extends AnimatorListenerAdapter {
    public final byte a;
    public final uve b;

    public tve(uve uveVar, byte b) {
        this.a = b;
        this.b = uveVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        uve uveVar = this.b;
        switch (b) {
            case 0:
                if (uveVar.H == animator) {
                    uveVar.H = null;
                    Bitmap bitmap = uveVar.n;
                    if (bitmap != null) {
                        bitmap.recycle();
                        uveVar.n = null;
                    }
                    if (uveVar.w >= 0) {
                        uveVar.w = -1;
                        uveVar.requestLayout();
                    }
                    uveVar.invalidate();
                    return;
                }
                return;
            default:
                if (uveVar.h == animator) {
                    uveVar.h = null;
                    pxe pxeVar = uveVar.a;
                    if (pxeVar.J != null) {
                        pxeVar.J = null;
                        pf0 pf0Var = pxeVar.b;
                        if (pf0Var != null) {
                            pf0Var.dispose();
                            pxeVar.b = null;
                        }
                        pxeVar.d = null;
                        pxeVar.h = false;
                        pxeVar.invalidate();
                    }
                    if (uveVar.w >= 0) {
                        uveVar.w = -1;
                        uveVar.requestLayout();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
