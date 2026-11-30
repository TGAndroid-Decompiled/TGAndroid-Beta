package defpackage;

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class a4a extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final Integer b;
    public final f5a c;

    public a4a(f5a f5aVar, Integer num) {
        this.c = f5aVar;
        this.b = num;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        float intValue;
        f5a f5aVar = this.c;
        byte b = f5aVar.e1;
        Integer num = this.b;
        if (num == null) {
            intValue = view.getWidth() / 2.0f;
        } else {
            intValue = num.intValue();
        }
        float M = intValue + hl.M(20.0f);
        float width = (view.getWidth() - view.getPaddingLeft()) - view.getPaddingRight();
        float height = (view.getHeight() - view.getPaddingBottom()) - view.getPaddingTop();
        boolean m = f5aVar.m();
        Rect rect = this.a;
        if (m) {
            int paddingLeft = (int) ((M - (f5aVar.b1 * M)) + view.getPaddingLeft());
            float A = se4.A(1.0f, f5aVar.c1, height, view.getPaddingTop());
            rect.set(paddingLeft, (int) se4.A(1.0f, f5aVar.c1, hl.M(b), A), (int) (((width - M) * f5aVar.b1) + view.getPaddingLeft() + M), (int) se4.A(1.0f, f5aVar.c1, hl.M(b), view.getPaddingTop() + height));
        } else {
            rect.set((int) ((M - (f5aVar.b1 * M)) + view.getPaddingLeft()), view.getPaddingTop(), (int) (((width - M) * f5aVar.b1) + view.getPaddingLeft() + M), (int) ((height * f5aVar.c1) + view.getPaddingTop()));
        }
        outline.setRoundRect(rect, hl.M(12.0f));
    }
}
