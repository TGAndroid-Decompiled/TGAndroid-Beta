package defpackage;

import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class i63 extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final RectF b = new RectF();
    public final RectF c = new RectF();
    public final l63 d;

    public i63(l63 l63Var) {
        this.d = l63Var;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        l63 l63Var = this.d;
        float R1 = hm.R1(l63Var.e, hm.L(8.0f), l63Var.j);
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, view.getMeasuredWidth(), view.getMeasuredHeight());
        RectF rectF2 = l63Var.f;
        float f = l63Var.j;
        RectF rectF3 = this.c;
        hm.X1(rectF2, rectF, f, rectF3);
        Rect rect = this.a;
        rectF3.round(rect);
        outline.setRoundRect(rect, R1);
    }
}
