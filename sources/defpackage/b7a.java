package defpackage;

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class b7a extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final Integer b;
    public final g8a c;

    public b7a(g8a g8aVar, Integer num) {
        this.c = g8aVar;
        this.b = num;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        float intValue;
        g8a g8aVar = this.c;
        byte b = g8aVar.e1;
        Integer num = this.b;
        if (num == null) {
            intValue = view.getWidth() / 2.0f;
        } else {
            intValue = num.intValue();
        }
        float M = intValue + pl.M(20.0f);
        float width = (view.getWidth() - view.getPaddingLeft()) - view.getPaddingRight();
        float height = (view.getHeight() - view.getPaddingBottom()) - view.getPaddingTop();
        boolean m = g8aVar.m();
        Rect rect = this.a;
        if (m) {
            int paddingLeft = (int) ((M - (g8aVar.b1 * M)) + view.getPaddingLeft());
            float A = tg4.A(1.0f, g8aVar.c1, height, view.getPaddingTop());
            rect.set(paddingLeft, (int) tg4.A(1.0f, g8aVar.c1, pl.M(b), A), (int) (((width - M) * g8aVar.b1) + view.getPaddingLeft() + M), (int) tg4.A(1.0f, g8aVar.c1, pl.M(b), view.getPaddingTop() + height));
        } else {
            rect.set((int) ((M - (g8aVar.b1 * M)) + view.getPaddingLeft()), view.getPaddingTop(), (int) (((width - M) * g8aVar.b1) + view.getPaddingLeft() + M), (int) ((height * g8aVar.c1) + view.getPaddingTop()));
        }
        outline.setRoundRect(rect, pl.M(12.0f));
    }
}
