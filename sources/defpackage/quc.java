package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class quc extends AnimatorListenerAdapter {
    public final byte a;
    public final avc b;

    public quc(avc avcVar, byte b) {
        this.a = b;
        this.b = avcVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        hm hmVar;
        hm hmVar2;
        byte b = this.a;
        avc avcVar = this.b;
        switch (b) {
            case 0:
                avcVar.i1 = null;
                avcVar.f1 = 1.0f;
                avcVar.Y0 = 0.0f;
                avcVar.Z0 = 0.0f;
                avcVar.s.invalidate();
                return;
            case 1:
                rvc.d().a.setAlpha(1.0f);
                bm.g3(new tlc(this, (byte) 14), 200L);
                return;
            case 2:
                avcVar.L0.e();
                avcVar.Z.setCornerRadius(-1.0f);
                avcVar.E0 = false;
                avcVar.Z.c0 = false;
                avcVar.q0 = avcVar.p0;
                avcVar.y();
                return;
            case 3:
                for (mf0 mf0Var : avcVar.W) {
                    qm qmVar = mf0Var.e;
                    if (qmVar != null && (hmVar = qmVar.k) != null) {
                        hmVar.u0 = true;
                        hmVar.w0(false);
                    }
                }
                return;
            case 4:
                avcVar.s();
                for (mf0 mf0Var2 : avcVar.W) {
                    qm qmVar2 = mf0Var2.e;
                    if (qmVar2 != null && (hmVar2 = qmVar2.k) != null) {
                        hmVar2.u0 = false;
                        hmVar2.x0();
                    }
                }
                avcVar.S.setVisibility(8);
                return;
            case 5:
                avcVar.F.setText(ki6.M0(2131743044, null));
                avcVar.F.animate().alpha(1.0f).setDuration(70L).setListener(null).start();
                return;
            case 6:
                if (avcVar.a0.getTag() == null) {
                    avcVar.a0.setVisibility(8);
                    return;
                }
                return;
            case 7:
                avcVar.Z.setTranslationX(0.0f);
                avcVar.Z.setTranslationY(0.0f);
                avcVar.Z.setScaleY(1.0f);
                avcVar.Z.setScaleX(1.0f);
                avcVar.Z.setVisibility(8);
                return;
            case 8:
                avcVar.E.setVisibility(8);
                return;
            default:
                avcVar.f0.setVisibility(8);
                return;
        }
    }
}
