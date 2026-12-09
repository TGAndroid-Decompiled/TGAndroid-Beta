package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.Window;
public final class p9b extends AnimatorListenerAdapter {
    public final byte a;
    public final r9b b;

    public p9b(r9b r9bVar, byte b) {
        this.a = b;
        this.b = r9bVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        r9b r9bVar = this.b;
        switch (b) {
            case 0:
                xg0 xg0Var = r9bVar.b;
                xg0Var.setVisibility(4);
                xg0Var.K = false;
                xg0 xg0Var2 = r9bVar.c;
                xg0Var2.K = true;
                xg0Var.z0 = (byte) 0;
                xg0Var2.z0 = (byte) 0;
                Window window = r9bVar.a;
                if (window != null) {
                    window.clearFlags(16);
                    return;
                }
                return;
            case 1:
                xg0 xg0Var3 = r9bVar.c;
                xg0Var3.setVisibility(4);
                xg0 xg0Var4 = r9bVar.b;
                xg0Var4.z0 = (byte) 0;
                xg0Var3.z0 = (byte) 0;
                xg0Var4.K = true;
                xg0Var3.K = false;
                if (!(xg0Var4 instanceof tya)) {
                    xg0Var4.v0 = true;
                    xg0Var4.x((xg0Var4.H0 * xg0Var4.h0.k) - xg0.l1);
                    xg0Var4.c(true);
                    xg0Var4.invalidate();
                } else {
                    xg0Var4.v0 = false;
                    xg0Var4.d();
                }
                Window window2 = r9bVar.a;
                if (window2 != null) {
                    window2.clearFlags(16);
                    return;
                }
                return;
            default:
                r9bVar.b.z0 = (byte) 0;
                r9bVar.e.setVisibility(8);
                return;
        }
    }
}
