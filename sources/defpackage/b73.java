package defpackage;

import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class b73 extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final RectF b = new RectF();
    public final RectF c = new RectF();
    public final e73 d;

    public b73(e73 e73Var) {
        this.d = e73Var;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        e73 e73Var = this.d;
        float T1 = pl.T1(e73Var.e, pl.M(8.0f), e73Var.j);
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, view.getMeasuredWidth(), view.getMeasuredHeight());
        RectF rectF2 = e73Var.f;
        float f = e73Var.j;
        RectF rectF3 = this.c;
        pl.X1(f, rectF2, rectF, rectF3);
        Rect rect = this.a;
        rectF3.round(rect);
        outline.setRoundRect(rect, T1);
    }
}
