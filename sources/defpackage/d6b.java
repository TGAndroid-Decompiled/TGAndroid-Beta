package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.Window;
public final class d6b extends AnimatorListenerAdapter {
    public final byte a;
    public final f6b b;

    public d6b(f6b f6bVar, byte b) {
        this.a = b;
        this.b = f6bVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        f6b f6bVar = this.b;
        switch (b) {
            case 0:
                zf0 zf0Var = f6bVar.b;
                zf0Var.setVisibility(4);
                zf0Var.K = false;
                zf0 zf0Var2 = f6bVar.c;
                zf0Var2.K = true;
                zf0Var.z0 = (byte) 0;
                zf0Var2.z0 = (byte) 0;
                Window window = f6bVar.a;
                if (window != null) {
                    window.clearFlags(16);
                    return;
                }
                return;
            case 1:
                zf0 zf0Var3 = f6bVar.c;
                zf0Var3.setVisibility(4);
                zf0 zf0Var4 = f6bVar.b;
                zf0Var4.z0 = (byte) 0;
                zf0Var3.z0 = (byte) 0;
                zf0Var4.K = true;
                zf0Var3.K = false;
                if (!(zf0Var4 instanceof hva)) {
                    zf0Var4.v0 = true;
                    zf0Var4.x((zf0Var4.H0 * zf0Var4.h0.k) - zf0.l1);
                    zf0Var4.c(true);
                    zf0Var4.invalidate();
                } else {
                    zf0Var4.v0 = false;
                    zf0Var4.d();
                }
                Window window2 = f6bVar.a;
                if (window2 != null) {
                    window2.clearFlags(16);
                    return;
                }
                return;
            default:
                f6bVar.b.z0 = (byte) 0;
                f6bVar.e.setVisibility(8);
                return;
        }
    }
}
