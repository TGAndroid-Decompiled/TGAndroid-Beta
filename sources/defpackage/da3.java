package defpackage;

import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class da3 extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final RectF b = new RectF();
    public final RectF c = new RectF();
    public final ga3 d;

    public da3(ga3 ga3Var) {
        this.d = ga3Var;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        ga3 ga3Var = this.d;
        float V1 = cn.V1(ga3Var.e, cn.M(8.0f), ga3Var.j);
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, view.getMeasuredWidth(), view.getMeasuredHeight());
        RectF rectF2 = ga3Var.f;
        float f = ga3Var.j;
        RectF rectF3 = this.c;
        cn.Z1(f, rectF2, rectF, rectF3);
        Rect rect = this.a;
        rectF3.round(rect);
        outline.setRoundRect(rect, V1);
    }
}
