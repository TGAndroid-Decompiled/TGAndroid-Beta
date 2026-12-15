package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class euc extends AnimatorListenerAdapter {
    public final byte a;
    public final ouc b;

    public euc(ouc oucVar, byte b) {
        this.a = b;
        this.b = oucVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        hm hmVar;
        hm hmVar2;
        byte b = this.a;
        ouc oucVar = this.b;
        switch (b) {
            case 0:
                oucVar.i1 = null;
                oucVar.f1 = 1.0f;
                oucVar.Y0 = 0.0f;
                oucVar.Z0 = 0.0f;
                oucVar.s.invalidate();
                return;
            case 1:
                fvc.d().a.setAlpha(1.0f);
                bm.g3(new koc(this, (byte) 13), 200L);
                return;
            case 2:
                oucVar.L0.e();
                oucVar.Z.setCornerRadius(-1.0f);
                oucVar.E0 = false;
                oucVar.Z.c0 = false;
                oucVar.q0 = oucVar.p0;
                oucVar.y();
                return;
            case 3:
                for (mf0 mf0Var : oucVar.W) {
                    qm qmVar = mf0Var.e;
                    if (qmVar != null && (hmVar = qmVar.k) != null) {
                        hmVar.u0 = true;
                        hmVar.w0(false);
                    }
                }
                return;
            case 4:
                oucVar.s();
                for (mf0 mf0Var2 : oucVar.W) {
                    qm qmVar2 = mf0Var2.e;
                    if (qmVar2 != null && (hmVar2 = qmVar2.k) != null) {
                        hmVar2.u0 = false;
                        hmVar2.x0();
                    }
                }
                oucVar.S.setVisibility(8);
                return;
            case 5:
                oucVar.F.setText(fi6.M0(2131743044, null));
                oucVar.F.animate().alpha(1.0f).setDuration(70L).setListener(null).start();
                return;
            case 6:
                if (oucVar.a0.getTag() == null) {
                    oucVar.a0.setVisibility(8);
                    return;
                }
                return;
            case 7:
                oucVar.Z.setTranslationX(0.0f);
                oucVar.Z.setTranslationY(0.0f);
                oucVar.Z.setScaleY(1.0f);
                oucVar.Z.setScaleX(1.0f);
                oucVar.Z.setVisibility(8);
                return;
            case 8:
                oucVar.E.setVisibility(8);
                return;
            default:
                oucVar.f0.setVisibility(8);
                return;
        }
    }
}
