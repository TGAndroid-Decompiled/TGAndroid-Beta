package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.LaunchActivity;
public final class q3b extends AnimatorListenerAdapter {
    public final i89 a;
    public final View b;
    public final qb6[] c;
    public final boolean[] d;
    public final RectF e;
    public final a1b f;
    public final y3b h;

    public q3b(y3b y3bVar, i89 i89Var, View view, qb6[] qb6VarArr, boolean[] zArr, RectF rectF, a1b a1bVar) {
        this.h = y3bVar;
        this.a = i89Var;
        this.b = view;
        this.c = qb6VarArr;
        this.d = zArr;
        this.e = rectF;
        this.f = a1bVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        d46 d46Var;
        y3b y3bVar = this.h;
        t94 t94Var = y3bVar.E1;
        t94Var.setVisibility(4);
        t94Var.setPaused(true);
        i89 i89Var = this.a;
        if (i89Var != null) {
            i89Var.k = true;
        }
        View view = this.b;
        if (view != null) {
            view.invalidate();
        }
        qb6 qb6Var = this.c[0];
        if (qb6Var != null) {
            qb6Var.setDrawStar(true);
        }
        super/*nx0*/.H();
        boolean[] zArr = this.d;
        if (!zArr[0]) {
            zArr[0] = true;
            RectF rectF = this.e;
            LaunchActivity.a0(rectF.centerX(), rectF.centerY(), 1.5f);
            try {
                y3bVar.c.performHapticFeedback(0, 1);
            } catch (Exception unused) {
            }
            a1b a1bVar = this.f;
            if (a1bVar != null) {
                a1bVar.run();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null && (d46Var = launchActivity.w0) != null) {
            d46Var.c(true);
        }
    }
}
