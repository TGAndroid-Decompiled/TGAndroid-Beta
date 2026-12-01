package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.LaunchActivity;
public final class r4b extends AnimatorListenerAdapter {
    public final i99 a;
    public final View b;
    public final nc6[] c;
    public final boolean[] d;
    public final RectF e;
    public final b2b f;
    public final z4b h;

    public r4b(z4b z4bVar, i99 i99Var, View view, nc6[] nc6VarArr, boolean[] zArr, RectF rectF, b2b b2bVar) {
        this.h = z4bVar;
        this.a = i99Var;
        this.b = view;
        this.c = nc6VarArr;
        this.d = zArr;
        this.e = rectF;
        this.f = b2bVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        a56 a56Var;
        z4b z4bVar = this.h;
        oa4 oa4Var = z4bVar.A1;
        oa4Var.setVisibility(4);
        oa4Var.setPaused(true);
        i99 i99Var = this.a;
        if (i99Var != null) {
            i99Var.k = true;
        }
        View view = this.b;
        if (view != null) {
            view.invalidate();
        }
        nc6 nc6Var = this.c[0];
        if (nc6Var != null) {
            nc6Var.setDrawStar(true);
        }
        super/*yx0*/.F();
        boolean[] zArr = this.d;
        if (!zArr[0]) {
            zArr[0] = true;
            RectF rectF = this.e;
            LaunchActivity.a0(rectF.centerX(), rectF.centerY(), 1.5f);
            try {
                z4bVar.c.performHapticFeedback(0, 1);
            } catch (Exception unused) {
            }
            b2b b2bVar = this.f;
            if (b2bVar != null) {
                b2bVar.run();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null && (a56Var = launchActivity.w0) != null) {
            a56Var.c(true);
        }
    }
}
