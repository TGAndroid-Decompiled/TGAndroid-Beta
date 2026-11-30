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
public final class mqb extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public mqb(Object obj, byte b) {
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
                ((nqb) this.b).setVisibility(4);
                return;
            case 1:
                nub nubVar = ((cub) this.b).a;
                if (!nubVar.r1.a()) {
                    nubVar.T1.setVisibility(8);
                    return;
                }
                return;
            case 2:
                super.onAnimationEnd(animator);
                km3 km3Var = (km3) ((gb) this.b).b;
                ((pub) km3Var.b).getTransitionParams().e();
                ((pub) km3Var.b).getTransitionParams().h = false;
                ((pub) km3Var.b).getTransitionParams().L1 = 1.0f;
                return;
            case 3:
                ((i1c) this.b).setVisibility(8);
                return;
            case 4:
                super.onAnimationEnd(animator);
                ((s1c) this.b).d = null;
                return;
            case 5:
                super.onAnimationEnd(animator);
                ((p3c) this.b).setScrollEnabled(true);
                return;
            case 6:
                xm4 xm4Var = ((e5c) this.b).f;
                xm4Var.setScaleX(1.0f);
                xm4Var.setScaleY(1.0f);
                xm4Var.invalidate();
                return;
            case 7:
                i5c i5cVar = (i5c) this.b;
                i5cVar.M = 1.0f;
                i5cVar.h.invalidate();
                return;
            case 8:
                ((j6c) this.b).P = null;
                return;
            case 9:
                ((aac) this.b).M = null;
                return;
            case 10:
                nbc nbcVar = ((mbc) this.b).d;
                if (animator.equals(nbcVar.L)) {
                    nbcVar.L = null;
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
                iec iecVar = (iec) this.b;
                if (iecVar.a.getTag() == null) {
                    iecVar.a.setVisibility(4);
                    return;
                }
                return;
            case 13:
                super.onAnimationEnd(animator);
                tfc tfcVar = (tfc) this.b;
                tfcVar.b = 0.0f;
                tfcVar.setTranslationY(0.0f);
                tfcVar.a = null;
                return;
            case 14:
                agc agcVar = (agc) this.b;
                agcVar.d = null;
                agcVar.a = null;
                agcVar.b = false;
                agcVar.f.c.setAllowDrawCursor(true);
                return;
            case 15:
                xjc xjcVar = (xjc) ((sl2) this.b).b;
                xjcVar.G = true;
                xjcVar.invalidate();
                return;
            case 16:
                tmc tmcVar = (tmc) this.b;
                tmcVar.K = false;
                tmcVar.setEnabled(true);
                smc smcVar = tmcVar.E;
                if (smcVar != null) {
                    smcVar.a(1.0f);
                }
                tmcVar.invalidate();
                return;
            case 17:
                jnc jncVar = (jnc) this.b;
                jncVar.i = false;
                jncVar.l.setAlpha(35);
                jncVar.k.setAlpha(102);
                jncVar.j.setAlpha(35);
                jncVar.c();
                return;
            case 18:
                vnc vncVar = ((tnc) this.b).c;
                vncVar.P = false;
                vncVar.requestLayout();
                return;
            case 19:
                kqc kqcVar = (kqc) this.b;
                kqcVar.O = 0.0f;
                kqcVar.P = 0.0f;
                jqc jqcVar = kqcVar.d;
                jqcVar.setScaleX(kqcVar.U);
                jqcVar.setScaleY(kqcVar.U);
                TextureView textureView = kqcVar.e;
                if (textureView != null) {
                    textureView.setScaleX(kqcVar.V);
                    textureView.setScaleY(kqcVar.V);
                }
                kqcVar.setTranslationY(0.0f);
                kqcVar.setTranslationX(0.0f);
                kqcVar.a0 = kqcVar.W;
                kqcVar.c0 = null;
                return;
            case 20:
                nqc nqcVar = (nqc) this.b;
                if (nqcVar.Q) {
                    f = 1.0f;
                }
                nqcVar.R = f;
                nqcVar.a(nqcVar.S, nqcVar.T);
                return;
            case 21:
                ((tqc) this.b).c.e();
                hl.L3(((tqc) this.b).a);
                if (((tqc) this.b).getParent() != null) {
                    WindowManager windowManager = (WindowManager) ((tqc) this.b).a.getSystemService("window");
                    ((tqc) this.b).setVisibility(8);
                    try {
                        windowManager.removeView((tqc) this.b);
                    } catch (Exception unused) {
                    }
                    OrientationHelper.cameraRotationDisabled = false;
                    return;
                }
                return;
            case 22:
                zqc zqcVar = (zqc) this.b;
                AnimatorSet animatorSet = zqcVar.R;
                zqcVar.K = false;
                zqcVar.U.e = false;
                if (zqcVar.V && animatorSet != null) {
                    animatorSet.cancel();
                    animatorSet.start();
                }
                zqcVar.c();
                return;
            case 23:
                ((hrc) this.b).e.setVisibility(8);
                return;
            case 24:
                ((dtc) this.b).f();
                return;
            case 25:
                zuc zucVar = (zuc) this.b;
                if (zucVar.S0 == animator) {
                    zucVar.S0 = null;
                    return;
                }
                return;
            case 26:
                xuc xucVar = (xuc) this.b;
                xucVar.n = false;
                xucVar.r = null;
                xucVar.c.setLayerType(0, null);
                return;
            case 27:
                fvc fvcVar = (fvc) this.b;
                fvcVar.O = 0.0f;
                fvcVar.P = 0.0f;
                fvcVar.c0 = null;
                return;
            case 28:
                ewc ewcVar = (ewc) this.b;
                ewcVar.J = null;
                ewcVar.j0 = 1.0f;
                ewcVar.i0 = 0.0f;
                ewcVar.h0 = 0.0f;
                ewcVar.b();
                return;
            default:
                sxc sxcVar = (sxc) this.b;
                EditTextBoldCursor editTextBoldCursor = sxcVar.b;
                if (sxcVar.s == animator) {
                    sxcVar.s = null;
                    View view = sxcVar.a;
                    if (sxcVar.E) {
                        i = 4;
                    } else {
                        i = 0;
                    }
                    view.setVisibility(i);
                    if (sxcVar.E) {
                        i2 = 0;
                    }
                    editTextBoldCursor.setVisibility(i2);
                    if (sxcVar.E && !sxcVar.F) {
                        editTextBoldCursor.requestFocus();
                        hl.F3(editTextBoldCursor);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
