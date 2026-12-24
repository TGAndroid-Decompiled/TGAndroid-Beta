package defpackage;

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class tia extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final Integer b;
    public final xja c;

    public tia(xja xjaVar, Integer num) {
        this.c = xjaVar;
        this.b = num;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        float intValue;
        xja xjaVar = this.c;
        byte b = xjaVar.h1;
        Integer num = this.b;
        if (num == null) {
            intValue = view.getWidth() / 2.0f;
        } else {
            intValue = num.intValue();
        }
        float M = intValue + cn.M(20.0f);
        float width = (view.getWidth() - view.getPaddingLeft()) - view.getPaddingRight();
        float height = (view.getHeight() - view.getPaddingBottom()) - view.getPaddingTop();
        boolean l = xjaVar.l();
        Rect rect = this.a;
        if (l) {
            int paddingLeft = (int) ((M - (xjaVar.e1 * M)) + view.getPaddingLeft());
            float z = rl4.z(1.0f, xjaVar.f1, height, view.getPaddingTop());
            rect.set(paddingLeft, (int) rl4.z(1.0f, xjaVar.f1, cn.M(b), z), (int) (((width - M) * xjaVar.e1) + view.getPaddingLeft() + M), (int) rl4.z(1.0f, xjaVar.f1, cn.M(b), view.getPaddingTop() + height));
        } else {
            rect.set((int) ((M - (xjaVar.e1 * M)) + view.getPaddingLeft()), view.getPaddingTop(), (int) (((width - M) * xjaVar.e1) + view.getPaddingLeft() + M), (int) ((height * xjaVar.f1) + view.getPaddingTop()));
        }
        outline.setRoundRect(rect, cn.M(12.0f));
    }
}
