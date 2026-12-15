package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.TextureView;
import java.util.ArrayList;
import org.telegram.ui.Components.UndoView;
public final class hcb extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public hcb(Object obj, byte b) {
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
                qcb qcbVar = (qcb) obj;
                qcb.G1(qcbVar, ((Float) qcbVar.y3.getAnimatedValue()).floatValue());
                qcbVar.y3 = null;
                return;
            case 1:
                peb pebVar = (peb) obj;
                pebVar.s1.setVisibility(8);
                pebVar.v1.setImageDrawable(null);
                return;
            case 2:
                int i = 0;
                while (true) {
                    o95[] o95VarArr = (o95[]) obj;
                    if (i < o95VarArr.length) {
                        o95 o95Var = o95VarArr[i];
                        if (o95Var != null) {
                            o95Var.c = false;
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            case 3:
                super.onAnimationEnd(animator);
                ((afb) obj).I = null;
                return;
            case 4:
            default:
                super.onAnimationEnd(animator);
                return;
            case 5:
                dhb dhbVar = (dhb) obj;
                dhbVar.J = false;
                dhbVar.I = 0.0f;
                dhbVar.invalidate();
                dhbVar.requestLayout();
                dhbVar.L.requestLayout();
                return;
            case 6:
                ((sjb) obj).O = false;
                return;
            case 7:
                qjb qjbVar = (qjb) obj;
                qjbVar.setTranslationY(0.0f);
                qjbVar.d = null;
                return;
            case 8:
                ((iob) obj).e = false;
                return;
            case 9:
                ((twb) obj).setVisibility(4);
                return;
            case 10:
                tyb tybVar = (tyb) obj;
                if (tybVar.G == animator) {
                    tybVar.G = null;
                    tybVar.x = null;
                    tybVar.E = -1;
                    tybVar.F = 1.0f;
                    tybVar.getTextView().setAlpha(1.0f);
                    tybVar.requestLayout();
                    tybVar.invalidate();
                    return;
                }
                return;
            case 11:
                w0c w0cVar = ((l0c) obj).a;
                if (!w0cVar.r1.a()) {
                    w0cVar.T1.setVisibility(8);
                    return;
                }
                return;
            case 12:
                super.onAnimationEnd(animator);
                qo3 qo3Var = (qo3) ((jb) obj).b;
                ((y0c) qo3Var.b).getTransitionParams().e();
                ((y0c) qo3Var.b).getTransitionParams().h = false;
                ((y0c) qo3Var.b).getTransitionParams().L1 = 1.0f;
                return;
            case 13:
                ((t7c) obj).setVisibility(8);
                return;
            case 14:
                super.onAnimationEnd(animator);
                ((d8c) obj).d = null;
                return;
            case 15:
                super.onAnimationEnd(animator);
                ((x9c) obj).setScrollEnabled(true);
                return;
            case 16:
                ls1 ls1Var = ((mbc) obj).f;
                ls1Var.setScaleX(1.0f);
                ls1Var.setScaleY(1.0f);
                ls1Var.invalidate();
                return;
            case 17:
                qbc qbcVar = (qbc) obj;
                qbcVar.M = 1.0f;
                qbcVar.h.invalidate();
                return;
            case 18:
                ((rcc) obj).P = null;
                return;
            case 19:
                ((kgc) obj).M = null;
                return;
            case 20:
                UndoView undoView = (UndoView) obj;
                undoView.setVisibility(4);
                undoView.setScaleX(1.0f);
                undoView.setScaleY(1.0f);
                undoView.setAlpha(1.0f);
                return;
            case 21:
                qkc qkcVar = (qkc) obj;
                if (qkcVar.a.getTag() == null) {
                    qkcVar.a.setVisibility(4);
                    return;
                }
                return;
            case 22:
                super.onAnimationEnd(animator);
                bmc bmcVar = (bmc) obj;
                bmcVar.b = 0.0f;
                bmcVar.setTranslationY(0.0f);
                bmcVar.a = null;
                return;
            case 23:
                jmc jmcVar = (jmc) obj;
                jmcVar.d = null;
                jmcVar.a = null;
                jmcVar.b = false;
                jmcVar.f.c.setAllowDrawCursor(true);
                return;
            case 24:
                iqc iqcVar = (iqc) ((un2) obj).b;
                iqcVar.G = true;
                iqcVar.invalidate();
                return;
            case 25:
                ctc ctcVar = (ctc) obj;
                ctcVar.K = false;
                ctcVar.setEnabled(true);
                btc btcVar = ctcVar.E;
                if (btcVar != null) {
                    btcVar.a(1.0f);
                }
                ctcVar.invalidate();
                return;
            case 26:
                stc stcVar = (stc) obj;
                stcVar.i = false;
                stcVar.l.setAlpha(35);
                stcVar.k.setAlpha(102);
                stcVar.j.setAlpha(35);
                stcVar.c();
                return;
            case 27:
                euc eucVar = ((cuc) obj).c;
                eucVar.P = false;
                eucVar.requestLayout();
                return;
            case 28:
                qwc qwcVar = (qwc) obj;
                qwcVar.O = 0.0f;
                qwcVar.P = 0.0f;
                pwc pwcVar = qwcVar.d;
                pwcVar.setScaleX(qwcVar.U);
                pwcVar.setScaleY(qwcVar.U);
                TextureView textureView = qwcVar.e;
                if (textureView != null) {
                    textureView.setScaleX(qwcVar.V);
                    textureView.setScaleY(qwcVar.V);
                }
                qwcVar.setTranslationY(0.0f);
                qwcVar.setTranslationX(0.0f);
                qwcVar.a0 = qwcVar.W;
                qwcVar.c0 = null;
                return;
            case 29:
                twc twcVar = (twc) obj;
                if (twcVar.Q) {
                    f = 1.0f;
                }
                twcVar.R = f;
                twcVar.a(twcVar.S, twcVar.T);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 4:
                super.onAnimationStart(animator);
                mn9 mn9Var = (mn9) this.b;
                db9 db9Var = ((egb) ((ArrayList) mn9Var.d).get(mn9Var.c)).c;
                db9Var.M = 2;
                db9Var.start();
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
