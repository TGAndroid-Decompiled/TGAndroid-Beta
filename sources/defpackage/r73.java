package defpackage;

import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class r73 extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final RectF b = new RectF();
    public final RectF c = new RectF();
    public final u73 d;

    public r73(u73 u73Var) {
        this.d = u73Var;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        u73 u73Var = this.d;
        float V1 = bm.V1(u73Var.e, bm.M(8.0f), u73Var.j);
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, view.getMeasuredWidth(), view.getMeasuredHeight());
        RectF rectF2 = u73Var.f;
        float f = u73Var.j;
        RectF rectF3 = this.c;
        bm.Z1(f, rectF2, rectF, rectF3);
        Rect rect = this.a;
        rectF3.round(rect);
        outline.setRoundRect(rect, V1);
    }
}
