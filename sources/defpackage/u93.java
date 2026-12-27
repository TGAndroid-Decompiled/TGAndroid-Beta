package defpackage;

import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class u93 extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final RectF b = new RectF();
    public final RectF c = new RectF();
    public final x93 d;

    public u93(x93 x93Var) {
        this.d = x93Var;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        x93 x93Var = this.d;
        float V1 = an.V1(x93Var.e, an.M(8.0f), x93Var.j);
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, view.getMeasuredWidth(), view.getMeasuredHeight());
        RectF rectF2 = x93Var.f;
        float f = x93Var.j;
        RectF rectF3 = this.c;
        an.Z1(f, rectF2, rectF, rectF3);
        Rect rect = this.a;
        rectF3.round(rect);
        outline.setRoundRect(rect, V1);
    }
}
