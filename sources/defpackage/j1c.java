package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
public final class j1c extends AnimatorListenerAdapter {
    public final byte a;
    public final k1c b;

    public j1c(k1c k1cVar, byte b) {
        this.a = b;
        this.b = k1cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        k1c k1cVar = this.b;
        switch (b) {
            case 0:
                if (k1cVar.E == animator) {
                    k1cVar.E = null;
                    Bitmap bitmap = k1cVar.n;
                    if (bitmap != null) {
                        bitmap.recycle();
                        k1cVar.n = null;
                    }
                    if (k1cVar.w >= 0) {
                        k1cVar.w = -1;
                        k1cVar.requestLayout();
                    }
                    k1cVar.invalidate();
                    return;
                }
                return;
            default:
                if (k1cVar.h == animator) {
                    k1cVar.h = null;
                    p3c p3cVar = k1cVar.a;
                    if (p3cVar.G != null) {
                        p3cVar.G = null;
                        gf0 gf0Var = p3cVar.b;
                        if (gf0Var != null) {
                            gf0Var.dispose();
                            p3cVar.b = null;
                        }
                        p3cVar.d = null;
                        p3cVar.h = false;
                        p3cVar.invalidate();
                    }
                    if (k1cVar.w >= 0) {
                        k1cVar.w = -1;
                        k1cVar.requestLayout();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
