package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
public final class isd extends AnimatorListenerAdapter {
    public final byte a;
    public final jsd b;

    public isd(jsd jsdVar, byte b) {
        this.a = b;
        this.b = jsdVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        jsd jsdVar = this.b;
        switch (b) {
            case 0:
                if (jsdVar.H == animator) {
                    jsdVar.H = null;
                    Bitmap bitmap = jsdVar.n;
                    if (bitmap != null) {
                        bitmap.recycle();
                        jsdVar.n = null;
                    }
                    if (jsdVar.w >= 0) {
                        jsdVar.w = -1;
                        jsdVar.requestLayout();
                    }
                    jsdVar.invalidate();
                    return;
                }
                return;
            default:
                if (jsdVar.h == animator) {
                    jsdVar.h = null;
                    oud oudVar = jsdVar.a;
                    if (oudVar.J != null) {
                        oudVar.J = null;
                        og0 og0Var = oudVar.b;
                        if (og0Var != null) {
                            og0Var.dispose();
                            oudVar.b = null;
                        }
                        oudVar.d = null;
                        oudVar.h = false;
                        oudVar.invalidate();
                    }
                    if (jsdVar.w >= 0) {
                        jsdVar.w = -1;
                        jsdVar.requestLayout();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
