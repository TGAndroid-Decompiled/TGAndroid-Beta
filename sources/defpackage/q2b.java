package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.LaunchActivity;
public final class q2b extends AnimatorListenerAdapter {
    public final j79 a;
    public final View b;
    public final hb6[] c;
    public final boolean[] d;
    public final RectF e;
    public final a0b f;
    public final y2b h;

    public q2b(y2b y2bVar, j79 j79Var, View view, hb6[] hb6VarArr, boolean[] zArr, RectF rectF, a0b a0bVar) {
        this.h = y2bVar;
        this.a = j79Var;
        this.b = view;
        this.c = hb6VarArr;
        this.d = zArr;
        this.e = rectF;
        this.f = a0bVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        v36 v36Var;
        y2b y2bVar = this.h;
        la4 la4Var = y2bVar.E1;
        la4Var.setVisibility(4);
        la4Var.setPaused(true);
        j79 j79Var = this.a;
        if (j79Var != null) {
            j79Var.k = true;
        }
        View view = this.b;
        if (view != null) {
            view.invalidate();
        }
        hb6 hb6Var = this.c[0];
        if (hb6Var != null) {
            hb6Var.setDrawStar(true);
        }
        super/*my0*/.H();
        boolean[] zArr = this.d;
        if (!zArr[0]) {
            zArr[0] = true;
            RectF rectF = this.e;
            LaunchActivity.a0(rectF.centerX(), rectF.centerY(), 1.5f);
            try {
                y2bVar.c.performHapticFeedback(0, 1);
            } catch (Exception unused) {
            }
            a0b a0bVar = this.f;
            if (a0bVar != null) {
                a0bVar.run();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null && (v36Var = launchActivity.w0) != null) {
            v36Var.c(true);
        }
    }
}
