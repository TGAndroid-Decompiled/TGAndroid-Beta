package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
public final class kh5 extends AnimatorListenerAdapter {
    public final byte a = 0;
    public final View b;
    public final ViewGroup c;
    public final FrameLayout d;
    public final Object e;
    public final Object f;

    public kh5(yxb yxbVar, gb7 gb7Var, yd2 yd2Var, ps1 ps1Var, zv1 zv1Var) {
        this.f = yxbVar;
        this.b = gb7Var;
        this.c = yd2Var;
        this.d = ps1Var;
        this.e = zv1Var;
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
                oh5 oh5Var = (oh5) view;
                if (oh5Var.getParent() != null) {
                    oh5Var.setVisibility(8);
                    kdVar.setVisibility(8);
                    frameLayout.setVisibility(8);
                    windowManager.removeView(oh5Var);
                    windowManager.removeView(kdVar);
                    windowManager.removeView(frameLayout);
                    windowManager.removeView((j91) obj2);
                    return;
                }
                return;
            default:
                yxb yxbVar = (yxb) obj2;
                yxbVar.E.e();
                gb7 gb7Var = (gb7) view;
                gb7Var.a.remove(yxbVar);
                gb7Var.a();
                gb7Var.c.invalidate();
                yd2 yd2Var = (yd2) viewGroup;
                yd2Var.setEnterTransitionInProgress(false);
                yd2Var.getTransitionParams().E0.set(yd2Var.getBackgroundDrawableLeft(), yd2Var.getBackgroundDrawableTop(), yd2Var.getBackgroundDrawableRight(), yd2Var.getBackgroundDrawableBottom());
                ps1 ps1Var = (ps1) frameLayout;
                ps1Var.setTextTransitionIsRunning(false);
                ps1Var.getEditField().setAlpha(1.0f);
                zv1 zv1Var = (zv1) obj;
                ((nf2[]) zv1Var.d0.b)[0].c.setAlpha(1.0f);
                ((nf2[]) zv1Var.d0.b)[0].d.setAlpha(1.0f);
                bn.release((View) null, yxbVar.I);
                return;
        }
    }

    public kh5(oh5 oh5Var, kd kdVar, FrameLayout frameLayout, WindowManager windowManager, j91 j91Var) {
        this.b = oh5Var;
        this.c = kdVar;
        this.d = frameLayout;
        this.e = windowManager;
        this.f = j91Var;
    }
}
