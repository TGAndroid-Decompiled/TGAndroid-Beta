package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class epc extends AnimatorListenerAdapter {
    public final byte a;
    public final ppc b;

    public epc(ppc ppcVar, byte b) {
        this.a = b;
        this.b = ppcVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        ml mlVar;
        ml mlVar2;
        byte b = this.a;
        ppc ppcVar = this.b;
        switch (b) {
            case 0:
                ppcVar.i1 = null;
                ppcVar.f1 = 1.0f;
                ppcVar.Y0 = 0.0f;
                ppcVar.Z0 = 0.0f;
                ppcVar.s.invalidate();
                return;
            case 1:
                gqc.d().a.setAlpha(1.0f);
                gl.e3(new gpc(this, (byte) 1), 200L);
                return;
            case 2:
                ppcVar.L0.e();
                ppcVar.Z.setCornerRadius(-1.0f);
                ppcVar.E0 = false;
                ppcVar.Z.c0 = false;
                ppcVar.q0 = ppcVar.p0;
                ppcVar.y();
                return;
            case 3:
                for (ne0 ne0Var : ppcVar.W) {
                    vl vlVar = ne0Var.e;
                    if (vlVar != null && (mlVar = vlVar.k) != null) {
                        mlVar.u0 = true;
                        mlVar.w0(false);
                    }
                }
                return;
            case 4:
                ppcVar.s();
                for (ne0 ne0Var2 : ppcVar.W) {
                    vl vlVar2 = ne0Var2.e;
                    if (vlVar2 != null && (mlVar2 = vlVar2.k) != null) {
                        mlVar2.u0 = false;
                        mlVar2.x0();
                    }
                }
                ppcVar.S.setVisibility(8);
                return;
            case 5:
                ppcVar.F.setText(ue6.M0(2131743134, null));
                ppcVar.F.animate().alpha(1.0f).setDuration(70L).setListener(null).start();
                return;
            case 6:
                if (ppcVar.a0.getTag() == null) {
                    ppcVar.a0.setVisibility(8);
                    return;
                }
                return;
            case 7:
                ppcVar.Z.setTranslationX(0.0f);
                ppcVar.Z.setTranslationY(0.0f);
                ppcVar.Z.setScaleY(1.0f);
                ppcVar.Z.setScaleX(1.0f);
                ppcVar.Z.setVisibility(8);
                return;
            case 8:
                ppcVar.E.setVisibility(8);
                return;
            default:
                ppcVar.f0.setVisibility(8);
                return;
        }
    }
}
