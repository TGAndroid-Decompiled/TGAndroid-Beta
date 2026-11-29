package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class gc5 extends AnimatorListenerAdapter {
    public final byte a = 0;
    public final View b;
    public final ViewGroup c;
    public final FrameLayout d;
    public final Object e;
    public final Object f;

    public gc5(lob lobVar, n22 n22Var, bd2 bd2Var, ns1 ns1Var, zv1 zv1Var) {
        this.f = lobVar;
        this.b = n22Var;
        this.c = bd2Var;
        this.d = ns1Var;
        this.e = zv1Var;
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
                zd zdVar = (zd) viewGroup;
                WindowManager windowManager = (WindowManager) obj2;
                kc5 kc5Var = (kc5) view;
                if (kc5Var.getParent() != null) {
                    kc5Var.setVisibility(8);
                    zdVar.setVisibility(8);
                    frameLayout.setVisibility(8);
                    windowManager.removeView(kc5Var);
                    windowManager.removeView(zdVar);
                    windowManager.removeView(frameLayout);
                    windowManager.removeView((a91) obj);
                    return;
                }
                return;
            default:
                zv1 zv1Var = (zv1) obj2;
                lob lobVar = (lob) obj;
                lobVar.E.e();
                n22 n22Var = (n22) view;
                ((ArrayList) n22Var.c).remove(lobVar);
                n22Var.a();
                ((ViewGroup) n22Var.d).invalidate();
                bd2 bd2Var = (bd2) viewGroup;
                bd2Var.setEnterTransitionInProgress(false);
                bd2Var.getTransitionParams().E0.set(bd2Var.getBackgroundDrawableLeft(), bd2Var.getBackgroundDrawableTop(), bd2Var.getBackgroundDrawableRight(), bd2Var.getBackgroundDrawableBottom());
                ns1 ns1Var = (ns1) frameLayout;
                ns1Var.setTextTransitionIsRunning(false);
                ns1Var.getEditField().setAlpha(1.0f);
                ow1 ow1Var = ns1Var.l7;
                if (ns1Var.k7) {
                    hm.r(ow1Var);
                    ow1Var.run();
                }
                ((me2[]) zv1Var.c0.b)[0].c.setAlpha(1.0f);
                ((me2[]) zv1Var.c0.b)[0].d.setAlpha(1.0f);
                hn.release((View) null, lobVar.I);
                return;
        }
    }

    public gc5(kc5 kc5Var, zd zdVar, FrameLayout frameLayout, WindowManager windowManager, a91 a91Var) {
        this.b = kc5Var;
        this.c = zdVar;
        this.d = frameLayout;
        this.e = windowManager;
        this.f = a91Var;
    }
}
