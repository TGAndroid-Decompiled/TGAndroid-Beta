package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;
import org.telegram.ui.Components.UndoView;
public final class qib extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public qib(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                hl2 hl2Var = ((rib) obj).c;
                hl2Var.setScaleX(1.0f);
                hl2Var.setScaleY(1.0f);
                return;
            case 1:
                ((llb) obj).e0.setVisibility(8);
                return;
            case 2:
                imb imbVar = (imb) obj;
                imb.H1(imbVar, ((Float) imbVar.A3.getAnimatedValue()).floatValue());
                imbVar.A3 = null;
                return;
            case 3:
                iob iobVar = (iob) obj;
                iobVar.v1.setVisibility(8);
                iobVar.y1.setImageDrawable(null);
                return;
            case 4:
                int i = 0;
                while (true) {
                    of5[] of5VarArr = (of5[]) obj;
                    if (i < of5VarArr.length) {
                        of5 of5Var = of5VarArr[i];
                        if (of5Var != null) {
                            of5Var.c = false;
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            case 5:
                super.onAnimationEnd(animator);
                ((sob) obj).L = null;
                return;
            case 6:
            default:
                super.onAnimationEnd(animator);
                return;
            case 7:
                wqb wqbVar = (wqb) obj;
                wqbVar.M = false;
                wqbVar.L = 0.0f;
                wqbVar.invalidate();
                wqbVar.requestLayout();
                wqbVar.O.requestLayout();
                return;
            case 8:
                ((rtb) obj).R = false;
                return;
            case 9:
                ptb ptbVar = (ptb) obj;
                ptbVar.setTranslationY(0.0f);
                ptbVar.d = null;
                return;
            case 10:
                ((oyb) obj).e = false;
                return;
            case 11:
                ((a7c) obj).setVisibility(4);
                return;
            case 12:
                c9c c9cVar = (c9c) obj;
                if (c9cVar.J == animator) {
                    c9cVar.J = null;
                    c9cVar.x = null;
                    c9cVar.H = -1;
                    c9cVar.I = 1.0f;
                    c9cVar.getTextView().setAlpha(1.0f);
                    c9cVar.requestLayout();
                    c9cVar.invalidate();
                    return;
                }
                return;
            case 13:
                hbc hbcVar = ((wac) obj).a;
                if (!hbcVar.u1.a()) {
                    hbcVar.W1.setVisibility(8);
                    return;
                }
                return;
            case 14:
                super.onAnimationEnd(animator);
                js3 js3Var = (js3) ((jb) obj).b;
                ((jbc) js3Var.b).getTransitionParams().e();
                ((jbc) js3Var.b).getTransitionParams().h = false;
                ((jbc) js3Var.b).getTransitionParams().N1 = 1.0f;
                return;
            case 15:
                ((kic) obj).setVisibility(8);
                return;
            case 16:
                super.onAnimationEnd(animator);
                ((uic) obj).d = null;
                return;
            case 17:
                super.onAnimationEnd(animator);
                ((okc) obj).setScrollEnabled(true);
                return;
            case 18:
                dd ddVar = ((dmc) obj).f;
                ddVar.setScaleX(1.0f);
                ddVar.setScaleY(1.0f);
                ddVar.invalidate();
                return;
            case 19:
                hmc hmcVar = (hmc) obj;
                hmcVar.P = 1.0f;
                hmcVar.h.invalidate();
                return;
            case 20:
                ((inc) obj).S = null;
                return;
            case 21:
                ((jrc) obj).P = null;
                return;
            case 22:
                UndoView undoView = (UndoView) obj;
                undoView.setVisibility(4);
                undoView.setScaleX(1.0f);
                undoView.setScaleY(1.0f);
                undoView.setAlpha(1.0f);
                return;
            case 23:
                uvc uvcVar = (uvc) obj;
                if (uvcVar.a.getTag() == null) {
                    uvcVar.a.setVisibility(4);
                    return;
                }
                return;
            case 24:
                super.onAnimationEnd(animator);
                pxc pxcVar = (pxc) obj;
                pxcVar.b = 0.0f;
                pxcVar.setTranslationY(0.0f);
                pxcVar.a = null;
                return;
            case 25:
                wxc wxcVar = (wxc) obj;
                wxcVar.d = null;
                wxcVar.a = null;
                wxcVar.b = false;
                wxcVar.f.c.setAllowDrawCursor(true);
                return;
            case 26:
                c3d c3dVar = (c3d) ((zp2) obj).b;
                c3dVar.N = true;
                c3dVar.invalidate();
                return;
            case 27:
                y5d y5dVar = (y5d) obj;
                y5dVar.N = false;
                y5dVar.setEnabled(true);
                x5d x5dVar = y5dVar.H;
                if (x5dVar != null) {
                    x5dVar.a(1.0f);
                }
                y5dVar.invalidate();
                return;
            case 28:
                o6d o6dVar = (o6d) obj;
                o6dVar.i = false;
                o6dVar.l.setAlpha(35);
                o6dVar.k.setAlpha(102);
                o6dVar.j.setAlpha(35);
                o6dVar.c();
                return;
            case 29:
                z6d z6dVar = ((x6d) obj).c;
                z6dVar.S = false;
                z6dVar.requestLayout();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 6:
                super.onAnimationStart(animator);
                ew9 ew9Var = (ew9) this.b;
                vj9 vj9Var = ((xpb) ((ArrayList) ew9Var.d).get(ew9Var.c)).c;
                vj9Var.P = 2;
                vj9Var.start();
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
