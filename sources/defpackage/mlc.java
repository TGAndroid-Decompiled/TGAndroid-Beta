package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
public final class mlc extends AnimatorListenerAdapter {
    public final byte a;
    public final xlc b;

    public mlc(xlc xlcVar, byte b) {
        this.a = b;
        this.b = xlcVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xlc xlcVar = this.b;
        switch (b) {
            case 0:
                View[] viewArr = xlcVar.e;
                View[] viewArr2 = xlcVar.e;
                if (viewArr[1] != null) {
                    xlcVar.H();
                    xlcVar.h.put(xlcVar.f[1], viewArr2[1]);
                    xlcVar.removeView(viewArr2[1]);
                    xlcVar.G(viewArr2[0], 0.0f);
                    viewArr2[1] = null;
                }
                xlcVar.T = null;
                xlcVar.y(true);
                nlc nlcVar = xlcVar.N;
                if (nlcVar != null) {
                    nlcVar.w.invalidate();
                    xlcVar.N.w.j1();
                    xlcVar.N.invalidate();
                }
                xlcVar.v();
                xlcVar.K.e();
                return;
            case 1:
                xlcVar.x = null;
                View[] viewArr3 = xlcVar.e;
                if (viewArr3[1] != null) {
                    if (!xlcVar.G) {
                        xlcVar.H();
                    }
                    xlcVar.h.put(xlcVar.f[1], viewArr3[1]);
                    xlcVar.removeView(viewArr3[1]);
                    viewArr3[1].setVisibility(8);
                    viewArr3[1] = null;
                }
                xlcVar.y = false;
                xlcVar.J = false;
                nlc nlcVar2 = xlcVar.N;
                if (nlcVar2 != null) {
                    nlcVar2.setEnabled(true);
                }
                xlcVar.y(false);
                xlcVar.v();
                xlcVar.K.e();
                return;
            case 2:
                xlcVar.x = null;
                View[] viewArr4 = xlcVar.e;
                View view = viewArr4[1];
                if (view != null) {
                    xlcVar.removeView(view);
                    viewArr4[1] = null;
                }
                xlcVar.y = false;
                nlc nlcVar3 = xlcVar.N;
                if (nlcVar3 != null) {
                    nlcVar3.setEnabled(true);
                    nlc nlcVar4 = xlcVar.N;
                    nlcVar4.K = false;
                    nlcVar4.a = 1.0f;
                    nlcVar4.w.j1();
                    xlcVar.N.invalidate();
                    return;
                }
                return;
            default:
                xlcVar.x = null;
                View[] viewArr5 = xlcVar.e;
                if (viewArr5[1] != null) {
                    if (!xlcVar.G) {
                        xlcVar.H();
                    }
                    xlcVar.h.put(xlcVar.f[1], viewArr5[1]);
                    xlcVar.removeView(viewArr5[1]);
                    viewArr5[1].setVisibility(8);
                    viewArr5[1] = null;
                }
                xlcVar.y = false;
                xlcVar.J = false;
                nlc nlcVar5 = xlcVar.N;
                if (nlcVar5 != null) {
                    nlcVar5.setEnabled(true);
                }
                xlcVar.y(false);
                xlcVar.v();
                xlcVar.K.e();
                return;
        }
    }
}
