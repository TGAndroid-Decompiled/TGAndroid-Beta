package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.TextureView;
import android.view.View;
import android.view.WindowManager;
import org.telegram.messenger.voip.OrientationHelper;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;
public final class epb extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public epb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        int i2 = 4;
        float f = 0.0f;
        switch (this.a) {
            case 0:
                ((fpb) this.b).setVisibility(4);
                return;
            case 1:
                ftb ftbVar = ((usb) this.b).a;
                if (!ftbVar.r1.a()) {
                    ftbVar.T1.setVisibility(8);
                    return;
                }
                return;
            case 2:
                super.onAnimationEnd(animator);
                im3 im3Var = (im3) ((fb) this.b).b;
                ((htb) im3Var.b).getTransitionParams().e();
                ((htb) im3Var.b).getTransitionParams().h = false;
                ((htb) im3Var.b).getTransitionParams().L1 = 1.0f;
                return;
            case 3:
                ((b0c) this.b).setVisibility(8);
                return;
            case 4:
                super.onAnimationEnd(animator);
                ((l0c) this.b).d = null;
                return;
            case 5:
                super.onAnimationEnd(animator);
                ((i2c) this.b).setScrollEnabled(true);
                return;
            case 6:
                sm4 sm4Var = ((x3c) this.b).f;
                sm4Var.setScaleX(1.0f);
                sm4Var.setScaleY(1.0f);
                sm4Var.invalidate();
                return;
            case 7:
                b4c b4cVar = (b4c) this.b;
                b4cVar.M = 1.0f;
                b4cVar.h.invalidate();
                return;
            case 8:
                ((c5c) this.b).L = null;
                return;
            case 9:
                ((t8c) this.b).M = null;
                return;
            case 10:
                gac gacVar = ((fac) this.b).d;
                if (animator.equals(gacVar.L)) {
                    gacVar.L = null;
                    return;
                }
                return;
            case 11:
                UndoView undoView = (UndoView) this.b;
                undoView.setVisibility(4);
                undoView.setScaleX(1.0f);
                undoView.setScaleY(1.0f);
                undoView.setAlpha(1.0f);
                return;
            case 12:
                bdc bdcVar = (bdc) this.b;
                if (bdcVar.a.getTag() == null) {
                    bdcVar.a.setVisibility(4);
                    return;
                }
                return;
            case 13:
                super.onAnimationEnd(animator);
                mec mecVar = (mec) this.b;
                mecVar.b = 0.0f;
                mecVar.setTranslationY(0.0f);
                mecVar.a = null;
                return;
            case 14:
                tec tecVar = (tec) this.b;
                tecVar.d = null;
                tecVar.a = null;
                tecVar.b = false;
                tecVar.f.c.setAllowDrawCursor(true);
                return;
            case 15:
                pic picVar = (pic) ((rl2) this.b).b;
                picVar.G = true;
                picVar.invalidate();
                return;
            case 16:
                llc llcVar = (llc) this.b;
                llcVar.K = false;
                llcVar.setEnabled(true);
                klc klcVar = llcVar.E;
                if (klcVar != null) {
                    klcVar.a(1.0f);
                }
                llcVar.invalidate();
                return;
            case 17:
                bmc bmcVar = (bmc) this.b;
                bmcVar.i = false;
                bmcVar.l.setAlpha(35);
                bmcVar.k.setAlpha(102);
                bmcVar.j.setAlpha(35);
                bmcVar.c();
                return;
            case 18:
                mmc mmcVar = ((kmc) this.b).c;
                mmcVar.P = false;
                mmcVar.requestLayout();
                return;
            case 19:
                apc apcVar = (apc) this.b;
                apcVar.O = 0.0f;
                apcVar.P = 0.0f;
                zoc zocVar = apcVar.d;
                zocVar.setScaleX(apcVar.U);
                zocVar.setScaleY(apcVar.U);
                TextureView textureView = apcVar.e;
                if (textureView != null) {
                    textureView.setScaleX(apcVar.V);
                    textureView.setScaleY(apcVar.V);
                }
                apcVar.setTranslationY(0.0f);
                apcVar.setTranslationX(0.0f);
                apcVar.a0 = apcVar.W;
                apcVar.c0 = null;
                return;
            case 20:
                dpc dpcVar = (dpc) this.b;
                if (dpcVar.Q) {
                    f = 1.0f;
                }
                dpcVar.R = f;
                dpcVar.a(dpcVar.S, dpcVar.T);
                return;
            case 21:
                ((jpc) this.b).c.e();
                gl.L3(((jpc) this.b).a);
                if (((jpc) this.b).getParent() != null) {
                    WindowManager windowManager = (WindowManager) ((jpc) this.b).a.getSystemService("window");
                    ((jpc) this.b).setVisibility(8);
                    try {
                        windowManager.removeView((jpc) this.b);
                    } catch (Exception unused) {
                    }
                    OrientationHelper.cameraRotationDisabled = false;
                    return;
                }
                return;
            case 22:
                ppc ppcVar = (ppc) this.b;
                AnimatorSet animatorSet = ppcVar.R;
                ppcVar.K = false;
                ppcVar.U.e = false;
                if (ppcVar.V && animatorSet != null) {
                    animatorSet.cancel();
                    animatorSet.start();
                }
                ppcVar.c();
                return;
            case 23:
                ((xpc) this.b).e.setVisibility(8);
                return;
            case 24:
                ((trc) this.b).f();
                return;
            case 25:
                otc otcVar = (otc) this.b;
                if (otcVar.N0 == animator) {
                    otcVar.N0 = null;
                    return;
                }
                return;
            case 26:
                mtc mtcVar = (mtc) this.b;
                mtcVar.n = false;
                mtcVar.r = null;
                mtcVar.c.setLayerType(0, null);
                return;
            case 27:
                utc utcVar = (utc) this.b;
                utcVar.O = 0.0f;
                utcVar.P = 0.0f;
                utcVar.c0 = null;
                return;
            case 28:
                uuc uucVar = (uuc) this.b;
                uucVar.J = null;
                uucVar.j0 = 1.0f;
                uucVar.i0 = 0.0f;
                uucVar.h0 = 0.0f;
                uucVar.b();
                return;
            default:
                hwc hwcVar = (hwc) this.b;
                EditTextBoldCursor editTextBoldCursor = hwcVar.b;
                if (hwcVar.s == animator) {
                    hwcVar.s = null;
                    View view = hwcVar.a;
                    if (hwcVar.E) {
                        i = 4;
                    } else {
                        i = 0;
                    }
                    view.setVisibility(i);
                    if (hwcVar.E) {
                        i2 = 0;
                    }
                    editTextBoldCursor.setVisibility(i2);
                    if (hwcVar.E && !hwcVar.F) {
                        editTextBoldCursor.requestFocus();
                        gl.F3(editTextBoldCursor);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
