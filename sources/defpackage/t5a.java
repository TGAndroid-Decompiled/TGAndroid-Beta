package defpackage;

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class t5a extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final Integer b;
    public final y6a c;

    public t5a(y6a y6aVar, Integer num) {
        this.c = y6aVar;
        this.b = num;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        float intValue;
        y6a y6aVar = this.c;
        byte b = y6aVar.e1;
        Integer num = this.b;
        if (num == null) {
            intValue = view.getWidth() / 2.0f;
        } else {
            intValue = num.intValue();
        }
        float M = intValue + pl.M(20.0f);
        float width = (view.getWidth() - view.getPaddingLeft()) - view.getPaddingRight();
        float height = (view.getHeight() - view.getPaddingBottom()) - view.getPaddingTop();
        boolean m = y6aVar.m();
        Rect rect = this.a;
        if (m) {
            int paddingLeft = (int) ((M - (y6aVar.b1 * M)) + view.getPaddingLeft());
            float z = en4.z(1.0f, y6aVar.c1, height, view.getPaddingTop());
            rect.set(paddingLeft, (int) en4.z(1.0f, y6aVar.c1, pl.M(b), z), (int) (((width - M) * y6aVar.b1) + view.getPaddingLeft() + M), (int) en4.z(1.0f, y6aVar.c1, pl.M(b), view.getPaddingTop() + height));
        } else {
            rect.set((int) ((M - (y6aVar.b1 * M)) + view.getPaddingLeft()), view.getPaddingTop(), (int) (((width - M) * y6aVar.b1) + view.getPaddingLeft() + M), (int) ((height * y6aVar.c1) + view.getPaddingTop()));
        }
        outline.setRoundRect(rect, pl.M(12.0f));
    }
}
