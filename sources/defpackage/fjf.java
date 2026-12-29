package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
public final class fjf extends AnimatorListenerAdapter {
    public final byte a;
    public final qjf b;

    public fjf(qjf qjfVar, byte b) {
        this.a = b;
        this.b = qjfVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        qjf qjfVar = this.b;
        switch (b) {
            case 0:
                View[] viewArr = qjfVar.e;
                View[] viewArr2 = qjfVar.e;
                if (viewArr[1] != null) {
                    qjfVar.G();
                    qjfVar.h.put(qjfVar.f[1], viewArr2[1]);
                    qjfVar.removeView(viewArr2[1]);
                    qjfVar.F(viewArr2[0], 0.0f);
                    viewArr2[1] = null;
                }
                qjfVar.W = null;
                qjfVar.x(true);
                gjf gjfVar = qjfVar.Q;
                if (gjfVar != null) {
                    gjfVar.w.invalidate();
                    qjfVar.Q.w.n1();
                    qjfVar.Q.invalidate();
                }
                qjfVar.u();
                qjfVar.N.e();
                return;
            case 1:
                qjfVar.x = null;
                View[] viewArr3 = qjfVar.e;
                if (viewArr3[1] != null) {
                    if (!qjfVar.J) {
                        qjfVar.G();
                    }
                    qjfVar.h.put(qjfVar.f[1], viewArr3[1]);
                    qjfVar.removeView(viewArr3[1]);
                    viewArr3[1].setVisibility(8);
                    viewArr3[1] = null;
                }
                qjfVar.y = false;
                qjfVar.M = false;
                gjf gjfVar2 = qjfVar.Q;
                if (gjfVar2 != null) {
                    gjfVar2.setEnabled(true);
                }
                qjfVar.x(false);
                qjfVar.u();
                qjfVar.N.e();
                return;
            case 2:
                qjfVar.x = null;
                View[] viewArr4 = qjfVar.e;
                View view = viewArr4[1];
                if (view != null) {
                    qjfVar.removeView(view);
                    viewArr4[1] = null;
                }
                qjfVar.y = false;
                gjf gjfVar3 = qjfVar.Q;
                if (gjfVar3 != null) {
                    gjfVar3.setEnabled(true);
                    gjf gjfVar4 = qjfVar.Q;
                    gjfVar4.N = false;
                    gjfVar4.a = 1.0f;
                    gjfVar4.w.n1();
                    qjfVar.Q.invalidate();
                    return;
                }
                return;
            default:
                qjfVar.x = null;
                View[] viewArr5 = qjfVar.e;
                if (viewArr5[1] != null) {
                    if (!qjfVar.J) {
                        qjfVar.G();
                    }
                    qjfVar.h.put(qjfVar.f[1], viewArr5[1]);
                    qjfVar.removeView(viewArr5[1]);
                    viewArr5[1].setVisibility(8);
                    viewArr5[1] = null;
                }
                qjfVar.y = false;
                qjfVar.M = false;
                gjf gjfVar5 = qjfVar.Q;
                if (gjfVar5 != null) {
                    gjfVar5.setEnabled(true);
                }
                qjfVar.x(false);
                qjfVar.u();
                qjfVar.N.e();
                return;
        }
    }
}
