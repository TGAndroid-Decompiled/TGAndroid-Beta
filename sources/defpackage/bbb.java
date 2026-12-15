package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.Window;
public final class bbb extends AnimatorListenerAdapter {
    public final byte a;
    public final dbb b;

    public bbb(dbb dbbVar, byte b) {
        this.a = b;
        this.b = dbbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        dbb dbbVar = this.b;
        switch (b) {
            case 0:
                xg0 xg0Var = dbbVar.b;
                xg0Var.setVisibility(4);
                xg0Var.K = false;
                xg0 xg0Var2 = dbbVar.c;
                xg0Var2.K = true;
                xg0Var.z0 = (byte) 0;
                xg0Var2.z0 = (byte) 0;
                Window window = dbbVar.a;
                if (window != null) {
                    window.clearFlags(16);
                    return;
                }
                return;
            case 1:
                xg0 xg0Var3 = dbbVar.c;
                xg0Var3.setVisibility(4);
                xg0 xg0Var4 = dbbVar.b;
                xg0Var4.z0 = (byte) 0;
                xg0Var3.z0 = (byte) 0;
                xg0Var4.K = true;
                xg0Var3.K = false;
                if (!(xg0Var4 instanceof b0b)) {
                    xg0Var4.v0 = true;
                    xg0Var4.x((xg0Var4.H0 * xg0Var4.h0.k) - xg0.l1);
                    xg0Var4.c(true);
                    xg0Var4.invalidate();
                } else {
                    xg0Var4.v0 = false;
                    xg0Var4.d();
                }
                Window window2 = dbbVar.a;
                if (window2 != null) {
                    window2.clearFlags(16);
                    return;
                }
                return;
            default:
                dbbVar.b.z0 = (byte) 0;
                dbbVar.e.setVisibility(8);
                return;
        }
    }
}
