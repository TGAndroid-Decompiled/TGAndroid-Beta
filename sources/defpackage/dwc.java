package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
public final class dwc extends AnimatorListenerAdapter {
    public final byte a;
    public final owc b;

    public dwc(owc owcVar, byte b) {
        this.a = b;
        this.b = owcVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        owc owcVar = this.b;
        switch (b) {
            case 0:
                View[] viewArr = owcVar.e;
                View[] viewArr2 = owcVar.e;
                if (viewArr[1] != null) {
                    owcVar.G();
                    owcVar.h.put(owcVar.f[1], viewArr2[1]);
                    owcVar.removeView(viewArr2[1]);
                    owcVar.F(viewArr2[0], 0.0f);
                    viewArr2[1] = null;
                }
                owcVar.T = null;
                owcVar.x(true);
                ewc ewcVar = owcVar.N;
                if (ewcVar != null) {
                    ewcVar.w.invalidate();
                    owcVar.N.w.n1();
                    owcVar.N.invalidate();
                }
                owcVar.u();
                owcVar.K.e();
                return;
            case 1:
                owcVar.x = null;
                View[] viewArr3 = owcVar.e;
                if (viewArr3[1] != null) {
                    if (!owcVar.G) {
                        owcVar.G();
                    }
                    owcVar.h.put(owcVar.f[1], viewArr3[1]);
                    owcVar.removeView(viewArr3[1]);
                    viewArr3[1].setVisibility(8);
                    viewArr3[1] = null;
                }
                owcVar.y = false;
                owcVar.J = false;
                ewc ewcVar2 = owcVar.N;
                if (ewcVar2 != null) {
                    ewcVar2.setEnabled(true);
                }
                owcVar.x(false);
                owcVar.u();
                owcVar.K.e();
                return;
            case 2:
                owcVar.x = null;
                View[] viewArr4 = owcVar.e;
                View view = viewArr4[1];
                if (view != null) {
                    owcVar.removeView(view);
                    viewArr4[1] = null;
                }
                owcVar.y = false;
                ewc ewcVar3 = owcVar.N;
                if (ewcVar3 != null) {
                    ewcVar3.setEnabled(true);
                    ewc ewcVar4 = owcVar.N;
                    ewcVar4.K = false;
                    ewcVar4.a = 1.0f;
                    ewcVar4.w.n1();
                    owcVar.N.invalidate();
                    return;
                }
                return;
            default:
                owcVar.x = null;
                View[] viewArr5 = owcVar.e;
                if (viewArr5[1] != null) {
                    if (!owcVar.G) {
                        owcVar.G();
                    }
                    owcVar.h.put(owcVar.f[1], viewArr5[1]);
                    owcVar.removeView(viewArr5[1]);
                    viewArr5[1].setVisibility(8);
                    viewArr5[1] = null;
                }
                owcVar.y = false;
                owcVar.J = false;
                ewc ewcVar5 = owcVar.N;
                if (ewcVar5 != null) {
                    ewcVar5.setEnabled(true);
                }
                owcVar.x(false);
                owcVar.u();
                owcVar.K.e();
                return;
        }
    }
}
