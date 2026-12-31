package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
public final class jrf extends AnimatorListenerAdapter {
    public final byte a;
    public final urf b;

    public jrf(urf urfVar, byte b) {
        this.a = b;
        this.b = urfVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        urf urfVar = this.b;
        switch (b) {
            case 0:
                View[] viewArr = urfVar.e;
                View[] viewArr2 = urfVar.e;
                if (viewArr[1] != null) {
                    urfVar.E();
                    urfVar.h.put(urfVar.f[1], viewArr2[1]);
                    urfVar.removeView(viewArr2[1]);
                    urfVar.D(viewArr2[0], 0.0f);
                    viewArr2[1] = null;
                }
                urfVar.W = null;
                urfVar.v(true);
                krf krfVar = urfVar.Q;
                if (krfVar != null) {
                    krfVar.w.invalidate();
                    urfVar.Q.w.n1();
                    urfVar.Q.invalidate();
                }
                urfVar.s();
                urfVar.N.e();
                return;
            case 1:
                urfVar.x = null;
                View[] viewArr3 = urfVar.e;
                if (viewArr3[1] != null) {
                    if (!urfVar.J) {
                        urfVar.E();
                    }
                    urfVar.h.put(urfVar.f[1], viewArr3[1]);
                    urfVar.removeView(viewArr3[1]);
                    viewArr3[1].setVisibility(8);
                    viewArr3[1] = null;
                }
                urfVar.y = false;
                urfVar.M = false;
                krf krfVar2 = urfVar.Q;
                if (krfVar2 != null) {
                    krfVar2.setEnabled(true);
                }
                urfVar.v(false);
                urfVar.s();
                urfVar.N.e();
                return;
            case 2:
                urfVar.x = null;
                View[] viewArr4 = urfVar.e;
                View view = viewArr4[1];
                if (view != null) {
                    urfVar.removeView(view);
                    viewArr4[1] = null;
                }
                urfVar.y = false;
                krf krfVar3 = urfVar.Q;
                if (krfVar3 != null) {
                    krfVar3.setEnabled(true);
                    krf krfVar4 = urfVar.Q;
                    krfVar4.N = false;
                    krfVar4.a = 1.0f;
                    krfVar4.w.n1();
                    urfVar.Q.invalidate();
                    return;
                }
                return;
            default:
                urfVar.x = null;
                View[] viewArr5 = urfVar.e;
                if (viewArr5[1] != null) {
                    if (!urfVar.J) {
                        urfVar.E();
                    }
                    urfVar.h.put(urfVar.f[1], viewArr5[1]);
                    urfVar.removeView(viewArr5[1]);
                    viewArr5[1].setVisibility(8);
                    viewArr5[1] = null;
                }
                urfVar.y = false;
                urfVar.M = false;
                krf krfVar5 = urfVar.Q;
                if (krfVar5 != null) {
                    krfVar5.setEnabled(true);
                }
                urfVar.v(false);
                urfVar.s();
                urfVar.N.e();
                return;
        }
    }
}
