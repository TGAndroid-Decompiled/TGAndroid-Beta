package defpackage;

import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class h63 extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final RectF b = new RectF();
    public final RectF c = new RectF();
    public final k63 d;

    public h63(k63 k63Var) {
        this.d = k63Var;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        k63 k63Var = this.d;
        float S1 = gl.S1(k63Var.e, gl.M(8.0f), k63Var.j);
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, view.getMeasuredWidth(), view.getMeasuredHeight());
        RectF rectF2 = k63Var.f;
        float f = k63Var.j;
        RectF rectF3 = this.c;
        gl.W1(f, rectF2, rectF, rectF3);
        Rect rect = this.a;
        rectF3.round(rect);
        outline.setRoundRect(rect, S1);
    }
}
