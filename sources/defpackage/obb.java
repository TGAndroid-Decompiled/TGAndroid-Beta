package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.LaunchActivity;
public final class obb extends AnimatorListenerAdapter {
    public final tf9 a;
    public final View b;
    public final pg6[] c;
    public final boolean[] d;
    public final RectF e;
    public final w8b f;
    public final wbb h;

    public obb(wbb wbbVar, tf9 tf9Var, View view, pg6[] pg6VarArr, boolean[] zArr, RectF rectF, w8b w8bVar) {
        this.h = wbbVar;
        this.a = tf9Var;
        this.b = view;
        this.c = pg6VarArr;
        this.d = zArr;
        this.e = rectF;
        this.f = w8bVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        d96 d96Var;
        wbb wbbVar = this.h;
        dc4 dc4Var = wbbVar.A1;
        dc4Var.setVisibility(4);
        dc4Var.setPaused(true);
        tf9 tf9Var = this.a;
        if (tf9Var != null) {
            tf9Var.k = true;
        }
        View view = this.b;
        if (view != null) {
            view.invalidate();
        }
        pg6 pg6Var = this.c[0];
        if (pg6Var != null) {
            pg6Var.setDrawStar(true);
        }
        super/*ry0*/.E();
        boolean[] zArr = this.d;
        if (!zArr[0]) {
            zArr[0] = true;
            RectF rectF = this.e;
            LaunchActivity.b0(rectF.centerX(), rectF.centerY(), 1.5f);
            try {
                wbbVar.c.performHapticFeedback(0, 1);
            } catch (Exception unused) {
            }
            w8b w8bVar = this.f;
            if (w8bVar != null) {
                w8bVar.run();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.L1;
        if (launchActivity != null && (d96Var = launchActivity.w0) != null) {
            d96Var.c(true);
        }
    }
}
