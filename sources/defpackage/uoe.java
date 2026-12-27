package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
public final class uoe extends AnimatorListenerAdapter {
    public final byte a;
    public final fpe b;

    public uoe(fpe fpeVar, byte b) {
        this.a = b;
        this.b = fpeVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fpe fpeVar = this.b;
        switch (b) {
            case 0:
                View[] viewArr = fpeVar.e;
                View[] viewArr2 = fpeVar.e;
                if (viewArr[1] != null) {
                    fpeVar.G();
                    fpeVar.h.put(fpeVar.f[1], viewArr2[1]);
                    fpeVar.removeView(viewArr2[1]);
                    fpeVar.F(viewArr2[0], 0.0f);
                    viewArr2[1] = null;
                }
                fpeVar.W = null;
                fpeVar.w(true);
                voe voeVar = fpeVar.Q;
                if (voeVar != null) {
                    voeVar.w.invalidate();
                    fpeVar.Q.w.n1();
                    fpeVar.Q.invalidate();
                }
                fpeVar.t();
                fpeVar.N.e();
                return;
            case 1:
                fpeVar.x = null;
                View[] viewArr3 = fpeVar.e;
                if (viewArr3[1] != null) {
                    if (!fpeVar.J) {
                        fpeVar.G();
                    }
                    fpeVar.h.put(fpeVar.f[1], viewArr3[1]);
                    fpeVar.removeView(viewArr3[1]);
                    viewArr3[1].setVisibility(8);
                    viewArr3[1] = null;
                }
                fpeVar.y = false;
                fpeVar.M = false;
                voe voeVar2 = fpeVar.Q;
                if (voeVar2 != null) {
                    voeVar2.setEnabled(true);
                }
                fpeVar.w(false);
                fpeVar.t();
                fpeVar.N.e();
                return;
            case 2:
                fpeVar.x = null;
                View[] viewArr4 = fpeVar.e;
                View view = viewArr4[1];
                if (view != null) {
                    fpeVar.removeView(view);
                    viewArr4[1] = null;
                }
                fpeVar.y = false;
                voe voeVar3 = fpeVar.Q;
                if (voeVar3 != null) {
                    voeVar3.setEnabled(true);
                    voe voeVar4 = fpeVar.Q;
                    voeVar4.N = false;
                    voeVar4.a = 1.0f;
                    voeVar4.w.n1();
                    fpeVar.Q.invalidate();
                    return;
                }
                return;
            default:
                fpeVar.x = null;
                View[] viewArr5 = fpeVar.e;
                if (viewArr5[1] != null) {
                    if (!fpeVar.J) {
                        fpeVar.G();
                    }
                    fpeVar.h.put(fpeVar.f[1], viewArr5[1]);
                    fpeVar.removeView(viewArr5[1]);
                    viewArr5[1].setVisibility(8);
                    viewArr5[1] = null;
                }
                fpeVar.y = false;
                fpeVar.M = false;
                voe voeVar5 = fpeVar.Q;
                if (voeVar5 != null) {
                    voeVar5.setEnabled(true);
                }
                fpeVar.w(false);
                fpeVar.t();
                fpeVar.N.e();
                return;
        }
    }
}
