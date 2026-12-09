package defpackage;

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class g8a extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final Integer b;
    public final m9a c;

    public g8a(m9a m9aVar, Integer num) {
        this.c = m9aVar;
        this.b = num;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        float intValue;
        m9a m9aVar = this.c;
        byte b = m9aVar.e1;
        Integer num = this.b;
        if (num == null) {
            intValue = view.getWidth() / 2.0f;
        } else {
            intValue = num.intValue();
        }
        float M = intValue + bm.M(20.0f);
        float width = (view.getWidth() - view.getPaddingLeft()) - view.getPaddingRight();
        float height = (view.getHeight() - view.getPaddingBottom()) - view.getPaddingTop();
        boolean m = m9aVar.m();
        Rect rect = this.a;
        if (m) {
            int paddingLeft = (int) ((M - (m9aVar.b1 * M)) + view.getPaddingLeft());
            float A = bh4.A(1.0f, m9aVar.c1, height, view.getPaddingTop());
            rect.set(paddingLeft, (int) bh4.A(1.0f, m9aVar.c1, bm.M(b), A), (int) (((width - M) * m9aVar.b1) + view.getPaddingLeft() + M), (int) bh4.A(1.0f, m9aVar.c1, bm.M(b), view.getPaddingTop() + height));
        } else {
            rect.set((int) ((M - (m9aVar.b1 * M)) + view.getPaddingLeft()), view.getPaddingTop(), (int) (((width - M) * m9aVar.b1) + view.getPaddingLeft() + M), (int) ((height * m9aVar.c1) + view.getPaddingTop()));
        }
        outline.setRoundRect(rect, bm.M(12.0f));
    }
}
