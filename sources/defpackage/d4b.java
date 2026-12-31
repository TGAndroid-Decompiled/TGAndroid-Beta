package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.Window;
public final class d4b extends AnimatorListenerAdapter {
    public final byte a;
    public final f4b b;

    public d4b(f4b f4bVar, byte b) {
        this.a = b;
        this.b = f4bVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        f4b f4bVar = this.b;
        switch (b) {
            case 0:
                hh0 hh0Var = f4bVar.b;
                hh0Var.setVisibility(4);
                hh0Var.N = false;
                hh0 hh0Var2 = f4bVar.c;
                hh0Var2.N = true;
                hh0Var.C0 = (byte) 0;
                hh0Var2.C0 = (byte) 0;
                Window window = f4bVar.a;
                if (window != null) {
                    window.clearFlags(16);
                    return;
                }
                return;
            case 1:
                hh0 hh0Var3 = f4bVar.c;
                hh0Var3.setVisibility(4);
                hh0 hh0Var4 = f4bVar.b;
                hh0Var4.C0 = (byte) 0;
                hh0Var3.C0 = (byte) 0;
                hh0Var4.N = true;
                hh0Var3.N = false;
                if (!(hh0Var4 instanceof ota)) {
                    hh0Var4.y0 = true;
                    hh0Var4.x((hh0Var4.K0 * hh0Var4.k0.k) - hh0.o1);
                    hh0Var4.c(true);
                    hh0Var4.invalidate();
                } else {
                    hh0Var4.y0 = false;
                    hh0Var4.d();
                }
                Window window2 = f4bVar.a;
                if (window2 != null) {
                    window2.clearFlags(16);
                    return;
                }
                return;
            default:
                f4bVar.b.C0 = (byte) 0;
                f4bVar.e.setVisibility(8);
                return;
        }
    }
}
