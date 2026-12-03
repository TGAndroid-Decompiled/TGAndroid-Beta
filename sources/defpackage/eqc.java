package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class eqc extends AnimatorListenerAdapter {
    public final byte a;
    public final pqc b;

    public eqc(pqc pqcVar, byte b) {
        this.a = b;
        this.b = pqcVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        ul ulVar;
        ul ulVar2;
        byte b = this.a;
        pqc pqcVar = this.b;
        switch (b) {
            case 0:
                pqcVar.i1 = null;
                pqcVar.f1 = 1.0f;
                pqcVar.Y0 = 0.0f;
                pqcVar.Z0 = 0.0f;
                pqcVar.s.invalidate();
                return;
            case 1:
                grc.d().a.setAlpha(1.0f);
                ol.e3(new hqc(this, (byte) 0), 200L);
                return;
            case 2:
                pqcVar.L0.e();
                pqcVar.Z.setCornerRadius(-1.0f);
                pqcVar.E0 = false;
                pqcVar.Z.c0 = false;
                pqcVar.q0 = pqcVar.p0;
                pqcVar.y();
                return;
            case 3:
                for (af0 af0Var : pqcVar.W) {
                    dm dmVar = af0Var.e;
                    if (dmVar != null && (ulVar = dmVar.k) != null) {
                        ulVar.u0 = true;
                        ulVar.w0(false);
                    }
                }
                return;
            case 4:
                pqcVar.s();
                for (af0 af0Var2 : pqcVar.W) {
                    dm dmVar2 = af0Var2.e;
                    if (dmVar2 != null && (ulVar2 = dmVar2.k) != null) {
                        ulVar2.u0 = false;
                        ulVar2.x0();
                    }
                }
                pqcVar.S.setVisibility(8);
                return;
            case 5:
                pqcVar.F.setText(of6.M0(2131743128, null));
                pqcVar.F.animate().alpha(1.0f).setDuration(70L).setListener(null).start();
                return;
            case 6:
                if (pqcVar.a0.getTag() == null) {
                    pqcVar.a0.setVisibility(8);
                    return;
                }
                return;
            case 7:
                pqcVar.Z.setTranslationX(0.0f);
                pqcVar.Z.setTranslationY(0.0f);
                pqcVar.Z.setScaleY(1.0f);
                pqcVar.Z.setScaleX(1.0f);
                pqcVar.Z.setVisibility(8);
                return;
            case 8:
                pqcVar.E.setVisibility(8);
                return;
            default:
                pqcVar.f0.setVisibility(8);
                return;
        }
    }
}
