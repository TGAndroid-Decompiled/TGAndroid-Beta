package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.TextureView;
import java.util.ArrayList;
import org.telegram.ui.Components.UndoView;
public final class ckb extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public ckb(Object obj, byte b) {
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
                lkb lkbVar = (lkb) obj;
                lkb.G1(lkbVar, ((Float) lkbVar.B3.getAnimatedValue()).floatValue());
                lkbVar.B3 = null;
                return;
            case 1:
                lmb lmbVar = (lmb) obj;
                lmbVar.v1.setVisibility(8);
                lmbVar.y1.setImageDrawable(null);
                return;
            case 2:
                int i = 0;
                while (true) {
                    fe5[] fe5VarArr = (fe5[]) obj;
                    if (i < fe5VarArr.length) {
                        fe5 fe5Var = fe5VarArr[i];
                        if (fe5Var != null) {
                            fe5Var.c = false;
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            case 3:
                super.onAnimationEnd(animator);
                ((vmb) obj).L = null;
                return;
            case 4:
            default:
                super.onAnimationEnd(animator);
                return;
            case 5:
                yob yobVar = (yob) obj;
                yobVar.M = false;
                yobVar.L = 0.0f;
                yobVar.invalidate();
                yobVar.requestLayout();
                yobVar.O.requestLayout();
                return;
            case 6:
                ((prb) obj).R = false;
                return;
            case 7:
                nrb nrbVar = (nrb) obj;
                nrbVar.setTranslationY(0.0f);
                nrbVar.d = null;
                return;
            case 8:
                ((nwb) obj).e = false;
                return;
            case 9:
                ((y4c) obj).setVisibility(4);
                return;
            case 10:
                b7c b7cVar = (b7c) obj;
                if (b7cVar.J == animator) {
                    b7cVar.J = null;
                    b7cVar.x = null;
                    b7cVar.H = -1;
                    b7cVar.I = 1.0f;
                    b7cVar.getTextView().setAlpha(1.0f);
                    b7cVar.requestLayout();
                    b7cVar.invalidate();
                    return;
                }
                return;
            case 11:
                f9c f9cVar = ((u8c) obj).a;
                if (!f9cVar.u1.a()) {
                    f9cVar.W1.setVisibility(8);
                    return;
                }
                return;
            case 12:
                super.onAnimationEnd(animator);
                fr3 fr3Var = (fr3) ((jb) obj).b;
                ((h9c) fr3Var.b).getTransitionParams().e();
                ((h9c) fr3Var.b).getTransitionParams().h = false;
                ((h9c) fr3Var.b).getTransitionParams().L1 = 1.0f;
                return;
            case 13:
                ((egc) obj).setVisibility(8);
                return;
            case 14:
                super.onAnimationEnd(animator);
                ((ogc) obj).d = null;
                return;
            case 15:
                super.onAnimationEnd(animator);
                ((jic) obj).setScrollEnabled(true);
                return;
            case 16:
                dt1 dt1Var = ((zjc) obj).f;
                dt1Var.setScaleX(1.0f);
                dt1Var.setScaleY(1.0f);
                dt1Var.invalidate();
                return;
            case 17:
                dkc dkcVar = (dkc) obj;
                dkcVar.P = 1.0f;
                dkcVar.h.invalidate();
                return;
            case 18:
                ((elc) obj).S = null;
                return;
            case 19:
                ((epc) obj).P = null;
                return;
            case 20:
                UndoView undoView = (UndoView) obj;
                undoView.setVisibility(4);
                undoView.setScaleX(1.0f);
                undoView.setScaleY(1.0f);
                undoView.setAlpha(1.0f);
                return;
            case 21:
                mtc mtcVar = (mtc) obj;
                if (mtcVar.a.getTag() == null) {
                    mtcVar.a.setVisibility(4);
                    return;
                }
                return;
            case 22:
                super.onAnimationEnd(animator);
                cvc cvcVar = (cvc) obj;
                cvcVar.b = 0.0f;
                cvcVar.setTranslationY(0.0f);
                cvcVar.a = null;
                return;
            case 23:
                kvc kvcVar = (kvc) obj;
                kvcVar.d = null;
                kvcVar.a = null;
                kvcVar.b = false;
                kvcVar.f.c.setAllowDrawCursor(true);
                return;
            case 24:
                s0d s0dVar = (s0d) ((xo2) obj).b;
                s0dVar.J = true;
                s0dVar.invalidate();
                return;
            case 25:
                o3d o3dVar = (o3d) obj;
                o3dVar.N = false;
                o3dVar.setEnabled(true);
                n3d n3dVar = o3dVar.H;
                if (n3dVar != null) {
                    n3dVar.a(1.0f);
                }
                o3dVar.invalidate();
                return;
            case 26:
                e4d e4dVar = (e4d) obj;
                e4dVar.i = false;
                e4dVar.l.setAlpha(35);
                e4dVar.k.setAlpha(102);
                e4dVar.j.setAlpha(35);
                e4dVar.c();
                return;
            case 27:
                q4d q4dVar = ((o4d) obj).c;
                q4dVar.S = false;
                q4dVar.requestLayout();
                return;
            case 28:
                e7d e7dVar = (e7d) obj;
                e7dVar.R = 0.0f;
                e7dVar.S = 0.0f;
                d7d d7dVar = e7dVar.d;
                d7dVar.setScaleX(e7dVar.a0);
                d7dVar.setScaleY(e7dVar.a0);
                TextureView textureView = e7dVar.e;
                if (textureView != null) {
                    textureView.setScaleX(e7dVar.b0);
                    textureView.setScaleY(e7dVar.b0);
                }
                e7dVar.setTranslationY(0.0f);
                e7dVar.setTranslationX(0.0f);
                e7dVar.d0 = e7dVar.c0;
                e7dVar.f0 = null;
                return;
            case 29:
                h7d h7dVar = (h7d) obj;
                if (h7dVar.T) {
                    f = 1.0f;
                }
                h7dVar.U = f;
                h7dVar.a(h7dVar.V, h7dVar.W);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 4:
                super.onAnimationStart(animator);
                nu9 nu9Var = (nu9) this.b;
                bi9 bi9Var = ((ynb) ((ArrayList) nu9Var.d).get(nu9Var.c)).c;
                bi9Var.P = 2;
                bi9Var.start();
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
