package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class blf extends AnimatorListenerAdapter {
    public final byte a;
    public final jlf b;

    public blf(jlf jlfVar, byte b) {
        this.a = b;
        this.b = jlfVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        tm tmVar;
        tm tmVar2;
        byte b = this.a;
        jlf jlfVar = this.b;
        switch (b) {
            case 0:
                jlfVar.l1 = null;
                jlfVar.i1 = 1.0f;
                jlfVar.b1 = 0.0f;
                jlfVar.c1 = 0.0f;
                jlfVar.s.invalidate();
                return;
            case 1:
                amf.d().a.setAlpha(1.0f);
                nm.i3(new zff(this, (byte) 9), 200L);
                return;
            case 2:
                jlfVar.O0.e();
                jlfVar.c0.setCornerRadius(-1.0f);
                jlfVar.H0 = false;
                jlfVar.c0.f0 = false;
                jlfVar.t0 = jlfVar.s0;
                jlfVar.y();
                return;
            case 3:
                for (cg0 cg0Var : jlfVar.Z) {
                    cn cnVar = cg0Var.e;
                    if (cnVar != null && (tmVar = cnVar.k) != null) {
                        tmVar.x0 = true;
                        tmVar.u0(false);
                    }
                }
                return;
            case 4:
                jlfVar.s();
                for (cg0 cg0Var2 : jlfVar.Z) {
                    cn cnVar2 = cg0Var2.e;
                    if (cnVar2 != null && (tmVar2 = cnVar2.k) != null) {
                        tmVar2.x0 = false;
                        tmVar2.v0();
                    }
                }
                jlfVar.V.setVisibility(8);
                return;
            case 5:
                jlfVar.I.setText(fj6.M0(2131742900, null));
                jlfVar.I.animate().alpha(1.0f).setDuration(70L).setListener(null).start();
                return;
            case 6:
                if (jlfVar.d0.getTag() == null) {
                    jlfVar.d0.setVisibility(8);
                    return;
                }
                return;
            case 7:
                jlfVar.c0.setTranslationX(0.0f);
                jlfVar.c0.setTranslationY(0.0f);
                jlfVar.c0.setScaleY(1.0f);
                jlfVar.c0.setScaleX(1.0f);
                jlfVar.c0.setVisibility(8);
                return;
            case 8:
                jlfVar.H.setVisibility(8);
                return;
            default:
                jlfVar.i0.setVisibility(8);
                return;
        }
    }
}
