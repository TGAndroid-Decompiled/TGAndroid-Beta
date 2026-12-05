package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
public final class oe5 extends AnimatorListenerAdapter {
    public final byte a = 0;
    public final View b;
    public final ViewGroup c;
    public final FrameLayout d;
    public final Object e;
    public final Object f;

    public oe5(vsb vsbVar, f87 f87Var, ld2 ld2Var, ns1 ns1Var, bw1 bw1Var) {
        this.f = vsbVar;
        this.b = f87Var;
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
                hd hdVar = (hd) viewGroup;
                WindowManager windowManager = (WindowManager) obj;
                se5 se5Var = (se5) view;
                if (se5Var.getParent() != null) {
                    se5Var.setVisibility(8);
                    hdVar.setVisibility(8);
                    frameLayout.setVisibility(8);
                    windowManager.removeView(se5Var);
                    windowManager.removeView(hdVar);
                    windowManager.removeView(frameLayout);
                    windowManager.removeView((y81) obj2);
                    return;
                }
                return;
            default:
                vsb vsbVar = (vsb) obj2;
                vsbVar.E.e();
                f87 f87Var = (f87) view;
                f87Var.a.remove(vsbVar);
                f87Var.a();
                f87Var.c.invalidate();
                ld2 ld2Var = (ld2) viewGroup;
                ld2Var.setEnterTransitionInProgress(false);
                ld2Var.getTransitionParams().E0.set(ld2Var.getBackgroundDrawableLeft(), ld2Var.getBackgroundDrawableTop(), ld2Var.getBackgroundDrawableRight(), ld2Var.getBackgroundDrawableBottom());
                ns1 ns1Var = (ns1) frameLayout;
                ns1Var.setTextTransitionIsRunning(false);
                ns1Var.getEditField().setAlpha(1.0f);
                bw1 bw1Var = (bw1) obj;
                ((we2[]) bw1Var.c0.b)[0].c.setAlpha(1.0f);
                ((we2[]) bw1Var.c0.b)[0].d.setAlpha(1.0f);
                pm.release((View) null, vsbVar.I);
                return;
        }
    }

    public oe5(se5 se5Var, hd hdVar, FrameLayout frameLayout, WindowManager windowManager, y81 y81Var) {
        this.b = se5Var;
        this.c = hdVar;
        this.d = frameLayout;
        this.e = windowManager;
        this.f = y81Var;
    }
}
