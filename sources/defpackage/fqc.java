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
        ul ulVar;
        ul ulVar2;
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
                ol.e3(new iqc(this, (byte) 0), 200L);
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
                for (af0 af0Var : qqcVar.W) {
                    dm dmVar = af0Var.e;
                    if (dmVar != null && (ulVar = dmVar.k) != null) {
                        ulVar.u0 = true;
                        ulVar.w0(false);
                    }
                }
                return;
            case 4:
                qqcVar.s();
                for (af0 af0Var2 : qqcVar.W) {
                    dm dmVar2 = af0Var2.e;
                    if (dmVar2 != null && (ulVar2 = dmVar2.k) != null) {
                        ulVar2.u0 = false;
                        ulVar2.x0();
                    }
                }
                qqcVar.S.setVisibility(8);
                return;
            case 5:
                qqcVar.F.setText(pf6.M0(2131743128, null));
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
