package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
public final class aqc extends AnimatorListenerAdapter {
    public final byte a;
    public final mqc b;

    public aqc(mqc mqcVar, byte b) {
        this.a = b;
        this.b = mqcVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        mqc mqcVar = this.b;
        switch (b) {
            case 0:
                View[] viewArr = mqcVar.e;
                View[] viewArr2 = mqcVar.e;
                if (viewArr[1] != null) {
                    mqcVar.F();
                    mqcVar.h.put(mqcVar.f[1], viewArr2[1]);
                    mqcVar.removeView(viewArr2[1]);
                    mqcVar.E(viewArr2[0], 0.0f);
                    viewArr2[1] = null;
                }
                mqcVar.T = null;
                mqcVar.w(true);
                bqc bqcVar = mqcVar.N;
                if (bqcVar != null) {
                    bqcVar.w.invalidate();
                    mqcVar.N.w.l1();
                    mqcVar.N.invalidate();
                }
                mqcVar.t();
                mqcVar.K.e();
                return;
            case 1:
                mqcVar.x = null;
                View[] viewArr3 = mqcVar.e;
                if (viewArr3[1] != null) {
                    if (!mqcVar.G) {
                        mqcVar.F();
                    }
                    mqcVar.h.put(mqcVar.f[1], viewArr3[1]);
                    mqcVar.removeView(viewArr3[1]);
                    viewArr3[1].setVisibility(8);
                    viewArr3[1] = null;
                }
                mqcVar.y = false;
                mqcVar.J = false;
                bqc bqcVar2 = mqcVar.N;
                if (bqcVar2 != null) {
                    bqcVar2.setEnabled(true);
                }
                mqcVar.w(false);
                mqcVar.t();
                mqcVar.K.e();
                return;
            case 2:
                mqcVar.x = null;
                View[] viewArr4 = mqcVar.e;
                View view = viewArr4[1];
                if (view != null) {
                    mqcVar.removeView(view);
                    viewArr4[1] = null;
                }
                mqcVar.y = false;
                bqc bqcVar3 = mqcVar.N;
                if (bqcVar3 != null) {
                    bqcVar3.setEnabled(true);
                    bqc bqcVar4 = mqcVar.N;
                    bqcVar4.K = false;
                    bqcVar4.a = 1.0f;
                    bqcVar4.w.l1();
                    mqcVar.N.invalidate();
                    return;
                }
                return;
            default:
                mqcVar.x = null;
                View[] viewArr5 = mqcVar.e;
                if (viewArr5[1] != null) {
                    if (!mqcVar.G) {
                        mqcVar.F();
                    }
                    mqcVar.h.put(mqcVar.f[1], viewArr5[1]);
                    mqcVar.removeView(viewArr5[1]);
                    viewArr5[1].setVisibility(8);
                    viewArr5[1] = null;
                }
                mqcVar.y = false;
                mqcVar.J = false;
                bqc bqcVar5 = mqcVar.N;
                if (bqcVar5 != null) {
                    bqcVar5.setEnabled(true);
                }
                mqcVar.w(false);
                mqcVar.t();
                mqcVar.K.e();
                return;
        }
    }
}
