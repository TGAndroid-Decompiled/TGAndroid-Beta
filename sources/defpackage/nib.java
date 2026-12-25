package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.LaunchActivity;
public final class nib extends AnimatorListenerAdapter {
    public final nl9 a;
    public final View b;
    public final nm6[] c;
    public final boolean[] d;
    public final RectF e;
    public final vfb f;
    public final vib h;

    public nib(vib vibVar, nl9 nl9Var, View view, nm6[] nm6VarArr, boolean[] zArr, RectF rectF, vfb vfbVar) {
        this.h = vibVar;
        this.a = nl9Var;
        this.b = view;
        this.c = nm6VarArr;
        this.d = zArr;
        this.e = rectF;
        this.f = vfbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        af6 af6Var;
        vib vibVar = this.h;
        vg4 vg4Var = vibVar.D1;
        vg4Var.setVisibility(4);
        vg4Var.setPaused(true);
        nl9 nl9Var = this.a;
        if (nl9Var != null) {
            nl9Var.k = true;
        }
        View view = this.b;
        if (view != null) {
            view.invalidate();
        }
        nm6 nm6Var = this.c[0];
        if (nm6Var != null) {
            nm6Var.setDrawStar(true);
        }
        super/*h01*/.D();
        boolean[] zArr = this.d;
        if (!zArr[0]) {
            zArr[0] = true;
            RectF rectF = this.e;
            LaunchActivity.b0(rectF.centerX(), rectF.centerY(), 1.5f);
            try {
                vibVar.c.performHapticFeedback(0, 1);
            } catch (Exception unused) {
            }
            vfb vfbVar = this.f;
            if (vfbVar != null) {
                vfbVar.run();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null && (af6Var = launchActivity.z0) != null) {
            af6Var.c(true);
        }
    }
}
