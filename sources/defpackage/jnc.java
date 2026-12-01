package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
public final class jnc extends AnimatorListenerAdapter {
    public final byte a;
    public final unc b;

    public jnc(unc uncVar, byte b) {
        this.a = b;
        this.b = uncVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        unc uncVar = this.b;
        switch (b) {
            case 0:
                View[] viewArr = uncVar.e;
                View[] viewArr2 = uncVar.e;
                if (viewArr[1] != null) {
                    uncVar.G();
                    uncVar.h.put(uncVar.f[1], viewArr2[1]);
                    uncVar.removeView(viewArr2[1]);
                    uncVar.F(viewArr2[0], 0.0f);
                    viewArr2[1] = null;
                }
                uncVar.T = null;
                uncVar.x(true);
                knc kncVar = uncVar.N;
                if (kncVar != null) {
                    kncVar.w.invalidate();
                    uncVar.N.w.l1();
                    uncVar.N.invalidate();
                }
                uncVar.t();
                uncVar.K.e();
                return;
            case 1:
                uncVar.x = null;
                View[] viewArr3 = uncVar.e;
                if (viewArr3[1] != null) {
                    if (!uncVar.G) {
                        uncVar.G();
                    }
                    uncVar.h.put(uncVar.f[1], viewArr3[1]);
                    uncVar.removeView(viewArr3[1]);
                    viewArr3[1].setVisibility(8);
                    viewArr3[1] = null;
                }
                uncVar.y = false;
                uncVar.J = false;
                knc kncVar2 = uncVar.N;
                if (kncVar2 != null) {
                    kncVar2.setEnabled(true);
                }
                uncVar.x(false);
                uncVar.t();
                uncVar.K.e();
                return;
            case 2:
                uncVar.x = null;
                View[] viewArr4 = uncVar.e;
                View view = viewArr4[1];
                if (view != null) {
                    uncVar.removeView(view);
                    viewArr4[1] = null;
                }
                uncVar.y = false;
                knc kncVar3 = uncVar.N;
                if (kncVar3 != null) {
                    kncVar3.setEnabled(true);
                    knc kncVar4 = uncVar.N;
                    kncVar4.K = false;
                    kncVar4.a = 1.0f;
                    kncVar4.w.l1();
                    uncVar.N.invalidate();
                    return;
                }
                return;
            default:
                uncVar.x = null;
                View[] viewArr5 = uncVar.e;
                if (viewArr5[1] != null) {
                    if (!uncVar.G) {
                        uncVar.G();
                    }
                    uncVar.h.put(uncVar.f[1], viewArr5[1]);
                    uncVar.removeView(viewArr5[1]);
                    viewArr5[1].setVisibility(8);
                    viewArr5[1] = null;
                }
                uncVar.y = false;
                uncVar.J = false;
                knc kncVar5 = uncVar.N;
                if (kncVar5 != null) {
                    kncVar5.setEnabled(true);
                }
                uncVar.x(false);
                uncVar.t();
                uncVar.K.e();
                return;
        }
    }
}
