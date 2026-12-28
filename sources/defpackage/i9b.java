package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.Window;
public final class i9b extends AnimatorListenerAdapter {
    public final byte a;
    public final k9b b;

    public i9b(k9b k9bVar, byte b) {
        this.a = b;
        this.b = k9bVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        k9b k9bVar = this.b;
        switch (b) {
            case 0:
                nh0 nh0Var = k9bVar.b;
                nh0Var.setVisibility(4);
                nh0Var.N = false;
                nh0 nh0Var2 = k9bVar.c;
                nh0Var2.N = true;
                nh0Var.C0 = (byte) 0;
                nh0Var2.C0 = (byte) 0;
                Window window = k9bVar.a;
                if (window != null) {
                    window.clearFlags(16);
                    return;
                }
                return;
            case 1:
                nh0 nh0Var3 = k9bVar.c;
                nh0Var3.setVisibility(4);
                nh0 nh0Var4 = k9bVar.b;
                nh0Var4.C0 = (byte) 0;
                nh0Var3.C0 = (byte) 0;
                nh0Var4.N = true;
                nh0Var3.N = false;
                if (!(nh0Var4 instanceof lya)) {
                    nh0Var4.y0 = true;
                    nh0Var4.x((nh0Var4.K0 * nh0Var4.k0.k) - nh0.o1);
                    nh0Var4.c(true);
                    nh0Var4.invalidate();
                } else {
                    nh0Var4.y0 = false;
                    nh0Var4.d();
                }
                Window window2 = k9bVar.a;
                if (window2 != null) {
                    window2.clearFlags(16);
                    return;
                }
                return;
            default:
                k9bVar.b.C0 = (byte) 0;
                k9bVar.e.setVisibility(8);
                return;
        }
    }
}
