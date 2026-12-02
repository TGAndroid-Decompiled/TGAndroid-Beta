package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.TextureView;
import android.view.WindowManager;
import org.telegram.messenger.voip.OrientationHelper;
import org.telegram.ui.Components.UndoView;
public final class kfb extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public kfb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f = 0.0f;
        switch (this.a) {
            case 0:
                lfb lfbVar = (lfb) this.b;
                lfbVar.setTranslationY(0.0f);
                lfbVar.d = null;
                return;
            case 1:
                ((dkb) this.b).e = false;
                return;
            case 2:
                ((nsb) this.b).setVisibility(4);
                return;
            case 3:
                nwb nwbVar = ((cwb) this.b).a;
                if (!nwbVar.r1.b()) {
                    nwbVar.T1.setVisibility(8);
                    return;
                }
                return;
            case 4:
                super.onAnimationEnd(animator);
                vn3 vn3Var = (vn3) ((gb) this.b).b;
                ((pwb) vn3Var.b).getTransitionParams().e();
                ((pwb) vn3Var.b).getTransitionParams().h = false;
                ((pwb) vn3Var.b).getTransitionParams().L1 = 1.0f;
                return;
            case 5:
                ((k3c) this.b).setVisibility(8);
                return;
            case 6:
                super.onAnimationEnd(animator);
                ((u3c) this.b).d = null;
                return;
            case 7:
                super.onAnimationEnd(animator);
                ((p5c) this.b).setScrollEnabled(true);
                return;
            case 8:
                oo4 oo4Var = ((e7c) this.b).f;
                oo4Var.setScaleX(1.0f);
                oo4Var.setScaleY(1.0f);
                oo4Var.invalidate();
                return;
            case 9:
                i7c i7cVar = (i7c) this.b;
                i7cVar.M = 1.0f;
                i7cVar.h.invalidate();
                return;
            case 10:
                ((j8c) this.b).P = null;
                return;
            case 11:
                ((bcc) this.b).M = null;
                return;
            case 12:
                pdc pdcVar = ((odc) this.b).d;
                if (animator.equals(pdcVar.L)) {
                    pdcVar.L = null;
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
                kgc kgcVar = (kgc) this.b;
                if (kgcVar.a.getTag() == null) {
                    kgcVar.a.setVisibility(4);
                    return;
                }
                return;
            case 15:
                super.onAnimationEnd(animator);
                whc whcVar = (whc) this.b;
                whcVar.b = 0.0f;
                whcVar.setTranslationY(0.0f);
                whcVar.a = null;
                return;
            case 16:
                dic dicVar = (dic) this.b;
                dicVar.d = null;
                dicVar.a = null;
                dicVar.b = false;
                dicVar.f.c.setAllowDrawCursor(true);
                return;
            case 17:
                amc amcVar = (amc) ((zm2) this.b).b;
                amcVar.G = true;
                amcVar.invalidate();
                return;
            case 18:
                voc vocVar = (voc) this.b;
                vocVar.K = false;
                vocVar.setEnabled(true);
                uoc uocVar = vocVar.E;
                if (uocVar != null) {
                    uocVar.a(1.0f);
                }
                vocVar.invalidate();
                return;
            case 19:
                mpc mpcVar = (mpc) this.b;
                mpcVar.i = false;
                mpcVar.l.setAlpha(35);
                mpcVar.k.setAlpha(102);
                mpcVar.j.setAlpha(35);
                mpcVar.c();
                return;
            case 20:
                xpc xpcVar = ((vpc) this.b).c;
                xpcVar.P = false;
                xpcVar.requestLayout();
                return;
            case 21:
                ksc kscVar = (ksc) this.b;
                kscVar.O = 0.0f;
                kscVar.P = 0.0f;
                jsc jscVar = kscVar.d;
                jscVar.setScaleX(kscVar.U);
                jscVar.setScaleY(kscVar.U);
                TextureView textureView = kscVar.e;
                if (textureView != null) {
                    textureView.setScaleX(kscVar.V);
                    textureView.setScaleY(kscVar.V);
                }
                kscVar.setTranslationY(0.0f);
                kscVar.setTranslationX(0.0f);
                kscVar.a0 = kscVar.W;
                kscVar.c0 = null;
                return;
            case 22:
                nsc nscVar = (nsc) this.b;
                if (nscVar.Q) {
                    f = 1.0f;
                }
                nscVar.R = f;
                nscVar.a(nscVar.S, nscVar.T);
                return;
            case 23:
                ((tsc) this.b).c.e();
                ol.L3(((tsc) this.b).a);
                if (((tsc) this.b).getParent() != null) {
                    WindowManager windowManager = (WindowManager) ((tsc) this.b).a.getSystemService("window");
                    ((tsc) this.b).setVisibility(8);
                    try {
                        windowManager.removeView((tsc) this.b);
                    } catch (Exception unused) {
                    }
                    OrientationHelper.cameraRotationDisabled = false;
                    return;
                }
                return;
            case 24:
                zsc zscVar = (zsc) this.b;
                AnimatorSet animatorSet = zscVar.R;
                zscVar.K = false;
                zscVar.U.e = false;
                if (zscVar.V && animatorSet != null) {
                    animatorSet.cancel();
                    animatorSet.start();
                }
                zscVar.c();
                return;
            case 25:
                ((htc) this.b).e.setVisibility(8);
                return;
            case 26:
                ((dvc) this.b).f();
                return;
            case 27:
                ywc ywcVar = (ywc) this.b;
                if (ywcVar.S0 == animator) {
                    ywcVar.S0 = null;
                    return;
                }
                return;
            case 28:
                wwc wwcVar = (wwc) this.b;
                wwcVar.n = false;
                wwcVar.r = null;
                wwcVar.c.setLayerType(0, null);
                return;
            default:
                fxc fxcVar = (fxc) this.b;
                fxcVar.O = 0.0f;
                fxcVar.P = 0.0f;
                fxcVar.c0 = null;
                return;
        }
    }
}
