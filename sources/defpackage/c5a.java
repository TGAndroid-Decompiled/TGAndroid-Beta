package defpackage;

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class c5a extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final Integer b;
    public final h6a c;

    public c5a(h6a h6aVar, Integer num) {
        this.c = h6aVar;
        this.b = num;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        float intValue;
        h6a h6aVar = this.c;
        byte b = h6aVar.e1;
        Integer num = this.b;
        if (num == null) {
            intValue = view.getWidth() / 2.0f;
        } else {
            intValue = num.intValue();
        }
        float M = intValue + gl.M(20.0f);
        float width = (view.getWidth() - view.getPaddingLeft()) - view.getPaddingRight();
        float height = (view.getHeight() - view.getPaddingBottom()) - view.getPaddingTop();
        boolean m = h6aVar.m();
        Rect rect = this.a;
        if (m) {
            int paddingLeft = (int) ((M - (h6aVar.b1 * M)) + view.getPaddingLeft());
            float A = of4.A(1.0f, h6aVar.c1, height, view.getPaddingTop());
            rect.set(paddingLeft, (int) of4.A(1.0f, h6aVar.c1, gl.M(b), A), (int) (((width - M) * h6aVar.b1) + view.getPaddingLeft() + M), (int) of4.A(1.0f, h6aVar.c1, gl.M(b), view.getPaddingTop() + height));
        } else {
            rect.set((int) ((M - (h6aVar.b1 * M)) + view.getPaddingLeft()), view.getPaddingTop(), (int) (((width - M) * h6aVar.b1) + view.getPaddingLeft() + M), (int) ((height * h6aVar.c1) + view.getPaddingTop()));
        }
        outline.setRoundRect(rect, gl.M(12.0f));
    }
}
