package defpackage;

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class lia extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final Integer b;
    public final pja c;

    public lia(pja pjaVar, Integer num) {
        this.c = pjaVar;
        this.b = num;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        float intValue;
        pja pjaVar = this.c;
        byte b = pjaVar.h1;
        Integer num = this.b;
        if (num == null) {
            intValue = view.getWidth() / 2.0f;
        } else {
            intValue = num.intValue();
        }
        float M = intValue + an.M(20.0f);
        float width = (view.getWidth() - view.getPaddingLeft()) - view.getPaddingRight();
        float height = (view.getHeight() - view.getPaddingBottom()) - view.getPaddingTop();
        boolean l = pjaVar.l();
        Rect rect = this.a;
        if (l) {
            int paddingLeft = (int) ((M - (pjaVar.e1 * M)) + view.getPaddingLeft());
            float z = kl4.z(1.0f, pjaVar.f1, height, view.getPaddingTop());
            rect.set(paddingLeft, (int) kl4.z(1.0f, pjaVar.f1, an.M(b), z), (int) (((width - M) * pjaVar.e1) + view.getPaddingLeft() + M), (int) kl4.z(1.0f, pjaVar.f1, an.M(b), view.getPaddingTop() + height));
        } else {
            rect.set((int) ((M - (pjaVar.e1 * M)) + view.getPaddingLeft()), view.getPaddingTop(), (int) (((width - M) * pjaVar.e1) + view.getPaddingLeft() + M), (int) ((height * pjaVar.f1) + view.getPaddingTop()));
        }
        outline.setRoundRect(rect, an.M(12.0f));
    }
}
