package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.LaunchActivity;
public final class k2b extends AnimatorListenerAdapter {
    public final c79 a;
    public final View b;
    public final la6[] c;
    public final boolean[] d;
    public final RectF e;
    public final sza f;
    public final s2b h;

    public k2b(s2b s2bVar, c79 c79Var, View view, la6[] la6VarArr, boolean[] zArr, RectF rectF, sza szaVar) {
        this.h = s2bVar;
        this.a = c79Var;
        this.b = view;
        this.c = la6VarArr;
        this.d = zArr;
        this.e = rectF;
        this.f = szaVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        a36 a36Var;
        s2b s2bVar = this.h;
        r94 r94Var = s2bVar.E1;
        r94Var.setVisibility(4);
        r94Var.setPaused(true);
        c79 c79Var = this.a;
        if (c79Var != null) {
            c79Var.k = true;
        }
        View view = this.b;
        if (view != null) {
            view.invalidate();
        }
        la6 la6Var = this.c[0];
        if (la6Var != null) {
            la6Var.setDrawStar(true);
        }
        super/*nx0*/.H();
        boolean[] zArr = this.d;
        if (!zArr[0]) {
            zArr[0] = true;
            RectF rectF = this.e;
            LaunchActivity.a0(rectF.centerX(), rectF.centerY(), 1.5f);
            try {
                s2bVar.c.performHapticFeedback(0, 1);
            } catch (Exception unused) {
            }
            sza szaVar = this.f;
            if (szaVar != null) {
                szaVar.run();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null && (a36Var = launchActivity.w0) != null) {
            a36Var.c(true);
        }
    }
}
