package defpackage;

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class sha extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final Integer b;
    public final xia c;

    public sha(xia xiaVar, Integer num) {
        this.c = xiaVar;
        this.b = num;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        float intValue;
        xia xiaVar = this.c;
        byte b = xiaVar.h1;
        Integer num = this.b;
        if (num == null) {
            intValue = view.getWidth() / 2.0f;
        } else {
            intValue = num.intValue();
        }
        float M = intValue + cn.M(20.0f);
        float width = (view.getWidth() - view.getPaddingLeft()) - view.getPaddingRight();
        float height = (view.getHeight() - view.getPaddingBottom()) - view.getPaddingTop();
        boolean l = xiaVar.l();
        Rect rect = this.a;
        if (l) {
            int paddingLeft = (int) ((M - (xiaVar.e1 * M)) + view.getPaddingLeft());
            float z = pl4.z(1.0f, xiaVar.f1, height, view.getPaddingTop());
            rect.set(paddingLeft, (int) pl4.z(1.0f, xiaVar.f1, cn.M(b), z), (int) (((width - M) * xiaVar.e1) + view.getPaddingLeft() + M), (int) pl4.z(1.0f, xiaVar.f1, cn.M(b), view.getPaddingTop() + height));
        } else {
            rect.set((int) ((M - (xiaVar.e1 * M)) + view.getPaddingLeft()), view.getPaddingTop(), (int) (((width - M) * xiaVar.e1) + view.getPaddingLeft() + M), (int) ((height * xiaVar.f1) + view.getPaddingTop()));
        }
        outline.setRoundRect(rect, cn.M(12.0f));
    }
}
