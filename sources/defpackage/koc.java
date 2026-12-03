package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
public final class koc extends AnimatorListenerAdapter {
    public final byte a;
    public final voc b;

    public koc(voc vocVar, byte b) {
        this.a = b;
        this.b = vocVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        voc vocVar = this.b;
        switch (b) {
            case 0:
                View[] viewArr = vocVar.e;
                View[] viewArr2 = vocVar.e;
                if (viewArr[1] != null) {
                    vocVar.F();
                    vocVar.h.put(vocVar.f[1], viewArr2[1]);
                    vocVar.removeView(viewArr2[1]);
                    vocVar.E(viewArr2[0], 0.0f);
                    viewArr2[1] = null;
                }
                vocVar.T = null;
                vocVar.w(true);
                loc locVar = vocVar.N;
                if (locVar != null) {
                    locVar.w.invalidate();
                    vocVar.N.w.m1();
                    vocVar.N.invalidate();
                }
                vocVar.t();
                vocVar.K.e();
                return;
            case 1:
                vocVar.x = null;
                View[] viewArr3 = vocVar.e;
                if (viewArr3[1] != null) {
                    if (!vocVar.G) {
                        vocVar.F();
                    }
                    vocVar.h.put(vocVar.f[1], viewArr3[1]);
                    vocVar.removeView(viewArr3[1]);
                    viewArr3[1].setVisibility(8);
                    viewArr3[1] = null;
                }
                vocVar.y = false;
                vocVar.J = false;
                loc locVar2 = vocVar.N;
                if (locVar2 != null) {
                    locVar2.setEnabled(true);
                }
                vocVar.w(false);
                vocVar.t();
                vocVar.K.e();
                return;
            case 2:
                vocVar.x = null;
                View[] viewArr4 = vocVar.e;
                View view = viewArr4[1];
                if (view != null) {
                    vocVar.removeView(view);
                    viewArr4[1] = null;
                }
                vocVar.y = false;
                loc locVar3 = vocVar.N;
                if (locVar3 != null) {
                    locVar3.setEnabled(true);
                    loc locVar4 = vocVar.N;
                    locVar4.K = false;
                    locVar4.a = 1.0f;
                    locVar4.w.m1();
                    vocVar.N.invalidate();
                    return;
                }
                return;
            default:
                vocVar.x = null;
                View[] viewArr5 = vocVar.e;
                if (viewArr5[1] != null) {
                    if (!vocVar.G) {
                        vocVar.F();
                    }
                    vocVar.h.put(vocVar.f[1], viewArr5[1]);
                    vocVar.removeView(viewArr5[1]);
                    viewArr5[1].setVisibility(8);
                    viewArr5[1] = null;
                }
                vocVar.y = false;
                vocVar.J = false;
                loc locVar5 = vocVar.N;
                if (locVar5 != null) {
                    locVar5.setEnabled(true);
                }
                vocVar.w(false);
                vocVar.t();
                vocVar.K.e();
                return;
        }
    }
}
