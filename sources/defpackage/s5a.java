package defpackage;

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class s5a extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final Integer b;
    public final x6a c;

    public s5a(x6a x6aVar, Integer num) {
        this.c = x6aVar;
        this.b = num;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        float intValue;
        x6a x6aVar = this.c;
        byte b = x6aVar.e1;
        Integer num = this.b;
        if (num == null) {
            intValue = view.getWidth() / 2.0f;
        } else {
            intValue = num.intValue();
        }
        float M = intValue + ol.M(20.0f);
        float width = (view.getWidth() - view.getPaddingLeft()) - view.getPaddingRight();
        float height = (view.getHeight() - view.getPaddingBottom()) - view.getPaddingTop();
        boolean m = x6aVar.m();
        Rect rect = this.a;
        if (m) {
            int paddingLeft = (int) ((M - (x6aVar.b1 * M)) + view.getPaddingLeft());
            float A = ig4.A(1.0f, x6aVar.c1, height, view.getPaddingTop());
            rect.set(paddingLeft, (int) ig4.A(1.0f, x6aVar.c1, ol.M(b), A), (int) (((width - M) * x6aVar.b1) + view.getPaddingLeft() + M), (int) ig4.A(1.0f, x6aVar.c1, ol.M(b), view.getPaddingTop() + height));
        } else {
            rect.set((int) ((M - (x6aVar.b1 * M)) + view.getPaddingLeft()), view.getPaddingTop(), (int) (((width - M) * x6aVar.b1) + view.getPaddingLeft() + M), (int) ((height * x6aVar.c1) + view.getPaddingTop()));
        }
        outline.setRoundRect(rect, ol.M(12.0f));
    }
}
