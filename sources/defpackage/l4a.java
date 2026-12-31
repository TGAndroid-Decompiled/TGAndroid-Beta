package defpackage;

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class l4a extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final Integer b;
    public final q5a c;

    public l4a(q5a q5aVar, Integer num) {
        this.c = q5aVar;
        this.b = num;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        float intValue;
        q5a q5aVar = this.c;
        byte b = q5aVar.h1;
        Integer num = this.b;
        if (num == null) {
            intValue = view.getWidth() / 2.0f;
        } else {
            intValue = num.intValue();
        }
        float M = intValue + pm.M(20.0f);
        float width = (view.getWidth() - view.getPaddingLeft()) - view.getPaddingRight();
        float height = (view.getHeight() - view.getPaddingBottom()) - view.getPaddingTop();
        boolean l = q5aVar.l();
        Rect rect = this.a;
        if (l) {
            int paddingLeft = (int) ((M - (q5aVar.e1 * M)) + view.getPaddingLeft());
            float A = of4.A(1.0f, q5aVar.f1, height, view.getPaddingTop());
            rect.set(paddingLeft, (int) of4.A(1.0f, q5aVar.f1, pm.M(b), A), (int) (((width - M) * q5aVar.e1) + view.getPaddingLeft() + M), (int) of4.A(1.0f, q5aVar.f1, pm.M(b), view.getPaddingTop() + height));
        } else {
            rect.set((int) ((M - (q5aVar.e1 * M)) + view.getPaddingLeft()), view.getPaddingTop(), (int) (((width - M) * q5aVar.e1) + view.getPaddingLeft() + M), (int) ((height * q5aVar.f1) + view.getPaddingTop()));
        }
        outline.setRoundRect(rect, pm.M(12.0f));
    }
}
