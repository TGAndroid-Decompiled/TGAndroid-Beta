package defpackage;

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class b3a extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final Integer b;
    public final g4a c;

    public b3a(g4a g4aVar, Integer num) {
        this.c = g4aVar;
        this.b = num;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        float intValue;
        g4a g4aVar = this.c;
        byte b = g4aVar.e1;
        Integer num = this.b;
        if (num == null) {
            intValue = view.getWidth() / 2.0f;
        } else {
            intValue = num.intValue();
        }
        float L = intValue + hm.L(20.0f);
        float width = (view.getWidth() - view.getPaddingLeft()) - view.getPaddingRight();
        float height = (view.getHeight() - view.getPaddingBottom()) - view.getPaddingTop();
        boolean m = g4aVar.m();
        Rect rect = this.a;
        if (m) {
            int paddingLeft = (int) ((L - (g4aVar.b1 * L)) + view.getPaddingLeft());
            float A = te4.A(1.0f, g4aVar.c1, height, view.getPaddingTop());
            rect.set(paddingLeft, (int) te4.A(1.0f, g4aVar.c1, hm.L(b), A), (int) (((width - L) * g4aVar.b1) + view.getPaddingLeft() + L), (int) te4.A(1.0f, g4aVar.c1, hm.L(b), view.getPaddingTop() + height));
        } else {
            rect.set((int) ((L - (g4aVar.b1 * L)) + view.getPaddingLeft()), view.getPaddingTop(), (int) (((width - L) * g4aVar.b1) + view.getPaddingLeft() + L), (int) ((height * g4aVar.c1) + view.getPaddingTop()));
        }
        outline.setRoundRect(rect, hm.L(12.0f));
    }
}
