package defpackage;

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class d9a extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final Integer b;
    public final jaa c;

    public d9a(jaa jaaVar, Integer num) {
        this.c = jaaVar;
        this.b = num;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        float intValue;
        jaa jaaVar = this.c;
        byte b = jaaVar.e1;
        Integer num = this.b;
        if (num == null) {
            intValue = view.getWidth() / 2.0f;
        } else {
            intValue = num.intValue();
        }
        float M = intValue + bm.M(20.0f);
        float width = (view.getWidth() - view.getPaddingLeft()) - view.getPaddingRight();
        float height = (view.getHeight() - view.getPaddingBottom()) - view.getPaddingTop();
        boolean m = jaaVar.m();
        Rect rect = this.a;
        if (m) {
            int paddingLeft = (int) ((M - (jaaVar.b1 * M)) + view.getPaddingLeft());
            float z = go4.z(1.0f, jaaVar.c1, height, view.getPaddingTop());
            rect.set(paddingLeft, (int) go4.z(1.0f, jaaVar.c1, bm.M(b), z), (int) (((width - M) * jaaVar.b1) + view.getPaddingLeft() + M), (int) go4.z(1.0f, jaaVar.c1, bm.M(b), view.getPaddingTop() + height));
        } else {
            rect.set((int) ((M - (jaaVar.b1 * M)) + view.getPaddingLeft()), view.getPaddingTop(), (int) (((width - M) * jaaVar.b1) + view.getPaddingLeft() + M), (int) ((height * jaaVar.c1) + view.getPaddingTop()));
        }
        outline.setRoundRect(rect, bm.M(12.0f));
    }
}
