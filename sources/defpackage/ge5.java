package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
public final class ge5 extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final View b;
    public final ViewGroup c;
    public final FrameLayout d;
    public final Object e;
    public final Object f;

    public ge5(irb irbVar, u77 u77Var, ld2 ld2Var, ns1 ns1Var, bw1 bw1Var) {
        this.f = irbVar;
        this.b = u77Var;
        this.c = ld2Var;
        this.d = ns1Var;
        this.e = bw1Var;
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
                gd gdVar = (gd) viewGroup;
                WindowManager windowManager = (WindowManager) obj;
                ke5 ke5Var = (ke5) view;
                if (ke5Var.getParent() != null) {
                    ke5Var.setVisibility(8);
                    gdVar.setVisibility(8);
                    frameLayout.setVisibility(8);
                    windowManager.removeView(ke5Var);
                    windowManager.removeView(gdVar);
                    windowManager.removeView(frameLayout);
                    windowManager.removeView((x81) obj2);
                    return;
                }
                return;
            default:
                irb irbVar = (irb) obj2;
                irbVar.E.e();
                u77 u77Var = (u77) view;
                u77Var.a.remove(irbVar);
                u77Var.a();
                u77Var.c.invalidate();
                ld2 ld2Var = (ld2) viewGroup;
                ld2Var.setEnterTransitionInProgress(false);
                ld2Var.getTransitionParams().E0.set(ld2Var.getBackgroundDrawableLeft(), ld2Var.getBackgroundDrawableTop(), ld2Var.getBackgroundDrawableRight(), ld2Var.getBackgroundDrawableBottom());
                ns1 ns1Var = (ns1) frameLayout;
                ns1Var.setTextTransitionIsRunning(false);
                ns1Var.getEditField().setAlpha(1.0f);
                bw1 bw1Var = (bw1) obj;
                ((we2[]) bw1Var.c0.b)[0].c.setAlpha(1.0f);
                ((we2[]) bw1Var.c0.b)[0].d.setAlpha(1.0f);
                om.release((View) null, irbVar.I);
                return;
        }
    }

    public ge5(ke5 ke5Var, gd gdVar, FrameLayout frameLayout, WindowManager windowManager, x81 x81Var) {
        this.b = ke5Var;
        this.c = gdVar;
        this.d = frameLayout;
        this.e = windowManager;
        this.f = x81Var;
    }
}
