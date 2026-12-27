package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
public final class qm5 extends AnimatorListenerAdapter {
    public final byte a = 0;
    public final View b;
    public final ViewGroup c;
    public final FrameLayout d;
    public final Object e;
    public final Object f;

    public qm5(zod zodVar, xg7 xg7Var, wf2 wf2Var, eu1 eu1Var, rx1 rx1Var) {
        this.f = zodVar;
        this.b = xg7Var;
        this.c = wf2Var;
        this.d = eu1Var;
        this.e = rx1Var;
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
                um5 um5Var = (um5) view;
                if (um5Var.getParent() != null) {
                    um5Var.setVisibility(8);
                    meVar.setVisibility(8);
                    frameLayout.setVisibility(8);
                    windowManager.removeView(um5Var);
                    windowManager.removeView(meVar);
                    windowManager.removeView(frameLayout);
                    windowManager.removeView((xa1) obj);
                    return;
                }
                return;
            default:
                rx1 rx1Var = (rx1) obj2;
                zod zodVar = (zod) obj;
                zodVar.E.e();
                xg7 xg7Var = (xg7) view;
                xg7Var.a.remove(zodVar);
                xg7Var.a();
                xg7Var.c.invalidate();
                wf2 wf2Var = (wf2) viewGroup;
                wf2Var.setEnterTransitionInProgress(false);
                wf2Var.getTransitionParams().E0.set(wf2Var.getBackgroundDrawableLeft(), wf2Var.getBackgroundDrawableTop(), wf2Var.getBackgroundDrawableRight(), wf2Var.getBackgroundDrawableBottom());
                eu1 eu1Var = (eu1) frameLayout;
                eu1Var.setTextTransitionIsRunning(false);
                eu1Var.getEditField().setAlpha(1.0f);
                fy1 fy1Var = eu1Var.l7;
                if (eu1Var.k7) {
                    an.r(fy1Var);
                    fy1Var.run();
                }
                ((kh2[]) rx1Var.g0.b)[0].c.setAlpha(1.0f);
                ((kh2[]) rx1Var.g0.b)[0].d.setAlpha(1.0f);
                ao.release((View) null, zodVar.I);
                return;
        }
    }

    public qm5(um5 um5Var, me meVar, FrameLayout frameLayout, WindowManager windowManager, xa1 xa1Var) {
        this.b = um5Var;
        this.c = meVar;
        this.d = frameLayout;
        this.e = windowManager;
        this.f = xa1Var;
    }
}
