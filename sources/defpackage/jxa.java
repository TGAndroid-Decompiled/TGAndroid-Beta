package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Stack;
import org.telegram.ui.Components.UndoView;
public final class jxa extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public jxa(Object obj, byte b) {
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
                pxa pxaVar = (pxa) obj;
                Stack stack = pxaVar.c;
                Iterator it = pxaVar.h.iterator();
                while (it.hasNext()) {
                    lxa lxaVar = (lxa) it.next();
                    if (stack.size() < pxaVar.d) {
                        stack.push(lxaVar);
                    }
                    it.remove();
                }
                Runnable runnable = pxaVar.q;
                if (runnable != null) {
                    runnable.run();
                    pxaVar.q = null;
                }
                pxaVar.r = null;
                pxaVar.invalidateSelf();
                return;
            case 1:
                v1b v1bVar = (v1b) obj;
                v1bVar.I = 1.0f;
                v1bVar.J = -1;
                u1b u1bVar = v1bVar.L;
                if (u1bVar != null && (z = u1bVar.l) && z) {
                    u1bVar.l = false;
                    u1bVar.b();
                }
                v1bVar.K = null;
                return;
            case 2:
                li2 li2Var = ((g7b) obj).c;
                li2Var.setScaleX(1.0f);
                li2Var.setScaleY(1.0f);
                return;
            case 3:
                ((z9b) obj).e0.setVisibility(8);
                return;
            case 4:
                tab tabVar = (tab) obj;
                tab.I1(tabVar, ((Float) tabVar.A3.getAnimatedValue()).floatValue());
                tabVar.A3 = null;
                return;
            case 5:
                tcb tcbVar = (tcb) obj;
                tcbVar.v1.setVisibility(8);
                tcbVar.y1.setImageDrawable(null);
                return;
            case 6:
                int i = 0;
                while (true) {
                    cb5[] cb5VarArr = (cb5[]) obj;
                    if (i < cb5VarArr.length) {
                        cb5 cb5Var = cb5VarArr[i];
                        if (cb5Var != null) {
                            cb5Var.c = false;
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            case 7:
                super.onAnimationEnd(animator);
                ((cdb) obj).L = null;
                return;
            case 8:
            default:
                super.onAnimationEnd(animator);
                return;
            case 9:
                ffb ffbVar = (ffb) obj;
                ffbVar.M = false;
                ffbVar.L = 0.0f;
                ffbVar.invalidate();
                ffbVar.requestLayout();
                ffbVar.O.requestLayout();
                return;
            case 10:
                ((xhb) obj).R = false;
                return;
            case 11:
                vhb vhbVar = (vhb) obj;
                vhbVar.setTranslationY(0.0f);
                vhbVar.d = null;
                return;
            case 12:
                ((mmb) obj).e = false;
                return;
            case 13:
                ((qhe) obj).setVisibility(4);
                return;
            case 14:
                rje rjeVar = (rje) obj;
                if (rjeVar.J == animator) {
                    rjeVar.J = null;
                    rjeVar.x = null;
                    rjeVar.H = -1;
                    rjeVar.I = 1.0f;
                    rjeVar.getTextView().setAlpha(1.0f);
                    rjeVar.requestLayout();
                    rjeVar.invalidate();
                    return;
                }
                return;
            case 15:
                ple pleVar = (ple) ((uv8) obj).b;
                if (!pleVar.u1.a()) {
                    pleVar.W1.setVisibility(8);
                    return;
                }
                return;
            case 16:
                super.onAnimationEnd(animator);
                cp3 cp3Var = (cp3) ((hb) obj).b;
                ((rle) cp3Var.b).getTransitionParams().e();
                ((rle) cp3Var.b).getTransitionParams().h = false;
                ((rle) cp3Var.b).getTransitionParams().N1 = 1.0f;
                return;
            case 17:
                ((nse) obj).setVisibility(8);
                return;
            case 18:
                super.onAnimationEnd(animator);
                ((xse) obj).d = null;
                return;
            case 19:
                super.onAnimationEnd(animator);
                ((sue) obj).setScrollEnabled(true);
                return;
            case 20:
                zc zcVar = ((iwe) obj).f;
                zcVar.setScaleX(1.0f);
                zcVar.setScaleY(1.0f);
                zcVar.invalidate();
                return;
            case 21:
                mwe mweVar = (mwe) obj;
                mweVar.P = 1.0f;
                mweVar.h.invalidate();
                return;
            case 22:
                ((oxe) obj).S = null;
                return;
            case 23:
                ((g1f) obj).P = null;
                return;
            case 24:
                UndoView undoView = (UndoView) obj;
                undoView.setVisibility(4);
                undoView.setScaleX(1.0f);
                undoView.setScaleY(1.0f);
                undoView.setAlpha(1.0f);
                return;
            case 25:
                p5f p5fVar = (p5f) obj;
                if (p5fVar.a.getTag() == null) {
                    p5fVar.a.setVisibility(4);
                    return;
                }
                return;
            case 26:
                super.onAnimationEnd(animator);
                i7f i7fVar = (i7f) obj;
                i7fVar.b = 0.0f;
                i7fVar.setTranslationY(0.0f);
                i7fVar.a = null;
                return;
            case 27:
                p7f p7fVar = (p7f) obj;
                p7fVar.d = null;
                p7fVar.a = null;
                p7fVar.b = false;
                p7fVar.f.c.setAllowDrawCursor(true);
                return;
            case 28:
                ucf ucfVar = (ucf) ((cn2) obj).b;
                ucfVar.N = true;
                ucfVar.invalidate();
                return;
            case 29:
                sff sffVar = (sff) obj;
                sffVar.N = false;
                sffVar.setEnabled(true);
                rff rffVar = sffVar.H;
                if (rffVar != null) {
                    rffVar.a(1.0f);
                }
                sffVar.invalidate();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 8:
                super.onAnimationStart(animator);
                tm9 tm9Var = (tm9) this.b;
                pa9 pa9Var = ((geb) ((ArrayList) tm9Var.d).get(tm9Var.c)).c;
                pa9Var.P = 2;
                pa9Var.start();
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
