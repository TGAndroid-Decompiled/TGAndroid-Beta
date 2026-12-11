package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class lsc extends AnimatorListenerAdapter {
    public final byte a;
    public final vsc b;

    public lsc(vsc vscVar, byte b) {
        this.a = b;
        this.b = vscVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        gm gmVar;
        gm gmVar2;
        byte b = this.a;
        vsc vscVar = this.b;
        switch (b) {
            case 0:
                vscVar.i1 = null;
                vscVar.f1 = 1.0f;
                vscVar.Y0 = 0.0f;
                vscVar.Z0 = 0.0f;
                vscVar.s.invalidate();
                return;
            case 1:
                mtc.d().a.setAlpha(1.0f);
                am.g3(new jnc(this, (byte) 10), 200L);
                return;
            case 2:
                vscVar.L0.e();
                vscVar.Z.setCornerRadius(-1.0f);
                vscVar.E0 = false;
                vscVar.Z.c0 = false;
                vscVar.q0 = vscVar.p0;
                vscVar.y();
                return;
            case 3:
                for (lf0 lf0Var : vscVar.W) {
                    pm pmVar = lf0Var.e;
                    if (pmVar != null && (gmVar = pmVar.k) != null) {
                        gmVar.u0 = true;
                        gmVar.w0(false);
                    }
                }
                return;
            case 4:
                vscVar.s();
                for (lf0 lf0Var2 : vscVar.W) {
                    pm pmVar2 = lf0Var2.e;
                    if (pmVar2 != null && (gmVar2 = pmVar2.k) != null) {
                        gmVar2.u0 = false;
                        gmVar2.x0();
                    }
                }
                vscVar.S.setVisibility(8);
                return;
            case 5:
                vscVar.F.setText(jh6.M0(2131743061, null));
                vscVar.F.animate().alpha(1.0f).setDuration(70L).setListener(null).start();
                return;
            case 6:
                if (vscVar.a0.getTag() == null) {
                    vscVar.a0.setVisibility(8);
                    return;
                }
                return;
            case 7:
                vscVar.Z.setTranslationX(0.0f);
                vscVar.Z.setTranslationY(0.0f);
                vscVar.Z.setScaleY(1.0f);
                vscVar.Z.setScaleX(1.0f);
                vscVar.Z.setVisibility(8);
                return;
            case 8:
                vscVar.E.setVisibility(8);
                return;
            default:
                vscVar.f0.setVisibility(8);
                return;
        }
    }
}
