package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class jb5 extends AnimatorListenerAdapter {
    public final byte a = 0;
    public final View b;
    public final ViewGroup c;
    public final FrameLayout d;
    public final Object e;
    public final Object f;

    public jb5(znb znbVar, r12 r12Var, ec2 ec2Var, pr1 pr1Var, cv1 cv1Var) {
        this.f = znbVar;
        this.b = r12Var;
        this.c = ec2Var;
        this.d = pr1Var;
        this.e = cv1Var;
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
                nb5 nb5Var = (nb5) view;
                if (nb5Var.getParent() != null) {
                    nb5Var.setVisibility(8);
                    ycVar.setVisibility(8);
                    frameLayout.setVisibility(8);
                    windowManager.removeView(nb5Var);
                    windowManager.removeView(ycVar);
                    windowManager.removeView(frameLayout);
                    windowManager.removeView((a81) obj2);
                    return;
                }
                return;
            default:
                znb znbVar = (znb) obj2;
                znbVar.E.e();
                r12 r12Var = (r12) view;
                ((ArrayList) r12Var.c).remove(znbVar);
                r12Var.a();
                ((ViewGroup) r12Var.d).invalidate();
                ec2 ec2Var = (ec2) viewGroup;
                ec2Var.setEnterTransitionInProgress(false);
                ec2Var.getTransitionParams().E0.set(ec2Var.getBackgroundDrawableLeft(), ec2Var.getBackgroundDrawableTop(), ec2Var.getBackgroundDrawableRight(), ec2Var.getBackgroundDrawableBottom());
                pr1 pr1Var = (pr1) frameLayout;
                pr1Var.setTextTransitionIsRunning(false);
                pr1Var.getEditField().setAlpha(1.0f);
                cv1 cv1Var = (cv1) obj;
                ((od2[]) cv1Var.c0.b)[0].c.setAlpha(1.0f);
                ((od2[]) cv1Var.c0.b)[0].d.setAlpha(1.0f);
                gm.release((View) null, znbVar.I);
                return;
        }
    }

    public jb5(nb5 nb5Var, yc ycVar, FrameLayout frameLayout, WindowManager windowManager, a81 a81Var) {
        this.b = nb5Var;
        this.c = ycVar;
        this.d = frameLayout;
        this.e = windowManager;
        this.f = a81Var;
    }
}
