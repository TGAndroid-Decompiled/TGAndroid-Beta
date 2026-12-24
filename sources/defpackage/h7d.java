package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class h7d extends AnimatorListenerAdapter {
    public final byte a;
    public final r7d b;

    public h7d(r7d r7dVar, byte b) {
        this.a = b;
        this.b = r7dVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        in inVar;
        in inVar2;
        byte b = this.a;
        r7d r7dVar = this.b;
        switch (b) {
            case 0:
                r7dVar.l1 = null;
                r7dVar.i1 = 1.0f;
                r7dVar.b1 = 0.0f;
                r7dVar.c1 = 0.0f;
                r7dVar.s.invalidate();
                return;
            case 1:
                k8d.d().a.setAlpha(1.0f);
                cn.h3(new bpc(this, (byte) 27), 200L);
                return;
            case 2:
                r7dVar.O0.e();
                r7dVar.c0.setCornerRadius(-1.0f);
                r7dVar.H0 = false;
                r7dVar.c0.f0 = false;
                r7dVar.t0 = r7dVar.s0;
                r7dVar.y();
                return;
            case 3:
                for (yg0 yg0Var : r7dVar.Z) {
                    rn rnVar = yg0Var.e;
                    if (rnVar != null && (inVar = rnVar.k) != null) {
                        inVar.x0 = true;
                        inVar.v0(false);
                    }
                }
                return;
            case 4:
                r7dVar.s();
                for (yg0 yg0Var2 : r7dVar.Z) {
                    rn rnVar2 = yg0Var2.e;
                    if (rnVar2 != null && (inVar2 = rnVar2.k) != null) {
                        inVar2.x0 = false;
                        inVar2.w0();
                    }
                }
                r7dVar.V.setVisibility(8);
                return;
            case 5:
                r7dVar.I.setText(xo6.M0(2131742932, null));
                r7dVar.I.animate().alpha(1.0f).setDuration(70L).setListener(null).start();
                return;
            case 6:
                if (r7dVar.d0.getTag() == null) {
                    r7dVar.d0.setVisibility(8);
                    return;
                }
                return;
            case 7:
                r7dVar.c0.setTranslationX(0.0f);
                r7dVar.c0.setTranslationY(0.0f);
                r7dVar.c0.setScaleY(1.0f);
                r7dVar.c0.setScaleX(1.0f);
                r7dVar.c0.setVisibility(8);
                return;
            case 8:
                r7dVar.H.setVisibility(8);
                return;
            default:
                r7dVar.i0.setVisibility(8);
                return;
        }
    }
}
