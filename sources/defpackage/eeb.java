package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.TextureView;
import java.util.ArrayList;
import org.telegram.ui.Components.UndoView;
public final class eeb extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public eeb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = 0.0f;
        Object obj = this.b;
        switch (b) {
            case 0:
                neb nebVar = (neb) obj;
                neb.H1(nebVar, ((Float) nebVar.x3.getAnimatedValue()).floatValue());
                nebVar.x3 = null;
                return;
            case 1:
                ngb ngbVar = (ngb) obj;
                ngbVar.s1.setVisibility(8);
                ngbVar.v1.setImageDrawable(null);
                return;
            case 2:
                int i = 0;
                while (true) {
                    x95[] x95VarArr = (x95[]) obj;
                    if (i < x95VarArr.length) {
                        x95 x95Var = x95VarArr[i];
                        if (x95Var != null) {
                            x95Var.c = false;
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            case 3:
                super.onAnimationEnd(animator);
                ((xgb) obj).I = null;
                return;
            case 4:
            default:
                super.onAnimationEnd(animator);
                return;
            case 5:
                ajb ajbVar = (ajb) obj;
                ajbVar.J = false;
                ajbVar.I = 0.0f;
                ajbVar.invalidate();
                ajbVar.requestLayout();
                ajbVar.L.requestLayout();
                return;
            case 6:
                ((vlb) obj).O = false;
                return;
            case 7:
                tlb tlbVar = (tlb) obj;
                tlbVar.setTranslationY(0.0f);
                tlbVar.d = null;
                return;
            case 8:
                ((uqb) obj).e = false;
                return;
            case 9:
                ((ezb) obj).setVisibility(4);
                return;
            case 10:
                g1c g1cVar = (g1c) obj;
                if (g1cVar.G == animator) {
                    g1cVar.G = null;
                    g1cVar.x = null;
                    g1cVar.E = -1;
                    g1cVar.F = 1.0f;
                    g1cVar.getTextView().setAlpha(1.0f);
                    g1cVar.requestLayout();
                    g1cVar.invalidate();
                    return;
                }
                return;
            case 11:
                k3c k3cVar = ((z2c) obj).a;
                if (!k3cVar.r1.a()) {
                    k3cVar.T1.setVisibility(8);
                    return;
                }
                return;
            case 12:
                super.onAnimationEnd(animator);
                ro3 ro3Var = (ro3) ((jb) obj).b;
                ((m3c) ro3Var.b).getTransitionParams().e();
                ((m3c) ro3Var.b).getTransitionParams().h = false;
                ((m3c) ro3Var.b).getTransitionParams().L1 = 1.0f;
                return;
            case 13:
                ((mac) obj).setVisibility(8);
                return;
            case 14:
                super.onAnimationEnd(animator);
                ((wac) obj).d = null;
                return;
            case 15:
                super.onAnimationEnd(animator);
                ((qcc) obj).setScrollEnabled(true);
                return;
            case 16:
                es1 es1Var = ((fec) obj).f;
                es1Var.setScaleX(1.0f);
                es1Var.setScaleY(1.0f);
                es1Var.invalidate();
                return;
            case 17:
                jec jecVar = (jec) obj;
                jecVar.M = 1.0f;
                jecVar.h.invalidate();
                return;
            case 18:
                ((jfc) obj).P = null;
                return;
            case 19:
                ((djc) obj).M = null;
                return;
            case 20:
                UndoView undoView = (UndoView) obj;
                undoView.setVisibility(4);
                undoView.setScaleX(1.0f);
                undoView.setScaleY(1.0f);
                undoView.setAlpha(1.0f);
                return;
            case 21:
                mnc mncVar = (mnc) obj;
                if (mncVar.a.getTag() == null) {
                    mncVar.a.setVisibility(4);
                    return;
                }
                return;
            case 22:
                super.onAnimationEnd(animator);
                gpc gpcVar = (gpc) obj;
                gpcVar.b = 0.0f;
                gpcVar.setTranslationY(0.0f);
                gpcVar.a = null;
                return;
            case 23:
                opc opcVar = (opc) obj;
                opcVar.d = null;
                opcVar.a = null;
                opcVar.b = false;
                opcVar.f.c.setAllowDrawCursor(true);
                return;
            case 24:
                ttc ttcVar = (ttc) ((sn2) obj).b;
                ttcVar.K = true;
                ttcVar.invalidate();
                return;
            case 25:
                nwc nwcVar = (nwc) obj;
                nwcVar.K = false;
                nwcVar.setEnabled(true);
                mwc mwcVar = nwcVar.E;
                if (mwcVar != null) {
                    mwcVar.a(1.0f);
                }
                nwcVar.invalidate();
                return;
            case 26:
                dxc dxcVar = (dxc) obj;
                dxcVar.i = false;
                dxcVar.l.setAlpha(35);
                dxcVar.k.setAlpha(102);
                dxcVar.j.setAlpha(35);
                dxcVar.c();
                return;
            case 27:
                oxc oxcVar = ((mxc) obj).c;
                oxcVar.P = false;
                oxcVar.requestLayout();
                return;
            case 28:
                c0d c0dVar = (c0d) obj;
                c0dVar.O = 0.0f;
                c0dVar.P = 0.0f;
                b0d b0dVar = c0dVar.d;
                b0dVar.setScaleX(c0dVar.U);
                b0dVar.setScaleY(c0dVar.U);
                TextureView textureView = c0dVar.e;
                if (textureView != null) {
                    textureView.setScaleX(c0dVar.V);
                    textureView.setScaleY(c0dVar.V);
                }
                c0dVar.setTranslationY(0.0f);
                c0dVar.setTranslationX(0.0f);
                c0dVar.a0 = c0dVar.W;
                c0dVar.c0 = null;
                return;
            case 29:
                f0d f0dVar = (f0d) obj;
                if (f0dVar.Q) {
                    f = 1.0f;
                }
                f0dVar.R = f;
                f0dVar.a(f0dVar.S, f0dVar.T);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 4:
                super.onAnimationStart(animator);
                lp9 lp9Var = (lp9) this.b;
                cd9 cd9Var = ((bib) ((ArrayList) lp9Var.d).get(lp9Var.c)).c;
                cd9Var.M = 2;
                cd9Var.start();
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
