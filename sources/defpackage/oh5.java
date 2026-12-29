package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class oh5 extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final View b;
    public final ViewGroup c;
    public final FrameLayout d;
    public final Object e;
    public final Object f;

    public oh5(hje hjeVar, fb7 fb7Var, pd2 pd2Var, ts1 ts1Var, yv1 yv1Var) {
        this.f = hjeVar;
        this.b = fb7Var;
        this.c = pd2Var;
        this.d = ts1Var;
        this.e = yv1Var;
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
                ie ieVar = (ie) viewGroup;
                WindowManager windowManager = (WindowManager) obj2;
                rh5 rh5Var = (rh5) view;
                if (rh5Var.getParent() != null) {
                    rh5Var.setVisibility(8);
                    ieVar.setVisibility(8);
                    frameLayout.setVisibility(8);
                    windowManager.removeView(rh5Var);
                    windowManager.removeView(ieVar);
                    windowManager.removeView(frameLayout);
                    windowManager.removeView((t91) obj);
                    return;
                }
                return;
            default:
                yv1 yv1Var = (yv1) obj2;
                hje hjeVar = (hje) obj;
                hjeVar.E.e();
                fb7 fb7Var = (fb7) view;
                ((ArrayList) fb7Var.c).remove(hjeVar);
                fb7Var.a();
                ((ViewGroup) fb7Var.d).invalidate();
                pd2 pd2Var = (pd2) viewGroup;
                pd2Var.setEnterTransitionInProgress(false);
                pd2Var.getTransitionParams().E0.set(pd2Var.getBackgroundDrawableLeft(), pd2Var.getBackgroundDrawableTop(), pd2Var.getBackgroundDrawableRight(), pd2Var.getBackgroundDrawableBottom());
                ts1 ts1Var = (ts1) frameLayout;
                ts1Var.setTextTransitionIsRunning(false);
                ts1Var.getEditField().setAlpha(1.0f);
                lw1 lw1Var = ts1Var.l7;
                if (ts1Var.k7) {
                    nm.r(lw1Var);
                    lw1Var.run();
                }
                ((cf2[]) yv1Var.g0.b)[0].c.setAlpha(1.0f);
                ((cf2[]) yv1Var.g0.b)[0].d.setAlpha(1.0f);
                nn.release((View) null, hjeVar.I);
                return;
        }
    }

    public oh5(rh5 rh5Var, ie ieVar, FrameLayout frameLayout, WindowManager windowManager, t91 t91Var) {
        this.b = rh5Var;
        this.c = ieVar;
        this.d = frameLayout;
        this.e = windowManager;
        this.f = t91Var;
    }
}
