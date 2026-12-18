package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
public final class sl5 extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final View b;
    public final ViewGroup c;
    public final FrameLayout d;
    public final Object e;
    public final Object f;

    public sl5(t3c t3cVar, uf7 uf7Var, bf2 bf2Var, ot1 ot1Var, zw1 zw1Var) {
        this.f = t3cVar;
        this.b = uf7Var;
        this.c = bf2Var;
        this.d = ot1Var;
        this.e = zw1Var;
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
                ld ldVar = (ld) viewGroup;
                WindowManager windowManager = (WindowManager) obj;
                wl5 wl5Var = (wl5) view;
                if (wl5Var.getParent() != null) {
                    wl5Var.setVisibility(8);
                    ldVar.setVisibility(8);
                    frameLayout.setVisibility(8);
                    windowManager.removeView(wl5Var);
                    windowManager.removeView(ldVar);
                    windowManager.removeView(frameLayout);
                    windowManager.removeView((da1) obj2);
                    return;
                }
                return;
            default:
                t3c t3cVar = (t3c) obj2;
                t3cVar.E.e();
                uf7 uf7Var = (uf7) view;
                uf7Var.a.remove(t3cVar);
                uf7Var.a();
                uf7Var.c.invalidate();
                bf2 bf2Var = (bf2) viewGroup;
                bf2Var.setEnterTransitionInProgress(false);
                bf2Var.getTransitionParams().E0.set(bf2Var.getBackgroundDrawableLeft(), bf2Var.getBackgroundDrawableTop(), bf2Var.getBackgroundDrawableRight(), bf2Var.getBackgroundDrawableBottom());
                ot1 ot1Var = (ot1) frameLayout;
                ot1Var.setTextTransitionIsRunning(false);
                ot1Var.getEditField().setAlpha(1.0f);
                zw1 zw1Var = (zw1) obj;
                ((qg2[]) zw1Var.f0.b)[0].c.setAlpha(1.0f);
                ((qg2[]) zw1Var.f0.b)[0].d.setAlpha(1.0f);
                cn.release((View) null, t3cVar.I);
                return;
        }
    }

    public sl5(wl5 wl5Var, ld ldVar, FrameLayout frameLayout, WindowManager windowManager, da1 da1Var) {
        this.b = wl5Var;
        this.c = ldVar;
        this.d = frameLayout;
        this.e = windowManager;
        this.f = da1Var;
    }
}
