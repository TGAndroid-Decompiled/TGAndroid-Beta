package defpackage;

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class eba extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final Integer b;
    public final jca c;

    public eba(jca jcaVar, Integer num) {
        this.c = jcaVar;
        this.b = num;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        float intValue;
        jca jcaVar = this.c;
        byte b = jcaVar.e1;
        Integer num = this.b;
        if (num == null) {
            intValue = view.getWidth() / 2.0f;
        } else {
            intValue = num.intValue();
        }
        float M = intValue + bm.M(20.0f);
        float width = (view.getWidth() - view.getPaddingLeft()) - view.getPaddingRight();
        float height = (view.getHeight() - view.getPaddingBottom()) - view.getPaddingTop();
        boolean l = jcaVar.l();
        Rect rect = this.a;
        if (l) {
            int paddingLeft = (int) ((M - (jcaVar.b1 * M)) + view.getPaddingLeft());
            float z = ho4.z(1.0f, jcaVar.c1, height, view.getPaddingTop());
            rect.set(paddingLeft, (int) ho4.z(1.0f, jcaVar.c1, bm.M(b), z), (int) (((width - M) * jcaVar.b1) + view.getPaddingLeft() + M), (int) ho4.z(1.0f, jcaVar.c1, bm.M(b), view.getPaddingTop() + height));
        } else {
            rect.set((int) ((M - (jcaVar.b1 * M)) + view.getPaddingLeft()), view.getPaddingTop(), (int) (((width - M) * jcaVar.b1) + view.getPaddingLeft() + M), (int) ((height * jcaVar.c1) + view.getPaddingTop()));
        }
        outline.setRoundRect(rect, bm.M(12.0f));
    }
}
