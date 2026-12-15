package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
public final class ksc extends AnimatorListenerAdapter {
    public final byte a;
    public final vsc b;

    public ksc(vsc vscVar, byte b) {
        this.a = b;
        this.b = vscVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vsc vscVar = this.b;
        switch (b) {
            case 0:
                View[] viewArr = vscVar.e;
                View[] viewArr2 = vscVar.e;
                if (viewArr[1] != null) {
                    vscVar.G();
                    vscVar.h.put(vscVar.f[1], viewArr2[1]);
                    vscVar.removeView(viewArr2[1]);
                    vscVar.F(viewArr2[0], 0.0f);
                    viewArr2[1] = null;
                }
                vscVar.T = null;
                vscVar.x(true);
                lsc lscVar = vscVar.N;
                if (lscVar != null) {
                    lscVar.w.invalidate();
                    vscVar.N.w.m1();
                    vscVar.N.invalidate();
                }
                vscVar.t();
                vscVar.K.e();
                return;
            case 1:
                vscVar.x = null;
                View[] viewArr3 = vscVar.e;
                if (viewArr3[1] != null) {
                    if (!vscVar.G) {
                        vscVar.G();
                    }
                    vscVar.h.put(vscVar.f[1], viewArr3[1]);
                    vscVar.removeView(viewArr3[1]);
                    viewArr3[1].setVisibility(8);
                    viewArr3[1] = null;
                }
                vscVar.y = false;
                vscVar.J = false;
                lsc lscVar2 = vscVar.N;
                if (lscVar2 != null) {
                    lscVar2.setEnabled(true);
                }
                vscVar.x(false);
                vscVar.t();
                vscVar.K.e();
                return;
            case 2:
                vscVar.x = null;
                View[] viewArr4 = vscVar.e;
                View view = viewArr4[1];
                if (view != null) {
                    vscVar.removeView(view);
                    viewArr4[1] = null;
                }
                vscVar.y = false;
                lsc lscVar3 = vscVar.N;
                if (lscVar3 != null) {
                    lscVar3.setEnabled(true);
                    lsc lscVar4 = vscVar.N;
                    lscVar4.K = false;
                    lscVar4.a = 1.0f;
                    lscVar4.w.m1();
                    vscVar.N.invalidate();
                    return;
                }
                return;
            default:
                vscVar.x = null;
                View[] viewArr5 = vscVar.e;
                if (viewArr5[1] != null) {
                    if (!vscVar.G) {
                        vscVar.G();
                    }
                    vscVar.h.put(vscVar.f[1], viewArr5[1]);
                    vscVar.removeView(viewArr5[1]);
                    viewArr5[1].setVisibility(8);
                    viewArr5[1] = null;
                }
                vscVar.y = false;
                vscVar.J = false;
                lsc lscVar5 = vscVar.N;
                if (lscVar5 != null) {
                    lscVar5.setEnabled(true);
                }
                vscVar.x(false);
                vscVar.t();
                vscVar.K.e();
                return;
        }
    }
}
