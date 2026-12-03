package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
public final class fe5 extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final View b;
    public final ViewGroup c;
    public final FrameLayout d;
    public final Object e;
    public final Object f;

    public fe5(hrb hrbVar, t77 t77Var, ld2 ld2Var, ns1 ns1Var, bw1 bw1Var) {
        this.f = hrbVar;
        this.b = t77Var;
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
                je5 je5Var = (je5) view;
                if (je5Var.getParent() != null) {
                    je5Var.setVisibility(8);
                    gdVar.setVisibility(8);
                    frameLayout.setVisibility(8);
                    windowManager.removeView(je5Var);
                    windowManager.removeView(gdVar);
                    windowManager.removeView(frameLayout);
                    windowManager.removeView((x81) obj2);
                    return;
                }
                return;
            default:
                hrb hrbVar = (hrb) obj2;
                hrbVar.E.e();
                t77 t77Var = (t77) view;
                t77Var.a.remove(hrbVar);
                t77Var.a();
                t77Var.c.invalidate();
                ld2 ld2Var = (ld2) viewGroup;
                ld2Var.setEnterTransitionInProgress(false);
                ld2Var.getTransitionParams().E0.set(ld2Var.getBackgroundDrawableLeft(), ld2Var.getBackgroundDrawableTop(), ld2Var.getBackgroundDrawableRight(), ld2Var.getBackgroundDrawableBottom());
                ns1 ns1Var = (ns1) frameLayout;
                ns1Var.setTextTransitionIsRunning(false);
                ns1Var.getEditField().setAlpha(1.0f);
                bw1 bw1Var = (bw1) obj;
                ((we2[]) bw1Var.c0.b)[0].c.setAlpha(1.0f);
                ((we2[]) bw1Var.c0.b)[0].d.setAlpha(1.0f);
                om.release((View) null, hrbVar.I);
                return;
        }
    }

    public fe5(je5 je5Var, gd gdVar, FrameLayout frameLayout, WindowManager windowManager, x81 x81Var) {
        this.b = je5Var;
        this.c = gdVar;
        this.d = frameLayout;
        this.e = windowManager;
        this.f = x81Var;
    }
}
