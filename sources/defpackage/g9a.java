package defpackage;

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class g9a extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final Integer b;
    public final maa c;

    public g9a(maa maaVar, Integer num) {
        this.c = maaVar;
        this.b = num;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        float intValue;
        maa maaVar = this.c;
        byte b = maaVar.e1;
        Integer num = this.b;
        if (num == null) {
            intValue = view.getWidth() / 2.0f;
        } else {
            intValue = num.intValue();
        }
        float M = intValue + bm.M(20.0f);
        float width = (view.getWidth() - view.getPaddingLeft()) - view.getPaddingRight();
        float height = (view.getHeight() - view.getPaddingBottom()) - view.getPaddingTop();
        boolean m = maaVar.m();
        Rect rect = this.a;
        if (m) {
            int paddingLeft = (int) ((M - (maaVar.b1 * M)) + view.getPaddingLeft());
            float z = io4.z(1.0f, maaVar.c1, height, view.getPaddingTop());
            rect.set(paddingLeft, (int) io4.z(1.0f, maaVar.c1, bm.M(b), z), (int) (((width - M) * maaVar.b1) + view.getPaddingLeft() + M), (int) io4.z(1.0f, maaVar.c1, bm.M(b), view.getPaddingTop() + height));
        } else {
            rect.set((int) ((M - (maaVar.b1 * M)) + view.getPaddingLeft()), view.getPaddingTop(), (int) (((width - M) * maaVar.b1) + view.getPaddingLeft() + M), (int) ((height * maaVar.c1) + view.getPaddingTop()));
        }
        outline.setRoundRect(rect, bm.M(12.0f));
    }
}
