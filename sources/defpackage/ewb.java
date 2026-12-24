package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ewb extends AnimatorListenerAdapter {
    public final byte a;
    public final uvb b;

    public ewb(uvb uvbVar, byte b) {
        this.a = b;
        this.b = uvbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        uvb uvbVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                lwb lwbVar = uvbVar.b;
                ew9 ew9Var = lwbVar.x1;
                if (ew9Var != null) {
                    ew9Var.b();
                    lwbVar.w.removeView(lwbVar.x1);
                }
                lwbVar.x1 = null;
                lwbVar.U();
                return;
            default:
                super.onAnimationEnd(animator);
                ew9 ew9Var2 = uvbVar.b.x1;
                if (ew9Var2 != null) {
                    ew9Var2.a(true);
                    return;
                }
                return;
        }
    }
}
