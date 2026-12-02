package defpackage;

import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class a73 extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final RectF b = new RectF();
    public final RectF c = new RectF();
    public final d73 d;

    public a73(d73 d73Var) {
        this.d = d73Var;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        d73 d73Var = this.d;
        float S1 = ol.S1(d73Var.e, ol.M(8.0f), d73Var.j);
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, view.getMeasuredWidth(), view.getMeasuredHeight());
        RectF rectF2 = d73Var.f;
        float f = d73Var.j;
        RectF rectF3 = this.c;
        ol.W1(f, rectF2, rectF, rectF3);
        Rect rect = this.a;
        rectF3.round(rect);
        outline.setRoundRect(rect, S1);
    }
}
