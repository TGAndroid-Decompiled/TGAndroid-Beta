package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
public final class vm5 extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final View b;
    public final ViewGroup c;
    public final FrameLayout d;
    public final Object e;
    public final Object f;

    public vm5(o4c o4cVar, sg7 sg7Var, dg2 dg2Var, ju1 ju1Var, wx1 wx1Var) {
        this.f = o4cVar;
        this.b = sg7Var;
        this.c = dg2Var;
        this.d = ju1Var;
        this.e = wx1Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        FrameLayout frameLayout = this.d;
        ViewGroup viewGroup = this.c;
        View view = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                me meVar = (me) viewGroup;
                WindowManager windowManager = (WindowManager) obj2;
                zm5 zm5Var = (zm5) view;
                if (zm5Var.getParent() != null) {
                    zm5Var.setVisibility(8);
                    meVar.setVisibility(8);
                    frameLayout.setVisibility(8);
                    windowManager.removeView(zm5Var);
                    windowManager.removeView(meVar);
                    windowManager.removeView(frameLayout);
                    windowManager.removeView((bb1) obj);
                    return;
                }
                return;
            default:
                wx1 wx1Var = (wx1) obj2;
                o4c o4cVar = (o4c) obj;
                o4cVar.E.e();
                sg7 sg7Var = (sg7) view;
                sg7Var.a.remove(o4cVar);
                sg7Var.a();
                sg7Var.c.invalidate();
                dg2 dg2Var = (dg2) viewGroup;
                dg2Var.setEnterTransitionInProgress(false);
                dg2Var.getTransitionParams().E0.set(dg2Var.getBackgroundDrawableLeft(), dg2Var.getBackgroundDrawableTop(), dg2Var.getBackgroundDrawableRight(), dg2Var.getBackgroundDrawableBottom());
                ju1 ju1Var = (ju1) frameLayout;
                ju1Var.setTextTransitionIsRunning(false);
                ju1Var.getEditField().setAlpha(1.0f);
                ky1 ky1Var = ju1Var.l7;
                if (ju1Var.k7) {
                    cn.r(ky1Var);
                    ky1Var.run();
                }
                ((rh2[]) wx1Var.g0.b)[0].c.setAlpha(1.0f);
                ((rh2[]) wx1Var.g0.b)[0].d.setAlpha(1.0f);
                co.release((View) null, o4cVar.I);
                return;
        }
    }

    public vm5(zm5 zm5Var, me meVar, FrameLayout frameLayout, WindowManager windowManager, bb1 bb1Var) {
        this.b = zm5Var;
        this.c = meVar;
        this.d = frameLayout;
        this.e = windowManager;
        this.f = bb1Var;
    }
}
