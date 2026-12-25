package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class gvb extends AnimatorListenerAdapter {
    public final byte a;
    public final wub b;

    public gvb(wub wubVar, byte b) {
        this.a = b;
        this.b = wubVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wub wubVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                nvb nvbVar = wubVar.b;
                ev9 ev9Var = nvbVar.x1;
                if (ev9Var != null) {
                    ev9Var.b();
                    nvbVar.w.removeView(nvbVar.x1);
                }
                nvbVar.x1 = null;
                nvbVar.U();
                return;
            default:
                super.onAnimationEnd(animator);
                ev9 ev9Var2 = wubVar.b.x1;
                if (ev9Var2 != null) {
                    ev9Var2.a(true);
                    return;
                }
                return;
        }
    }
}
