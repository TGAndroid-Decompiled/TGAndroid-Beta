package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
public final class f9c extends AnimatorListenerAdapter {
    public final byte a;
    public final g9c b;

    public f9c(g9c g9cVar, byte b) {
        this.a = b;
        this.b = g9cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        g9c g9cVar = this.b;
        switch (b) {
            case 0:
                if (g9cVar.H == animator) {
                    g9cVar.H = null;
                    Bitmap bitmap = g9cVar.n;
                    if (bitmap != null) {
                        bitmap.recycle();
                        g9cVar.n = null;
                    }
                    if (g9cVar.w >= 0) {
                        g9cVar.w = -1;
                        g9cVar.requestLayout();
                    }
                    g9cVar.invalidate();
                    return;
                }
                return;
            default:
                if (g9cVar.h == animator) {
                    g9cVar.h = null;
                    mbc mbcVar = g9cVar.a;
                    if (mbcVar.J != null) {
                        mbcVar.J = null;
                        rg0 rg0Var = mbcVar.b;
                        if (rg0Var != null) {
                            rg0Var.dispose();
                            mbcVar.b = null;
                        }
                        mbcVar.d = null;
                        mbcVar.h = false;
                        mbcVar.invalidate();
                    }
                    if (g9cVar.w >= 0) {
                        g9cVar.w = -1;
                        g9cVar.requestLayout();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
