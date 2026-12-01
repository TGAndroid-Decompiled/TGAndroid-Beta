package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.TextureView;
import android.view.WindowManager;
import org.telegram.messenger.voip.OrientationHelper;
import org.telegram.ui.Components.UndoView;
public final class qeb extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public qeb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f = 0.0f;
        switch (this.a) {
            case 0:
                reb rebVar = (reb) this.b;
                rebVar.setTranslationY(0.0f);
                rebVar.d = null;
                return;
            case 1:
                ((jjb) this.b).e = false;
                return;
            case 2:
                ((srb) this.b).setVisibility(4);
                return;
            case 3:
                svb svbVar = ((hvb) this.b).a;
                if (!svbVar.r1.b()) {
                    svbVar.T1.setVisibility(8);
                    return;
                }
                return;
            case 4:
                super.onAnimationEnd(animator);
                dn3 dn3Var = (dn3) ((fb) this.b).b;
                ((uvb) dn3Var.b).getTransitionParams().e();
                ((uvb) dn3Var.b).getTransitionParams().h = false;
                ((uvb) dn3Var.b).getTransitionParams().L1 = 1.0f;
                return;
            case 5:
                ((p2c) this.b).setVisibility(8);
                return;
            case 6:
                super.onAnimationEnd(animator);
                ((z2c) this.b).d = null;
                return;
            case 7:
                super.onAnimationEnd(animator);
                ((u4c) this.b).setScrollEnabled(true);
                return;
            case 8:
                vn4 vn4Var = ((j6c) this.b).f;
                vn4Var.setScaleX(1.0f);
                vn4Var.setScaleY(1.0f);
                vn4Var.invalidate();
                return;
            case 9:
                n6c n6cVar = (n6c) this.b;
                n6cVar.M = 1.0f;
                n6cVar.h.invalidate();
                return;
            case 10:
                ((o7c) this.b).P = null;
                return;
            case 11:
                ((fbc) this.b).M = null;
                return;
            case 12:
                scc sccVar = ((rcc) this.b).d;
                if (animator.equals(sccVar.L)) {
                    sccVar.L = null;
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
                nfc nfcVar = (nfc) this.b;
                if (nfcVar.a.getTag() == null) {
                    nfcVar.a.setVisibility(4);
                    return;
                }
                return;
            case 15:
                super.onAnimationEnd(animator);
                ygc ygcVar = (ygc) this.b;
                ygcVar.b = 0.0f;
                ygcVar.setTranslationY(0.0f);
                ygcVar.a = null;
                return;
            case 16:
                fhc fhcVar = (fhc) this.b;
                fhcVar.d = null;
                fhcVar.a = null;
                fhcVar.b = false;
                fhcVar.f.c.setAllowDrawCursor(true);
                return;
            case 17:
                clc clcVar = (clc) ((lm2) this.b).b;
                clcVar.G = true;
                clcVar.invalidate();
                return;
            case 18:
                wnc wncVar = (wnc) this.b;
                wncVar.K = false;
                wncVar.setEnabled(true);
                vnc vncVar = wncVar.E;
                if (vncVar != null) {
                    vncVar.a(1.0f);
                }
                wncVar.invalidate();
                return;
            case 19:
                noc nocVar = (noc) this.b;
                nocVar.i = false;
                nocVar.l.setAlpha(35);
                nocVar.k.setAlpha(102);
                nocVar.j.setAlpha(35);
                nocVar.c();
                return;
            case 20:
                zoc zocVar = ((xoc) this.b).c;
                zocVar.P = false;
                zocVar.requestLayout();
                return;
            case 21:
                nrc nrcVar = (nrc) this.b;
                nrcVar.O = 0.0f;
                nrcVar.P = 0.0f;
                mrc mrcVar = nrcVar.d;
                mrcVar.setScaleX(nrcVar.U);
                mrcVar.setScaleY(nrcVar.U);
                TextureView textureView = nrcVar.e;
                if (textureView != null) {
                    textureView.setScaleX(nrcVar.V);
                    textureView.setScaleY(nrcVar.V);
                }
                nrcVar.setTranslationY(0.0f);
                nrcVar.setTranslationX(0.0f);
                nrcVar.a0 = nrcVar.W;
                nrcVar.c0 = null;
                return;
            case 22:
                qrc qrcVar = (qrc) this.b;
                if (qrcVar.Q) {
                    f = 1.0f;
                }
                qrcVar.R = f;
                qrcVar.a(qrcVar.S, qrcVar.T);
                return;
            case 23:
                ((wrc) this.b).c.e();
                gl.L3(((wrc) this.b).a);
                if (((wrc) this.b).getParent() != null) {
                    WindowManager windowManager = (WindowManager) ((wrc) this.b).a.getSystemService("window");
                    ((wrc) this.b).setVisibility(8);
                    try {
                        windowManager.removeView((wrc) this.b);
                    } catch (Exception unused) {
                    }
                    OrientationHelper.cameraRotationDisabled = false;
                    return;
                }
                return;
            case 24:
                csc cscVar = (csc) this.b;
                AnimatorSet animatorSet = cscVar.R;
                cscVar.K = false;
                cscVar.U.e = false;
                if (cscVar.V && animatorSet != null) {
                    animatorSet.cancel();
                    animatorSet.start();
                }
                cscVar.c();
                return;
            case 25:
                ((ksc) this.b).e.setVisibility(8);
                return;
            case 26:
                ((guc) this.b).f();
                return;
            case 27:
                cwc cwcVar = (cwc) this.b;
                if (cwcVar.S0 == animator) {
                    cwcVar.S0 = null;
                    return;
                }
                return;
            case 28:
                awc awcVar = (awc) this.b;
                awcVar.n = false;
                awcVar.r = null;
                awcVar.c.setLayerType(0, null);
                return;
            default:
                iwc iwcVar = (iwc) this.b;
                iwcVar.O = 0.0f;
                iwcVar.P = 0.0f;
                iwcVar.c0 = null;
                return;
        }
    }
}
