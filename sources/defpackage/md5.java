package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
public final class md5 extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final View b;
    public final ViewGroup c;
    public final FrameLayout d;
    public final Object e;
    public final Object f;

    public md5(nqb nqbVar, b77 b77Var, yc2 yc2Var, as1 as1Var, ov1 ov1Var) {
        this.f = nqbVar;
        this.b = b77Var;
        this.c = yc2Var;
        this.d = as1Var;
        this.e = ov1Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        Object obj = this.e;
        FrameLayout frameLayout = this.d;
        ViewGroup viewGroup = this.c;
        View view = this.b;
        Object obj2 = this.f;
        switch (b) {
            case 0:
                yc ycVar = (yc) viewGroup;
                WindowManager windowManager = (WindowManager) obj;
                qd5 qd5Var = (qd5) view;
                if (qd5Var.getParent() != null) {
                    qd5Var.setVisibility(8);
                    ycVar.setVisibility(8);
                    frameLayout.setVisibility(8);
                    windowManager.removeView(qd5Var);
                    windowManager.removeView(ycVar);
                    windowManager.removeView(frameLayout);
                    windowManager.removeView((l81) obj2);
                    return;
                }
                return;
            default:
                nqb nqbVar = (nqb) obj2;
                nqbVar.E.e();
                b77 b77Var = (b77) view;
                b77Var.a.remove(nqbVar);
                b77Var.a();
                b77Var.c.invalidate();
                yc2 yc2Var = (yc2) viewGroup;
                yc2Var.setEnterTransitionInProgress(false);
                yc2Var.getTransitionParams().E0.set(yc2Var.getBackgroundDrawableLeft(), yc2Var.getBackgroundDrawableTop(), yc2Var.getBackgroundDrawableRight(), yc2Var.getBackgroundDrawableBottom());
                as1 as1Var = (as1) frameLayout;
                as1Var.setTextTransitionIsRunning(false);
                as1Var.getEditField().setAlpha(1.0f);
                ov1 ov1Var = (ov1) obj;
                ((je2[]) ov1Var.c0.b)[0].c.setAlpha(1.0f);
                ((je2[]) ov1Var.c0.b)[0].d.setAlpha(1.0f);
                gm.release((View) null, nqbVar.I);
                return;
        }
    }

    public md5(qd5 qd5Var, yc ycVar, FrameLayout frameLayout, WindowManager windowManager, l81 l81Var) {
        this.b = qd5Var;
        this.c = ycVar;
        this.d = frameLayout;
        this.e = windowManager;
        this.f = l81Var;
    }
}
