package defpackage;

import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class e73 extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final RectF b = new RectF();
    public final RectF c = new RectF();
    public final h73 d;

    public e73(h73 h73Var) {
        this.d = h73Var;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        h73 h73Var = this.d;
        float T1 = ul.T1(h73Var.e, ul.M(8.0f), h73Var.j);
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, view.getMeasuredWidth(), view.getMeasuredHeight());
        RectF rectF2 = h73Var.f;
        float f = h73Var.j;
        RectF rectF3 = this.c;
        ul.X1(f, rectF2, rectF, rectF3);
        Rect rect = this.a;
        rectF3.round(rect);
        outline.setRoundRect(rect, T1);
    }
}
