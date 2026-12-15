package defpackage;

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class j9a extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final Integer b;
    public final paa c;

    public j9a(paa paaVar, Integer num) {
        this.c = paaVar;
        this.b = num;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        float intValue;
        paa paaVar = this.c;
        byte b = paaVar.e1;
        Integer num = this.b;
        if (num == null) {
            intValue = view.getWidth() / 2.0f;
        } else {
            intValue = num.intValue();
        }
        float M = intValue + bm.M(20.0f);
        float width = (view.getWidth() - view.getPaddingLeft()) - view.getPaddingRight();
        float height = (view.getHeight() - view.getPaddingBottom()) - view.getPaddingTop();
        boolean m = paaVar.m();
        Rect rect = this.a;
        if (m) {
            int paddingLeft = (int) ((M - (paaVar.b1 * M)) + view.getPaddingLeft());
            float z = jo4.z(1.0f, paaVar.c1, height, view.getPaddingTop());
            rect.set(paddingLeft, (int) jo4.z(1.0f, paaVar.c1, bm.M(b), z), (int) (((width - M) * paaVar.b1) + view.getPaddingLeft() + M), (int) jo4.z(1.0f, paaVar.c1, bm.M(b), view.getPaddingTop() + height));
        } else {
            rect.set((int) ((M - (paaVar.b1 * M)) + view.getPaddingLeft()), view.getPaddingTop(), (int) (((width - M) * paaVar.b1) + view.getPaddingLeft() + M), (int) ((height * paaVar.c1) + view.getPaddingTop()));
        }
        outline.setRoundRect(rect, bm.M(12.0f));
    }
}
