package defpackage;

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class r8a extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final Integer b;
    public final v9a c;

    public r8a(v9a v9aVar, Integer num) {
        this.c = v9aVar;
        this.b = num;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        float intValue;
        v9a v9aVar = this.c;
        byte b = v9aVar.h1;
        Integer num = this.b;
        if (num == null) {
            intValue = view.getWidth() / 2.0f;
        } else {
            intValue = num.intValue();
        }
        float M = intValue + nm.M(20.0f);
        float width = (view.getWidth() - view.getPaddingLeft()) - view.getPaddingRight();
        float height = (view.getHeight() - view.getPaddingBottom()) - view.getPaddingTop();
        boolean l = v9aVar.l();
        Rect rect = this.a;
        if (l) {
            int paddingLeft = (int) ((M - (v9aVar.e1 * M)) + view.getPaddingLeft());
            float z = rh4.z(1.0f, v9aVar.f1, height, view.getPaddingTop());
            rect.set(paddingLeft, (int) rh4.z(1.0f, v9aVar.f1, nm.M(b), z), (int) (((width - M) * v9aVar.e1) + view.getPaddingLeft() + M), (int) rh4.z(1.0f, v9aVar.f1, nm.M(b), view.getPaddingTop() + height));
        } else {
            rect.set((int) ((M - (v9aVar.e1 * M)) + view.getPaddingLeft()), view.getPaddingTop(), (int) (((width - M) * v9aVar.e1) + view.getPaddingLeft() + M), (int) ((height * v9aVar.f1) + view.getPaddingTop()));
        }
        outline.setRoundRect(rect, nm.M(12.0f));
    }
}
