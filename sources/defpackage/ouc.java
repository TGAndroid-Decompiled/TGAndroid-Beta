package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ouc extends AnimatorListenerAdapter {
    public final byte a;
    public final yuc b;

    public ouc(yuc yucVar, byte b) {
        this.a = b;
        this.b = yucVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        hm hmVar;
        hm hmVar2;
        byte b = this.a;
        yuc yucVar = this.b;
        switch (b) {
            case 0:
                yucVar.i1 = null;
                yucVar.f1 = 1.0f;
                yucVar.Y0 = 0.0f;
                yucVar.Z0 = 0.0f;
                yucVar.s.invalidate();
                return;
            case 1:
                pvc.d().a.setAlpha(1.0f);
                bm.g3(new toc(this, (byte) 13), 200L);
                return;
            case 2:
                yucVar.L0.e();
                yucVar.Z.setCornerRadius(-1.0f);
                yucVar.E0 = false;
                yucVar.Z.c0 = false;
                yucVar.q0 = yucVar.p0;
                yucVar.y();
                return;
            case 3:
                for (mf0 mf0Var : yucVar.W) {
                    qm qmVar = mf0Var.e;
                    if (qmVar != null && (hmVar = qmVar.k) != null) {
                        hmVar.u0 = true;
                        hmVar.w0(false);
                    }
                }
                return;
            case 4:
                yucVar.s();
                for (mf0 mf0Var2 : yucVar.W) {
                    qm qmVar2 = mf0Var2.e;
                    if (qmVar2 != null && (hmVar2 = qmVar2.k) != null) {
                        hmVar2.u0 = false;
                        hmVar2.x0();
                    }
                }
                yucVar.S.setVisibility(8);
                return;
            case 5:
                yucVar.F.setText(ii6.M0(2131743044, null));
                yucVar.F.animate().alpha(1.0f).setDuration(70L).setListener(null).start();
                return;
            case 6:
                if (yucVar.a0.getTag() == null) {
                    yucVar.a0.setVisibility(8);
                    return;
                }
                return;
            case 7:
                yucVar.Z.setTranslationX(0.0f);
                yucVar.Z.setTranslationY(0.0f);
                yucVar.Z.setScaleY(1.0f);
                yucVar.Z.setScaleX(1.0f);
                yucVar.Z.setVisibility(8);
                return;
            case 8:
                yucVar.E.setVisibility(8);
                return;
            default:
                yucVar.f0.setVisibility(8);
                return;
        }
    }
}
