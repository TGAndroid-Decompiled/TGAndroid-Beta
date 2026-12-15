package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.TextureView;
import java.util.ArrayList;
import org.telegram.ui.Components.UndoView;
public final class ecb extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public ecb(Object obj, byte b) {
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
                ncb ncbVar = (ncb) obj;
                ncb.G1(ncbVar, ((Float) ncbVar.y3.getAnimatedValue()).floatValue());
                ncbVar.y3 = null;
                return;
            case 1:
                meb mebVar = (meb) obj;
                mebVar.s1.setVisibility(8);
                mebVar.v1.setImageDrawable(null);
                return;
            case 2:
                int i = 0;
                while (true) {
                    m95[] m95VarArr = (m95[]) obj;
                    if (i < m95VarArr.length) {
                        m95 m95Var = m95VarArr[i];
                        if (m95Var != null) {
                            m95Var.c = false;
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            case 3:
                super.onAnimationEnd(animator);
                ((web) obj).I = null;
                return;
            case 4:
            default:
                super.onAnimationEnd(animator);
                return;
            case 5:
                ahb ahbVar = (ahb) obj;
                ahbVar.J = false;
                ahbVar.I = 0.0f;
                ahbVar.invalidate();
                ahbVar.requestLayout();
                ahbVar.L.requestLayout();
                return;
            case 6:
                ((ljb) obj).O = false;
                return;
            case 7:
                jjb jjbVar = (jjb) obj;
                jjbVar.setTranslationY(0.0f);
                jjbVar.d = null;
                return;
            case 8:
                ((bob) obj).e = false;
                return;
            case 9:
                ((mwb) obj).setVisibility(4);
                return;
            case 10:
                myb mybVar = (myb) obj;
                if (mybVar.G == animator) {
                    mybVar.G = null;
                    mybVar.x = null;
                    mybVar.E = -1;
                    mybVar.F = 1.0f;
                    mybVar.getTextView().setAlpha(1.0f);
                    mybVar.requestLayout();
                    mybVar.invalidate();
                    return;
                }
                return;
            case 11:
                p0c p0cVar = ((e0c) obj).a;
                if (!p0cVar.r1.a()) {
                    p0cVar.T1.setVisibility(8);
                    return;
                }
                return;
            case 12:
                super.onAnimationEnd(animator);
                qo3 qo3Var = (qo3) ((jb) obj).b;
                ((r0c) qo3Var.b).getTransitionParams().e();
                ((r0c) qo3Var.b).getTransitionParams().h = false;
                ((r0c) qo3Var.b).getTransitionParams().L1 = 1.0f;
                return;
            case 13:
                ((m7c) obj).setVisibility(8);
                return;
            case 14:
                super.onAnimationEnd(animator);
                ((w7c) obj).d = null;
                return;
            case 15:
                super.onAnimationEnd(animator);
                ((q9c) obj).setScrollEnabled(true);
                return;
            case 16:
                ls1 ls1Var = ((fbc) obj).f;
                ls1Var.setScaleX(1.0f);
                ls1Var.setScaleY(1.0f);
                ls1Var.invalidate();
                return;
            case 17:
                jbc jbcVar = (jbc) obj;
                jbcVar.M = 1.0f;
                jbcVar.h.invalidate();
                return;
            case 18:
                ((kcc) obj).P = null;
                return;
            case 19:
                ((dgc) obj).M = null;
                return;
            case 20:
                UndoView undoView = (UndoView) obj;
                undoView.setVisibility(4);
                undoView.setScaleX(1.0f);
                undoView.setScaleY(1.0f);
                undoView.setAlpha(1.0f);
                return;
            case 21:
                jkc jkcVar = (jkc) obj;
                if (jkcVar.a.getTag() == null) {
                    jkcVar.a.setVisibility(4);
                    return;
                }
                return;
            case 22:
                super.onAnimationEnd(animator);
                ulc ulcVar = (ulc) obj;
                ulcVar.b = 0.0f;
                ulcVar.setTranslationY(0.0f);
                ulcVar.a = null;
                return;
            case 23:
                cmc cmcVar = (cmc) obj;
                cmcVar.d = null;
                cmcVar.a = null;
                cmcVar.b = false;
                cmcVar.f.c.setAllowDrawCursor(true);
                return;
            case 24:
                aqc aqcVar = (aqc) ((un2) obj).b;
                aqcVar.G = true;
                aqcVar.invalidate();
                return;
            case 25:
                usc uscVar = (usc) obj;
                uscVar.K = false;
                uscVar.setEnabled(true);
                tsc tscVar = uscVar.E;
                if (tscVar != null) {
                    tscVar.a(1.0f);
                }
                uscVar.invalidate();
                return;
            case 26:
                ktc ktcVar = (ktc) obj;
                ktcVar.i = false;
                ktcVar.l.setAlpha(35);
                ktcVar.k.setAlpha(102);
                ktcVar.j.setAlpha(35);
                ktcVar.c();
                return;
            case 27:
                wtc wtcVar = ((utc) obj).c;
                wtcVar.P = false;
                wtcVar.requestLayout();
                return;
            case 28:
                iwc iwcVar = (iwc) obj;
                iwcVar.O = 0.0f;
                iwcVar.P = 0.0f;
                hwc hwcVar = iwcVar.d;
                hwcVar.setScaleX(iwcVar.U);
                hwcVar.setScaleY(iwcVar.U);
                TextureView textureView = iwcVar.e;
                if (textureView != null) {
                    textureView.setScaleX(iwcVar.V);
                    textureView.setScaleY(iwcVar.V);
                }
                iwcVar.setTranslationY(0.0f);
                iwcVar.setTranslationX(0.0f);
                iwcVar.a0 = iwcVar.W;
                iwcVar.c0 = null;
                return;
            case 29:
                lwc lwcVar = (lwc) obj;
                if (lwcVar.Q) {
                    f = 1.0f;
                }
                lwcVar.R = f;
                lwcVar.a(lwcVar.S, lwcVar.T);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 4:
                super.onAnimationStart(animator);
                jn9 jn9Var = (jn9) this.b;
                ab9 ab9Var = ((bgb) ((ArrayList) jn9Var.d).get(jn9Var.c)).c;
                ab9Var.M = 2;
                ab9Var.start();
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
