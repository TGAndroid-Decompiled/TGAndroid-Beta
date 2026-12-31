package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Stack;
import org.telegram.ui.Components.UndoView;
public final class msa extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public msa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ssa ssaVar = (ssa) obj;
                Stack stack = ssaVar.c;
                Iterator it = ssaVar.h.iterator();
                while (it.hasNext()) {
                    osa osaVar = (osa) it.next();
                    if (stack.size() < ssaVar.d) {
                        stack.push(osaVar);
                    }
                    it.remove();
                }
                Runnable runnable = ssaVar.q;
                if (runnable != null) {
                    runnable.run();
                    ssaVar.q = null;
                }
                ssaVar.r = null;
                ssaVar.invalidateSelf();
                return;
            case 1:
                uwa uwaVar = (uwa) obj;
                uwaVar.I = 1.0f;
                uwaVar.J = -1;
                twa twaVar = uwaVar.L;
                if (twaVar != null && (z = twaVar.l) && z) {
                    twaVar.l = false;
                    twaVar.b();
                }
                uwaVar.K = null;
                return;
            case 2:
                zg2 zg2Var = ((b2b) obj).c;
                zg2Var.setScaleX(1.0f);
                zg2Var.setScaleY(1.0f);
                return;
            case 3:
                ((t4b) obj).e0.setVisibility(8);
                return;
            case 4:
                l5b l5bVar = (l5b) obj;
                l5b.I1(l5bVar, ((Float) l5bVar.A3.getAnimatedValue()).floatValue());
                l5bVar.A3 = null;
                return;
            case 5:
                l7b l7bVar = (l7b) obj;
                l7bVar.v1.setVisibility(8);
                l7bVar.y1.setImageDrawable(null);
                return;
            case 6:
                int i = 0;
                while (true) {
                    k85[] k85VarArr = (k85[]) obj;
                    if (i < k85VarArr.length) {
                        k85 k85Var = k85VarArr[i];
                        if (k85Var != null) {
                            k85Var.c = false;
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            case 7:
                super.onAnimationEnd(animator);
                ((s7b) obj).L = null;
                return;
            case 8:
            default:
                super.onAnimationEnd(animator);
                return;
            case 9:
                u9b u9bVar = (u9b) obj;
                u9bVar.M = false;
                u9bVar.L = 0.0f;
                u9bVar.invalidate();
                u9bVar.requestLayout();
                u9bVar.O.requestLayout();
                return;
            case 10:
                ((ncb) obj).R = false;
                return;
            case 11:
                lcb lcbVar = (lcb) obj;
                lcbVar.setTranslationY(0.0f);
                lcbVar.d = null;
                return;
            case 12:
                ((jhb) obj).e = false;
                return;
            case 13:
                ((ote) obj).setVisibility(4);
                return;
            case 14:
                qve qveVar = (qve) obj;
                if (qveVar.J == animator) {
                    qveVar.J = null;
                    qveVar.x = null;
                    qveVar.H = -1;
                    qveVar.I = 1.0f;
                    qveVar.getTextView().setAlpha(1.0f);
                    qveVar.requestLayout();
                    qveVar.invalidate();
                    return;
                }
                return;
            case 15:
                kxe kxeVar = (kxe) ((po8) obj).b;
                if (!kxeVar.u1.a()) {
                    kxeVar.W1.setVisibility(8);
                    return;
                }
                return;
            case 16:
                super.onAnimationEnd(animator);
                nn3 nn3Var = (nn3) ((jb) obj).b;
                ((mxe) nn3Var.b).getTransitionParams().e();
                ((mxe) nn3Var.b).getTransitionParams().h = false;
                ((mxe) nn3Var.b).getTransitionParams().N1 = 1.0f;
                return;
            case 17:
                ((k4f) obj).setVisibility(8);
                return;
            case 18:
                super.onAnimationEnd(animator);
                ((w4f) obj).d = null;
                return;
            case 19:
                super.onAnimationEnd(animator);
                ((c6f) obj).setScrollEnabled(true);
                return;
            case 20:
                bd bdVar = ((u7f) obj).f;
                bdVar.setScaleX(1.0f);
                bdVar.setScaleY(1.0f);
                bdVar.invalidate();
                return;
            case 21:
                y7f y7fVar = (y7f) obj;
                y7fVar.P = 1.0f;
                y7fVar.h.invalidate();
                return;
            case 22:
                ((b9f) obj).S = null;
                return;
            case 23:
                ((edf) obj).P = null;
                return;
            case 24:
                UndoView undoView = (UndoView) obj;
                undoView.setVisibility(4);
                undoView.setScaleX(1.0f);
                undoView.setScaleY(1.0f);
                undoView.setAlpha(1.0f);
                return;
            case 25:
                lhf lhfVar = (lhf) obj;
                if (lhfVar.a.getTag() == null) {
                    lhfVar.a.setVisibility(4);
                    return;
                }
                return;
            case 26:
                super.onAnimationEnd(animator);
                djf djfVar = (djf) obj;
                djfVar.b = 0.0f;
                djfVar.setTranslationY(0.0f);
                djfVar.a = null;
                return;
            case 27:
                kjf kjfVar = (kjf) obj;
                kjfVar.d = null;
                kjfVar.a = null;
                kjfVar.b = false;
                kjfVar.f.c.setAllowDrawCursor(true);
                return;
            case 28:
                sof sofVar = (sof) ((bx) obj).b;
                sofVar.N = true;
                sofVar.invalidate();
                return;
            case 29:
                trf trfVar = (trf) obj;
                trfVar.N = false;
                trfVar.setEnabled(true);
                srf srfVar = trfVar.H;
                if (srfVar != null) {
                    srfVar.a(1.0f);
                }
                trfVar.invalidate();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 8:
                super.onAnimationStart(animator);
                zi9 zi9Var = (zi9) this.b;
                a79 a79Var = ((w8b) ((ArrayList) zi9Var.d).get(zi9Var.c)).c;
                a79Var.P = 2;
                a79Var.start();
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
