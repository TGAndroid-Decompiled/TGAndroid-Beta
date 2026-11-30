package defpackage;

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class t2a extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final Integer b;
    public final y3a c;

    public t2a(y3a y3aVar, Integer num) {
        this.c = y3aVar;
        this.b = num;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        float intValue;
        y3a y3aVar = this.c;
        byte b = y3aVar.e1;
        Integer num = this.b;
        if (num == null) {
            intValue = view.getWidth() / 2.0f;
        } else {
            intValue = num.intValue();
        }
        float M = intValue + gl.M(20.0f);
        float width = (view.getWidth() - view.getPaddingLeft()) - view.getPaddingRight();
        float height = (view.getHeight() - view.getPaddingBottom()) - view.getPaddingTop();
        boolean m = y3aVar.m();
        Rect rect = this.a;
        if (m) {
            int paddingLeft = (int) ((M - (y3aVar.b1 * M)) + view.getPaddingLeft());
            float A = me4.A(1.0f, y3aVar.c1, height, view.getPaddingTop());
            rect.set(paddingLeft, (int) me4.A(1.0f, y3aVar.c1, gl.M(b), A), (int) (((width - M) * y3aVar.b1) + view.getPaddingLeft() + M), (int) me4.A(1.0f, y3aVar.c1, gl.M(b), view.getPaddingTop() + height));
        } else {
            rect.set((int) ((M - (y3aVar.b1 * M)) + view.getPaddingLeft()), view.getPaddingTop(), (int) (((width - M) * y3aVar.b1) + view.getPaddingLeft() + M), (int) ((height * y3aVar.c1) + view.getPaddingTop()));
        }
        outline.setRoundRect(rect, gl.M(12.0f));
    }
}
