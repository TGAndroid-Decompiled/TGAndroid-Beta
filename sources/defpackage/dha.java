package defpackage;

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class dha extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final Integer b;
    public final iia c;

    public dha(iia iiaVar, Integer num) {
        this.c = iiaVar;
        this.b = num;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        float intValue;
        iia iiaVar = this.c;
        byte b = iiaVar.h1;
        Integer num = this.b;
        if (num == null) {
            intValue = view.getWidth() / 2.0f;
        } else {
            intValue = num.intValue();
        }
        float M = intValue + cm.M(20.0f);
        float width = (view.getWidth() - view.getPaddingLeft()) - view.getPaddingRight();
        float height = (view.getHeight() - view.getPaddingBottom()) - view.getPaddingTop();
        boolean l = iiaVar.l();
        Rect rect = this.a;
        if (l) {
            int paddingLeft = (int) ((M - (iiaVar.e1 * M)) + view.getPaddingLeft());
            float z = nk4.z(1.0f, iiaVar.f1, height, view.getPaddingTop());
            rect.set(paddingLeft, (int) nk4.z(1.0f, iiaVar.f1, cm.M(b), z), (int) (((width - M) * iiaVar.e1) + view.getPaddingLeft() + M), (int) nk4.z(1.0f, iiaVar.f1, cm.M(b), view.getPaddingTop() + height));
        } else {
            rect.set((int) ((M - (iiaVar.e1 * M)) + view.getPaddingLeft()), view.getPaddingTop(), (int) (((width - M) * iiaVar.e1) + view.getPaddingLeft() + M), (int) ((height * iiaVar.f1) + view.getPaddingTop()));
        }
        outline.setRoundRect(rect, cm.M(12.0f));
    }
}
