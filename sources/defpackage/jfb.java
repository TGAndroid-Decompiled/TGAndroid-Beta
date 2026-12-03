package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.TextureView;
import android.view.WindowManager;
import org.telegram.messenger.voip.OrientationHelper;
import org.telegram.ui.Components.UndoView;
public final class jfb extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public jfb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f = 0.0f;
        switch (this.a) {
            case 0:
                kfb kfbVar = (kfb) this.b;
                kfbVar.setTranslationY(0.0f);
                kfbVar.d = null;
                return;
            case 1:
                ((ckb) this.b).e = false;
                return;
            case 2:
                ((msb) this.b).setVisibility(4);
                return;
            case 3:
                mwb mwbVar = ((bwb) this.b).a;
                if (!mwbVar.r1.b()) {
                    mwbVar.T1.setVisibility(8);
                    return;
                }
                return;
            case 4:
                super.onAnimationEnd(animator);
                vn3 vn3Var = (vn3) ((gb) this.b).b;
                ((owb) vn3Var.b).getTransitionParams().e();
                ((owb) vn3Var.b).getTransitionParams().h = false;
                ((owb) vn3Var.b).getTransitionParams().L1 = 1.0f;
                return;
            case 5:
                ((j3c) this.b).setVisibility(8);
                return;
            case 6:
                super.onAnimationEnd(animator);
                ((t3c) this.b).d = null;
                return;
            case 7:
                super.onAnimationEnd(animator);
                ((o5c) this.b).setScrollEnabled(true);
                return;
            case 8:
                no4 no4Var = ((d7c) this.b).f;
                no4Var.setScaleX(1.0f);
                no4Var.setScaleY(1.0f);
                no4Var.invalidate();
                return;
            case 9:
                h7c h7cVar = (h7c) this.b;
                h7cVar.M = 1.0f;
                h7cVar.h.invalidate();
                return;
            case 10:
                ((i8c) this.b).P = null;
                return;
            case 11:
                ((acc) this.b).M = null;
                return;
            case 12:
                odc odcVar = ((ndc) this.b).d;
                if (animator.equals(odcVar.L)) {
                    odcVar.L = null;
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
                jgc jgcVar = (jgc) this.b;
                if (jgcVar.a.getTag() == null) {
                    jgcVar.a.setVisibility(4);
                    return;
                }
                return;
            case 15:
                super.onAnimationEnd(animator);
                vhc vhcVar = (vhc) this.b;
                vhcVar.b = 0.0f;
                vhcVar.setTranslationY(0.0f);
                vhcVar.a = null;
                return;
            case 16:
                cic cicVar = (cic) this.b;
                cicVar.d = null;
                cicVar.a = null;
                cicVar.b = false;
                cicVar.f.c.setAllowDrawCursor(true);
                return;
            case 17:
                zlc zlcVar = (zlc) ((zm2) this.b).b;
                zlcVar.G = true;
                zlcVar.invalidate();
                return;
            case 18:
                uoc uocVar = (uoc) this.b;
                uocVar.K = false;
                uocVar.setEnabled(true);
                toc tocVar = uocVar.E;
                if (tocVar != null) {
                    tocVar.a(1.0f);
                }
                uocVar.invalidate();
                return;
            case 19:
                lpc lpcVar = (lpc) this.b;
                lpcVar.i = false;
                lpcVar.l.setAlpha(35);
                lpcVar.k.setAlpha(102);
                lpcVar.j.setAlpha(35);
                lpcVar.c();
                return;
            case 20:
                wpc wpcVar = ((upc) this.b).c;
                wpcVar.P = false;
                wpcVar.requestLayout();
                return;
            case 21:
                jsc jscVar = (jsc) this.b;
                jscVar.O = 0.0f;
                jscVar.P = 0.0f;
                isc iscVar = jscVar.d;
                iscVar.setScaleX(jscVar.U);
                iscVar.setScaleY(jscVar.U);
                TextureView textureView = jscVar.e;
                if (textureView != null) {
                    textureView.setScaleX(jscVar.V);
                    textureView.setScaleY(jscVar.V);
                }
                jscVar.setTranslationY(0.0f);
                jscVar.setTranslationX(0.0f);
                jscVar.a0 = jscVar.W;
                jscVar.c0 = null;
                return;
            case 22:
                msc mscVar = (msc) this.b;
                if (mscVar.Q) {
                    f = 1.0f;
                }
                mscVar.R = f;
                mscVar.a(mscVar.S, mscVar.T);
                return;
            case 23:
                ((ssc) this.b).c.e();
                ol.L3(((ssc) this.b).a);
                if (((ssc) this.b).getParent() != null) {
                    WindowManager windowManager = (WindowManager) ((ssc) this.b).a.getSystemService("window");
                    ((ssc) this.b).setVisibility(8);
                    try {
                        windowManager.removeView((ssc) this.b);
                    } catch (Exception unused) {
                    }
                    OrientationHelper.cameraRotationDisabled = false;
                    return;
                }
                return;
            case 24:
                ysc yscVar = (ysc) this.b;
                AnimatorSet animatorSet = yscVar.R;
                yscVar.K = false;
                yscVar.U.e = false;
                if (yscVar.V && animatorSet != null) {
                    animatorSet.cancel();
                    animatorSet.start();
                }
                yscVar.c();
                return;
            case 25:
                ((gtc) this.b).e.setVisibility(8);
                return;
            case 26:
                ((cvc) this.b).f();
                return;
            case 27:
                xwc xwcVar = (xwc) this.b;
                if (xwcVar.S0 == animator) {
                    xwcVar.S0 = null;
                    return;
                }
                return;
            case 28:
                vwc vwcVar = (vwc) this.b;
                vwcVar.n = false;
                vwcVar.r = null;
                vwcVar.c.setLayerType(0, null);
                return;
            default:
                exc excVar = (exc) this.b;
                excVar.O = 0.0f;
                excVar.P = 0.0f;
                excVar.c0 = null;
                return;
        }
    }
}
