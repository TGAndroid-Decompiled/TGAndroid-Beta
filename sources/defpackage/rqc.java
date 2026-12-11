package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
public final class rqc extends AnimatorListenerAdapter {
    public final byte a;
    public final crc b;

    public rqc(crc crcVar, byte b) {
        this.a = b;
        this.b = crcVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        crc crcVar = this.b;
        switch (b) {
            case 0:
                View[] viewArr = crcVar.e;
                View[] viewArr2 = crcVar.e;
                if (viewArr[1] != null) {
                    crcVar.E();
                    crcVar.h.put(crcVar.f[1], viewArr2[1]);
                    crcVar.removeView(viewArr2[1]);
                    crcVar.D(viewArr2[0], 0.0f);
                    viewArr2[1] = null;
                }
                crcVar.T = null;
                crcVar.v(true);
                sqc sqcVar = crcVar.N;
                if (sqcVar != null) {
                    sqcVar.w.invalidate();
                    crcVar.N.w.m1();
                    crcVar.N.invalidate();
                }
                crcVar.s();
                crcVar.K.e();
                return;
            case 1:
                crcVar.x = null;
                View[] viewArr3 = crcVar.e;
                if (viewArr3[1] != null) {
                    if (!crcVar.G) {
                        crcVar.E();
                    }
                    crcVar.h.put(crcVar.f[1], viewArr3[1]);
                    crcVar.removeView(viewArr3[1]);
                    viewArr3[1].setVisibility(8);
                    viewArr3[1] = null;
                }
                crcVar.y = false;
                crcVar.J = false;
                sqc sqcVar2 = crcVar.N;
                if (sqcVar2 != null) {
                    sqcVar2.setEnabled(true);
                }
                crcVar.v(false);
                crcVar.s();
                crcVar.K.e();
                return;
            case 2:
                crcVar.x = null;
                View[] viewArr4 = crcVar.e;
                View view = viewArr4[1];
                if (view != null) {
                    crcVar.removeView(view);
                    viewArr4[1] = null;
                }
                crcVar.y = false;
                sqc sqcVar3 = crcVar.N;
                if (sqcVar3 != null) {
                    sqcVar3.setEnabled(true);
                    sqc sqcVar4 = crcVar.N;
                    sqcVar4.K = false;
                    sqcVar4.a = 1.0f;
                    sqcVar4.w.m1();
                    crcVar.N.invalidate();
                    return;
                }
                return;
            default:
                crcVar.x = null;
                View[] viewArr5 = crcVar.e;
                if (viewArr5[1] != null) {
                    if (!crcVar.G) {
                        crcVar.E();
                    }
                    crcVar.h.put(crcVar.f[1], viewArr5[1]);
                    crcVar.removeView(viewArr5[1]);
                    viewArr5[1].setVisibility(8);
                    viewArr5[1] = null;
                }
                crcVar.y = false;
                crcVar.J = false;
                sqc sqcVar5 = crcVar.N;
                if (sqcVar5 != null) {
                    sqcVar5.setEnabled(true);
                }
                crcVar.v(false);
                crcVar.s();
                crcVar.K.e();
                return;
        }
    }
}
