package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class fqc extends AnimatorListenerAdapter {
    public final byte a;
    public final qqc b;

    public fqc(qqc qqcVar, byte b) {
        this.a = b;
        this.b = qqcVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        vl vlVar;
        vl vlVar2;
        byte b = this.a;
        qqc qqcVar = this.b;
        switch (b) {
            case 0:
                qqcVar.i1 = null;
                qqcVar.f1 = 1.0f;
                qqcVar.Y0 = 0.0f;
                qqcVar.Z0 = 0.0f;
                qqcVar.s.invalidate();
                return;
            case 1:
                hrc.d().a.setAlpha(1.0f);
                pl.f3(new hqc(this, (byte) 1), 200L);
                return;
            case 2:
                qqcVar.L0.e();
                qqcVar.Z.setCornerRadius(-1.0f);
                qqcVar.E0 = false;
                qqcVar.Z.c0 = false;
                qqcVar.q0 = qqcVar.p0;
                qqcVar.y();
                return;
            case 3:
                for (bf0 bf0Var : qqcVar.W) {
                    em emVar = bf0Var.e;
                    if (emVar != null && (vlVar = emVar.k) != null) {
                        vlVar.u0 = true;
                        vlVar.w0(false);
                    }
                }
                return;
            case 4:
                qqcVar.s();
                for (bf0 bf0Var2 : qqcVar.W) {
                    em emVar2 = bf0Var2.e;
                    if (emVar2 != null && (vlVar2 = emVar2.k) != null) {
                        vlVar2.u0 = false;
                        vlVar2.x0();
                    }
                }
                qqcVar.S.setVisibility(8);
                return;
            case 5:
                qqcVar.F.setText(qf6.M0(2131743125, null));
                qqcVar.F.animate().alpha(1.0f).setDuration(70L).setListener(null).start();
                return;
            case 6:
                if (qqcVar.a0.getTag() == null) {
                    qqcVar.a0.setVisibility(8);
                    return;
                }
                return;
            case 7:
                qqcVar.Z.setTranslationX(0.0f);
                qqcVar.Z.setTranslationY(0.0f);
                qqcVar.Z.setScaleY(1.0f);
                qqcVar.Z.setScaleX(1.0f);
                qqcVar.Z.setVisibility(8);
                return;
            case 8:
                qqcVar.E.setVisibility(8);
                return;
            default:
                qqcVar.f0.setVisibility(8);
                return;
        }
    }
}
