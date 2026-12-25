package defpackage;

import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class ba3 extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final RectF b = new RectF();
    public final RectF c = new RectF();
    public final ea3 d;

    public ba3(ea3 ea3Var) {
        this.d = ea3Var;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        ea3 ea3Var = this.d;
        float V1 = cn.V1(ea3Var.e, cn.M(8.0f), ea3Var.j);
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, view.getMeasuredWidth(), view.getMeasuredHeight());
        RectF rectF2 = ea3Var.f;
        float f = ea3Var.j;
        RectF rectF3 = this.c;
        cn.Z1(f, rectF2, rectF, rectF3);
        Rect rect = this.a;
        rectF3.round(rect);
        outline.setRoundRect(rect, V1);
    }
}
