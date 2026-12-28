package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.LaunchActivity;
public final class b8b extends AnimatorListenerAdapter {
    public final gd9 a;
    public final View b;
    public final dg6[] c;
    public final boolean[] d;
    public final RectF e;
    public final k5b f;
    public final j8b h;

    public b8b(j8b j8bVar, gd9 gd9Var, View view, dg6[] dg6VarArr, boolean[] zArr, RectF rectF, k5b k5bVar) {
        this.h = j8bVar;
        this.a = gd9Var;
        this.b = view;
        this.c = dg6VarArr;
        this.d = zArr;
        this.e = rectF;
        this.f = k5bVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        u86 u86Var;
        j8b j8bVar = this.h;
        yc4 yc4Var = j8bVar.D1;
        yc4Var.setVisibility(4);
        yc4Var.setPaused(true);
        gd9 gd9Var = this.a;
        if (gd9Var != null) {
            gd9Var.k = true;
        }
        View view = this.b;
        if (view != null) {
            view.invalidate();
        }
        dg6 dg6Var = this.c[0];
        if (dg6Var != null) {
            dg6Var.setDrawStar(true);
        }
        super/*dz0*/.C();
        boolean[] zArr = this.d;
        if (!zArr[0]) {
            zArr[0] = true;
            RectF rectF = this.e;
            LaunchActivity.b0(rectF.centerX(), rectF.centerY(), 1.5f);
            try {
                j8bVar.c.performHapticFeedback(0, 1);
            } catch (Exception unused) {
            }
            k5b k5bVar = this.f;
            if (k5bVar != null) {
                k5bVar.run();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null && (u86Var = launchActivity.z0) != null) {
            u86Var.c(true);
        }
    }
}
