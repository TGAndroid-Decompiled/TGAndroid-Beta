package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Stack;
import org.telegram.ui.Components.UndoView;
public final class eza extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public eza(Object obj, byte b) {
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
                kza kzaVar = (kza) obj;
                Stack stack = kzaVar.c;
                Iterator it = kzaVar.h.iterator();
                while (it.hasNext()) {
                    gza gzaVar = (gza) it.next();
                    if (stack.size() < kzaVar.d) {
                        stack.push(gzaVar);
                    }
                    it.remove();
                }
                Runnable runnable = kzaVar.q;
                if (runnable != null) {
                    runnable.run();
                    kzaVar.q = null;
                }
                kzaVar.r = null;
                kzaVar.invalidateSelf();
                return;
            case 1:
                o3b o3bVar = (o3b) obj;
                o3bVar.I = 1.0f;
                o3bVar.J = -1;
                n3b n3bVar = o3bVar.L;
                if (n3bVar != null && (z = n3bVar.l) && z) {
                    n3bVar.l = false;
                    n3bVar.b();
                }
                o3bVar.K = null;
                return;
            case 2:
                mi2 mi2Var = ((z8b) obj).c;
                mi2Var.setScaleX(1.0f);
                mi2Var.setScaleY(1.0f);
                return;
            case 3:
                ((sbb) obj).e0.setVisibility(8);
                return;
            case 4:
                mcb mcbVar = (mcb) obj;
                mcb.I1(mcbVar, ((Float) mcbVar.A3.getAnimatedValue()).floatValue());
                mcbVar.A3 = null;
                return;
            case 5:
                meb mebVar = (meb) obj;
                mebVar.v1.setVisibility(8);
                mebVar.y1.setImageDrawable(null);
                return;
            case 6:
                int i = 0;
                while (true) {
                    eb5[] eb5VarArr = (eb5[]) obj;
                    if (i < eb5VarArr.length) {
                        eb5 eb5Var = eb5VarArr[i];
                        if (eb5Var != null) {
                            eb5Var.c = false;
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            case 7:
                super.onAnimationEnd(animator);
                ((veb) obj).L = null;
                return;
            case 8:
            default:
                super.onAnimationEnd(animator);
                return;
            case 9:
                ygb ygbVar = (ygb) obj;
                ygbVar.M = false;
                ygbVar.L = 0.0f;
                ygbVar.invalidate();
                ygbVar.requestLayout();
                ygbVar.O.requestLayout();
                return;
            case 10:
                ((sjb) obj).R = false;
                return;
            case 11:
                qjb qjbVar = (qjb) obj;
                qjbVar.setTranslationY(0.0f);
                qjbVar.d = null;
                return;
            case 12:
                ((uob) obj).e = false;
                return;
            case 13:
                ((mke) obj).setVisibility(4);
                return;
            case 14:
                pme pmeVar = (pme) obj;
                if (pmeVar.J == animator) {
                    pmeVar.J = null;
                    pmeVar.x = null;
                    pmeVar.H = -1;
                    pmeVar.I = 1.0f;
                    pmeVar.getTextView().setAlpha(1.0f);
                    pmeVar.requestLayout();
                    pmeVar.invalidate();
                    return;
                }
                return;
            case 15:
                ooe ooeVar = (ooe) ((sv8) obj).b;
                if (!ooeVar.u1.a()) {
                    ooeVar.W1.setVisibility(8);
                    return;
                }
                return;
            case 16:
                super.onAnimationEnd(animator);
                dp3 dp3Var = (dp3) ((hb) obj).b;
                ((qoe) dp3Var.b).getTransitionParams().e();
                ((qoe) dp3Var.b).getTransitionParams().h = false;
                ((qoe) dp3Var.b).getTransitionParams().N1 = 1.0f;
                return;
            case 17:
                ((ove) obj).setVisibility(8);
                return;
            case 18:
                super.onAnimationEnd(animator);
                ((awe) obj).d = null;
                return;
            case 19:
                super.onAnimationEnd(animator);
                ((vxe) obj).setScrollEnabled(true);
                return;
            case 20:
                zc zcVar = ((mze) obj).f;
                zcVar.setScaleX(1.0f);
                zcVar.setScaleY(1.0f);
                zcVar.invalidate();
                return;
            case 21:
                qze qzeVar = (qze) obj;
                qzeVar.P = 1.0f;
                qzeVar.h.invalidate();
                return;
            case 22:
                ((r0f) obj).S = null;
                return;
            case 23:
                ((y4f) obj).P = null;
                return;
            case 24:
                UndoView undoView = (UndoView) obj;
                undoView.setVisibility(4);
                undoView.setScaleX(1.0f);
                undoView.setScaleY(1.0f);
                undoView.setAlpha(1.0f);
                return;
            case 25:
                h9f h9fVar = (h9f) obj;
                if (h9fVar.a.getTag() == null) {
                    h9fVar.a.setVisibility(4);
                    return;
                }
                return;
            case 26:
                super.onAnimationEnd(animator);
                abf abfVar = (abf) obj;
                abfVar.b = 0.0f;
                abfVar.setTranslationY(0.0f);
                abfVar.a = null;
                return;
            case 27:
                hbf hbfVar = (hbf) obj;
                hbfVar.d = null;
                hbfVar.a = null;
                hbfVar.b = false;
                hbfVar.f.c.setAllowDrawCursor(true);
                return;
            case 28:
                qgf qgfVar = (qgf) ((dn2) obj).b;
                qgfVar.N = true;
                qgfVar.invalidate();
                return;
            case 29:
                pjf pjfVar = (pjf) obj;
                pjfVar.N = false;
                pjfVar.setEnabled(true);
                ojf ojfVar = pjfVar.H;
                if (ojfVar != null) {
                    ojfVar.a(1.0f);
                }
                pjfVar.invalidate();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 8:
                super.onAnimationStart(animator);
                mo9 mo9Var = (mo9) this.b;
                ic9 ic9Var = ((agb) ((ArrayList) mo9Var.d).get(mo9Var.c)).c;
                ic9Var.P = 2;
                ic9Var.start();
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
