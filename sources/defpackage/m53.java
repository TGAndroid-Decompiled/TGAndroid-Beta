package defpackage;

import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class m53 extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final RectF b = new RectF();
    public final RectF c = new RectF();
    public final p53 d;

    public m53(p53 p53Var) {
        this.d = p53Var;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        p53 p53Var = this.d;
        float S1 = hl.S1(p53Var.e, hl.M(8.0f), p53Var.j);
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, view.getMeasuredWidth(), view.getMeasuredHeight());
        RectF rectF2 = p53Var.f;
        float f = p53Var.j;
        RectF rectF3 = this.c;
        hl.W1(f, rectF2, rectF, rectF3);
        Rect rect = this.a;
        rectF3.round(rect);
        outline.setRoundRect(rect, S1);
    }
}
