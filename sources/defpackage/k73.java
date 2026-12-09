package defpackage;

import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class k73 extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final RectF b = new RectF();
    public final RectF c = new RectF();
    public final n73 d;

    public k73(n73 n73Var) {
        this.d = n73Var;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        n73 n73Var = this.d;
        float U1 = bm.U1(n73Var.e, bm.M(8.0f), n73Var.j);
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, view.getMeasuredWidth(), view.getMeasuredHeight());
        RectF rectF2 = n73Var.f;
        float f = n73Var.j;
        RectF rectF3 = this.c;
        bm.Y1(f, rectF2, rectF, rectF3);
        Rect rect = this.a;
        rectF3.round(rect);
        outline.setRoundRect(rect, U1);
    }
}
