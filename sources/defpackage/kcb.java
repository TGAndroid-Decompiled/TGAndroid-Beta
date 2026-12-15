package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.TextureView;
import java.util.ArrayList;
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
        byte b = this.a;
        float f = 0.0f;
        Object obj = this.b;
        switch (b) {
            case 0:
                tcb tcbVar = (tcb) obj;
                tcb.G1(tcbVar, ((Float) tcbVar.y3.getAnimatedValue()).floatValue());
                tcbVar.y3 = null;
                return;
            case 1:
                seb sebVar = (seb) obj;
                sebVar.s1.setVisibility(8);
                sebVar.v1.setImageDrawable(null);
                return;
            case 2:
                int i = 0;
                while (true) {
                    r95[] r95VarArr = (r95[]) obj;
                    if (i < r95VarArr.length) {
                        r95 r95Var = r95VarArr[i];
                        if (r95Var != null) {
                            r95Var.c = false;
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            case 3:
                super.onAnimationEnd(animator);
                ((dfb) obj).I = null;
                return;
            case 4:
            default:
                super.onAnimationEnd(animator);
                return;
            case 5:
                ghb ghbVar = (ghb) obj;
                ghbVar.J = false;
                ghbVar.I = 0.0f;
                ghbVar.invalidate();
                ghbVar.requestLayout();
                ghbVar.L.requestLayout();
                return;
            case 6:
                ((xjb) obj).O = false;
                return;
            case 7:
                vjb vjbVar = (vjb) obj;
                vjbVar.setTranslationY(0.0f);
                vjbVar.d = null;
                return;
            case 8:
                ((nob) obj).e = false;
                return;
            case 9:
                ((xwb) obj).setVisibility(4);
                return;
            case 10:
                xyb xybVar = (xyb) obj;
                if (xybVar.G == animator) {
                    xybVar.G = null;
                    xybVar.x = null;
                    xybVar.E = -1;
                    xybVar.F = 1.0f;
                    xybVar.getTextView().setAlpha(1.0f);
                    xybVar.requestLayout();
                    xybVar.invalidate();
                    return;
                }
                return;
            case 11:
                a1c a1cVar = ((p0c) obj).a;
                if (!a1cVar.r1.a()) {
                    a1cVar.T1.setVisibility(8);
                    return;
                }
                return;
            case 12:
                super.onAnimationEnd(animator);
                qo3 qo3Var = (qo3) ((jb) obj).b;
                ((c1c) qo3Var.b).getTransitionParams().e();
                ((c1c) qo3Var.b).getTransitionParams().h = false;
                ((c1c) qo3Var.b).getTransitionParams().L1 = 1.0f;
                return;
            case 13:
                ((x7c) obj).setVisibility(8);
                return;
            case 14:
                super.onAnimationEnd(animator);
                ((h8c) obj).d = null;
                return;
            case 15:
                super.onAnimationEnd(animator);
                ((bac) obj).setScrollEnabled(true);
                return;
            case 16:
                ls1 ls1Var = ((qbc) obj).f;
                ls1Var.setScaleX(1.0f);
                ls1Var.setScaleY(1.0f);
                ls1Var.invalidate();
                return;
            case 17:
                ubc ubcVar = (ubc) obj;
                ubcVar.M = 1.0f;
                ubcVar.h.invalidate();
                return;
            case 18:
                ((vcc) obj).P = null;
                return;
            case 19:
                ((ogc) obj).M = null;
                return;
            case 20:
                UndoView undoView = (UndoView) obj;
                undoView.setVisibility(4);
                undoView.setScaleX(1.0f);
                undoView.setScaleY(1.0f);
                undoView.setAlpha(1.0f);
                return;
            case 21:
                ukc ukcVar = (ukc) obj;
                if (ukcVar.a.getTag() == null) {
                    ukcVar.a.setVisibility(4);
                    return;
                }
                return;
            case 22:
                super.onAnimationEnd(animator);
                gmc gmcVar = (gmc) obj;
                gmcVar.b = 0.0f;
                gmcVar.setTranslationY(0.0f);
                gmcVar.a = null;
                return;
            case 23:
                omc omcVar = (omc) obj;
                omcVar.d = null;
                omcVar.a = null;
                omcVar.b = false;
                omcVar.f.c.setAllowDrawCursor(true);
                return;
            case 24:
                mqc mqcVar = (mqc) ((un2) obj).b;
                mqcVar.G = true;
                mqcVar.invalidate();
                return;
            case 25:
                gtc gtcVar = (gtc) obj;
                gtcVar.K = false;
                gtcVar.setEnabled(true);
                ftc ftcVar = gtcVar.E;
                if (ftcVar != null) {
                    ftcVar.a(1.0f);
                }
                gtcVar.invalidate();
                return;
            case 26:
                wtc wtcVar = (wtc) obj;
                wtcVar.i = false;
                wtcVar.l.setAlpha(35);
                wtcVar.k.setAlpha(102);
                wtcVar.j.setAlpha(35);
                wtcVar.c();
                return;
            case 27:
                iuc iucVar = ((guc) obj).c;
                iucVar.P = false;
                iucVar.requestLayout();
                return;
            case 28:
                vwc vwcVar = (vwc) obj;
                vwcVar.O = 0.0f;
                vwcVar.P = 0.0f;
                uwc uwcVar = vwcVar.d;
                uwcVar.setScaleX(vwcVar.U);
                uwcVar.setScaleY(vwcVar.U);
                TextureView textureView = vwcVar.e;
                if (textureView != null) {
                    textureView.setScaleX(vwcVar.V);
                    textureView.setScaleY(vwcVar.V);
                }
                vwcVar.setTranslationY(0.0f);
                vwcVar.setTranslationX(0.0f);
                vwcVar.a0 = vwcVar.W;
                vwcVar.c0 = null;
                return;
            case 29:
                ywc ywcVar = (ywc) obj;
                if (ywcVar.Q) {
                    f = 1.0f;
                }
                ywcVar.R = f;
                ywcVar.a(ywcVar.S, ywcVar.T);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 4:
                super.onAnimationStart(animator);
                pn9 pn9Var = (pn9) this.b;
                gb9 gb9Var = ((hgb) ((ArrayList) pn9Var.d).get(pn9Var.c)).c;
                gb9Var.M = 2;
                gb9Var.start();
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
