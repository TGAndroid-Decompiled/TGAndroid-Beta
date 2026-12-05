package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.TextureView;
import android.view.WindowManager;
import java.util.ArrayList;
import org.telegram.messenger.voip.OrientationHelper;
import org.telegram.ui.Components.UndoView;
public final class kcb extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public kcb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f = 0.0f;
        switch (this.a) {
            case 0:
                super.onAnimationEnd(animator);
                ((lcb) this.b).I = null;
                return;
            case 1:
            default:
                super.onAnimationEnd(animator);
                return;
            case 2:
                peb pebVar = (peb) this.b;
                pebVar.J = false;
                pebVar.I = 0.0f;
                pebVar.invalidate();
                pebVar.requestLayout();
                pebVar.L.requestLayout();
                return;
            case 3:
                ((ahb) this.b).O = false;
                return;
            case 4:
                ygb ygbVar = (ygb) this.b;
                ygbVar.setTranslationY(0.0f);
                ygbVar.d = null;
                return;
            case 5:
                ((qlb) this.b).e = false;
                return;
            case 6:
                ((aub) this.b).setVisibility(4);
                return;
            case 7:
                cyb cybVar = ((rxb) this.b).a;
                if (!cybVar.r1.b()) {
                    cybVar.T1.setVisibility(8);
                    return;
                }
                return;
            case 8:
                super.onAnimationEnd(animator);
                vn3 vn3Var = (vn3) ((gb) this.b).b;
                ((eyb) vn3Var.b).getTransitionParams().e();
                ((eyb) vn3Var.b).getTransitionParams().h = false;
                ((eyb) vn3Var.b).getTransitionParams().L1 = 1.0f;
                return;
            case 9:
                ((y4c) this.b).setVisibility(8);
                return;
            case 10:
                super.onAnimationEnd(animator);
                ((i5c) this.b).d = null;
                return;
            case 11:
                super.onAnimationEnd(animator);
                ((d7c) this.b).setScrollEnabled(true);
                return;
            case 12:
                xo4 xo4Var = ((s8c) this.b).f;
                xo4Var.setScaleX(1.0f);
                xo4Var.setScaleY(1.0f);
                xo4Var.invalidate();
                return;
            case 13:
                w8c w8cVar = (w8c) this.b;
                w8cVar.M = 1.0f;
                w8cVar.h.invalidate();
                return;
            case 14:
                ((x9c) this.b).P = null;
                return;
            case 15:
                ((qdc) this.b).M = null;
                return;
            case 16:
                efc efcVar = ((dfc) this.b).d;
                if (animator.equals(efcVar.L)) {
                    efcVar.L = null;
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
                zhc zhcVar = (zhc) this.b;
                if (zhcVar.a.getTag() == null) {
                    zhcVar.a.setVisibility(4);
                    return;
                }
                return;
            case 19:
                super.onAnimationEnd(animator);
                ljc ljcVar = (ljc) this.b;
                ljcVar.b = 0.0f;
                ljcVar.setTranslationY(0.0f);
                ljcVar.a = null;
                return;
            case 20:
                sjc sjcVar = (sjc) this.b;
                sjcVar.d = null;
                sjcVar.a = null;
                sjcVar.b = false;
                sjcVar.f.c.setAllowDrawCursor(true);
                return;
            case 21:
                qnc qncVar = (qnc) ((zm2) this.b).b;
                qncVar.G = true;
                qncVar.invalidate();
                return;
            case 22:
                lqc lqcVar = (lqc) this.b;
                lqcVar.K = false;
                lqcVar.setEnabled(true);
                kqc kqcVar = lqcVar.E;
                if (kqcVar != null) {
                    kqcVar.a(1.0f);
                }
                lqcVar.invalidate();
                return;
            case 23:
                brc brcVar = (brc) this.b;
                brcVar.i = false;
                brcVar.l.setAlpha(35);
                brcVar.k.setAlpha(102);
                brcVar.j.setAlpha(35);
                brcVar.c();
                return;
            case 24:
                mrc mrcVar = ((krc) this.b).c;
                mrcVar.P = false;
                mrcVar.requestLayout();
                return;
            case 25:
                ztc ztcVar = (ztc) this.b;
                ztcVar.O = 0.0f;
                ztcVar.P = 0.0f;
                ytc ytcVar = ztcVar.d;
                ytcVar.setScaleX(ztcVar.U);
                ytcVar.setScaleY(ztcVar.U);
                TextureView textureView = ztcVar.e;
                if (textureView != null) {
                    textureView.setScaleX(ztcVar.V);
                    textureView.setScaleY(ztcVar.V);
                }
                ztcVar.setTranslationY(0.0f);
                ztcVar.setTranslationX(0.0f);
                ztcVar.a0 = ztcVar.W;
                ztcVar.c0 = null;
                return;
            case 26:
                cuc cucVar = (cuc) this.b;
                if (cucVar.Q) {
                    f = 1.0f;
                }
                cucVar.R = f;
                cucVar.a(cucVar.S, cucVar.T);
                return;
            case 27:
                ((iuc) this.b).c.e();
                pl.M3(((iuc) this.b).a);
                if (((iuc) this.b).getParent() != null) {
                    WindowManager windowManager = (WindowManager) ((iuc) this.b).a.getSystemService("window");
                    ((iuc) this.b).setVisibility(8);
                    try {
                        windowManager.removeView((iuc) this.b);
                    } catch (Exception unused) {
                    }
                    OrientationHelper.cameraRotationDisabled = false;
                    return;
                }
                return;
            case 28:
                ouc oucVar = (ouc) this.b;
                AnimatorSet animatorSet = oucVar.R;
                oucVar.K = false;
                oucVar.U.e = false;
                if (oucVar.V && animatorSet != null) {
                    animatorSet.cancel();
                    animatorSet.start();
                }
                oucVar.c();
                return;
            case 29:
                ((wuc) this.b).e.setVisibility(8);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                super.onAnimationStart(animator);
                il9 il9Var = (il9) this.b;
                u89 u89Var = ((pdb) ((ArrayList) il9Var.d).get(il9Var.c)).c;
                u89Var.M = 2;
                u89Var.start();
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
