package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.TextureView;
import android.view.WindowManager;
import org.telegram.messenger.voip.OrientationHelper;
import org.telegram.ui.Components.UndoView;
public final class neb extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public neb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f = 0.0f;
        switch (this.a) {
            case 0:
                oeb oebVar = (oeb) this.b;
                oebVar.setTranslationY(0.0f);
                oebVar.d = null;
                return;
            case 1:
                ((gjb) this.b).e = false;
                return;
            case 2:
                ((prb) this.b).setVisibility(4);
                return;
            case 3:
                pvb pvbVar = ((evb) this.b).a;
                if (!pvbVar.r1.b()) {
                    pvbVar.T1.setVisibility(8);
                    return;
                }
                return;
            case 4:
                super.onAnimationEnd(animator);
                cn3 cn3Var = (cn3) ((fb) this.b).b;
                ((rvb) cn3Var.b).getTransitionParams().e();
                ((rvb) cn3Var.b).getTransitionParams().h = false;
                ((rvb) cn3Var.b).getTransitionParams().L1 = 1.0f;
                return;
            case 5:
                ((m2c) this.b).setVisibility(8);
                return;
            case 6:
                super.onAnimationEnd(animator);
                ((w2c) this.b).d = null;
                return;
            case 7:
                super.onAnimationEnd(animator);
                ((r4c) this.b).setScrollEnabled(true);
                return;
            case 8:
                un4 un4Var = ((g6c) this.b).f;
                un4Var.setScaleX(1.0f);
                un4Var.setScaleY(1.0f);
                un4Var.invalidate();
                return;
            case 9:
                k6c k6cVar = (k6c) this.b;
                k6cVar.M = 1.0f;
                k6cVar.h.invalidate();
                return;
            case 10:
                ((l7c) this.b).P = null;
                return;
            case 11:
                ((cbc) this.b).M = null;
                return;
            case 12:
                pcc pccVar = ((occ) this.b).d;
                if (animator.equals(pccVar.L)) {
                    pccVar.L = null;
                    return;
                }
                return;
            case 13:
                UndoView undoView = (UndoView) this.b;
                undoView.setVisibility(4);
                undoView.setScaleX(1.0f);
                undoView.setScaleY(1.0f);
                undoView.setAlpha(1.0f);
                return;
            case 14:
                kfc kfcVar = (kfc) this.b;
                if (kfcVar.a.getTag() == null) {
                    kfcVar.a.setVisibility(4);
                    return;
                }
                return;
            case 15:
                super.onAnimationEnd(animator);
                vgc vgcVar = (vgc) this.b;
                vgcVar.b = 0.0f;
                vgcVar.setTranslationY(0.0f);
                vgcVar.a = null;
                return;
            case 16:
                chc chcVar = (chc) this.b;
                chcVar.d = null;
                chcVar.a = null;
                chcVar.b = false;
                chcVar.f.c.setAllowDrawCursor(true);
                return;
            case 17:
                zkc zkcVar = (zkc) ((lm2) this.b).b;
                zkcVar.G = true;
                zkcVar.invalidate();
                return;
            case 18:
                tnc tncVar = (tnc) this.b;
                tncVar.K = false;
                tncVar.setEnabled(true);
                snc sncVar = tncVar.E;
                if (sncVar != null) {
                    sncVar.a(1.0f);
                }
                tncVar.invalidate();
                return;
            case 19:
                koc kocVar = (koc) this.b;
                kocVar.i = false;
                kocVar.l.setAlpha(35);
                kocVar.k.setAlpha(102);
                kocVar.j.setAlpha(35);
                kocVar.c();
                return;
            case 20:
                woc wocVar = ((uoc) this.b).c;
                wocVar.P = false;
                wocVar.requestLayout();
                return;
            case 21:
                krc krcVar = (krc) this.b;
                krcVar.O = 0.0f;
                krcVar.P = 0.0f;
                jrc jrcVar = krcVar.d;
                jrcVar.setScaleX(krcVar.U);
                jrcVar.setScaleY(krcVar.U);
                TextureView textureView = krcVar.e;
                if (textureView != null) {
                    textureView.setScaleX(krcVar.V);
                    textureView.setScaleY(krcVar.V);
                }
                krcVar.setTranslationY(0.0f);
                krcVar.setTranslationX(0.0f);
                krcVar.a0 = krcVar.W;
                krcVar.c0 = null;
                return;
            case 22:
                nrc nrcVar = (nrc) this.b;
                if (nrcVar.Q) {
                    f = 1.0f;
                }
                nrcVar.R = f;
                nrcVar.a(nrcVar.S, nrcVar.T);
                return;
            case 23:
                ((trc) this.b).c.e();
                gl.L3(((trc) this.b).a);
                if (((trc) this.b).getParent() != null) {
                    WindowManager windowManager = (WindowManager) ((trc) this.b).a.getSystemService("window");
                    ((trc) this.b).setVisibility(8);
                    try {
                        windowManager.removeView((trc) this.b);
                    } catch (Exception unused) {
                    }
                    OrientationHelper.cameraRotationDisabled = false;
                    return;
                }
                return;
            case 24:
                zrc zrcVar = (zrc) this.b;
                AnimatorSet animatorSet = zrcVar.R;
                zrcVar.K = false;
                zrcVar.U.e = false;
                if (zrcVar.V && animatorSet != null) {
                    animatorSet.cancel();
                    animatorSet.start();
                }
                zrcVar.c();
                return;
            case 25:
                ((hsc) this.b).e.setVisibility(8);
                return;
            case 26:
                ((duc) this.b).f();
                return;
            case 27:
                zvc zvcVar = (zvc) this.b;
                if (zvcVar.S0 == animator) {
                    zvcVar.S0 = null;
                    return;
                }
                return;
            case 28:
                xvc xvcVar = (xvc) this.b;
                xvcVar.n = false;
                xvcVar.r = null;
                xvcVar.c.setLayerType(0, null);
                return;
            default:
                fwc fwcVar = (fwc) this.b;
                fwcVar.O = 0.0f;
                fwcVar.P = 0.0f;
                fwcVar.c0 = null;
                return;
        }
    }
}
