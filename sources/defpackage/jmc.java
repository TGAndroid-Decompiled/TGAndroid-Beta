package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
public final class jmc extends AnimatorListenerAdapter {
    public final byte a;
    public final umc b;

    public jmc(umc umcVar, byte b) {
        this.a = b;
        this.b = umcVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        umc umcVar = this.b;
        switch (b) {
            case 0:
                View[] viewArr = umcVar.e;
                View[] viewArr2 = umcVar.e;
                if (viewArr[1] != null) {
                    umcVar.H();
                    umcVar.h.put(umcVar.f[1], viewArr2[1]);
                    umcVar.removeView(viewArr2[1]);
                    umcVar.G(viewArr2[0], 0.0f);
                    viewArr2[1] = null;
                }
                umcVar.T = null;
                umcVar.y(true);
                kmc kmcVar = umcVar.N;
                if (kmcVar != null) {
                    kmcVar.w.invalidate();
                    umcVar.N.w.k1();
                    umcVar.N.invalidate();
                }
                umcVar.v();
                umcVar.K.e();
                return;
            case 1:
                umcVar.x = null;
                View[] viewArr3 = umcVar.e;
                if (viewArr3[1] != null) {
                    if (!umcVar.G) {
                        umcVar.H();
                    }
                    umcVar.h.put(umcVar.f[1], viewArr3[1]);
                    umcVar.removeView(viewArr3[1]);
                    viewArr3[1].setVisibility(8);
                    viewArr3[1] = null;
                }
                umcVar.y = false;
                umcVar.J = false;
                kmc kmcVar2 = umcVar.N;
                if (kmcVar2 != null) {
                    kmcVar2.setEnabled(true);
                }
                umcVar.y(false);
                umcVar.v();
                umcVar.K.e();
                return;
            case 2:
                umcVar.x = null;
                View[] viewArr4 = umcVar.e;
                View view = viewArr4[1];
                if (view != null) {
                    umcVar.removeView(view);
                    viewArr4[1] = null;
                }
                umcVar.y = false;
                kmc kmcVar3 = umcVar.N;
                if (kmcVar3 != null) {
                    kmcVar3.setEnabled(true);
                    kmc kmcVar4 = umcVar.N;
                    kmcVar4.K = false;
                    kmcVar4.a = 1.0f;
                    kmcVar4.w.k1();
                    umcVar.N.invalidate();
                    return;
                }
                return;
            default:
                umcVar.x = null;
                View[] viewArr5 = umcVar.e;
                if (viewArr5[1] != null) {
                    if (!umcVar.G) {
                        umcVar.H();
                    }
                    umcVar.h.put(umcVar.f[1], viewArr5[1]);
                    umcVar.removeView(viewArr5[1]);
                    viewArr5[1].setVisibility(8);
                    viewArr5[1] = null;
                }
                umcVar.y = false;
                umcVar.J = false;
                kmc kmcVar5 = umcVar.N;
                if (kmcVar5 != null) {
                    kmcVar5.setEnabled(true);
                }
                umcVar.y(false);
                umcVar.v();
                umcVar.K.e();
                return;
        }
    }
}
