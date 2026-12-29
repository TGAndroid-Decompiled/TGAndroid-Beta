package defpackage;

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class maa extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final Integer b;
    public final qba c;

    public maa(qba qbaVar, Integer num) {
        this.c = qbaVar;
        this.b = num;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        float intValue;
        qba qbaVar = this.c;
        byte b = qbaVar.h1;
        Integer num = this.b;
        if (num == null) {
            intValue = view.getWidth() / 2.0f;
        } else {
            intValue = num.intValue();
        }
        float M = intValue + nm.M(20.0f);
        float width = (view.getWidth() - view.getPaddingLeft()) - view.getPaddingRight();
        float height = (view.getHeight() - view.getPaddingBottom()) - view.getPaddingTop();
        boolean l = qbaVar.l();
        Rect rect = this.a;
        if (l) {
            int paddingLeft = (int) ((M - (qbaVar.e1 * M)) + view.getPaddingLeft());
            float z = sh4.z(1.0f, qbaVar.f1, height, view.getPaddingTop());
            rect.set(paddingLeft, (int) sh4.z(1.0f, qbaVar.f1, nm.M(b), z), (int) (((width - M) * qbaVar.e1) + view.getPaddingLeft() + M), (int) sh4.z(1.0f, qbaVar.f1, nm.M(b), view.getPaddingTop() + height));
        } else {
            rect.set((int) ((M - (qbaVar.e1 * M)) + view.getPaddingLeft()), view.getPaddingTop(), (int) (((width - M) * qbaVar.e1) + view.getPaddingLeft() + M), (int) ((height * qbaVar.f1) + view.getPaddingTop()));
        }
        outline.setRoundRect(rect, nm.M(12.0f));
    }
}
