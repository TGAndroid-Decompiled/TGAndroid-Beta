package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class rub extends FrameLayout {
    public final int a;
    public final Rect b;
    public final pvb c;

    public rub(pvb pvbVar, Context context, int i, Rect rect) {
        super(context);
        this.c = pvbVar;
        this.a = i;
        this.b = rect;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        pvb pvbVar = this.c;
        Drawable drawable = pvbVar.r;
        Rect rect = this.b;
        if (this.a == 0) {
            drawable.setBounds(pvbVar.X.getLeft() - rect.left, 0, pvbVar.X.getRight() + rect.right, getMeasuredHeight());
        } else {
            drawable.setBounds(-rect.left, 0, getMeasuredWidth() + rect.right, getMeasuredHeight());
        }
        pvbVar.r.draw(canvas);
    }
}
