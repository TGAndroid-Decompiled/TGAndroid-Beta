package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
public final class ug5 extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final View b;
    public final ViewGroup c;
    public final FrameLayout d;
    public final Object e;
    public final Object f;

    public ug5(hvb hvbVar, y97 y97Var, yd2 yd2Var, ws1 ws1Var, gw1 gw1Var) {
        this.f = hvbVar;
        this.b = y97Var;
        this.c = yd2Var;
        this.d = ws1Var;
        this.e = gw1Var;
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
                kd kdVar = (kd) viewGroup;
                WindowManager windowManager = (WindowManager) obj;
                yg5 yg5Var = (yg5) view;
                if (yg5Var.getParent() != null) {
                    yg5Var.setVisibility(8);
                    kdVar.setVisibility(8);
                    frameLayout.setVisibility(8);
                    windowManager.removeView(yg5Var);
                    windowManager.removeView(kdVar);
                    windowManager.removeView(frameLayout);
                    windowManager.removeView((m91) obj2);
                    return;
                }
                return;
            default:
                hvb hvbVar = (hvb) obj2;
                hvbVar.E.e();
                y97 y97Var = (y97) view;
                y97Var.a.remove(hvbVar);
                y97Var.a();
                y97Var.c.invalidate();
                yd2 yd2Var = (yd2) viewGroup;
                yd2Var.setEnterTransitionInProgress(false);
                yd2Var.getTransitionParams().E0.set(yd2Var.getBackgroundDrawableLeft(), yd2Var.getBackgroundDrawableTop(), yd2Var.getBackgroundDrawableRight(), yd2Var.getBackgroundDrawableBottom());
                ws1 ws1Var = (ws1) frameLayout;
                ws1Var.setTextTransitionIsRunning(false);
                ws1Var.getEditField().setAlpha(1.0f);
                gw1 gw1Var = (gw1) obj;
                ((nf2[]) gw1Var.c0.b)[0].c.setAlpha(1.0f);
                ((nf2[]) gw1Var.c0.b)[0].d.setAlpha(1.0f);
                bn.release((View) null, hvbVar.I);
                return;
        }
    }

    public ug5(yg5 yg5Var, kd kdVar, FrameLayout frameLayout, WindowManager windowManager, m91 m91Var) {
        this.b = yg5Var;
        this.c = kdVar;
        this.d = frameLayout;
        this.e = windowManager;
        this.f = m91Var;
    }
}
