package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
public final class pyb extends AnimatorListenerAdapter {
    public final byte a;
    public final qyb b;

    public pyb(qyb qybVar, byte b) {
        this.a = b;
        this.b = qybVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        qyb qybVar = this.b;
        switch (b) {
            case 0:
                if (qybVar.E == animator) {
                    qybVar.E = null;
                    Bitmap bitmap = qybVar.n;
                    if (bitmap != null) {
                        bitmap.recycle();
                        qybVar.n = null;
                    }
                    if (qybVar.w >= 0) {
                        qybVar.w = -1;
                        qybVar.requestLayout();
                    }
                    qybVar.invalidate();
                    return;
                }
                return;
            default:
                if (qybVar.h == animator) {
                    qybVar.h = null;
                    u0c u0cVar = qybVar.a;
                    if (u0cVar.G != null) {
                        u0cVar.G = null;
                        gf0 gf0Var = u0cVar.b;
                        if (gf0Var != null) {
                            gf0Var.dispose();
                            u0cVar.b = null;
                        }
                        u0cVar.d = null;
                        u0cVar.h = false;
                        u0cVar.invalidate();
                    }
                    if (qybVar.w >= 0) {
                        qybVar.w = -1;
                        qybVar.requestLayout();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
