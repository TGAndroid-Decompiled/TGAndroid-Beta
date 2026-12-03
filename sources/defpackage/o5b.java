package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.LaunchActivity;
public final class o5b extends AnimatorListenerAdapter {
    public final ea9 a;
    public final View b;
    public final jd6[] c;
    public final boolean[] d;
    public final RectF e;
    public final y2b f;
    public final w5b h;

    public o5b(w5b w5bVar, ea9 ea9Var, View view, jd6[] jd6VarArr, boolean[] zArr, RectF rectF, y2b y2bVar) {
        this.h = w5bVar;
        this.a = ea9Var;
        this.b = view;
        this.c = jd6VarArr;
        this.d = zArr;
        this.e = rectF;
        this.f = y2bVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        w56 w56Var;
        w5b w5bVar = this.h;
        jb4 jb4Var = w5bVar.A1;
        jb4Var.setVisibility(4);
        jb4Var.setPaused(true);
        ea9 ea9Var = this.a;
        if (ea9Var != null) {
            ea9Var.k = true;
        }
        View view = this.b;
        if (view != null) {
            view.invalidate();
        }
        jd6 jd6Var = this.c[0];
        if (jd6Var != null) {
            jd6Var.setDrawStar(true);
        }
        super/*ly0*/.E();
        boolean[] zArr = this.d;
        if (!zArr[0]) {
            zArr[0] = true;
            RectF rectF = this.e;
            LaunchActivity.a0(rectF.centerX(), rectF.centerY(), 1.5f);
            try {
                w5bVar.c.performHapticFeedback(0, 1);
            } catch (Exception unused) {
            }
            y2b y2bVar = this.f;
            if (y2bVar != null) {
                y2bVar.run();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null && (w56Var = launchActivity.w0) != null) {
            w56Var.c(true);
        }
    }
}
