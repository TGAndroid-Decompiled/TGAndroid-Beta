package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
public final class ssc extends AnimatorListenerAdapter {
    public final byte a;
    public final dtc b;

    public ssc(dtc dtcVar, byte b) {
        this.a = b;
        this.b = dtcVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        dtc dtcVar = this.b;
        switch (b) {
            case 0:
                View[] viewArr = dtcVar.e;
                View[] viewArr2 = dtcVar.e;
                if (viewArr[1] != null) {
                    dtcVar.G();
                    dtcVar.h.put(dtcVar.f[1], viewArr2[1]);
                    dtcVar.removeView(viewArr2[1]);
                    dtcVar.F(viewArr2[0], 0.0f);
                    viewArr2[1] = null;
                }
                dtcVar.T = null;
                dtcVar.x(true);
                tsc tscVar = dtcVar.N;
                if (tscVar != null) {
                    tscVar.w.invalidate();
                    dtcVar.N.w.m1();
                    dtcVar.N.invalidate();
                }
                dtcVar.t();
                dtcVar.K.e();
                return;
            case 1:
                dtcVar.x = null;
                View[] viewArr3 = dtcVar.e;
                if (viewArr3[1] != null) {
                    if (!dtcVar.G) {
                        dtcVar.G();
                    }
                    dtcVar.h.put(dtcVar.f[1], viewArr3[1]);
                    dtcVar.removeView(viewArr3[1]);
                    viewArr3[1].setVisibility(8);
                    viewArr3[1] = null;
                }
                dtcVar.y = false;
                dtcVar.J = false;
                tsc tscVar2 = dtcVar.N;
                if (tscVar2 != null) {
                    tscVar2.setEnabled(true);
                }
                dtcVar.x(false);
                dtcVar.t();
                dtcVar.K.e();
                return;
            case 2:
                dtcVar.x = null;
                View[] viewArr4 = dtcVar.e;
                View view = viewArr4[1];
                if (view != null) {
                    dtcVar.removeView(view);
                    viewArr4[1] = null;
                }
                dtcVar.y = false;
                tsc tscVar3 = dtcVar.N;
                if (tscVar3 != null) {
                    tscVar3.setEnabled(true);
                    tsc tscVar4 = dtcVar.N;
                    tscVar4.K = false;
                    tscVar4.a = 1.0f;
                    tscVar4.w.m1();
                    dtcVar.N.invalidate();
                    return;
                }
                return;
            default:
                dtcVar.x = null;
                View[] viewArr5 = dtcVar.e;
                if (viewArr5[1] != null) {
                    if (!dtcVar.G) {
                        dtcVar.G();
                    }
                    dtcVar.h.put(dtcVar.f[1], viewArr5[1]);
                    dtcVar.removeView(viewArr5[1]);
                    viewArr5[1].setVisibility(8);
                    viewArr5[1] = null;
                }
                dtcVar.y = false;
                dtcVar.J = false;
                tsc tscVar5 = dtcVar.N;
                if (tscVar5 != null) {
                    tscVar5.setEnabled(true);
                }
                dtcVar.x(false);
                dtcVar.t();
                dtcVar.K.e();
                return;
        }
    }
}
