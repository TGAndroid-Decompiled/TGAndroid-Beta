package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.LaunchActivity;
public final class u9b extends AnimatorListenerAdapter {
    public final ye9 a;
    public final View b;
    public final hg6[] c;
    public final boolean[] d;
    public final RectF e;
    public final d7b f;
    public final cab h;

    public u9b(cab cabVar, ye9 ye9Var, View view, hg6[] hg6VarArr, boolean[] zArr, RectF rectF, d7b d7bVar) {
        this.h = cabVar;
        this.a = ye9Var;
        this.b = view;
        this.c = hg6VarArr;
        this.d = zArr;
        this.e = rectF;
        this.f = d7bVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        x86 x86Var;
        cab cabVar = this.h;
        zc4 zc4Var = cabVar.D1;
        zc4Var.setVisibility(4);
        zc4Var.setPaused(true);
        ye9 ye9Var = this.a;
        if (ye9Var != null) {
            ye9Var.k = true;
        }
        View view = this.b;
        if (view != null) {
            view.invalidate();
        }
        hg6 hg6Var = this.c[0];
        if (hg6Var != null) {
            hg6Var.setDrawStar(true);
        }
        super/*dz0*/.C();
        boolean[] zArr = this.d;
        if (!zArr[0]) {
            zArr[0] = true;
            RectF rectF = this.e;
            LaunchActivity.b0(rectF.centerX(), rectF.centerY(), 1.5f);
            try {
                cabVar.c.performHapticFeedback(0, 1);
            } catch (Exception unused) {
            }
            d7b d7bVar = this.f;
            if (d7bVar != null) {
                d7bVar.run();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null && (x86Var = launchActivity.z0) != null) {
            x86Var.c(true);
        }
    }
}
