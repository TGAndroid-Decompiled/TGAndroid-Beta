package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.LaunchActivity;
public final class ohb extends AnimatorListenerAdapter {
    public final tk9 a;
    public final View b;
    public final hl6[] c;
    public final boolean[] d;
    public final RectF e;
    public final web f;
    public final whb h;

    public ohb(whb whbVar, tk9 tk9Var, View view, hl6[] hl6VarArr, boolean[] zArr, RectF rectF, web webVar) {
        this.h = whbVar;
        this.a = tk9Var;
        this.b = view;
        this.c = hl6VarArr;
        this.d = zArr;
        this.e = rectF;
        this.f = webVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        vd6 vd6Var;
        whb whbVar = this.h;
        tf4 tf4Var = whbVar.D1;
        tf4Var.setVisibility(4);
        tf4Var.setPaused(true);
        tk9 tk9Var = this.a;
        if (tk9Var != null) {
            tk9Var.k = true;
        }
        View view = this.b;
        if (view != null) {
            view.invalidate();
        }
        hl6 hl6Var = this.c[0];
        if (hl6Var != null) {
            hl6Var.setDrawStar(true);
        }
        super/*jz0*/.C();
        boolean[] zArr = this.d;
        if (!zArr[0]) {
            zArr[0] = true;
            RectF rectF = this.e;
            LaunchActivity.a0(rectF.centerX(), rectF.centerY(), 1.5f);
            try {
                whbVar.c.performHapticFeedback(0, 1);
            } catch (Exception unused) {
            }
            web webVar = this.f;
            if (webVar != null) {
                webVar.run();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.L1;
        if (launchActivity != null && (vd6Var = launchActivity.z0) != null) {
            vd6Var.c(true);
        }
    }
}
