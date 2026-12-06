package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.TextureView;
import android.view.WindowManager;
import java.util.ArrayList;
import org.telegram.messenger.voip.OrientationHelper;
import org.telegram.ui.Components.UndoView;
public final class tcb extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public tcb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f = 0.0f;
        switch (this.a) {
            case 0:
                super.onAnimationEnd(animator);
                ((ucb) this.b).I = null;
                return;
            case 1:
            default:
                super.onAnimationEnd(animator);
                return;
            case 2:
                yeb yebVar = (yeb) this.b;
                yebVar.J = false;
                yebVar.I = 0.0f;
                yebVar.invalidate();
                yebVar.requestLayout();
                yebVar.L.requestLayout();
                return;
            case 3:
                ((jhb) this.b).O = false;
                return;
            case 4:
                hhb hhbVar = (hhb) this.b;
                hhbVar.setTranslationY(0.0f);
                hhbVar.d = null;
                return;
            case 5:
                ((ylb) this.b).e = false;
                return;
            case 6:
                ((hub) this.b).setVisibility(4);
                return;
            case 7:
                jyb jybVar = ((yxb) this.b).a;
                if (!jybVar.r1.b()) {
                    jybVar.T1.setVisibility(8);
                    return;
                }
                return;
            case 8:
                super.onAnimationEnd(animator);
                bo3 bo3Var = (bo3) ((ib) this.b).b;
                ((lyb) bo3Var.b).getTransitionParams().e();
                ((lyb) bo3Var.b).getTransitionParams().h = false;
                ((lyb) bo3Var.b).getTransitionParams().L1 = 1.0f;
                return;
            case 9:
                ((f5c) this.b).setVisibility(8);
                return;
            case 10:
                super.onAnimationEnd(animator);
                ((p5c) this.b).d = null;
                return;
            case 11:
                super.onAnimationEnd(animator);
                ((j7c) this.b).setScrollEnabled(true);
                return;
            case 12:
                yo4 yo4Var = ((y8c) this.b).f;
                yo4Var.setScaleX(1.0f);
                yo4Var.setScaleY(1.0f);
                yo4Var.invalidate();
                return;
            case 13:
                c9c c9cVar = (c9c) this.b;
                c9cVar.M = 1.0f;
                c9cVar.h.invalidate();
                return;
            case 14:
                ((dac) this.b).P = null;
                return;
            case 15:
                ((vdc) this.b).M = null;
                return;
            case 16:
                lfc lfcVar = ((kfc) this.b).d;
                if (animator.equals(lfcVar.L)) {
                    lfcVar.L = null;
                    return;
                }
                return;
            case 17:
                UndoView undoView = (UndoView) this.b;
                undoView.setVisibility(4);
                undoView.setScaleX(1.0f);
                undoView.setScaleY(1.0f);
                undoView.setAlpha(1.0f);
                return;
            case 18:
                gic gicVar = (gic) this.b;
                if (gicVar.a.getTag() == null) {
                    gicVar.a.setVisibility(4);
                    return;
                }
                return;
            case 19:
                super.onAnimationEnd(animator);
                sjc sjcVar = (sjc) this.b;
                sjcVar.b = 0.0f;
                sjcVar.setTranslationY(0.0f);
                sjcVar.a = null;
                return;
            case 20:
                zjc zjcVar = (zjc) this.b;
                zjcVar.d = null;
                zjcVar.a = null;
                zjcVar.b = false;
                zjcVar.f.c.setAllowDrawCursor(true);
                return;
            case 21:
                xnc xncVar = (xnc) ((dn2) this.b).b;
                xncVar.G = true;
                xncVar.invalidate();
                return;
            case 22:
                sqc sqcVar = (sqc) this.b;
                sqcVar.K = false;
                sqcVar.setEnabled(true);
                rqc rqcVar = sqcVar.E;
                if (rqcVar != null) {
                    rqcVar.a(1.0f);
                }
                sqcVar.invalidate();
                return;
            case 23:
                irc ircVar = (irc) this.b;
                ircVar.i = false;
                ircVar.l.setAlpha(35);
                ircVar.k.setAlpha(102);
                ircVar.j.setAlpha(35);
                ircVar.c();
                return;
            case 24:
                urc urcVar = ((src) this.b).c;
                urcVar.P = false;
                urcVar.requestLayout();
                return;
            case 25:
                guc gucVar = (guc) this.b;
                gucVar.O = 0.0f;
                gucVar.P = 0.0f;
                fuc fucVar = gucVar.d;
                fucVar.setScaleX(gucVar.U);
                fucVar.setScaleY(gucVar.U);
                TextureView textureView = gucVar.e;
                if (textureView != null) {
                    textureView.setScaleX(gucVar.V);
                    textureView.setScaleY(gucVar.V);
                }
                gucVar.setTranslationY(0.0f);
                gucVar.setTranslationX(0.0f);
                gucVar.a0 = gucVar.W;
                gucVar.c0 = null;
                return;
            case 26:
                juc jucVar = (juc) this.b;
                if (jucVar.Q) {
                    f = 1.0f;
                }
                jucVar.R = f;
                jucVar.a(jucVar.S, jucVar.T);
                return;
            case 27:
                ((puc) this.b).c.e();
                ul.M3(((puc) this.b).a);
                if (((puc) this.b).getParent() != null) {
                    WindowManager windowManager = (WindowManager) ((puc) this.b).a.getSystemService("window");
                    ((puc) this.b).setVisibility(8);
                    try {
                        windowManager.removeView((puc) this.b);
                    } catch (Exception unused) {
                    }
                    OrientationHelper.cameraRotationDisabled = false;
                    return;
                }
                return;
            case 28:
                vuc vucVar = (vuc) this.b;
                AnimatorSet animatorSet = vucVar.R;
                vucVar.K = false;
                vucVar.U.e = false;
                if (vucVar.V && animatorSet != null) {
                    animatorSet.cancel();
                    animatorSet.start();
                }
                vucVar.c();
                return;
            case 29:
                ((dvc) this.b).e.setVisibility(8);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                super.onAnimationStart(animator);
                tl9 tl9Var = (tl9) this.b;
                d99 d99Var = ((ydb) ((ArrayList) tl9Var.d).get(tl9Var.c)).c;
                d99Var.M = 2;
                d99Var.start();
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
