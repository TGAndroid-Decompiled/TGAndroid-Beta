package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
public final class qnc extends AnimatorListenerAdapter {
    public final byte a;
    public final boc b;

    public qnc(boc bocVar, byte b) {
        this.a = b;
        this.b = bocVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boc bocVar = this.b;
        switch (b) {
            case 0:
                View[] viewArr = bocVar.e;
                View[] viewArr2 = bocVar.e;
                if (viewArr[1] != null) {
                    bocVar.G();
                    bocVar.h.put(bocVar.f[1], viewArr2[1]);
                    bocVar.removeView(viewArr2[1]);
                    bocVar.F(viewArr2[0], 0.0f);
                    viewArr2[1] = null;
                }
                bocVar.T = null;
                bocVar.x(true);
                rnc rncVar = bocVar.N;
                if (rncVar != null) {
                    rncVar.w.invalidate();
                    bocVar.N.w.l1();
                    bocVar.N.invalidate();
                }
                bocVar.t();
                bocVar.K.e();
                return;
            case 1:
                bocVar.x = null;
                View[] viewArr3 = bocVar.e;
                if (viewArr3[1] != null) {
                    if (!bocVar.G) {
                        bocVar.G();
                    }
                    bocVar.h.put(bocVar.f[1], viewArr3[1]);
                    bocVar.removeView(viewArr3[1]);
                    viewArr3[1].setVisibility(8);
                    viewArr3[1] = null;
                }
                bocVar.y = false;
                bocVar.J = false;
                rnc rncVar2 = bocVar.N;
                if (rncVar2 != null) {
                    rncVar2.setEnabled(true);
                }
                bocVar.x(false);
                bocVar.t();
                bocVar.K.e();
                return;
            case 2:
                bocVar.x = null;
                View[] viewArr4 = bocVar.e;
                View view = viewArr4[1];
                if (view != null) {
                    bocVar.removeView(view);
                    viewArr4[1] = null;
                }
                bocVar.y = false;
                rnc rncVar3 = bocVar.N;
                if (rncVar3 != null) {
                    rncVar3.setEnabled(true);
                    rnc rncVar4 = bocVar.N;
                    rncVar4.K = false;
                    rncVar4.a = 1.0f;
                    rncVar4.w.l1();
                    bocVar.N.invalidate();
                    return;
                }
                return;
            default:
                bocVar.x = null;
                View[] viewArr5 = bocVar.e;
                if (viewArr5[1] != null) {
                    if (!bocVar.G) {
                        bocVar.G();
                    }
                    bocVar.h.put(bocVar.f[1], viewArr5[1]);
                    bocVar.removeView(viewArr5[1]);
                    viewArr5[1].setVisibility(8);
                    viewArr5[1] = null;
                }
                bocVar.y = false;
                bocVar.J = false;
                rnc rncVar5 = bocVar.N;
                if (rncVar5 != null) {
                    rncVar5.setEnabled(true);
                }
                bocVar.x(false);
                bocVar.t();
                bocVar.K.e();
                return;
        }
    }
}
