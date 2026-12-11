package defpackage;

import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class i73 extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final RectF b = new RectF();
    public final RectF c = new RectF();
    public final l73 d;

    public i73(l73 l73Var) {
        this.d = l73Var;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        l73 l73Var = this.d;
        float U1 = am.U1(l73Var.e, am.M(8.0f), l73Var.j);
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, view.getMeasuredWidth(), view.getMeasuredHeight());
        RectF rectF2 = l73Var.f;
        float f = l73Var.j;
        RectF rectF3 = this.c;
        am.Y1(f, rectF2, rectF, rectF3);
        Rect rect = this.a;
        rectF3.round(rect);
        outline.setRoundRect(rect, U1);
    }
}
