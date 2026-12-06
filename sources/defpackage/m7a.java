package defpackage;

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class m7a extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final Integer b;
    public final r8a c;

    public m7a(r8a r8aVar, Integer num) {
        this.c = r8aVar;
        this.b = num;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        float intValue;
        r8a r8aVar = this.c;
        byte b = r8aVar.e1;
        Integer num = this.b;
        if (num == null) {
            intValue = view.getWidth() / 2.0f;
        } else {
            intValue = num.intValue();
        }
        float M = intValue + ul.M(20.0f);
        float width = (view.getWidth() - view.getPaddingLeft()) - view.getPaddingRight();
        float height = (view.getHeight() - view.getPaddingBottom()) - view.getPaddingTop();
        boolean m = r8aVar.m();
        Rect rect = this.a;
        if (m) {
            int paddingLeft = (int) ((M - (r8aVar.b1 * M)) + view.getPaddingLeft());
            float A = xg4.A(1.0f, r8aVar.c1, height, view.getPaddingTop());
            rect.set(paddingLeft, (int) xg4.A(1.0f, r8aVar.c1, ul.M(b), A), (int) (((width - M) * r8aVar.b1) + view.getPaddingLeft() + M), (int) xg4.A(1.0f, r8aVar.c1, ul.M(b), view.getPaddingTop() + height));
        } else {
            rect.set((int) ((M - (r8aVar.b1 * M)) + view.getPaddingLeft()), view.getPaddingTop(), (int) (((width - M) * r8aVar.b1) + view.getPaddingLeft() + M), (int) ((height * r8aVar.c1) + view.getPaddingTop()));
        }
        outline.setRoundRect(rect, ul.M(12.0f));
    }
}
