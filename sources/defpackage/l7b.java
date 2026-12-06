package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.LaunchActivity;
public final class l7b extends AnimatorListenerAdapter {
    public final ub9 a;
    public final View b;
    public final yd6[] c;
    public final boolean[] d;
    public final RectF e;
    public final t4b f;
    public final t7b h;

    public l7b(t7b t7bVar, ub9 ub9Var, View view, yd6[] yd6VarArr, boolean[] zArr, RectF rectF, t4b t4bVar) {
        this.h = t7bVar;
        this.a = ub9Var;
        this.b = view;
        this.c = yd6VarArr;
        this.d = zArr;
        this.e = rectF;
        this.f = t4bVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        k66 k66Var;
        t7b t7bVar = this.h;
        mb4 mb4Var = t7bVar.A1;
        mb4Var.setVisibility(4);
        mb4Var.setPaused(true);
        ub9 ub9Var = this.a;
        if (ub9Var != null) {
            ub9Var.k = true;
        }
        View view = this.b;
        if (view != null) {
            view.invalidate();
        }
        yd6 yd6Var = this.c[0];
        if (yd6Var != null) {
            yd6Var.setDrawStar(true);
        }
        super/*qy0*/.E();
        boolean[] zArr = this.d;
        if (!zArr[0]) {
            zArr[0] = true;
            RectF rectF = this.e;
            LaunchActivity.a0(rectF.centerX(), rectF.centerY(), 1.5f);
            try {
                t7bVar.c.performHapticFeedback(0, 1);
            } catch (Exception unused) {
            }
            t4b t4bVar = this.f;
            if (t4bVar != null) {
                t4bVar.run();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null && (k66Var = launchActivity.w0) != null) {
            k66Var.c(true);
        }
    }
}
