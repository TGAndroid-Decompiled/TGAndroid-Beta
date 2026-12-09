package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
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
                fdb fdbVar = (fdb) this.b;
                fdbVar.s1.setVisibility(8);
                fdbVar.v1.setImageDrawable(null);
                return;
            case 1:
                int i = 0;
                while (true) {
                    w85[] w85VarArr = (w85[]) this.b;
                    if (i < w85VarArr.length) {
                        w85 w85Var = w85VarArr[i];
                        if (w85Var != null) {
                            w85Var.c = false;
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            case 2:
                super.onAnimationEnd(animator);
                ((pdb) this.b).I = null;
                return;
            case 3:
            default:
                super.onAnimationEnd(animator);
                return;
            case 4:
                tfb tfbVar = (tfb) this.b;
                tfbVar.J = false;
                tfbVar.I = 0.0f;
                tfbVar.invalidate();
                tfbVar.requestLayout();
                tfbVar.L.requestLayout();
                return;
            case 5:
                ((fib) this.b).O = false;
                return;
            case 6:
                dib dibVar = (dib) this.b;
                dibVar.setTranslationY(0.0f);
                dibVar.d = null;
                return;
            case 7:
                ((umb) this.b).e = false;
                return;
            case 8:
                ((dvb) this.b).setVisibility(4);
                return;
            case 9:
                dzb dzbVar = ((syb) this.b).a;
                if (!dzbVar.r1.b()) {
                    dzbVar.T1.setVisibility(8);
                    return;
                }
                return;
            case 10:
                super.onAnimationEnd(animator);
                eo3 eo3Var = (eo3) ((jb) this.b).b;
                ((fzb) eo3Var.b).getTransitionParams().e();
                ((fzb) eo3Var.b).getTransitionParams().h = false;
                ((fzb) eo3Var.b).getTransitionParams().L1 = 1.0f;
                return;
            case 11:
                ((z5c) this.b).setVisibility(8);
                return;
            case 12:
                super.onAnimationEnd(animator);
                ((j6c) this.b).d = null;
                return;
            case 13:
                super.onAnimationEnd(animator);
                ((d8c) this.b).setScrollEnabled(true);
                return;
            case 14:
                ep4 ep4Var = ((s9c) this.b).f;
                ep4Var.setScaleX(1.0f);
                ep4Var.setScaleY(1.0f);
                ep4Var.invalidate();
                return;
            case 15:
                w9c w9cVar = (w9c) this.b;
                w9cVar.M = 1.0f;
                w9cVar.h.invalidate();
                return;
            case 16:
                ((xac) this.b).P = null;
                return;
            case 17:
                ((pec) this.b).M = null;
                return;
            case 18:
                fgc fgcVar = ((egc) this.b).d;
                if (animator.equals(fgcVar.L)) {
                    fgcVar.L = null;
                    return;
                }
                return;
            case 19:
                UndoView undoView = (UndoView) this.b;
                undoView.setVisibility(4);
                undoView.setScaleX(1.0f);
                undoView.setScaleY(1.0f);
                undoView.setAlpha(1.0f);
                return;
            case 20:
                ajc ajcVar = (ajc) this.b;
                if (ajcVar.a.getTag() == null) {
                    ajcVar.a.setVisibility(4);
                    return;
                }
                return;
            case 21:
                super.onAnimationEnd(animator);
                lkc lkcVar = (lkc) this.b;
                lkcVar.b = 0.0f;
                lkcVar.setTranslationY(0.0f);
                lkcVar.a = null;
                return;
            case 22:
                skc skcVar = (skc) this.b;
                skcVar.d = null;
                skcVar.a = null;
                skcVar.b = false;
                skcVar.f.c.setAllowDrawCursor(true);
                return;
            case 23:
                roc rocVar = (roc) ((in2) this.b).b;
                rocVar.G = true;
                rocVar.invalidate();
                return;
            case 24:
                lrc lrcVar = (lrc) this.b;
                lrcVar.K = false;
                lrcVar.setEnabled(true);
                krc krcVar = lrcVar.E;
                if (krcVar != null) {
                    krcVar.a(1.0f);
                }
                lrcVar.invalidate();
                return;
            case 25:
                bsc bscVar = (bsc) this.b;
                bscVar.i = false;
                bscVar.l.setAlpha(35);
                bscVar.k.setAlpha(102);
                bscVar.j.setAlpha(35);
                bscVar.c();
                return;
            case 26:
                msc mscVar = ((ksc) this.b).c;
                mscVar.P = false;
                mscVar.requestLayout();
                return;
            case 27:
                yuc yucVar = (yuc) this.b;
                yucVar.O = 0.0f;
                yucVar.P = 0.0f;
                xuc xucVar = yucVar.d;
                xucVar.setScaleX(yucVar.U);
                xucVar.setScaleY(yucVar.U);
                TextureView textureView = yucVar.e;
                if (textureView != null) {
                    textureView.setScaleX(yucVar.V);
                    textureView.setScaleY(yucVar.V);
                }
                yucVar.setTranslationY(0.0f);
                yucVar.setTranslationX(0.0f);
                yucVar.a0 = yucVar.W;
                yucVar.c0 = null;
                return;
            case 28:
                bvc bvcVar = (bvc) this.b;
                if (bvcVar.Q) {
                    f = 1.0f;
                }
                bvcVar.R = f;
                bvcVar.a(bvcVar.S, bvcVar.T);
                return;
            case 29:
                ((hvc) this.b).c.e();
                bm.N3(((hvc) this.b).a);
                if (((hvc) this.b).getParent() != null) {
                    WindowManager windowManager = (WindowManager) ((hvc) this.b).a.getSystemService("window");
                    ((hvc) this.b).setVisibility(8);
                    try {
                        windowManager.removeView((hvc) this.b);
                    } catch (Exception unused) {
                    }
                    OrientationHelper.cameraRotationDisabled = false;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 3:
                super.onAnimationStart(animator);
                nm9 nm9Var = (nm9) this.b;
                ia9 ia9Var = ((ueb) ((ArrayList) nm9Var.d).get(nm9Var.c)).c;
                ia9Var.M = 2;
                ia9Var.start();
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
