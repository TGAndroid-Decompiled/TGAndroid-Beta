package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.TextureView;
import android.view.WindowManager;
import org.telegram.messenger.voip.OrientationHelper;
import org.telegram.ui.Components.UndoView;
public final class ocb extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public ocb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f = 0.0f;
        switch (this.a) {
            case 0:
                pcb pcbVar = (pcb) this.b;
                pcbVar.setTranslationY(0.0f);
                pcbVar.d = null;
                return;
            case 1:
                ((hhb) this.b).e = false;
                return;
            case 2:
                ((qpb) this.b).setVisibility(4);
                return;
            case 3:
                stb stbVar = ((htb) this.b).a;
                if (!stbVar.r1.a()) {
                    stbVar.T1.setVisibility(8);
                    return;
                }
                return;
            case 4:
                super.onAnimationEnd(animator);
                fn3 fn3Var = (fn3) ((gb) this.b).b;
                ((utb) fn3Var.b).getTransitionParams().e();
                ((utb) fn3Var.b).getTransitionParams().h = false;
                ((utb) fn3Var.b).getTransitionParams().L1 = 1.0f;
                return;
            case 5:
                ((m0c) this.b).setVisibility(8);
                return;
            case 6:
                super.onAnimationEnd(animator);
                ((w0c) this.b).d = null;
                return;
            case 7:
                super.onAnimationEnd(animator);
                ((s2c) this.b).setScrollEnabled(true);
                return;
            case 8:
                zc zcVar = ((h4c) this.b).f;
                zcVar.setScaleX(1.0f);
                zcVar.setScaleY(1.0f);
                zcVar.invalidate();
                return;
            case 9:
                l4c l4cVar = (l4c) this.b;
                l4cVar.M = 1.0f;
                l4cVar.h.invalidate();
                return;
            case 10:
                ((m5c) this.b).L = null;
                return;
            case 11:
                ((e9c) this.b).M = null;
                return;
            case 12:
                rac racVar = ((qac) this.b).d;
                if (animator.equals(racVar.L)) {
                    racVar.L = null;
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
                mdc mdcVar = (mdc) this.b;
                if (mdcVar.a.getTag() == null) {
                    mdcVar.a.setVisibility(4);
                    return;
                }
                return;
            case 15:
                super.onAnimationEnd(animator);
                xec xecVar = (xec) this.b;
                xecVar.b = 0.0f;
                xecVar.setTranslationY(0.0f);
                xecVar.a = null;
                return;
            case 16:
                efc efcVar = (efc) this.b;
                efcVar.d = null;
                efcVar.a = null;
                efcVar.b = false;
                efcVar.f.c.setAllowDrawCursor(true);
                return;
            case 17:
                ajc ajcVar = (ajc) ((pm2) this.b).b;
                ajcVar.G = true;
                ajcVar.invalidate();
                return;
            case 18:
                wlc wlcVar = (wlc) this.b;
                wlcVar.K = false;
                wlcVar.setEnabled(true);
                vlc vlcVar = wlcVar.E;
                if (vlcVar != null) {
                    vlcVar.a(1.0f);
                }
                wlcVar.invalidate();
                return;
            case 19:
                mmc mmcVar = (mmc) this.b;
                mmcVar.i = false;
                mmcVar.l.setAlpha(35);
                mmcVar.k.setAlpha(102);
                mmcVar.j.setAlpha(35);
                mmcVar.c();
                return;
            case 20:
                wmc wmcVar = ((umc) this.b).c;
                wmcVar.P = false;
                wmcVar.requestLayout();
                return;
            case 21:
                kpc kpcVar = (kpc) this.b;
                kpcVar.O = 0.0f;
                kpcVar.P = 0.0f;
                jpc jpcVar = kpcVar.d;
                jpcVar.setScaleX(kpcVar.U);
                jpcVar.setScaleY(kpcVar.U);
                TextureView textureView = kpcVar.e;
                if (textureView != null) {
                    textureView.setScaleX(kpcVar.V);
                    textureView.setScaleY(kpcVar.V);
                }
                kpcVar.setTranslationY(0.0f);
                kpcVar.setTranslationX(0.0f);
                kpcVar.a0 = kpcVar.W;
                kpcVar.c0 = null;
                return;
            case 22:
                npc npcVar = (npc) this.b;
                if (npcVar.Q) {
                    f = 1.0f;
                }
                npcVar.R = f;
                npcVar.a(npcVar.S, npcVar.T);
                return;
            case 23:
                ((tpc) this.b).c.e();
                hm.K3(((tpc) this.b).a);
                if (((tpc) this.b).getParent() != null) {
                    WindowManager windowManager = (WindowManager) ((tpc) this.b).a.getSystemService("window");
                    ((tpc) this.b).setVisibility(8);
                    try {
                        windowManager.removeView((tpc) this.b);
                    } catch (Exception unused) {
                    }
                    OrientationHelper.cameraRotationDisabled = false;
                    return;
                }
                return;
            case 24:
                zpc zpcVar = (zpc) this.b;
                AnimatorSet animatorSet = zpcVar.R;
                zpcVar.K = false;
                zpcVar.U.e = false;
                if (zpcVar.V && animatorSet != null) {
                    animatorSet.cancel();
                    animatorSet.start();
                }
                zpcVar.c();
                return;
            case 25:
                ((hqc) this.b).e.setVisibility(8);
                return;
            case 26:
                ((dsc) this.b).f();
                return;
            case 27:
                ytc ytcVar = (ytc) this.b;
                if (ytcVar.N0 == animator) {
                    ytcVar.N0 = null;
                    return;
                }
                return;
            case 28:
                wtc wtcVar = (wtc) this.b;
                wtcVar.n = false;
                wtcVar.r = null;
                wtcVar.c.setLayerType(0, null);
                return;
            default:
                euc eucVar = (euc) this.b;
                eucVar.O = 0.0f;
                eucVar.P = 0.0f;
                eucVar.c0 = null;
                return;
        }
    }
}
