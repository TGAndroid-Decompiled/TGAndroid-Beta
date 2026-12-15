package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.TextureView;
import java.util.ArrayList;
import org.telegram.ui.Components.UndoView;
public final class icb extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public icb(Object obj, byte b) {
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
                rcb rcbVar = (rcb) obj;
                rcb.G1(rcbVar, ((Float) rcbVar.y3.getAnimatedValue()).floatValue());
                rcbVar.y3 = null;
                return;
            case 1:
                qeb qebVar = (qeb) obj;
                qebVar.s1.setVisibility(8);
                qebVar.v1.setImageDrawable(null);
                return;
            case 2:
                int i = 0;
                while (true) {
                    p95[] p95VarArr = (p95[]) obj;
                    if (i < p95VarArr.length) {
                        p95 p95Var = p95VarArr[i];
                        if (p95Var != null) {
                            p95Var.c = false;
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            case 3:
                super.onAnimationEnd(animator);
                ((bfb) obj).I = null;
                return;
            case 4:
            default:
                super.onAnimationEnd(animator);
                return;
            case 5:
                ehb ehbVar = (ehb) obj;
                ehbVar.J = false;
                ehbVar.I = 0.0f;
                ehbVar.invalidate();
                ehbVar.requestLayout();
                ehbVar.L.requestLayout();
                return;
            case 6:
                ((vjb) obj).O = false;
                return;
            case 7:
                tjb tjbVar = (tjb) obj;
                tjbVar.setTranslationY(0.0f);
                tjbVar.d = null;
                return;
            case 8:
                ((lob) obj).e = false;
                return;
            case 9:
                ((vwb) obj).setVisibility(4);
                return;
            case 10:
                vyb vybVar = (vyb) obj;
                if (vybVar.G == animator) {
                    vybVar.G = null;
                    vybVar.x = null;
                    vybVar.E = -1;
                    vybVar.F = 1.0f;
                    vybVar.getTextView().setAlpha(1.0f);
                    vybVar.requestLayout();
                    vybVar.invalidate();
                    return;
                }
                return;
            case 11:
                y0c y0cVar = ((n0c) obj).a;
                if (!y0cVar.r1.a()) {
                    y0cVar.T1.setVisibility(8);
                    return;
                }
                return;
            case 12:
                super.onAnimationEnd(animator);
                qo3 qo3Var = (qo3) ((jb) obj).b;
                ((a1c) qo3Var.b).getTransitionParams().e();
                ((a1c) qo3Var.b).getTransitionParams().h = false;
                ((a1c) qo3Var.b).getTransitionParams().L1 = 1.0f;
                return;
            case 13:
                ((v7c) obj).setVisibility(8);
                return;
            case 14:
                super.onAnimationEnd(animator);
                ((f8c) obj).d = null;
                return;
            case 15:
                super.onAnimationEnd(animator);
                ((z9c) obj).setScrollEnabled(true);
                return;
            case 16:
                ls1 ls1Var = ((obc) obj).f;
                ls1Var.setScaleX(1.0f);
                ls1Var.setScaleY(1.0f);
                ls1Var.invalidate();
                return;
            case 17:
                sbc sbcVar = (sbc) obj;
                sbcVar.M = 1.0f;
                sbcVar.h.invalidate();
                return;
            case 18:
                ((tcc) obj).P = null;
                return;
            case 19:
                ((mgc) obj).M = null;
                return;
            case 20:
                UndoView undoView = (UndoView) obj;
                undoView.setVisibility(4);
                undoView.setScaleX(1.0f);
                undoView.setScaleY(1.0f);
                undoView.setAlpha(1.0f);
                return;
            case 21:
                skc skcVar = (skc) obj;
                if (skcVar.a.getTag() == null) {
                    skcVar.a.setVisibility(4);
                    return;
                }
                return;
            case 22:
                super.onAnimationEnd(animator);
                dmc dmcVar = (dmc) obj;
                dmcVar.b = 0.0f;
                dmcVar.setTranslationY(0.0f);
                dmcVar.a = null;
                return;
            case 23:
                lmc lmcVar = (lmc) obj;
                lmcVar.d = null;
                lmcVar.a = null;
                lmcVar.b = false;
                lmcVar.f.c.setAllowDrawCursor(true);
                return;
            case 24:
                kqc kqcVar = (kqc) ((un2) obj).b;
                kqcVar.G = true;
                kqcVar.invalidate();
                return;
            case 25:
                etc etcVar = (etc) obj;
                etcVar.K = false;
                etcVar.setEnabled(true);
                dtc dtcVar = etcVar.E;
                if (dtcVar != null) {
                    dtcVar.a(1.0f);
                }
                etcVar.invalidate();
                return;
            case 26:
                utc utcVar = (utc) obj;
                utcVar.i = false;
                utcVar.l.setAlpha(35);
                utcVar.k.setAlpha(102);
                utcVar.j.setAlpha(35);
                utcVar.c();
                return;
            case 27:
                guc gucVar = ((euc) obj).c;
                gucVar.P = false;
                gucVar.requestLayout();
                return;
            case 28:
                twc twcVar = (twc) obj;
                twcVar.O = 0.0f;
                twcVar.P = 0.0f;
                swc swcVar = twcVar.d;
                swcVar.setScaleX(twcVar.U);
                swcVar.setScaleY(twcVar.U);
                TextureView textureView = twcVar.e;
                if (textureView != null) {
                    textureView.setScaleX(twcVar.V);
                    textureView.setScaleY(twcVar.V);
                }
                twcVar.setTranslationY(0.0f);
                twcVar.setTranslationX(0.0f);
                twcVar.a0 = twcVar.W;
                twcVar.c0 = null;
                return;
            case 29:
                wwc wwcVar = (wwc) obj;
                if (wwcVar.Q) {
                    f = 1.0f;
                }
                wwcVar.R = f;
                wwcVar.a(wwcVar.S, wwcVar.T);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 4:
                super.onAnimationStart(animator);
                nn9 nn9Var = (nn9) this.b;
                eb9 eb9Var = ((fgb) ((ArrayList) nn9Var.d).get(nn9Var.c)).c;
                eb9Var.M = 2;
                eb9Var.start();
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
