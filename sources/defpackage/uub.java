package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class uub extends FrameLayout {
    public final int a;
    public final Rect b;
    public final svb c;

    public uub(svb svbVar, Context context, int i, Rect rect) {
        super(context);
        this.c = svbVar;
        this.a = i;
        this.b = rect;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        svb svbVar = this.c;
        Drawable drawable = svbVar.r;
        Rect rect = this.b;
        if (this.a == 0) {
            drawable.setBounds(svbVar.X.getLeft() - rect.left, 0, svbVar.X.getRight() + rect.right, getMeasuredHeight());
        } else {
            drawable.setBounds(-rect.left, 0, getMeasuredWidth() + rect.right, getMeasuredHeight());
        }
        svbVar.r.draw(canvas);
    }
}
