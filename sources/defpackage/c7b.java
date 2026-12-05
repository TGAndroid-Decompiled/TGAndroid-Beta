package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.LaunchActivity;
public final class c7b extends AnimatorListenerAdapter {
    public final lb9 a;
    public final View b;
    public final td6[] c;
    public final boolean[] d;
    public final RectF e;
    public final k4b f;
    public final k7b h;

    public c7b(k7b k7bVar, lb9 lb9Var, View view, td6[] td6VarArr, boolean[] zArr, RectF rectF, k4b k4bVar) {
        this.h = k7bVar;
        this.a = lb9Var;
        this.b = view;
        this.c = td6VarArr;
        this.d = zArr;
        this.e = rectF;
        this.f = k4bVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        f66 f66Var;
        k7b k7bVar = this.h;
        ib4 ib4Var = k7bVar.A1;
        ib4Var.setVisibility(4);
        ib4Var.setPaused(true);
        lb9 lb9Var = this.a;
        if (lb9Var != null) {
            lb9Var.k = true;
        }
        View view = this.b;
        if (view != null) {
            view.invalidate();
        }
        td6 td6Var = this.c[0];
        if (td6Var != null) {
            td6Var.setDrawStar(true);
        }
        super/*ly0*/.E();
        boolean[] zArr = this.d;
        if (!zArr[0]) {
            zArr[0] = true;
            RectF rectF = this.e;
            LaunchActivity.a0(rectF.centerX(), rectF.centerY(), 1.5f);
            try {
                k7bVar.c.performHapticFeedback(0, 1);
            } catch (Exception unused) {
            }
            k4b k4bVar = this.f;
            if (k4bVar != null) {
                k4bVar.run();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null && (f66Var = launchActivity.w0) != null) {
            f66Var.c(true);
        }
    }
}
